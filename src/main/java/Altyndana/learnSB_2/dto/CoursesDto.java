package Altyndana.learnSB_2.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CoursesDto {
    private Long id;
    private String nameDto;
    private int creditsDto;
}
