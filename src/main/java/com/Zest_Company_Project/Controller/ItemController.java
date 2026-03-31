package com.Zest_Company_Project.Controller;

import com.Zest_Company_Project.DTO.ItemDto;
import com.Zest_Company_Project.Service.ItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products/{productId}/items")
@RequiredArgsConstructor
@Slf4j
public class ItemController {


    private final ItemService itemService;

    @PostMapping
    public ItemDto addItem(@PathVariable Long productId,
                           @RequestBody ItemDto itemDto) {
        log.info("API call: Add item to product {}", productId);
        return itemService.addItem(productId, itemDto);
    }

    @GetMapping
    public List<ItemDto> getItems(@PathVariable Long productId) {
        log.info("API call: Get items for product {}", productId);
        return itemService.getItemsByProductId(productId);
    }
}
