package ud;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class a0 {
    private final int a;
    private final int b;
    private final String c;
    private final String d;
    private final String e;
    private Bitmap f;

    public a0(int i, int i2, String str, String str2, String str3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public a0 a(float f) {
        a0 a0Var = new a0((int) (this.a * f), (int) (this.b * f), this.c, this.d, this.e);
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            a0Var.g(Bitmap.createScaledBitmap(bitmap, a0Var.a, a0Var.b, true));
        }
        return a0Var;
    }

    public Bitmap b() {
        return this.f;
    }

    public String c() {
        return this.d;
    }

    public int d() {
        return this.b;
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.a;
    }

    public void g(Bitmap bitmap) {
        this.f = bitmap;
    }
}
