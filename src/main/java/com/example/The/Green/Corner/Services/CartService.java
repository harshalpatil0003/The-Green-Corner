package com.example.The.Green.Corner.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;
import com.example.The.Green.Corner.Entity.Cart;
import com.example.The.Green.Corner.Entity.Equipment;
import com.example.The.Green.Corner.Entity.Plant;
import com.example.The.Green.Corner.Entity.User;
import com.example.The.Green.Corner.Repository.CartRepository;
import com.example.The.Green.Corner.Repository.EquipmentRepository;
import com.example.The.Green.Corner.Repository.PlantCornerRepository;

@Service
public class CartService {
	@Autowired
	private PlantServices plantServices;
	@Autowired
	private PlantCornerRepository plantCornerRepository;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private EquipmentRepository equipmentRepository;
	
	public Cart addPlantToCart(int plantId, int userId) {
		User user=plantCornerRepository.findById(userId).get();
		Plant plant=plantServices.findPlantById(plantId).get();
		
		Cart cart= user.getCart();
		cart.getPlants().add(plant);
		
		return cartRepository.save(cart);
	}
	
	public Cart addEquipToCart(int EquipId, int userId) {
		User user=plantCornerRepository.findById(userId).get();
		Equipment plant=equipmentRepository.findById(EquipId).get();
		
		Cart cart= user.getCart();
		cart.getEquipments().add(plant);
		
		return cartRepository.save(cart);
	}
	
	public String deleteCart(int cartId) {
		if (cartRepository.existsById(cartId)) {
			cartRepository.deleteById(cartId);
			return "Cart deleted successfully";
		}
		return "Cart Not Found";
	}
	
	
	
	
}
