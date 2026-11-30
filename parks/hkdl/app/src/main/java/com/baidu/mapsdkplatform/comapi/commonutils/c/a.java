package com.baidu.mapsdkplatform.comapi.commonutils.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    private int a;
    private int b;
    private int c;

    public a(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.b;
    }

    public String toString() {
        return "DownloadThreadInfo{id=" + this.a + ", start=" + this.b + ", end=" + this.c + '}';
    }

    public void a(int i) {
        this.c = i;
    }
}
