package com.disney.wdpro.mstemplate.bean;

import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamFxParam<T> implements Serializable, TimelineDataParserAdapter {
    String key;
    String type;
    T value;

    public MeicamFxParam(String str, String str2, Object obj) {
        this.key = str2;
        setValue(obj);
        this.type = str;
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public String getKey() {
        return this.key;
    }

    public String getType() {
        return this.type;
    }

    public Object getValue() {
        return this.value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setValue(Object obj) {
        if ((obj instanceof Float) && Float.isNaN(((Float) obj).floatValue())) {
            return;
        }
        if ((obj instanceof Double) && Double.isNaN(((Double) obj).doubleValue())) {
            return;
        }
        this.value = obj;
    }
}
