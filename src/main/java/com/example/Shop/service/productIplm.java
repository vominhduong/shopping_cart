package com.example.Shop.service;
import com.example.Shop.Dto.productDto;
import com.example.Shop.Repository.catagoryRepository;
import com.example.Shop.Repository.productRepository;
import com.example.Shop.entity.catagory;
import com.example.Shop.entity.product;
import com.example.Shop.exceptionHandler.productNotFoundException;
import com.example.Shop.form.product.productAddForm;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class productIplm implements productService {
    productRepository productRepository;
    catagoryRepository catagoryRepository;
    ModelMapper modelMapper;
    @Override
    public productDto addproduct(productAddForm form, String catagoryName){
            product product=modelMapper.map(form,product.class);
            catagory catagory1=catagoryRepository.findByName(catagoryName);
            if(catagory1!=null)
            {
                product.setCatagory(catagory1);
                productRepository.save(product);
                catagory1.getProducts().add(product);
            } else {

                catagory1=new catagory(catagoryName);
                catagory1.setName(catagoryName);
                catagory1.getProducts().add(product);
                product.setCatagory(catagory1);
                productRepository.save(product);
            }
            return modelMapper.map(product,productDto.class);
    }
    @Override
    public productDto updateproduct(Long id, productAddForm form, String catagoryName){
        product product=productRepository.findById(id)
                .orElseThrow(()->new productNotFoundException("product not found"));
        modelMapper.map(form,product);
        catagory catagory1=catagoryRepository.findByName(catagoryName);
        if(catagory1!=null)
        {
            product.setCatagory(catagory1);
            productRepository.save(product);
            catagory1.getProducts().add(product);
        } else {

            catagory1=new catagory(catagoryName);
            catagory1.setName(catagoryName);
            catagory1.getProducts().add(product);
            product.setCatagory(catagory1);
            productRepository.save(product);
        }
        return modelMapper.map(product,productDto.class);

    }

    @Override
    public productDto getproductById(Long id){
        product product=productRepository.findById(id)
                .orElseThrow(()->new productNotFoundException("product not found"));
        return modelMapper.map(product,productDto.class);
    }
    @Override
    public productDto deleteproductById(Long id){
        product product=productRepository.findById(id).orElse(null);
        if(product!=null){
            productRepository.delete(product);
        } else throw new productNotFoundException("product not found");
        return modelMapper.map(product,productDto.class);
    }
    @Override
    public List<productDto> getAllproduct(){
        List<product> products=productRepository.findAll();
        return products.stream().map(product -> modelMapper.map(product, productDto.class)).toList();
    }
    @Override
    public List<productDto> getproductBycatagory(String catagory1){
        return productRepository.findByCatagoryName(catagory1).stream().map(product -> modelMapper.map(product, productDto.class)).toList();


    }

    @Override
    public List<productDto> getProductByBrand(String brand){
        return productRepository.findByBrand(brand).stream().map(product -> modelMapper.map(product, productDto.class)).toList();
    }
    @Override
    public List<productDto> getProductByCategoryAndBrand(String catagory1, String brand){
        return productRepository.findProductByCatagoryNameAndBrand(catagory1,brand).stream().map(product -> modelMapper.map(product, productDto.class)).toList();
    }
    @Override
    public List<productDto> getProductByName(String name){
        return productRepository.findProductByName(name).stream().map(product->modelMapper.map(product,productDto.class)).toList();

    }

    @Override
    public List<productDto> getProductBYBranchAndName(String brand, String name){
        return productRepository.findProductByCatagoryNameAndName(name,brand).stream().map(product -> modelMapper.map(product, productDto.class)).toList();
    }
    @Override
    public long countProductByBrandAndName(String brand, String name){
        return productRepository.findProductByCatagoryNameAndName(name,brand).stream().count();
    }


}
