package com.onetrust.otpublishers.headless.UI.DataModels;

import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public ArrayList<e> i = new ArrayList<>();
    public ArrayList<b> j = new ArrayList<>();
    public String k;

    public String toString() {
        return "OTUCPurposesModel{Id='" + this.a + "', Label='" + this.b + "', Description='" + this.c + "', Status='" + this.d + "', NewVersionAvailable='" + this.e + "', Type='" + this.f + "', LifeSpan='" + this.g + "', Version='" + this.h + "', otUcPurposesTopicsModels=" + this.i + ", otUcPurposesCustomPreferencesModels=" + this.j + ", DefaultConsentStatus='" + ((String) null) + "', UserConsentStatus='" + this.k + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
