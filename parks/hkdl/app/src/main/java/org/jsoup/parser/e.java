package org.jsoup.parser;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e extends ArrayList<d> {
    private final int a;

    e(int i, int i2) {
        super(i);
        this.a = i2;
    }

    public static e c() {
        return new e(0, 0);
    }

    boolean a() {
        return size() < this.a;
    }
}
