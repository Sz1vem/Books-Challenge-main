package com.aluraChallenges.bukap.features;
import com.aluraChallenges.bukap.dto.BookDTO;
import com.aluraChallenges.bukap.dto.GutendexResponseDTO;
import com.aluraChallenges.bukap.services.DataTransformer;
import com.aluraChallenges.bukap.services.FetchApi;


import java.util.List;



public class DataManager {
    private final DataTransformer transformer;
    private final FetchApi fetcher;


    public DataManager(DataTransformer transformer, FetchApi fetcher) {
        this.transformer = transformer;
        this.fetcher = fetcher;

    }


    public GutendexResponseDTO apiResponse(String urlApi) {
        String data = fetcher.getData(urlApi);
        return transformer.transform(data, GutendexResponseDTO.class);
    }


    public GutendexResponseDTO searchByTitle(String searchValue, String url) {
        GutendexResponseDTO apiData = apiResponse(url);
        if (apiData.count() <= 0) {
            return null;
        }
        return apiData;
    }

    //Top 10: libros más descargados
    public void top10(String url) {
        GutendexResponseDTO apiData = apiResponse(url);
        List<BookDTO> data = apiData.results();
        List<String> resultadoDeBusqueda = data.stream()
                .limit(10)
                .map(b -> b.title().toUpperCase())
                .toList();
        System.out.println("Top 10: libros más descargados: ");
        resultadoDeBusqueda.forEach(System.out::println);
    }

}
