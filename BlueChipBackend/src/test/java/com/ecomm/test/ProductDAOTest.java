package com.ecomm.test;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ecomm.dao.ProductDAO;
import com.ecomm.model.Product;

public class ProductDAOTest 
{

static ProductDAO productDAO;
	
	@BeforeClass
	public static void executeFirst()
	{
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext();
		context.scan("com.ecomm");
		context.refresh();
		
		productDAO=(ProductDAO)context.getBean("productDAO");
	}
	
	@Test
	public void addProductTest()
	{
		Product product=new Product();
		
		product.setProductName("Zebronic");
		product.setProductDesc("Zebronic  with Configuration");
		product.setStock(15);
		product.setSupplierId(1);
		product.setCategoryId(2);
		product.setPrice(4000);
		
		assertTrue("Problem in Adding Product: ",productDAO.addProduct(product));
	}
	
	@Test
	public void listProductTest()
	{
		Product seed=new Product();
		seed.setProductName("Sample Gadget");
		seed.setProductDesc("Sample description");
		seed.setStock(10);
		seed.setSupplierId(1);
		seed.setCategoryId(2);
		seed.setPrice(1000);
		assertTrue("Problem in Adding Product: ",productDAO.addProduct(seed));

		List<Product> listProducts=productDAO.listProduct();
		
		assertTrue("Problem in Listing the Products",listProducts.size()>0);
		
		System.out.println("-----All Products-----");
		for(Product product:listProducts)
		{
			System.out.print(product.getProductId()+":::");
			System.out.print(product.getProductName()+":::");
			System.out.print(product.getProductDesc()+":::");
			System.out.print(product.getStock()+":::");
			System.out.println(product.getPrice()+":::");
		}
	}
	
	@Test
	public void listProductCategoryWiseTest()
	{
		Product seed=new Product();
		seed.setProductName("Category 2 Item");
		seed.setProductDesc("Seeded for category-wise query");
		seed.setStock(5);
		seed.setSupplierId(1);
		seed.setCategoryId(2);
		seed.setPrice(2500);
		assertTrue("Problem in Adding Product: ",productDAO.addProduct(seed));

		List<Product> listProducts=productDAO.listProductCategoryWise(2);
		
		assertTrue("Problem in Listing the Products",listProducts.size()>0);
		
		System.out.println("-----CategoryWise-----");
		for(Product product:listProducts)
		{
			System.out.print(product.getProductId()+":::");
			System.out.print(product.getProductName()+":::");
			System.out.print(product.getProductDesc()+":::");
			System.out.print(product.getStock()+":::");
			System.out.println(product.getPrice()+":::");
		}
	}

}
