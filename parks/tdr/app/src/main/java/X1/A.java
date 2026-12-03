package X1;

import Ta.Q;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G f4944a = new F();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property<View, Float> f4945b = new a(Float.class, "translationAlpha");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property<View, Rect> f4946c = new b(Rect.class, "clipBounds");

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
        public void set(View view, Float f5) {
            A.g(view, f5.floatValue());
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
        f4944a.a(view);
    }

    static z b(View view) {
        return new y(view);
    }

    static float c(View view) {
        return f4944a.b(view);
    }

    static K d(View view) {
        return new J(view);
    }

    static void e(View view) {
        f4944a.c(view);
    }

    static void f(View view, int i5, int i6, int i7, int i8) {
        f4944a.d(view, i5, i6, i7, i8);
    }

    static void g(View view, float f5) {
        f4944a.e(view, f5);
    }

    static void h(View view, int i5) {
        f4944a.f(view, i5);
    }

    static void i(View view, Matrix matrix) {
        f4944a.g(view, matrix);
    }

    static void j(View view, Matrix matrix) {
        f4944a.h(view, matrix);
    }
}
