package com.disney.wdpro.commons.i18n;

import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DisneyLocale {
    protected static String STRING_FORMAT = "%s_%s";
    private String language;
    private String region;

    public DisneyLocale(String str, String str2) {
        this.language = str;
        this.region = str2;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getRegion() {
        return this.region;
    }

    public String toString() {
        return String.format(Locale.US, STRING_FORMAT, this.language, this.region);
    }

    public boolean equals(Object obj) {
        if (obj instanceof DisneyLocale) {
            DisneyLocale disneyLocale = (DisneyLocale) obj;
            if (this.language.equals(disneyLocale.getLanguage()) && this.region.equals(disneyLocale.getRegion())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.language.hashCode() * 37) + this.region.hashCode();
    }
}
