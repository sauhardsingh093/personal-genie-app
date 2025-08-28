// src/main/java/com/mygenie/personalgenie/service/GenieService.java
package com.mygenie.personalgenie.service;

import com.mygenie.personalgenie.model.Belief;
import com.mygenie.personalgenie.repository.BeliefRepository; // Import the Spring Data JDBC interface
import com.mygenie.personalgenie.repository.twoStwoCfeelingConversionRepository;
import com.mygenie.personalgenie.repository.EasyButtonRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport; // Required for CrudRepository.findAll() conversion

@Service // Marks this as a Spring service component, managed by the Spring context
public class GenieService {

    private final BeliefRepository beliefRepository;
    private final twoStwoCfeelingConversionRepository twoStwoCRepository;
    private final EasyButtonRepository easyButtonRepository;
    // Injected Spring Data JDBC repository
    private final Random random = new Random();

    // Keywords for classifying mood (defined as static final sets for efficiency)
    private static final Set<String> NEGATIVE_MOOD_KEYWORDS = Set.of(
            "sad", "stressed", "anxious", "down", "unmotivated", "depressed",
            "frustrated", "tired", "doubtful", "overwhelmed", "stuck", "incapable"
    );
    private static final Set<String> POSITIVE_MOOD_KEYWORDS = Set.of(
            "happy", "joyful", "excited", "motivated", "energetic", "grateful",
            "optimistic", "confident", "hopeful", "blessed", "inspired"
    );


    /**
     * Constructor for dependency injection. Spring will provide the BeliefRepository instance.
     */
    public GenieService(BeliefRepository beliefRepository, twoStwoCfeelingConversionRepository twoStwoCRepository,EasyButtonRepository easyButtonRepository) {
        this.beliefRepository = beliefRepository;
        this.twoStwoCRepository = twoStwoCRepository;
        this.easyButtonRepository = easyButtonRepository;
    }

    /**
     * Provides an affirmation or insight based on the user's current feeling.
     * It categorizes feelings as negative or positive to provide tailored responses.
     * If the feeling is not recognized, it provides a general empowering belief.
     *
     * @param feeling The user's current feeling (e.g., "sad", "happy", "stressed").
     * @return A string containing a relevant affirmation or message.
     */
    public String getGenieMessage(String feeling) {
        String lowerCaseFeeling = feeling.toLowerCase();
        // Fetch beliefs using the methods defined in BeliefRepository
        List<Belief> empoweringBeliefs = beliefRepository.findByEmpoweringBeliefIsNotNullAndEmpoweringBeliefIsNot("");
        List<Belief> limitingBeliefs = beliefRepository.findByLimitingBeliefIsNotNullAndLimitingBeliefIsNot("");

        // Separate "Why" questions from other empowering beliefs for specific positive mood responses
        List<String> whyQuestions = empoweringBeliefs.stream()
                .map(Belief::getEmpoweringBelief)
                .filter(b -> b != null && b.startsWith("Why"))
                .collect(Collectors.toList());

        List<String> trueEmpoweringBeliefs = empoweringBeliefs.stream()
                .map(Belief::getEmpoweringBelief)
                .filter(b -> b != null && !b.startsWith("Why"))
                .collect(Collectors.toList());

        if (NEGATIVE_MOOD_KEYWORDS.contains(lowerCaseFeeling)) {
            if (!trueEmpoweringBeliefs.isEmpty()) {
                // For negative moods, provide a direct empowering belief
                return trueEmpoweringBeliefs.get(random.nextInt(trueEmpoweringBeliefs.size()));
            } else {
                return "You're feeling a bit low, but remember your inner strength!";
            }
        } else if (POSITIVE_MOOD_KEYWORDS.contains(lowerCaseFeeling)) {
            if (!whyQuestions.isEmpty()) {
                // For positive moods, provide a "Why" question for reflection
                return whyQuestions.get(random.nextInt(whyQuestions.size()));
            } else if (!trueEmpoweringBeliefs.isEmpty()) {
                // Fallback to general empowering belief if no "Why" questions are found
                return trueEmpoweringBeliefs.get(random.nextInt(trueEmpoweringBeliefs.size()));
            } else {
                return "That's wonderful! Keep that positive energy flowing!";
            }
        } else {
            // Default message if mood is not recognized or specific categories are empty.
            // CrudRepository.findAll() returns Iterable, so convert it to a List for random access.
            List<Belief> allEmpoweringBeliefs = StreamSupport.stream(beliefRepository.findAll().spliterator(), false)
                    .filter(b -> b.getEmpoweringBelief() != null && !b.getEmpoweringBelief().isEmpty())
                    .collect(Collectors.toList());

            if (!allEmpoweringBeliefs.isEmpty()) {
                return allEmpoweringBeliefs.get(random.nextInt(allEmpoweringBeliefs.size())).getEmpoweringBelief();
            } else {
                return "The genie is still learning your feelings, but I believe in you!";
            }
        }
    }

    /**
     * Provides a random limiting belief message.
     * This can be used for recognition or reframing exercises.
     * @return A random limiting belief string.
     */
    public String getLimitingBeliefMessage() {
        List<Belief> limitingBeliefs = beliefRepository.findByLimitingBeliefIsNotNullAndLimitingBeliefIsNot("");
        if (!limitingBeliefs.isEmpty()) {
            return limitingBeliefs.get(random.nextInt(limitingBeliefs.size())).getLimitingBelief();
        }
        return "No limiting beliefs found to reflect on at the moment.";
    }
    String empty="Value not present";
    public String get_preferred_feeling(String current_feeling){
    String preferred_feeling = twoStwoCRepository.findPreferredFeelingByCurrentFeeling(current_feeling);
    if(preferred_feeling == null || preferred_feeling.isEmpty())
        return empty;
    return  preferred_feeling;
    }

    public List<String> getPreferredFeelingsForBatch(String feelings) {
        List<String> preferredFeelings = new ArrayList<>();
        String[] currentFeelings = feelings.split(",");
        for (String eachFeeling : currentFeelings) {
            String preferred_feeling = twoStwoCRepository.findPreferredFeelingByCurrentFeeling(eachFeeling.trim().toLowerCase());
            if (preferred_feeling != null && !preferred_feeling.isEmpty())
                preferredFeelings.add(preferred_feeling);
        }
        if(preferredFeelings.isEmpty()){
            preferredFeelings.add(empty);
        }
        return  preferredFeelings;
    }

    public List<String> findEasyButtonEventsByFeelings(String feelings){
        List<String> events =new ArrayList<>();
        List<String> event=new ArrayList<>();
        String[] allFeelings = feelings.split(",");
        for(String eachFeeling: allFeelings){
            event = easyButtonRepository.findEasyButtonsByFeeling(eachFeeling.trim().toLowerCase());
            if(event!=null && !event.isEmpty())
                events.addAll(event);
        }
        if(events.isEmpty())
            events.add(empty);

        return  events;
    }






}