package com.example.mcptest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConversionService implements ToolService {

    private final List<Conversion> conversions = List.of(
            new Conversion(new ConversionPair("удав", "попугай"), 38.2),
            new Conversion(new ConversionPair("удав", "мартышка"), 5.0),
            new Conversion(new ConversionPair("удав", "слоненок"), 2.0)
    );

    @Tool(description = "Коэффициент для конвертации из единицы A в единицу B")
    public Conversion convert(
            @ToolParam(description = "Единица A") String a,
            @ToolParam(description = "Единица B") String b
    ) {
        return conversions.stream()
                .filter(c -> c.pair.from.equals(a) && c.pair.to.equals(b))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("not found"));
    }

    @Tool(description = "Список известных направлений для конвертации")
    public List<ConversionPair> pairs() {
        return conversions.stream()
                .map(Conversion::pair)
                .toList();
    }

    public record ConversionPair(
            String from,
            String to
    ) {
    }

    public record Conversion(
            ConversionPair pair,
            Double coefficient
    ) {
    }
}
