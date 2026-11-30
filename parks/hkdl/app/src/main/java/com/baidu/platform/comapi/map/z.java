package com.baidu.platform.comapi.map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class z {
    private int a;
    private int b;
    private int c;
    private int d;

    static int c(int i) {
        return ((i & 16711680) >> 16) | ((-16777216) & i) | ((i & 255) << 16) | (65280 & i);
    }

    public z a(int i) {
        this.a = i;
        return this;
    }

    public z b(int i) {
        this.b = i;
        return this;
    }

    public int d() {
        return this.b;
    }

    public String toString() {
        return "Style: color:" + Integer.toHexString(this.a) + " width:" + this.b + " fillcolor:" + Integer.toHexString(this.c);
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }
}
