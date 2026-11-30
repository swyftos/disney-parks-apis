package com.go.disney.disneycruise.onboard.content.data.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FutureCruiseSubCard {

    @SerializedName("code")
    private String code;

    @SerializedName("rows")
    private List<FutureCruiseOrderRow> rows;

    @SerializedName("title")
    private String title;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<FutureCruiseOrderRow> getRows() {
        return this.rows;
    }

    public void setRows(List<FutureCruiseOrderRow> rows) {
        this.rows = rows;
    }
}
