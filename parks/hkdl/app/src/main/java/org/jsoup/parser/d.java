package org.jsoup.parser;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class d {
    private int a;
    private String b;

    d(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public String toString() {
        return this.a + ": " + this.b;
    }

    d(int i, String str, Object... objArr) {
        this.b = String.format(str, objArr);
        this.a = i;
    }
}
