package c4;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class d extends y3.j {

    static class a extends d {
        a() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setAlpha(a(f6));
        }
    }

    public static class b extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f10570f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        SparseArray<androidx.constraintlayout.widget.a> f10571g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f10572h;

        public b(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
            this.f10570f = str.split(",")[1];
            this.f10571g = sparseArray;
        }

        @Override // y3.j
        public void b(int i6, float f6) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // y3.j
        public void d(int i6) {
            int size = this.f10571g.size();
            int iH = this.f10571g.valueAt(0).h();
            double[] dArr = new double[size];
            this.f10572h = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iH);
            for (int i7 = 0; i7 < size; i7++) {
                int iKeyAt = this.f10571g.keyAt(i7);
                androidx.constraintlayout.widget.a aVarValueAt = this.f10571g.valueAt(i7);
                dArr[i7] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.f(this.f10572h);
                int i8 = 0;
                while (true) {
                    float[] fArr = this.f10572h;
                    if (i8 < fArr.length) {
                        dArr2[i7][i8] = fArr[i8];
                        i8++;
                    }
                }
            }
            this.f23917a = y3.b.a(i6, dArr, dArr2);
        }

        @Override // c4.d
        public void g(View view, float f6) {
            this.f23917a.e(f6, this.f10572h);
            c4.a.b(this.f10571g.valueAt(0), view, this.f10572h);
        }

        public void h(int i6, androidx.constraintlayout.widget.a aVar) {
            this.f10571g.append(i6, aVar);
        }
    }

    static class c extends d {
        c() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setElevation(a(f6));
        }
    }

    /* JADX INFO: renamed from: c4.d$d, reason: collision with other inner class name */
    public static class C0154d extends d {
        @Override // c4.d
        public void g(View view, float f6) {
        }

        public void h(View view, float f6, double d7, double d8) {
            view.setRotation(a(f6) + ((float) Math.toDegrees(Math.atan2(d8, d7))));
        }
    }

    static class e extends d {
        e() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setPivotX(a(f6));
        }
    }

    static class f extends d {
        f() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setPivotY(a(f6));
        }
    }

    static class g extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f10573f = false;

        g() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f6));
                return;
            }
            if (this.f10573f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f10573f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f6)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    static class h extends d {
        h() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setRotation(a(f6));
        }
    }

    static class i extends d {
        i() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setRotationX(a(f6));
        }
    }

    static class j extends d {
        j() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setRotationY(a(f6));
        }
    }

    static class k extends d {
        k() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setScaleX(a(f6));
        }
    }

    static class l extends d {
        l() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setScaleY(a(f6));
        }
    }

    static class m extends d {
        m() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setTranslationX(a(f6));
        }
    }

    static class n extends d {
        n() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setTranslationY(a(f6));
        }
    }

    static class o extends d {
        o() {
        }

        @Override // c4.d
        public void g(View view, float f6) {
            view.setTranslationZ(a(f6));
        }
    }

    public static d e(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
        return new b(str, sparseArray);
    }

    public static d f(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return new i();
            case "rotationY":
                return new j();
            case "translationX":
                return new m();
            case "translationY":
                return new n();
            case "translationZ":
                return new o();
            case "progress":
                return new g();
            case "scaleX":
                return new k();
            case "scaleY":
                return new l();
            case "waveVariesBy":
                return new a();
            case "transformPivotX":
                return new e();
            case "transformPivotY":
                return new f();
            case "rotation":
                return new h();
            case "elevation":
                return new c();
            case "transitionPathRotate":
                return new C0154d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    public abstract void g(View view, float f6);
}
