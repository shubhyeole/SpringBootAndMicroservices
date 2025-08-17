package com.course.management.repository;

import com.course.management.model.Category;
import com.course.management.model.CourseCategory;
import com.course.management.util.CategoryMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryDao {

    @Autowired
    private JdbcTemplate template;


    /*  Declarations of fields */
    private static final String INSERT_CATEGORY="insert into categories (id,title,description) values (?,?,?)";
    private static final String UPDATE_CATEGORY="update categories set title=?,description=? where id=?";
    private static final String DELETE_CATEGORY="delete from categories where id=?";
    private static final String Get_CATEGORY_BY_ID="select * from categories where id=?";
    private static final String FETCH_CATEGORIES_LIST="select * from categories";
    private static final String FETCH_CATEGORIES_BY_TITLE ="Select * from categories where title= ?";
    private static final String TOTAL_CATEGORY_COUNT="SELECT COUNT(*) FROM categories";

    /*  Methods     */
    @PostConstruct
    public void createTableCategories(){
        System.out.println("calling table create");
        String createCategoriesTable="create table if not exists categories(id int primary key, " +
                "title varchar(50),description varchar(100))";
            template.execute(createCategoriesTable);
    }


    public void saveCategory(Category category){
            int rowCount=template.update(INSERT_CATEGORY,category.getCategoryId(),
                    category.getTitle(),
                    category.getDescription());
            if(rowCount>0){
                System.out.println(rowCount+"Rows Affected");
            }
     }

     public void updateCategory(Category category){
         int rowCount=template.update(UPDATE_CATEGORY, category.getTitle(),
                 category.getDescription(),
                 category.getCategoryId());
         if(rowCount>0){
             System.out.println(rowCount+"Rows Affected");
         }
     }
     public void deleteCategory(int id){
         int rowCount=template.update(DELETE_CATEGORY, id);
         if(rowCount>0){
             System.out.println(rowCount+"Rows Deleted");
         }
     }

     public Category getCategoryById(int id){
//         Category category = template.queryForObject(Get_CATEGORY_BY_ID, Category.class, id);   // throwing an error
         Category category = template.queryForObject(Get_CATEGORY_BY_ID,new CategoryMapper(), id);
         return category;
     }

     public List<Category> getAllCategories(){
        List<Category> categoryList=template.query(FETCH_CATEGORIES_LIST, new CategoryMapper());
        return categoryList;
     }
     public List<Category> search(String title){
        template.query(FETCH_CATEGORIES_BY_TITLE,new CategoryMapper(),title);
        return null;
     }
     public int totalCategories(){
         int count = template.queryForObject(TOTAL_CATEGORY_COUNT, Integer.class);
         return count;
     }


}
