package com.Zest_Company_Project.Service;

import com.Zest_Company_Project.DTO.ItemDto;
import com.Zest_Company_Project.Entity.Item;
import com.Zest_Company_Project.Entity.Product;
import com.Zest_Company_Project.Repository.ItemRepository;
import com.Zest_Company_Project.Repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public ItemDto addItem(Long productId, ItemDto itemDto) {
        log.debug("Adding item to productId: {}", productId);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Item item = new Item();
        item.setQuantity(itemDto.getQuantity());
        item.setProduct(product);

        Item savedItem = itemRepository.save(item);
        log.debug("Item created with id: {}", savedItem.getId());
        return new ItemDto(savedItem.getId(), savedItem.getQuantity(), productId);
    }

    @Override
    public List<ItemDto> getItemsByProductId(Long productId) {
        log.debug("Fetching items for productId: {}", productId);

        List<Item> items = itemRepository.findByProductId(productId);

        return items.stream()
                .map(item -> new ItemDto(
                        item.getId(),
                        item.getQuantity(),
                        item.getProduct().getId()
                ))
                .toList();
    }
}