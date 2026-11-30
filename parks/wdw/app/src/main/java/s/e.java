package s;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f20865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BiometricManager f20866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o4.a f20867c;

    private static class a {
        static int a(BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        static BiometricManager b(Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    private static class b {
        static int a(BiometricManager biometricManager, int i6) {
            return biometricManager.canAuthenticate(i6);
        }
    }

    private static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f20868a;

        c(Context context) {
            this.f20868a = context.getApplicationContext();
        }

        @Override // s.e.d
        public boolean a() {
            return m.a(this.f20868a) != null;
        }

        @Override // s.e.d
        public boolean b() {
            return m.b(this.f20868a);
        }

        @Override // s.e.d
        public boolean c() {
            return j.a(this.f20868a, Build.MODEL);
        }

        @Override // s.e.d
        public o4.a d() {
            return o4.a.b(this.f20868a);
        }

        @Override // s.e.d
        public BiometricManager e() {
            return a.b(this.f20868a);
        }
    }

    interface d {
        boolean a();

        boolean b();

        boolean c();

        o4.a d();

        BiometricManager e();
    }

    e(d dVar) {
        this.f20865a = dVar;
        int i6 = Build.VERSION.SDK_INT;
        this.f20866b = dVar.e();
        this.f20867c = i6 <= 29 ? dVar.d() : null;
    }

    private int c(int i6) {
        if (!s.b.e(i6)) {
            return -2;
        }
        if (i6 == 0 || !this.f20865a.a()) {
            return 12;
        }
        if (s.b.c(i6)) {
            return this.f20865a.b() ? 0 : 11;
        }
        if (Build.VERSION.SDK_INT == 29) {
            return s.b.f(i6) ? g() : f();
        }
        return d();
    }

    private int d() {
        o4.a aVar = this.f20867c;
        if (aVar == null) {
            return 1;
        }
        if (aVar.d()) {
            return !this.f20867c.c() ? 11 : 0;
        }
        return 12;
    }

    private int e() {
        if (this.f20865a.b()) {
            return d() == 0 ? 0 : -1;
        }
        return d();
    }

    private int f() {
        BiometricPrompt.CryptoObject cryptoObjectC;
        Method methodC = a.c();
        if (methodC != null && (cryptoObjectC = i.c(i.a())) != null) {
            try {
                Object objInvoke = methodC.invoke(this.f20866b, cryptoObjectC);
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
        int iG = g();
        return (this.f20865a.c() || iG != 0) ? iG : e();
    }

    private int g() {
        BiometricManager biometricManager = this.f20866b;
        if (biometricManager == null) {
            return 1;
        }
        return a.a(biometricManager);
    }

    public static e h(Context context) {
        return new e(new c(context));
    }

    @Deprecated
    public int a() {
        return b(255);
    }

    public int b(int i6) {
        if (Build.VERSION.SDK_INT < 30) {
            return c(i6);
        }
        BiometricManager biometricManager = this.f20866b;
        if (biometricManager == null) {
            return 1;
        }
        return b.a(biometricManager, i6);
    }
}
