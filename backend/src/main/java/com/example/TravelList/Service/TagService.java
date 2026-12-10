package com.example.TravelList.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.TravelList.Entity.Tag;
import com.example.TravelList.Entity.Traveler;
import com.example.TravelList.Repository.TagRepository;
import com.example.TravelList.Repository.TravelerRepository;

@Service
public class TagService {

	@Autowired
	TagRepository tagRep;

	@Autowired
	TravelerRepository traRep;

	public List<Tag> getTags() {
		return tagRep.findAll();
	}

	public Optional<Tag> getTag(Long id) {
		return tagRep.findById(id);
	}

	public String saveTag(Tag t) {
		tagRep.save(t);
		return "Tag Saved!";
	}

	public String deleteTag(Long id) {
		for (Traveler t : traRep.findByTagsId(id)) {
			t.getTags().removeIf(tag -> tag.getId() == id);
			traRep.save(t);
		}
		tagRep.deleteById(id);
		return "Tag deleted!";
	}

	public String assign(Long tagId, Long travelerId) {
		Traveler tra = traRep.findById(travelerId).get();
		tra.addTag(tagRep.findById(tagId).get());
		traRep.save(tra);
		return "Tag assigned!";
	}

	public String remove(Long tagId, Long travelerId) {
		Traveler tra = traRep.findById(travelerId).get();
		tra.getTags().removeIf(t -> t.getId() == tagId);
		traRep.save(tra);
		return "Tag removed!";
	}
}
