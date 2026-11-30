package com.disney.wdpro.facility.feature.dashsecure;

import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class ColorsDTO implements Serializable {

    @ColorDeserialize
    private String backgroundColor;

    @ColorDeserialize
    private String borderColor;

    @ColorDeserialize
    private String textColor;

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getBorderColor() {
        return this.borderColor;
    }

    public String getTextColor() {
        return this.textColor;
    }
}
