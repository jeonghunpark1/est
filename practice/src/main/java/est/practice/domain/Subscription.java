package est.practice.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Subscription {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;   // 구독 플랜명 (예: BASIC, PRO, VIP)
    private int price;         // 금액

    // 다대일: 기본은 EAGER지만, 프록시 실험을 위해 일단 LAZY로 설정
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "member_id")
    private Member member;
}
