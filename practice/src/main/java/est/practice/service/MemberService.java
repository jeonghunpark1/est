package est.practice.service;

import est.practice.domain.Member;
import est.practice.domain.Subscription;
import est.practice.dto.MemberResponseDto;
import est.practice.repository.MemberRepository;
import est.practice.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;
    private final SubscriptionRepository subscriptionRepository;

    public Long join(Member member) {
        memberRepository.save(member);
        return member.getId();
    }

    /**
     * 회원 + (지연 로딩) 구독 목록
     * - Fetch Join으로 N+1을 한 번에 해결하려면 컨트롤러 또는 별도 쿼리를 써야 함.
     */
    @Transactional(readOnly = true)
    public List<MemberResponseDto> findMembers() {
        return memberRepository.findAll().stream()
                .map(MemberResponseDto::from)
                .toList();
    }

    public Long addSubscription(Long memberId, String planName, int price) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("회원 없음: " + memberId));
        Subscription s = Subscription.builder().planName(planName).price(price).build();
        member.addSubscription(s); // 연관관계 편의 메서드
        // cascade 덕분에 별도 save 없어도 persist, 그래도 명시적 저장 원하면 아래 주석 해제
        // subscriptionRepository.save(s);
        return s.getId();
    }
}
