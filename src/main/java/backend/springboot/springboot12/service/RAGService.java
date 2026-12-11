package backend.springboot.springboot12.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

@Service
public class RAGService {

    private final ChatModel chatModel;

    public RAGService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String getResponse(String userQuery) throws IOException {
        StringBuilder context = new StringBuilder();
        // Path dataPath = Paths.get("SpringBoot12/src/main/resources/data");
        Path dataPath = Paths.get("data");

        if (!Files.exists(dataPath)) {
            throw new IOException("데이터 폴더가 없습니다.");
        }

        try (Stream<Path> paths = Files.walk(dataPath)) {
            paths.filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().toLowerCase().endsWith(".txt"))
                    .forEach(p -> {
                        try {
                            String content = Files.readString(p);
                            IO.println("읽은 파일 : " + p);
                            IO.println("파일 내용 : " + content);

                            context.append(content).append("\n");

                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }

                    });
        } catch (Exception e){
            e.printStackTrace();
        }

        IO.println(context);

        String prompt = """
                사용자가 이해하기 쉽도록 체계적으로 설명해 줘.
                반드시 다음 출력 규칙을 지켜줘.
                
                [출력 규칙]
                답변은 반드시 Markdown 형식으로 작성해.
                
                - 제목은 #, ##을 사용해.
                - 각 주제는 별도 문단으로 작성해.
                - 목록은 - 기호를 사용해.
                - 문단 사이에는 빈 줄을 넣어.
                - 코드는 반드시 Markdown 코드 블록으로 감싸.
                - 하나의 긴 문단으로 모든 내용을 작성하지 마.
                - context 에 없는 내용은 만들어내지 말고 "잘 모르겠습니다." 라고 말해.
                
                Context:
                %s

                Question:
                %s
                """.formatted(context, userQuery);

        IO.println(prompt);

        return chatModel.call(prompt);
    }
}
