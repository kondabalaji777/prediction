package com.viral.prediction;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin
public class PredictionController {

    private final PredictionRepository predictionRepository;

    public PredictionController(PredictionRepository predictionRepository) {
        this.predictionRepository = predictionRepository;
    }

    @PostMapping("/getPrediction")
    public Map<String,String> predict(@RequestBody Map<String,String> data) {

        String platform = data.get("Platform");
        String hashtag = data.get("Hashtag");
        String contentType = data.get("Content_Type");
        String region = data.get("Region");

        String result;

        if(platform.equalsIgnoreCase("Instagram") && contentType.equalsIgnoreCase("Reel")) {
            result = "High";
        }
        else if(platform.equalsIgnoreCase("YouTube")) {
            result = "Medium";
        }
        else {
            result = "Low";
        }

        Prediction prediction = new Prediction();
        prediction.setPlatform(platform);
        prediction.setHashtag(hashtag);
        prediction.setContentType(contentType);
        prediction.setRegion(region);
        prediction.setResult(result);

        predictionRepository.save(prediction);

        Map<String,String> response = new HashMap<>();
        response.put("Predicted_Engagement", result);

        return response;
    }

    // HISTORY API
    @GetMapping("/history")
    public List<Prediction> getHistory() {
        return predictionRepository.findAll();
    }

    // ⭐ DASHBOARD STATS API (ADD THIS)
    @GetMapping("/stats")
    public Map<String, Long> getStats() {

        List<Prediction> predictions = predictionRepository.findAll();

        long high = predictions.stream()
                .filter(p -> p.getResult().equalsIgnoreCase("High"))
                .count();

        long medium = predictions.stream()
                .filter(p -> p.getResult().equalsIgnoreCase("Medium"))
                .count();

        long low = predictions.stream()
                .filter(p -> p.getResult().equalsIgnoreCase("Low"))
                .count();

        Map<String, Long> stats = new HashMap<>();
        stats.put("High", high);
        stats.put("Medium", medium);
        stats.put("Low", low);
        stats.put("Total", (long) predictions.size());

        return stats;
    }
}