package com.go.disney.disneycruise.onboard.data.futurecruisecontent.model;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Template implements Serializable {

    @SerializedName("code")
    private String code;
    private int id;
    private String name;

    @SerializedName("pages")
    private JsonArray pages;

    @SerializedName(OnBoardMetricsAnalyticsConstants.SECTIONS)
    private JsonArray sections;

    @SerializedName("title")
    private String title;

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public JsonArray getSections() {
        return this.sections;
    }

    public void setSections(JsonArray sections) {
        this.sections = sections;
    }

    public JsonArray getPages() {
        return this.pages;
    }

    public void setPages(JsonArray pages) {
        this.pages = pages;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }
}
