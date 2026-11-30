package pa0;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class j {
    static e a(int i) {
        if (i != 0) {
            return i != 1 ? b() : new f();
        }
        return new m();
    }

    static e b() {
        return new m();
    }

    static g c() {
        return new g();
    }

    public static void d(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof i) {
            ((i) background).h0(f);
        }
    }

    public static void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof i) {
            f(view, (i) background);
        }
    }

    public static void f(View view, i iVar) {
        if (iVar.Y()) {
            iVar.m0(com.google.android.material.internal.o.g(view));
        }
    }
}
