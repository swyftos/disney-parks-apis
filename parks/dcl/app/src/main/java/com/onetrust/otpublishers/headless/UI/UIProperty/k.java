package com.onetrust.otpublishers.headless.UI.UIProperty;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class k {
    public b0 a = new b0();
    public String b;
    public int c;
    public String d;
    public String e;

    public String a() {
        String str = this.e;
        return str != null ? str : "activate";
    }

    public String toString() {
        return "LinkProperty{linkTextProperty=" + this.a.toString() + "url=" + this.b + "actionDescription=" + this.e + AbstractJsonLexerKt.END_OBJ;
    }
}
