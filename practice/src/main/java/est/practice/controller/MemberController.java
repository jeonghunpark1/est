package est.practice.controller;

import est.practice.domain.Member;
import est.practice.dto.MemberResponseDto;
import est.practice.repository.SubscriptionRepository;
import est.practice.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;
    private final SubscriptionRepository subscriptionRepository;

    /** 회원 가입 */
    @PostMapping("/members")
    public String createMember(@RequestBody Member member) {
        Long memberId = memberService.join(member);
        return "회원가입 완료! 생성된 회원 ID: " + memberId;
    }

    /** 전체 회원 조회 (지연로딩 상태, 접근 시 프록시 초기화 발생 가능) */
    @GetMapping("/members")
    public List<MemberResponseDto> getMembers() {
        return memberService.findMembers();
    }

    /** 회원에 구독 추가 */
    @PostMapping("/members/{memberId}/subscriptions")
    public String addSubscription(@PathVariable Long memberId,
                                  @RequestParam String planName,
                                  @RequestParam int price) {
        Long subId = memberService.addSubscription(memberId, planName, price);
        return "구독 추가 완료! 구독 ID: " + subId;
    }

    /** [프록시 데모] LAZY에서 회원명 접근 시 쿼리 확인 */
    @GetMapping("/subscriptions/lazy-proxy")
    @Transactional(readOnly = true)
    public String lazyProxyDemo() {
        return subscriptionRepository.findAll().stream()
                .map(s -> s.getPlanName() + ":" + s.getMember().getName()) // 이름 접근 시 프록시 초기화
                .collect(Collectors.joining(", "));
    }

    /** [Fetch Join] N+1 해결 */
    @GetMapping("/subscriptions/fetch-join")
    @Transactional(readOnly = true)
    public String fetchJoinDemo() {
        return subscriptionRepository.findAllWithMemberFetchJoin().stream()
                .map(s -> "[FJ]" + s.getPlanName() + ":" + s.getMember().getName())
                .collect(Collectors.joining(", "));
    }
}
