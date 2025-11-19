package com.example.The.Green.Corner.Services;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.The.Green.Corner.Entity.Equipment;
import com.example.The.Green.Corner.Entity.Reviews;
import com.example.The.Green.Corner.Repository.EquipmentRepository;

@Service
public class EquipmentService {

	@Autowired
	private EquipmentRepository equipmentRepository;
	
	public Equipment addEquipment(Equipment equipment) {
		return equipmentRepository.save(equipment);
	}

	public List<Equipment> getAllEquip(){
		return equipmentRepository.findAll();
	}
	
	public Optional<Equipment> getEquiById(int id){
		return equipmentRepository.findById(id);
	}
	
	public Equipment addReview(int id, Reviews re) {
        Optional<Equipment> e = equipmentRepository.findById(id);
        if (e.isPresent()) {
            Equipment found = e.get();
            found.getReviews().add(re);
            return equipmentRepository.save(found);
        }
        return null;
    }
	
	public String deleteEquipment(int id) {
        if (equipmentRepository.existsById(id)) {
        	equipmentRepository.deleteById(id);
            return "Equipment deleted successfully.";
        }
        return "Equipment not found.";
    }
	
	public Equipment updateEquipment(int id,Equipment equipment) {
		Optional<Equipment> equip=equipmentRepository.findById(id);
		if (equip.isPresent()) {
			return equipmentRepository.save(equipment);
		}
		return null;
	}
	
}
