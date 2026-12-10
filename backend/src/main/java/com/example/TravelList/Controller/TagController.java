package com.example.TravelList.Controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.TravelList.Entity.Tag;
import com.example.TravelList.Service.TagService;




@CrossOrigin
@RestController
@RequestMapping("tags")
public class TagController {

	@Autowired
	TagService tagSer;

	@GetMapping
	public List<Tag> getAll() {
		return tagSer.getTags();
	}

	@GetMapping("{id}")
	public Optional<Tag> getTag(@PathVariable Long id) {
		return tagSer.getTag(id);
	}

	@PostMapping
	public String save(@RequestBody Tag t) {
		return tagSer.saveTag(t);
	}

	@DeleteMapping("{id}")
	public String delete(@PathVariable Long id) {
		return tagSer.deleteTag(id);
	}

	@GetMapping("assign/{tagId}/{travelerId}")
	public String assignTag(@PathVariable Long tagId, @PathVariable Long travelerId) {
		return tagSer.assign(tagId, travelerId);
	}

	@GetMapping("remove/{tagId}/{travelerId}")
	public String removeTag(@PathVariable Long tagId, @PathVariable Long travelerId) {
		return tagSer.remove(tagId, travelerId);
	}
}
