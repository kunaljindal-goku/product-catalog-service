package dev.kunal.productcatalogservice.controller;

import dev.kunal.productcatalogservice.dto.MeaningHitDto;
import dev.kunal.productcatalogservice.dto.ProductDto;
import dev.kunal.productcatalogservice.dto.SearchRequestDto;
import dev.kunal.productcatalogservice.mappers.ProductMapper;
import dev.kunal.productcatalogservice.service.MeaningSearchService;
import dev.kunal.productcatalogservice.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products/v1/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;
    private final ProductMapper productMapper;
    private final MeaningSearchService meaningSearchService;

    @PostMapping
    public PagedModel<ProductDto> postSearch(@RequestBody SearchRequestDto searchRequestDto) {
        return new PagedModel<>(searchService.search(searchRequestDto)
                .map(productMapper::toDto));
    }

    @GetMapping
    public PagedModel<ProductDto> getSearch(SearchRequestDto searchRequestDto) {
        return new PagedModel<>(searchService.search(searchRequestDto)
                .map(productMapper::toDto));
    }

    @GetMapping("/meaning")
    public List<MeaningHitDto> meaning(@RequestParam String query) {
        return meaningSearchService.search(query, 5);
    }
}
