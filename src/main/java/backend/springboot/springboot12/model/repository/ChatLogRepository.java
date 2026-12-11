package backend.springboot.springboot12.model.repository;

import backend.springboot.springboot12.model.dto.ChatLogDto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatLogRepository extends JpaRepository<ChatLogDto, Long> {
}
