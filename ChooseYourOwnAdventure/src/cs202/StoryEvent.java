package cs202;

import java.util.HashMap;
import java.util.Map;

public class StoryEvent {
	private String description;
	private Map<String, StoryEvent> leadsTo;

	public StoryEvent(String description) {
		this.description = description;
		this.leadsTo = new HashMap<>();
	}

	public void addChoice(String choiceText, StoryEvent nextEvent) {
		this.leadsTo.put(choiceText, nextEvent);
	}

	public String getDescription() {
		return description;
	}

	public String[] getOptions() {
		return this.leadsTo.keySet().toArray(new String[0]);
	}

	public StoryEvent getNextEvent(String choice) {
		return this.leadsTo.get(choice);
	}
}