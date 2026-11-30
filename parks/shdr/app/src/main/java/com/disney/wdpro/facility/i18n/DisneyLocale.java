package com.disney.wdpro.facility.i18n;

import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DisneyLocale {
    private String language;
    private String region;

    public DisneyLocale(String str, String str2) {
        this.language = str;
        this.region = str2;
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

    public String getLanguage() {
        return this.language;
    }

    public String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return (this.language.hashCode() * 37) + this.region.hashCode();
    }

    public String toString() {
        return String.format(Locale.US, "%s_%s", this.language, this.region);
    }
}
