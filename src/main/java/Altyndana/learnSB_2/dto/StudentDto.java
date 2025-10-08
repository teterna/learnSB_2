package Altyndana.learnSB_2.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class StudentDto {
    private Long id;
    private String nameDto;
    private int ageDto;
}
