package est.practice.dto;

import est.practice.domain.Subscription;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubscriptionResponseDto {
    private Long id;
    private String planName;
    private int price;

    public static SubscriptionResponseDto from(Subscription s) {
        return SubscriptionResponseDto.builder()
                .id(s.getId())
                .planName(s.getPlanName())
                .price(s.getPrice())
                .build();
    }
}
