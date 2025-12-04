package domain;

import jakarta.persistence.*; // JPA 관련 어노테이션
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // 1. 이 클래스를 데이터베이스 테이블과 매핑하겠다는 선언 (JPA 필수)
@Getter // 2. Lombok: 모든 필드의 Getter 메서드를 자동 생성
@NoArgsConstructor // 3. Lombok: 기본 생성자(인자 없는 생성자)를 자동 생성 (JPA 필수)
@AllArgsConstructor // 4. Lombok: 모든 필드를 인자로 받는 생성자를 자동 생성

public class Article {

    @Id // 5. 이 필드를 테이블의 기본 키(Primary Key)로 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 6. 기본 키 값을 DB가 자동으로 생성하도록 설정 (MySQL의 AUTO_INCREMENT)
    @Column(name = "id", updatable = false)
    private Long id; // 게시글 ID (고유 식별자)

    @Column(name = "title", nullable = false)
    private String title; // 게시글 제목

    @Column(name = "content", nullable = false, length = 5000)
    private String content; // 게시글 내용 (길이 5000자로 제한)

    // 참고: @Column 어노테이션을 명시하지 않아도 필드 이름으로 컬럼이 생성됩니다.
}