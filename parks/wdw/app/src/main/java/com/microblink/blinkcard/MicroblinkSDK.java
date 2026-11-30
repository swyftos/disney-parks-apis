package com.microblink.blinkcard;

import android.content.Context;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import lh0.l3;
import lh0.q4;
import vg0.a;

/* JADX INFO: loaded from: classes3.dex */
public final class MicroblinkSDK {
    private static Context a;
    private static a b;

    static {
        l3.b();
        b = a.PERSISTED_OPTIMISED;
    }

    public static Context a() {
        return a;
    }

    private static native void applicationContextNativeInitialize(Context context);

    public static a b() {
        return b;
    }

    private static void c(Context context) {
        if (!MicroblinkDeviceManager.c) {
            throw new InvalidLicenceKeyException("Incompatible processor. This device is not supported!");
        }
        applicationContextNativeInitialize(context);
        a = context;
        if (q4.e == null) {
            q4.e = new q4(context.getApplicationContext());
        }
    }

    public static void d(String str, String str2, Context context) {
        if (str == null) {
            throw new NullPointerException("License buffer cannot be null");
        }
        if (str2 == null) {
            throw new NullPointerException("Licensee cannot be null");
        }
        c(context);
        LicenceManager.a(str, str2, context);
    }
}
