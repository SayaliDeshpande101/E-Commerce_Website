package com.module2;
import java.util.List;
import com.module1.Product;

public interface UserInfoInt {

	void showDetails(Product p1);
	
	List<Product> login(Product p11);
	
	void cart(List<Product> products);
	
	void logout();
}
