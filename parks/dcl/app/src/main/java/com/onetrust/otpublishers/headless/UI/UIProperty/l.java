package com.onetrust.otpublishers.headless.UI.UIProperty;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class l {
    public String a;
    public String b;
    public String c;

    public String a() {
        String str = this.b;
        if (str == null) {
            return str;
        }
        if ("".equalsIgnoreCase(str.trim())) {
            return null;
        }
        return this.b;
    }

    public boolean b() {
        return !String.valueOf(false).equalsIgnoreCase(this.a);
    }

    public String toString() {
        return "LogoProperty{show='" + this.a + "', url='" + this.b + "', height='" + ((String) null) + "', width='" + ((String) null) + "', contentDescription='" + this.c + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
