package com.Zest_Company_Project.Service;

import com.Zest_Company_Project.DTO.ItemDto;

import java.util.List;

public interface ItemService {

    ItemDto addItem(Long productId, ItemDto itemDto);

    List<ItemDto> getItemsByProductId(Long productId);
}
