package com.disney.wdpro.commons.i18n;

import com.disney.wdpro.commercecheckout.util.StringUtils;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class a {
    protected static String STRING_FORMAT = "%s_%s";
    private String LOCALE_FORMAT = "%s-%s";
    private String STRING_URL_FORMAT = StringUtils.SLASH_SYMBOL + "%s-%s";
    private String language;
    private String region;

    public a(String str, String str2) {
        this.language = str;
        this.region = str2;
    }

    private String e(String str) {
        return String.format(str, this.language, this.region);
    }

    public String a() {
        return this.language;
    }

    public Locale b() {
        return new Locale(this.language, this.region);
    }

    public String c() {
        return this.region;
    }

    public String d() {
        return e(this.LOCALE_FORMAT);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.language.equals(aVar.a()) && this.region.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.language.equals(Locale.ENGLISH.toString()) ? "" : e(this.STRING_URL_FORMAT);
    }

    public int hashCode() {
        return (this.language.hashCode() * 37) + this.region.hashCode();
    }

    public String toString() {
        return String.format(Locale.US, STRING_FORMAT, this.language, this.region);
    }
}
