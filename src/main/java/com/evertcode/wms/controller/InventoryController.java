package com.evertcode.wms.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.evertcode.wms.model.InventoryItem;
import com.evertcode.wms.repository.InventoryRepository;

/**
 * 
 * @author evertcode
 *
 */

@RestController
@RequestMapping("/v1/inventory")
public class InventoryController {

	private static Logger LOG = LoggerFactory.getLogger(InventoryController.class);

	/**
	 * 
	 */
	private InventoryRepository inventoryRepository;

	/**
	 * 
	 * @param inventoryRepository
	 */
	@Autowired
	public InventoryController(final InventoryRepository inventoryRepository) {
		LOG.info("Started service");
		this.inventoryRepository = inventoryRepository;
	}

	@GetMapping("/demoLogging")
	public String demoLogging(@RequestParam(required = true, name = "name") final String name) {

		LOG.trace("Hello " + name + ", this is a logging trace");
		LOG.debug("Hello " + name + ", this is a logging debug");
		LOG.info("Hello " + name + ", this is a logging info");
		LOG.warn("Hello " + name + ", this is a logging warn");
		LOG.error("Hello " + name + ", this is a logging error");
		
		return "Logging demo for the WMS service.";
	}

	/**
	 * 
	 * @param inventoryItem
	 * @return
	 */
	@PostMapping
	public InventoryItem save(@RequestBody final InventoryItem inventoryItem) {
		LOG.info("Started service");
		return this.inventoryRepository.save(inventoryItem);
	}

	/**
	 * 
	 * @param id
	 * @param inventoryItem
	 * @return
	 */
	@PatchMapping("/{id}")
	public InventoryItem update(@PathVariable(name = "id") final Long id,
			@RequestBody(required = true) final InventoryItem inventoryItem) {
		LOG.info("Started service");
		return this.inventoryRepository.save(inventoryItem);
	}

	/**
	 * 
	 * @return
	 */
	@GetMapping
	public List<InventoryItem> getAll() {
		LOG.info("Started service");
		return this.inventoryRepository.findAll();
	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	@GetMapping("/{id}")
	public InventoryItem getById(@PathVariable(name = "id") final Long id) {
		LOG.info("Started service");
		return this.inventoryRepository.findById(id).get();
	}

	/**
	 * 
	 * @param id
	 */
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable(name = "id") final Long id) {
		LOG.info("Started service");
		this.inventoryRepository.deleteById(id);
	}
}
