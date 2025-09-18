package est.practice.repository;

import est.practice.domain.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    // N+1 해결용 Fetch Join
    @Query("select s from Subscription s join fetch s.member")
    List<Subscription> findAllWithMemberFetchJoin();

    // 특정 회원의 구독들(필요시)
    List<Subscription> findByMemberId(Long memberId);
}
