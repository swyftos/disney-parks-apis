package g4;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class c extends c4.e {

    static class a extends c {
        a() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setAlpha(a(f6));
        }
    }

    static class b extends c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f11726h = new float[1];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected androidx.constraintlayout.widget.a f11727i;

        b() {
        }

        @Override // c4.e
        protected void b(Object obj) {
            this.f11727i = (androidx.constraintlayout.widget.a) obj;
        }

        @Override // g4.c
        public void i(View view, float f6) {
            this.f11726h[0] = a(f6);
            g4.a.b(this.f11727i, view, this.f11726h);
        }
    }

    /* JADX INFO: renamed from: g4.c$c, reason: collision with other inner class name */
    static class C0155c extends c {
        C0155c() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setElevation(a(f6));
        }
    }

    public static class d extends c {
        @Override // g4.c
        public void i(View view, float f6) {
        }

        public void j(View view, float f6, double d6, double d7) {
            view.setRotation(a(f6) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
        }
    }

    static class e extends c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f11728h = false;

        e() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f6));
                return;
            }
            if (this.f11728h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f11728h = true;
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

    static class f extends c {
        f() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setRotation(a(f6));
        }
    }

    static class g extends c {
        g() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setRotationX(a(f6));
        }
    }

    static class h extends c {
        h() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setRotationY(a(f6));
        }
    }

    static class i extends c {
        i() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setScaleX(a(f6));
        }
    }

    static class j extends c {
        j() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setScaleY(a(f6));
        }
    }

    static class k extends c {
        k() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setTranslationX(a(f6));
        }
    }

    static class l extends c {
        l() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setTranslationY(a(f6));
        }
    }

    static class m extends c {
        m() {
        }

        @Override // g4.c
        public void i(View view, float f6) {
            view.setTranslationZ(a(f6));
        }
    }

    public static c h(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        switch (str) {
            case "rotationX":
                return new g();
            case "rotationY":
                return new h();
            case "translationX":
                return new k();
            case "translationY":
                return new l();
            case "translationZ":
                return new m();
            case "progress":
                return new e();
            case "scaleX":
                return new i();
            case "scaleY":
                return new j();
            case "waveVariesBy":
                return new a();
            case "rotation":
                return new f();
            case "elevation":
                return new C0155c();
            case "transitionPathRotate":
                return new d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    public abstract void i(View view, float f6);
}
