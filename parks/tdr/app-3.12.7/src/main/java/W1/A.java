package W1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import p159m0.Q;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G f12439a = new F();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property<View, Float> f12440b = new a(Float.class, "translationAlpha");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property<View, Rect> f12441c = new b(Rect.class, "clipBounds");

    /* JADX INFO: compiled from: ViewUtils.java */
    class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(A.c(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            A.g(view, f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return Q.r(view);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            Q.r0(view, rect);
        }
    }

    static void a(View view) {
        f12439a.a(view);
    }

    static z b(View view) {
        return new y(view);
    }

    static float c(View view) {
        return f12439a.b(view);
    }

    static K d(View view) {
        return new J(view);
    }

    static void e(View view) {
        f12439a.c(view);
    }

    static void f(View view, int i10, int i11, int i12, int i13) {
        f12439a.d(view, i10, i11, i12, i13);
    }

    static void g(View view, float f10) {
        f12439a.e(view, f10);
    }

    static void h(View view, int i10) {
        f12439a.f(view, i10);
    }

    static void i(View view, Matrix matrix) {
        f12439a.g(view, matrix);
    }

    static void j(View view, Matrix matrix) {
        f12439a.h(view, matrix);
    }
}
