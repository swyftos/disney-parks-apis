package xg0;

import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class k3 {
    public static boolean a = false;
    public static Error b;

    public static boolean a() {
        if (!a) {
            try {
                if (!MicroblinkDeviceManager.c) {
                    throw new UnsatisfiedLinkError("Incompatible CPU!");
                }
                String str = x1.a[0];
                zg0.e.a(k3.class, "Loading lib{}.so", str);
                System.loadLibrary(str);
                a = true;
            } catch (Error e) {
                a = false;
                zg0.e.c(k3.class, e, "error loading native library", new Object[0]);
                b = e;
            }
        }
        return a;
    }

    public static void b() {
        if (a()) {
            return;
        }
        Error error = b;
        if (error == null) {
            throw new RuntimeException("Native library is not loaded");
        }
        throw error;
    }
}
