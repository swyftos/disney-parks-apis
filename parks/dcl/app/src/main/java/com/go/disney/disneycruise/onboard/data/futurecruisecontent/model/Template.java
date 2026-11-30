package com.go.disney.disneycruise.onboard.data.futurecruisecontent.model;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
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
