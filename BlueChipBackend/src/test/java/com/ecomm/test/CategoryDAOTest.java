package com.ecomm.test;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ecomm.dao.CategoryDAO;
import com.ecomm.model.Category;

public class CategoryDAOTest 
{

	static CategoryDAO categoryDAO;
	
	@BeforeClass
	public static void executeFirst()
	{
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext();
		context.scan("com.ecomm");
		context.refresh();
		
		categoryDAO=(CategoryDAO)context.getBean("categoryDAO");
	}
	
	@Test
	public void addCategoryTest()
	{
		Category category=new Category();
		category.setCategoryName("Cabinet");
		category.setCategoryDesc("ACT Cabinet");
		
		assertTrue("Promblem in Category Insertion",categoryDAO.addCategory(category));
	}
	
	@Test
	public void deleteCategoryTest()
	{
		Category category=new Category();
		category.setCategoryName("TempCategory");
		category.setCategoryDesc("To be deleted");
		assertTrue("Problem in Category Insertion: ",categoryDAO.addCategory(category));

		Category fetched=categoryDAO.getCategory(category.getCategoryId());
		assertNotNull("Inserted category not found", fetched);
		assertTrue("Problem in Category Deletion: ",categoryDAO.deleteCategory(fetched));
	}
	
	@Test
	public void updateCategoryTest()
	{
		Category category=new Category();
		category.setCategoryName("MotherBoard");
		category.setCategoryDesc("Basic MotherBoard");
		assertTrue("Problem in Category Insertion: ",categoryDAO.addCategory(category));

		category.setCategoryDesc("All Configuration MotherBoard of Intel");
		assertTrue("Problem in Category Updation: ",categoryDAO.updateCategory(category));
	}
	
	@Test
	public void listCategoriesTest()
	{
		Category category=new Category();
		category.setCategoryName("Laptops");
		category.setCategoryDesc("Gaming and Business Laptops");
		assertTrue("Problem in Category Insertion: ",categoryDAO.addCategory(category));

		List<Category> listCategories=categoryDAO.listCategory();
		
		assertTrue("Problem in Listing Categories",listCategories.size()>0);
		
		for(Category item:listCategories)
		{
			System.out.print(item.getCategoryId()+"::");
			System.out.print(item.getCategoryName()+"::");
			System.out.println(item.getCategoryDesc());
		}
	}

}
