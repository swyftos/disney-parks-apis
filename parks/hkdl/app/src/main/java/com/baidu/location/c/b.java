package com.baidu.location.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public int f;
    public long g;
    public int h;
    public char i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    public String n;
    public String o;
    public String p;
    public boolean q;

    public b() {
        this.a = -1;
        this.b = -1L;
        this.c = -1;
        this.d = -1;
        this.e = Integer.MAX_VALUE;
        this.f = Integer.MAX_VALUE;
        this.g = 0L;
        this.h = -1;
        this.i = '0';
        this.j = Integer.MAX_VALUE;
        this.k = false;
        this.l = 0;
        this.m = 0;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = false;
        this.g = System.currentTimeMillis();
    }

    public boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
        return jCurrentTimeMillis > 0 && jCurrentTimeMillis < 3000;
    }

    public boolean b() {
        return this.a > -1 && this.b > 0;
    }

    public boolean c() {
        return this.a == -1 && this.b == -1 && this.d == -1 && this.c == -1;
    }

    public boolean d() {
        return this.a > -1 && this.b > -1 && this.d == -1 && this.c == -1;
    }

    public boolean e() {
        return this.a > -1 && this.b > -1 && this.d > -1 && this.c > -1;
    }

    public b(int i, long j, int i2, int i3, int i4, char c, int i5) {
        this.e = Integer.MAX_VALUE;
        this.f = Integer.MAX_VALUE;
        this.g = 0L;
        this.j = Integer.MAX_VALUE;
        this.k = false;
        this.l = 0;
        this.m = 0;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = false;
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = i3;
        this.h = i4;
        this.i = c;
        this.g = System.currentTimeMillis();
        this.j = i5;
    }

    public boolean a(b bVar) {
        if (this.a != bVar.a || this.b != bVar.b || this.d != bVar.d || this.c != bVar.c) {
            return false;
        }
        String str = this.o;
        if (str == null || !str.equals(bVar.o)) {
            return this.o == null && bVar.o == null;
        }
        return true;
    }

    public b(b bVar) {
        this(bVar.a, bVar.b, bVar.c, bVar.d, bVar.h, bVar.i, bVar.j);
        this.g = bVar.g;
        this.n = bVar.n;
        this.l = bVar.l;
        this.p = bVar.p;
        this.m = bVar.m;
        this.o = bVar.o;
        this.k = bVar.k;
    }
}
