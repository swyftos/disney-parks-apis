package com.go.disney.disneycruise.onboard.content.data.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
