package com.microblink.blinkcard;

import android.content.Context;
import android.webkit.URLUtil;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.intent.IntentDataTransferMode;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import com.microblink.blinkcard.secured.lIlIIllIll;
import com.microblink.blinkcard.secured.llIIllllIl;
import com.microblink.blinkcard.settings.NativeLibraryInfo;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class MicroblinkSDK {
    private static IntentDataTransferMode IlIllIlIIl;
    private static Context llIIlIlIIl;

    static {
        lIlIIllIll.llIIlIlIIl();
        IlIllIlIIl = IntentDataTransferMode.PERSISTED_OPTIMISED;
    }

    private static native void applicationContextNativeInitialize(Context context);

    public static Context getApplicationContext() {
        return llIIlIlIIl;
    }

    public static IntentDataTransferMode getIntentDataTransferMode() {
        return IlIllIlIIl;
    }

    public static String getNativeLibraryVersionString() {
        return NativeLibraryInfo.getNativeBuildVersion();
    }

    private static void llIIlIlIIl(Context context) {
        if (!MicroblinkDeviceManager.IllIIIllII) {
            throw new InvalidLicenceKeyException("Incompatible processor. This device is not supported!");
        }
        applicationContextNativeInitialize(context);
        llIIlIlIIl = context;
        if (llIIllllIl.IllIIIIllI == null) {
            llIIllllIl.IllIIIIllI = new llIIllllIl(context.getApplicationContext());
        }
    }

    public static void setIntentDataTransferMode(IntentDataTransferMode intentDataTransferMode) {
        IlIllIlIIl = intentDataTransferMode;
    }

    public static void setLicenseBuffer(byte[] bArr, Context context) {
        if (bArr == null) {
            throw new NullPointerException("License buffer cannot be null");
        }
        llIIlIlIIl(context);
        LicenceManager.llIIlIlIIl(bArr, context);
    }

    public static void setLicenseFile(String str, Context context) {
        if (str == null) {
            throw new NullPointerException("License file path cannot be null");
        }
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        llIIlIlIIl(context);
        LicenceManager.IlIllIlIIl(str, context);
    }

    public static void setLicenseKey(String str, Context context) {
        if (str == null) {
            throw new NullPointerException("License buffer cannot be null");
        }
        llIIlIlIIl(context);
        LicenceManager.IllIIIllII(str, context);
    }

    public static void setMicroblinkProxyUrl(String str) {
        if (!URLUtil.isHttpsUrl(str)) {
            throw new IllegalArgumentException("Microblink proxy URL must use HTTPS protocol.");
        }
        LicenceManager.IlIllIlIIl = str;
    }

    public static void setShowTrialLicenseWarning(boolean z) {
        LicenceManager.llIIlIlIIl = z;
    }

    public static void setLicenseBuffer(byte[] bArr, String str, Context context) {
        if (bArr == null) {
            throw new NullPointerException("License buffer cannot be null");
        }
        if (str != null) {
            llIIlIlIIl(context);
            LicenceManager.llIIlIlIIl(bArr, str, context);
            return;
        }
        throw new NullPointerException("Licensee cannot be null");
    }

    public static void setLicenseKey(String str, String str2, Context context) {
        if (str == null) {
            throw new NullPointerException("License buffer cannot be null");
        }
        if (str2 != null) {
            llIIlIlIIl(context);
            LicenceManager.IlIllIlIIl(str, str2, context);
            return;
        }
        throw new NullPointerException("Licensee cannot be null");
    }

    public static void setLicenseFile(String str, String str2, Context context) {
        if (str == null) {
            throw new NullPointerException("License file path cannot be null");
        }
        if (str2 == null) {
            throw new NullPointerException("Licensee cannot be null");
        }
        if (context != null) {
            llIIlIlIIl(context);
            LicenceManager.llIIlIlIIl(str, str2, context);
            return;
        }
        throw new NullPointerException("Context cannot be null");
    }
}
