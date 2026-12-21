package p046d5;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import p015b0.e;
import p151l5.b;

/* JADX INFO: compiled from: MaterialColors.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {
    public static int a(int i10, int i11) {
        return e.j(i10, (Color.alpha(i10) * i11) / 255);
    }

    public static int b(Context context, int i10, int i11) {
        TypedValue typedValueA = b.a(context, i10);
        return typedValueA != null ? typedValueA.data : i11;
    }

    public static int c(Context context, int i10, String str) {
        return b.d(context, i10, str);
    }

    public static int d(View view, int i10) {
        return b.e(view, i10);
    }

    public static int e(View view, int i10, int i11) {
        return b(view.getContext(), i10, i11);
    }

    public static boolean f(int i10) {
        return i10 != 0 && e.c(i10) > 0.5d;
    }

    public static int g(int i10, int i11) {
        return e.f(i11, i10);
    }

    public static int h(int i10, int i11, float f10) {
        return g(i10, e.j(i11, Math.round(Color.alpha(i11) * f10)));
    }

    public static int i(View view, int i10, int i11, float f10) {
        return h(d(view, i10), d(view, i11), f10);
    }
}
