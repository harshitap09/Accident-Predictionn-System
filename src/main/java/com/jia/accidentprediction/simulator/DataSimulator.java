//package com.jia.accidentprediction.simulator;
//
//import com.jia.accidentprediction.model.AccidentData;
//import com.jia.accidentprediction.repository.AccidentRepository;
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.Random;
//
//@Component
//public class DataSimulator {
//
//    private final AccidentRepository accidentRepository;
//    public DataSimulator(AccidentRepository accidentRepository) {
//        this.accidentRepository = accidentRepository;
//    }
//
//    private final Random random = new Random();
//
//    private final double[] latitudes = {23.2599, 28.6139, 19.0760};
//    private final double[] longitudes = {77.4126, 77.2090, 72.8777};
//    private final String[] weatherOptions = {"Sunny", "Rainy", "Foggy", "Cloudy"};
//    private final String[] roadConditions = {"Dry", "Wet", "Slippery"};
//
//
//    // Runs every 15 seconds
//    @Scheduled(fixedRate = 15000)
//    public void generateAccidentData() {
//        String formattedTime;
//        AccidentData data = new AccidentData(
//                latitudes[random.nextInt(latitudes.length)],
//                longitudes[random.nextInt(longitudes.length)],
//                formattedTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS")),
//                weatherOptions[random.nextInt(weatherOptions.length)],
//                roadConditions[random.nextInt(roadConditions.length)],
//                random.nextDouble() < 0.3
//        );
//
//
//        accidentRepository.save(data);
//        System.out.println("Simulated new accident data at " + data.getTimestamp());
//    }
//}
