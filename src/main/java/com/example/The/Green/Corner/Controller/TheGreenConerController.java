package com.example.The.Green.Corner.Controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.The.Green.Corner.Entity.Cart;
import com.example.The.Green.Corner.Entity.ContactUs;
import com.example.The.Green.Corner.Entity.Equipment;
import com.example.The.Green.Corner.Entity.Plant;
import com.example.The.Green.Corner.Entity.Reviews;
import com.example.The.Green.Corner.Entity.User;
import com.example.The.Green.Corner.Services.CartService;
import com.example.The.Green.Corner.Services.ContactusService;
import com.example.The.Green.Corner.Services.EquipmentService;
import com.example.The.Green.Corner.Services.PlantCornerServices;
import com.example.The.Green.Corner.Services.PlantServices;

@CrossOrigin //To connect to frontend
@RestController
public class TheGreenConerController {

	@Autowired
	private PlantCornerServices theService;
	//user methods
	@PostMapping("/user/signup")
	public ResponseEntity<User> addUser(@RequestBody User user) {
		return ResponseEntity.status(HttpStatus.CREATED).body(theService.signup(user));
	}
	@PostMapping("/user/signin")
	public ResponseEntity<Optional<User>> getUser(@RequestBody User user){
		return ResponseEntity.status(HttpStatus.OK).body(theService.signin(user.getEmail(), user.getPassword()));
	}
	
	//plant methods
	@Autowired
	private PlantServices plantServices;
	@Autowired
	private CartService cartService;
	
	@PostMapping("/plant")
	public ResponseEntity<Plant> addPlant(@RequestBody Plant plant){
		return ResponseEntity.status(HttpStatus.CREATED).body(plantServices.addPlant(plant));
	}
	
	@GetMapping("/plant/findall")
	public ResponseEntity<List<Plant>> getAll(){
		return ResponseEntity.status(HttpStatus.OK).body(plantServices.getAll());
	}
	
	@PostMapping("/addToCart/{plantId}/user/{userId}")
	public ResponseEntity<Cart> addTOCart(@PathVariable int plantId, @PathVariable int userId){
	return ResponseEntity.status(HttpStatus.CREATED).body(cartService.addPlantToCart(plantId, userId));
	}
	
	@GetMapping("/page")
	public ResponseEntity<Page<Plant>> getPlants(@RequestParam (defaultValue = "0") int page, @RequestParam (defaultValue = "6") int size){
		return  ResponseEntity.status(HttpStatus.OK).body(plantServices.getPlants(page, size));
	}
	
	@GetMapping("/upi/{amt}")
	public ResponseEntity<String> payment(@PathVariable double amt) {
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(plantServices.payment(amt));
	}
	
	//review methods
	
	@PostMapping("/plant/{id}/review")
	public ResponseEntity<Plant> addPlantReview(@PathVariable int id,@RequestBody Reviews review) {
		return ResponseEntity.status(HttpStatus.CREATED).body(plantServices.addPlantReview(id, review));
	}
	
	@PostMapping("/equip/{id}/review")
	public ResponseEntity<Plant> addEquipReview(@PathVariable int id,@RequestBody Reviews review) {
		return ResponseEntity.status(HttpStatus.CREATED).body(plantServices.addEquipReview(id, review));
	}
	
	//Equipment method
	@Autowired
	private EquipmentService equipmentService;
	
	@PostMapping("/equipment")
	public ResponseEntity<Equipment> addEquipment(@RequestBody Equipment equipment){
		return ResponseEntity.status(HttpStatus.CREATED).body(equipmentService.addEquipment(equipment));
	}
	
	@GetMapping("/getallequipments")
	public ResponseEntity<List<Equipment>> getAllEquipment(){
		return ResponseEntity.status(HttpStatus.OK).body(equipmentService.getAllEquip());
	}
	
	@GetMapping("/equipment/{id}")
	public ResponseEntity<Optional<Equipment>> getEquipById(@PathVariable int id){
		return ResponseEntity.status(HttpStatus.OK).body(equipmentService.getEquiById(id));
	}
	 
	@Autowired
	private ContactusService contactusService;
	
	//contact method
	@PostMapping("/contact")
	public ResponseEntity<ContactUs> addContact(@RequestBody ContactUs contactUs){
		ContactUs contact=contactusService.createContact(contactUs);
		contactusService.sendEmail(
	            contactUs.getEmail(),
	            contactUs.getSubject(),
	            contactUs.getMessage()
	        );
	return ResponseEntity.status(HttpStatus.CREATED).body(contact);
	}
	
}
