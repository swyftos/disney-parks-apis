package com.disney.wdpro.facility.feature.dashsecure;

import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class TextDTO implements Serializable {
    private String accessibility;
    private String text;

    @ColorDeserialize
    private String textColor;

    public TextDTO() {
    }

    public String getAccessibility() {
        return this.accessibility;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public TextDTO(TextDTO textDTO) {
        this.text = textDTO.text;
        this.accessibility = textDTO.accessibility;
        this.textColor = textDTO.textColor;
    }

    public TextDTO(String str, String str2, String str3) {
        this.text = str;
        this.accessibility = str2;
        this.textColor = str3;
    }
}
