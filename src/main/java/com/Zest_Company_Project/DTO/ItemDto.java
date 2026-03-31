package com.Zest_Company_Project.DTO;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemDto {

    private Long id;
    private Integer quantity;
    private Long productId;

}

