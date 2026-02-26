package com.dafa.produk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dafa.produk.model.produk;
import com.dafa.produk.repository.ProdukRespository;

@Service
public class produkservice {
    @Autowired
    private ProdukRespository ProdukRespository;

    public List<produk> getAllProduk() {
        return ProdukRespository.findAll();
    }

    public produk getProdukById(Long id) {
        return ProdukRespository.findById(id).orElse(null);
    }

    public produk saveProduk(produk produk) {
        return ProdukRespository.save(produk);
    }

    public void deleteProduk(Long id) {
        ProdukRespository.deleteById(id);
    }
}