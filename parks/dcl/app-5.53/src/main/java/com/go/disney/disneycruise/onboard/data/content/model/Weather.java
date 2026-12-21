package com.go.disney.disneycruise.onboard.data.content.model;

import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.annotations.SerializedName;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Weather {

    @SerializedName("description")
    private String description;

    @SerializedName("high")
    private Temperature highTemperature;

    @SerializedName("low")
    private Temperature lowTemperature;

    @SerializedName("sunrise")
    private String sunriseTimeStr;

    @SerializedName("sunset")
    private String sunsetTimeStr;

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSunriseTimeStr() {
        return this.sunriseTimeStr;
    }

    public void setSunriseTimeStr(String sunriseTimeStr) {
        this.sunriseTimeStr = sunriseTimeStr;
    }

    public Date getSunriseTime() {
        return DateUtils.parseLocalTime(this.sunriseTimeStr);
    }

    public String getSunsetTimeStr() {
        return this.sunsetTimeStr;
    }

    public void setSunsetTimeStr(String sunsetTimeStr) {
        this.sunsetTimeStr = sunsetTimeStr;
    }

    public Date getSunsetTime() {
        return DateUtils.parseLocalTime(this.sunsetTimeStr);
    }

    public Temperature getHighTemperature() {
        return this.highTemperature;
    }

    public void setHighTemperature(Temperature highTemperature) {
        this.highTemperature = highTemperature;
    }

    public Temperature getLowTemperature() {
        return this.lowTemperature;
    }

    public void setLowTemperature(Temperature lowTemperature) {
        this.lowTemperature = lowTemperature;
    }

    public static final class Temperature {

        @SerializedName("c")
        private int celsius;

        @SerializedName("f")
        private int fahrenheit;

        public int getFahrenheit() {
            return this.fahrenheit;
        }

        public void setFahrenheit(int fahrenheit) {
            this.fahrenheit = fahrenheit;
        }

        public int getCelsius() {
            return this.celsius;
        }

        public void setCelsius(int celsius) {
            this.celsius = celsius;
        }
    }
}
