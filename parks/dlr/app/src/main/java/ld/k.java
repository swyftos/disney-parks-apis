package ld;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class k implements j.b {
    private final DisplayMetrics a;

    k(DisplayMetrics displayMetrics) {
        this.a = displayMetrics;
    }

    @Override // ld.j.b
    public int a() {
        return this.a.heightPixels;
    }

    @Override // ld.j.b
    public int b() {
        return this.a.widthPixels;
    }
}
