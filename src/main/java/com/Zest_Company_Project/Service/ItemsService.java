package com.Zest_Company_Project.Service;

import com.Zest_Company_Project.DTO.ItemsDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ItemsService {

    public ItemsDTO newItems(ItemsDTO itemsDTO);

    public Page<ItemsDTO> allItems(int page, int size);
}
