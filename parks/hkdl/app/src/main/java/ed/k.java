package ed;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class k implements j.b {
    private final DisplayMetrics a;

    k(DisplayMetrics displayMetrics) {
        this.a = displayMetrics;
    }

    @Override // ed.j.b
    public int a() {
        return this.a.heightPixels;
    }

    @Override // ed.j.b
    public int b() {
        return this.a.widthPixels;
    }
}
