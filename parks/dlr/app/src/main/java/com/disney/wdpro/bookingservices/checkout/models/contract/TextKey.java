package com.disney.wdpro.bookingservices.checkout.models.contract;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public class TextKey implements Serializable {

    @SerializedName("Content")
    private String content;

    @SerializedName("Style")
    private StyleKey style;

    public String getContent() {
        return this.content;
    }

    public StyleKey getStyle() {
        return this.style;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setStyle(StyleKey styleKey) {
        this.style = styleKey;
    }

    public String toString() {
        return "ClassPojo [Style = " + this.style + ", Content = " + this.content + "]";
    }
}
