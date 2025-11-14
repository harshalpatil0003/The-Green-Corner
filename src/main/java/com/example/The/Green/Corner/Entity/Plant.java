package com.example.The.Green.Corner.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import jakarta.persistence.JoinColumn;


@Entity
@NoArgsConstructor
@Table(name="plant")
public class Plant {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	
	private String description;
	
	private double price;
	
	private double discountedprice;
	
	private double rating;
	
	private int totalSalesLastMonth;
	
	private String sellerName;
	
	private String availability;
	
	private int quantityAvailable;
	
	private String sunlightRequirement;
	
	private String moistureRequirement;
	
	private String soilType;
	
	private String season;
	
	private String growthRate;
	
	private String potSizeRequired;
	
	private String genus;
	
	private String localName;
	
	private String regionalName;
	
	private String biologicalName;
	
	private String botanicalName;
	
	private String primaryImage;
	
	private String shoppingPolicy;
	
	private String refundPolicy;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Reviews> reviews = new ArrayList<>();

	
	@OneToOne(cascade = CascadeType.ALL)
	private SellerAddress sellerAddress;
	
	@ElementCollection
	private List<String> categories;
	
	@ElementCollection
	private List<String> tags;
	
	@ElementCollection
	private List<String> shippingStates;
	
	@ElementCollection
	private List<String> secondaryImages;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getDiscountedprice() {
		return discountedprice;
	}

	public void setDiscountedprice(double discountedprice) {
		this.discountedprice = discountedprice;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public int getTotalSalesLastMonth() {
		return totalSalesLastMonth;
	}

	public void setTotalSalesLastMonth(int totalSalesLastMonth) {
		this.totalSalesLastMonth = totalSalesLastMonth;
	}

	public String getSellerName() {
		return sellerName;
	}

	public void setSellerName(String sellerName) {
		this.sellerName = sellerName;
	}

	public String getAvailability() {
		return availability;
	}

	public void setAvailability(String availability) {
		this.availability = availability;
	}

	public int getQuantityAvailable() {
		return quantityAvailable;
	}

	public void setQuantityAvailable(int quantityAvailable) {
		this.quantityAvailable = quantityAvailable;
	}

	public String getSunlightRequirement() {
		return sunlightRequirement;
	}

	public void setSunlightRequirement(String sunlightRequirement) {
		this.sunlightRequirement = sunlightRequirement;
	}

	public String getMoistureRequirement() {
		return moistureRequirement;
	}

	public void setMoistureRequirement(String moistureRequirement) {
		this.moistureRequirement = moistureRequirement;
	}

	public String getSoilType() {
		return soilType;
	}

	public void setSoilType(String soilType) {
		this.soilType = soilType;
	}

	public String getSeason() {
		return season;
	}

	public void setSeason(String season) {
		this.season = season;
	}

	public String getGrowthRate() {
		return growthRate;
	}

	public void setGrowthRate(String growthRate) {
		this.growthRate = growthRate;
	}

	public String getPotSizeRequired() {
		return potSizeRequired;
	}

	public void setPotSizeRequired(String potSizeRequired) {
		this.potSizeRequired = potSizeRequired;
	}

	public String getGenus() {
		return genus;
	}

	public void setGenus(String genus) {
		this.genus = genus;
	}

	public String getLocalName() {
		return localName;
	}

	public void setLocalName(String localName) {
		this.localName = localName;
	}

	public String getRegionalName() {
		return regionalName;
	}

	public void setRegionalName(String regionalName) {
		this.regionalName = regionalName;
	}

	public String getBiologicalName() {
		return biologicalName;
	}

	public void setBiologicalName(String biologicalName) {
		this.biologicalName = biologicalName;
	}

	public String getBotanicalName() {
		return botanicalName;
	}

	public void setBotanicalName(String botanicalName) {
		this.botanicalName = botanicalName;
	}

	public String getPrimaryImage() {
		return primaryImage;
	}

	public void setPrimaryImage(String primaryImage) {
		this.primaryImage = primaryImage;
	}

	public String getShoppingPolicy() {
		return shoppingPolicy;
	}

	public void setShoppingPolicy(String shoppingPolicy) {
		this.shoppingPolicy = shoppingPolicy;
	}

	public String getRefundPolicy() {
		return refundPolicy;
	}

	public void setRefundPolicy(String refundPolicy) {
		this.refundPolicy = refundPolicy;
	}

	public List<Reviews> getReviews() {
		return reviews;
	}

	public void setReviews(List<Reviews> reviews) {
		this.reviews = reviews;
	}

	public SellerAddress getSellerAddress() {
		return sellerAddress;
	}

	public void setSellerAddress(SellerAddress sellerAddress) {
		this.sellerAddress = sellerAddress;
	}

	public List<String> getCategories() {
		return categories;
	}

	public void setCategories(List<String> categories) {
		this.categories = categories;
	}

	public List<String> getTags() {
		return tags;
	}

	public void setTags(List<String> tags) {
		this.tags = tags;
	}

	public List<String> getShippingStates() {
		return shippingStates;
	}

	public void setShippingStates(List<String> shippingStates) {
		this.shippingStates = shippingStates;
	}

	public List<String> getSecondaryImages() {
		return secondaryImages;
	}

	public void setSecondaryImages(List<String> secondaryImages) {
		this.secondaryImages = secondaryImages;
	}
}
