package g4;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import c4.o;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends o {

    static class a extends f {
        a() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setAlpha(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f11500l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        SparseArray<androidx.constraintlayout.widget.a> f11501m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        SparseArray<float[]> f11502n = new SparseArray<>();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float[] f11503o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float[] f11504p;

        public b(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
            this.f11500l = str.split(",")[1];
            this.f11501m = sparseArray;
        }

        @Override // c4.o
        public void b(int i6, float f6, float f7, int i7, float f8) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // c4.o
        public void e(int i6) {
            int size = this.f11501m.size();
            int iH = this.f11501m.valueAt(0).h();
            double[] dArr = new double[size];
            int i7 = iH + 2;
            this.f11503o = new float[i7];
            this.f11504p = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i7);
            for (int i8 = 0; i8 < size; i8++) {
                int iKeyAt = this.f11501m.keyAt(i8);
                androidx.constraintlayout.widget.a aVarValueAt = this.f11501m.valueAt(i8);
                float[] fArrValueAt = this.f11502n.valueAt(i8);
                dArr[i8] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.f(this.f11503o);
                int i9 = 0;
                while (true) {
                    float[] fArr = this.f11503o;
                    if (i9 < fArr.length) {
                        dArr2[i8][i9] = fArr[i9];
                        i9++;
                    }
                }
                double[] dArr3 = dArr2[i8];
                dArr3[iH] = fArrValueAt[0];
                dArr3[iH + 1] = fArrValueAt[1];
            }
            this.f10198a = c4.b.a(i6, dArr, dArr2);
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            this.f10198a.e(f6, this.f11503o);
            float[] fArr = this.f11503o;
            float f7 = fArr[fArr.length - 2];
            float f8 = fArr[fArr.length - 1];
            long j7 = j6 - this.f10206i;
            if (Float.isNaN(this.f10207j)) {
                float fA = dVar.a(view, this.f11500l, 0);
                this.f10207j = fA;
                if (Float.isNaN(fA)) {
                    this.f10207j = 0.0f;
                }
            }
            float f9 = (float) ((((double) this.f10207j) + ((j7 * 1.0E-9d) * ((double) f7))) % 1.0d);
            this.f10207j = f9;
            this.f10206i = j6;
            float fA2 = a(f9);
            this.f10205h = false;
            int i6 = 0;
            while (true) {
                float[] fArr2 = this.f11504p;
                if (i6 >= fArr2.length) {
                    break;
                }
                boolean z5 = this.f10205h;
                float f10 = this.f11503o[i6];
                this.f10205h = z5 | (((double) f10) != 0.0d);
                fArr2[i6] = (f10 * fA2) + f8;
                i6++;
            }
            g4.a.b(this.f11501m.valueAt(0), view, this.f11504p);
            if (f7 != 0.0f) {
                this.f10205h = true;
            }
            return this.f10205h;
        }

        public void j(int i6, androidx.constraintlayout.widget.a aVar, float f6, int i7, float f7) {
            this.f11501m.append(i6, aVar);
            this.f11502n.append(i6, new float[]{f6, f7});
            this.f10199b = Math.max(this.f10199b, i7);
        }
    }

    static class c extends f {
        c() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setElevation(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    public static class d extends f {
        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            return this.f10205h;
        }

        public boolean j(View view, c4.d dVar, float f6, long j6, double d6, double d7) {
            view.setRotation(f(f6, j6, view, dVar) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
            return this.f10205h;
        }
    }

    static class e extends f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f11505l = false;

        e() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(f(f6, j6, view, dVar));
            } else {
                if (this.f11505l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f11505l = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(f(f6, j6, view, dVar)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            return this.f10205h;
        }
    }

    /* JADX INFO: renamed from: g4.f$f, reason: collision with other inner class name */
    static class C0157f extends f {
        C0157f() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setRotation(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    static class g extends f {
        g() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setRotationX(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    static class h extends f {
        h() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setRotationY(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    static class i extends f {
        i() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setScaleX(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    static class j extends f {
        j() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setScaleY(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    static class k extends f {
        k() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setTranslationX(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    static class l extends f {
        l() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setTranslationY(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    static class m extends f {
        m() {
        }

        @Override // g4.f
        public boolean i(View view, float f6, long j6, c4.d dVar) {
            view.setTranslationZ(f(f6, j6, view, dVar));
            return this.f10205h;
        }
    }

    public static f g(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
        return new b(str, sparseArray);
    }

    public static f h(String str, long j6) {
        f gVar;
        str.getClass();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new k();
                break;
            case "translationY":
                gVar = new l();
                break;
            case "translationZ":
                gVar = new m();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new C0157f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.c(j6);
        return gVar;
    }

    public float f(float f6, long j6, View view, c4.d dVar) {
        this.f10198a.e(f6, this.f10204g);
        float[] fArr = this.f10204g;
        float f7 = fArr[1];
        if (f7 == 0.0f) {
            this.f10205h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f10207j)) {
            float fA = dVar.a(view, this.f10203f, 0);
            this.f10207j = fA;
            if (Float.isNaN(fA)) {
                this.f10207j = 0.0f;
            }
        }
        float f8 = (float) ((((double) this.f10207j) + (((j6 - this.f10206i) * 1.0E-9d) * ((double) f7))) % 1.0d);
        this.f10207j = f8;
        dVar.b(view, this.f10203f, 0, f8);
        this.f10206i = j6;
        float f9 = this.f10204g[0];
        float fA2 = (a(this.f10207j) * f9) + this.f10204g[2];
        this.f10205h = (f9 == 0.0f && f7 == 0.0f) ? false : true;
        return fA2;
    }

    public abstract boolean i(View view, float f6, long j6, c4.d dVar);
}
