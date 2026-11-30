package lh0;

import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l3 {
    public static boolean a = false;
    public static Error b;

    public static boolean a() {
        if (!a) {
            try {
                if (!MicroblinkDeviceManager.c) {
                    throw new UnsatisfiedLinkError("Incompatible CPU!");
                }
                String str = x1.a[0];
                com.microblink.blinkcard.util.b.a(l3.class, "Loading lib{}.so", str);
                System.loadLibrary(str);
                a = true;
            } catch (Error e) {
                a = false;
                com.microblink.blinkcard.util.b.c(l3.class, e, "error loading native library", new Object[0]);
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
