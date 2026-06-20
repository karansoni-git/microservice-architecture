package in.kp.inventory_service.services;

import in.kp.inventory_service.dtos.ProductDTO;
import in.kp.inventory_service.entities.Product;
import in.kp.inventory_service.exceptions.ResourceNotFoundException;
import in.kp.inventory_service.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServices {

    public final ProductRepository productRepository;
    public final ModelMapper modelMapper;

    public List<ProductDTO> getAllInventory() {
        log.info("FETCHING ALL INVENTORIES");
        List<Product> productList = productRepository.findAll();
        if (!productList.isEmpty()) {
            return productList.stream().map((product) -> modelMapper.map(product, ProductDTO.class)).toList();
        }
        return Collections.emptyList();
    }

    public ProductDTO getProductById(Long id) throws ResourceNotFoundException {
        log.info("FETCHING PRODUCT OF ID : {}", id);
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("PRODUCT IS NOT AVAILABLE WITH THIS ID!"));
        return modelMapper.map(product, ProductDTO.class);
    }

    public void reduceStock(Long ProductId, Integer quantity) {
        Product product = productRepository.findById(ProductId).orElseThrow(() -> new ResourceNotFoundException("PRODUCT NOT FOUND!"));
        if (quantity > product.getStock()) {
            throw new RuntimeException("PRODUCT IS OUT OF STOCK YOU CAN ORDER MAXIMUM" + product.getStock());
        }
        product.setStock(product.getStock() - quantity);
        productRepository.save(product);
    }
}
