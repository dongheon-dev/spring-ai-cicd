package backend.springboot.springboot12.model.dto;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="chat_log")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ChatLogDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "LONGTEXT")
    private String userMessage;
    @Column(columnDefinition = "LONGTEXT")
    private String aiResponse;
    private LocalDateTime timestamp;
}
