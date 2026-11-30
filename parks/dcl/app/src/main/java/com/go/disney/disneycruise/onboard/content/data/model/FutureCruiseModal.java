package com.go.disney.disneycruise.onboard.content.data.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FutureCruiseModal {

    @SerializedName("code")
    private String code;

    @SerializedName("ctas")
    private List<FutureCruiseCta> ctas;

    @SerializedName("description")
    private String description;

    @SerializedName("title")
    private String title;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<FutureCruiseCta> getCtas() {
        return this.ctas;
    }

    public void setCtas(List<FutureCruiseCta> ctas) {
        this.ctas = ctas;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
