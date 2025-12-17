package com.example.daon.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.example.daon.vo.ProductVo;

@Mapper
public interface ProductDao {

    @Select("""
        SELECT
            product_code AS productCode,
            product_name AS productName,
            type,
            color,
            category,
            use_yn AS useYn
        FROM product
        WHERE use_yn = 'Y'
        ORDER BY product_code
    """)
    List<ProductVo> selectProductList();
}
