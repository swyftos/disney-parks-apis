package com.android.volley;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class e implements r {
    private int a;
    private int b;
    private final int c;
    private final float d;

    public e() {
        this(2500, 1, 1.0f);
    }

    @Override // com.android.volley.r
    public int a() {
        return this.b;
    }

    @Override // com.android.volley.r
    public void b(u uVar) throws u {
        this.b++;
        int i = this.a;
        this.a = (int) (i + (i * this.d));
        if (!d()) {
            throw uVar;
        }
    }

    @Override // com.android.volley.r
    public int c() {
        return this.a;
    }

    protected boolean d() {
        return this.b <= this.c;
    }

    public e(int i, int i2, float f) {
        this.a = i;
        this.c = i2;
        this.d = f;
    }
}
