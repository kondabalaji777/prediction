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