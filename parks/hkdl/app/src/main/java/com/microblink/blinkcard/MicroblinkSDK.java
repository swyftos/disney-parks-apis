package com.microblink.blinkcard;

import android.content.Context;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import hg0.a;
import xg0.k3;
import xg0.p4;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MicroblinkSDK {
    private static Context a;
    private static a b;

    static {
        k3.b();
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
        if (p4.e == null) {
            p4.e = new p4(context.getApplicationContext());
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
