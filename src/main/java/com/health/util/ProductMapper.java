package com.health.util;

import com.health.dto.ProductDTO;
import com.health.exception.ModelNotFoundException;
import com.health.model.Product;
import com.health.repository.ICategoryRepository;
import com.health.repository.IFamilyRepository;
import com.health.repository.ILaboratoryRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final ModelMapper defaultMapper;
    private final ICategoryRepository categoryRepo;
    private final IFamilyRepository familyRepo;
    private final ILaboratoryRepository laboratoryRepo;


    public ProductDTO convertToDTO(Product product) {
        ProductDTO dto = defaultMapper.map(product, ProductDTO.class);
        return dto;
    }

    public Product convertToEntity(ProductDTO dto) {
        Product product = defaultMapper.map(dto, Product.class);

        product.setCategory(categoryRepo.findById(dto.getIdCategory())
                .orElseThrow(() -> new ModelNotFoundException("Category ID: " + dto.getIdCategory() + " not found")));
        product.setFamily(familyRepo.findById(dto.getIdFamily())
                .orElseThrow(() -> new ModelNotFoundException("Family ID: " + dto.getIdFamily() + " not found")));
        product.setLaboratory(laboratoryRepo.findById(dto.getIdLaboratory())
                .orElseThrow(() -> new ModelNotFoundException("Laboratory ID: " + dto.getIdLaboratory() + " not found")));

        return product;
    }
}