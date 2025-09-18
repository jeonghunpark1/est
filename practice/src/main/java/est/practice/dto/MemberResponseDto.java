package est.practice.dto;

import est.practice.domain.Member;
import lombok.*;

import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberResponseDto {
    private Long id;
    private String name;
    private List<SubscriptionResponseDto> subscriptions;

    public static MemberResponseDto from(Member m) {
        return MemberResponseDto.builder()
                .id(m.getId())
                .name(m.getName())
                .subscriptions(
                        m.getSubscriptions().stream()
                                .map(SubscriptionResponseDto::from)
                                .toList()
                )
                .build();
    }
}
