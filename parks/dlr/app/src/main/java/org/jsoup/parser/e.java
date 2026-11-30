package org.jsoup.parser;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class e extends ArrayList<d> {
    private final int a;

    e(int i, int i2) {
        super(i);
        this.a = i2;
    }

    public static e d() {
        return new e(0, 0);
    }

    boolean a() {
        return size() < this.a;
    }
}
