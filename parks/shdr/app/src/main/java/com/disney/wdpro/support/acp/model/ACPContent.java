package com.disney.wdpro.support.acp.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ACPContent<T> implements Serializable {

    @SerializedName("_multilingual")
    private boolean _multilingual;

    @SerializedName("en")
    private List<T> en;

    @SerializedName("zh")
    private List<T> zh;

    public List<T> getACPContent() {
        return Locale.getDefault().getLanguage().equalsIgnoreCase("zh") ? getZh() : getEn();
    }

    public List<T> getEn() {
        return this.en;
    }

    public List<T> getZh() {
        return this.zh;
    }

    public boolean is_multilingual() {
        return this._multilingual;
    }
}
