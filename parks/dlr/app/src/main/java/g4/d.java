package g4;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class d extends c4.j {

    static class a extends d {
        a() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setAlpha(a(f6));
        }
    }

    public static class b extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f11729f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        SparseArray<androidx.constraintlayout.widget.a> f11730g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f11731h;

        public b(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
            this.f11729f = str.split(",")[1];
            this.f11730g = sparseArray;
        }

        @Override // c4.j
        public void b(int i6, float f6) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // c4.j
        public void d(int i6) {
            int size = this.f11730g.size();
            int iH = this.f11730g.valueAt(0).h();
            double[] dArr = new double[size];
            this.f11731h = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iH);
            for (int i7 = 0; i7 < size; i7++) {
                int iKeyAt = this.f11730g.keyAt(i7);
                androidx.constraintlayout.widget.a aVarValueAt = this.f11730g.valueAt(i7);
                dArr[i7] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.f(this.f11731h);
                int i8 = 0;
                while (true) {
                    float[] fArr = this.f11731h;
                    if (i8 < fArr.length) {
                        dArr2[i7][i8] = fArr[i8];
                        i8++;
                    }
                }
            }
            this.f10396a = c4.b.a(i6, dArr, dArr2);
        }

        @Override // g4.d
        public void g(View view, float f6) {
            this.f10396a.e(f6, this.f11731h);
            g4.a.b(this.f11730g.valueAt(0), view, this.f11731h);
        }

        public void h(int i6, androidx.constraintlayout.widget.a aVar) {
            this.f11730g.append(i6, aVar);
        }
    }

    static class c extends d {
        c() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setElevation(a(f6));
        }
    }

    /* JADX INFO: renamed from: g4.d$d, reason: collision with other inner class name */
    public static class C0156d extends d {
        @Override // g4.d
        public void g(View view, float f6) {
        }

        public void h(View view, float f6, double d6, double d7) {
            view.setRotation(a(f6) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
        }
    }

    static class e extends d {
        e() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setPivotX(a(f6));
        }
    }

    static class f extends d {
        f() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setPivotY(a(f6));
        }
    }

    static class g extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f11732f = false;

        g() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f6));
                return;
            }
            if (this.f11732f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f11732f = true;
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

        @Override // g4.d
        public void g(View view, float f6) {
            view.setRotation(a(f6));
        }
    }

    static class i extends d {
        i() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setRotationX(a(f6));
        }
    }

    static class j extends d {
        j() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setRotationY(a(f6));
        }
    }

    static class k extends d {
        k() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setScaleX(a(f6));
        }
    }

    static class l extends d {
        l() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setScaleY(a(f6));
        }
    }

    static class m extends d {
        m() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setTranslationX(a(f6));
        }
    }

    static class n extends d {
        n() {
        }

        @Override // g4.d
        public void g(View view, float f6) {
            view.setTranslationY(a(f6));
        }
    }

    static class o extends d {
        o() {
        }

        @Override // g4.d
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
                return new C0156d();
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
