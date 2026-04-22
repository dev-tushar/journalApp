package com.devts.journalApp.apiResponse;

import java.util.List;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WhetherResponse {


        private Current current;



    @Data
    public class Current {
        @JsonProperty("observation_time")
        private String observationTime;

        private Integer temperature;

        @JsonProperty("weather_code")
        private Integer weatherCode;

        @JsonProperty("weather_icons")
        private List<String> weatherIcons;

        @JsonProperty("weather_descriptions")
        private List<String> weatherDescriptions;

        @JsonProperty("wind_speed")
        private Integer windSpeed;

        @JsonProperty("wind_degree")
        private Integer windDegree;

        @JsonProperty("wind_dir")
        private String windDir;

        private Integer pressure;

        private Integer precip;

        private Integer humidity;

        private Integer cloudcover;

        private Integer feelslike;

        @JsonProperty("uv_index")
        private Integer uvIndex;

        private Integer visibility;

        @JsonProperty("is_day")
        private String isDay;
    }
}
