package com.disney.wdpro.base_sales_ui_lib.analytics.parsers;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class PaywallOutsideBrickAbResponse implements Serializable {
    private boolean enableBanner;
    private String experience;
    private String headerSubTitle;
    private String headerTitle;
    private String unicodeCharacter;
    private String unicodeCharacterColor;
    private List<String> values;

    public p<String> getExperience() {
        return p.b(this.experience);
    }

    public p<String> getHeaderSubTitle() {
        return p.b(this.headerSubTitle);
    }

    public p<String> getHeaderTitle() {
        return p.b(this.headerTitle);
    }

    public p<String> getUnicodeCharacter() {
        return p.b(this.unicodeCharacter);
    }

    public p<String> getUnicodeCharacterColor() {
        return p.b(this.unicodeCharacterColor);
    }

    public p<List<String>> getValues() {
        return p.b(this.values);
    }

    public boolean isEnableBanner() {
        return this.enableBanner;
    }
}
