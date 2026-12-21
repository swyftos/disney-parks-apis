package com.microblink.blinkcard.licence;

import android.content.Context;
import android.content.res.AssetManager;
import android.webkit.URLUtil;
import android.widget.Toast;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.secured.IIIlIllllI;
import com.microblink.blinkcard.secured.lIIlIIIlII;
import com.microblink.blinkcard.secured.lIlIIIIIll;
import com.microblink.blinkcard.secured.lIlIIllIll;
import com.microblink.blinkcard.secured.llIIIlIIII;
import com.microblink.blinkcard.secured.llIIIllIlI;
import com.microblink.blinkcard.secured.llIIllllII;
import com.microblink.blinkcard.secured.llIlIlIlII;
import com.microblink.blinkcard.secured.lllllllIll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class LicenceManager {
    public static String IlIllIlIIl = null;
    public static boolean llIIlIlIIl = true;

    static {
        lIlIIllIll.llIIlIlIIl();
    }

    public static void IlIllIlIIl(String str, String str2, Context context) {
        llIIlIlIIl(nativeSetBase64LibraryLicenseKey(str, str2), context);
        llIIlIlIIl(context);
    }

    public static void IllIIIllII(String str, Context context) {
        llIIlIlIIl(nativeSetBase64LicenseKey(str), context);
        llIIlIlIIl(context);
    }

    public static void llIIlIlIIl(byte[] bArr, Context context) {
        llIIlIlIIl(nativeSetLicenseBuffer(bArr), context);
        llIIlIlIIl(context);
    }

    private static native long nativeGetLease();

    private static native boolean nativeIsLicenceOnline();

    private static native String nativeSetBase64LibraryLicenseKey(String str, String str2);

    private static native String nativeSetBase64LicenseKey(String str);

    private static native String nativeSetLibraryLicenseBuffer(byte[] bArr, String str);

    private static native String nativeSetLibraryLicenseFile(String str, String str2, AssetManager assetManager);

    private static native String nativeSetLicenseBuffer(byte[] bArr);

    private static native String nativeSetLicenseFile(String str, AssetManager assetManager);

    private static native int nativeSubmitServerPermission(String str);

    public static void IlIllIlIIl(String str, Context context) {
        llIIlIlIIl(nativeSetLicenseFile(str, context.getAssets()), context);
        llIIlIlIIl(context);
    }

    public static void llIIlIlIIl(byte[] bArr, String str, Context context) {
        llIIlIlIIl(nativeSetLibraryLicenseBuffer(bArr, str), context);
        llIIlIlIIl(context);
    }

    public static void llIIlIlIIl(String str, String str2, Context context) {
        llIIlIlIIl(nativeSetLibraryLicenseFile(str, str2, context.getAssets()), context);
        llIIlIlIIl(context);
    }

    public static llIlIlIlII llIIlIlIIl(String str) {
        int iNativeSubmitServerPermission = nativeSubmitServerPermission(str);
        int i = 0;
        boolean z = iNativeSubmitServerPermission == -1;
        if (!z) {
            i = iNativeSubmitServerPermission >= IIIlIllllI.IlIllIlIIl(5).length ? 3 : IIIlIllllI.IlIllIlIIl(5)[iNativeSubmitServerPermission];
        }
        return new llIlIlIlII(z, nativeGetLease() * 1000, i);
    }

    public static void llIIlIlIIl(String str, Context context) {
        if (str == null) {
            if (RightsManager.llIIlIlIIl(Right.IS_TRIAL) && llIIlIlIIl) {
                Toast.makeText(context, "Using trial license!", 1).show();
                return;
            }
            return;
        }
        throw new InvalidLicenceKeyException(str);
    }

    public static boolean llIIlIlIIl() {
        return nativeIsLicenceOnline();
    }

    public static void llIIlIlIIl(Context context) {
        lIlIIIIIll liliiiiill;
        if (IlIllIlIIl != null) {
            if (!RightsManager.llIIlIlIIl(Right.ALLOW_PING_PROXY) && !RightsManager.llIIlIlIIl(Right.ALLOW_BALTAZAR_PROXY)) {
                throw new InvalidLicenceKeyException("Microblink proxy is not enabled but proxy URL is set!");
            }
            if (!RightsManager.llIIlIlIIl(Right.PING_USED) && !RightsManager.llIIlIlIIl(Right.IS_ONLINE)) {
                throw new InvalidLicenceKeyException("Microblink proxy URL is set but it won't be used because ping and online license check are disabled. Check your license.");
            }
        }
        llIIllllII lliilllliiLlIIlIlIIl = llIIllllII.llIIlIlIIl();
        String str = IlIllIlIIl;
        lliilllliiLlIIlIlIIl.getClass();
        lliilllliiLlIIlIlIIl.llIIlIlIIl = new llIIIlIIII(context);
        lliilllliiLlIIlIlIIl.IlIllIlIIl = new lllllllIll();
        lliilllliiLlIIlIlIIl.IllIIIllII = true;
        if (str != null && RightsManager.llIIlIlIIl(Right.ALLOW_PING_PROXY)) {
            llIIIllIlI lliiillili = lliilllliiLlIIlIlIIl.llIIlIlIIl.llIIlIlIIl;
            if (URLUtil.isHttpsUrl(str)) {
                StringBuilder sb = new StringBuilder(str);
                if (sb.charAt(sb.length() - 1) != '/') {
                    sb.append('/');
                }
                sb.append("api/v2/ping");
                lliiillili.llIIlIlIIl = sb.toString();
                lliiillili.IlIllIlIIl = sb.replace(sb.length() - 11, sb.length(), "api/v2/ping;multi").toString();
            } else {
                throw new IllegalArgumentException("Ping proxy URL must use HTTPS protocol.");
            }
        }
        llIIIlIIII lliiiliiii = llIIllllII.llIIlIlIIl().llIIlIlIIl;
        if (lliiiliiii != null) {
            lliiiliiii.IlIllIlIIl();
            if (llIIlIlIIl()) {
                liliiiiill = lIIlIIIlII.llIIlIlIIl;
            } else {
                liliiiiill = lIlIIIIIll.llIIlIlIIl;
            }
            liliiiiill.llIIlIlIIl(IlIllIlIIl, context);
            return;
        }
        throw new IllegalStateException("PingManager.setup wasn't called and pingRepository instance is null.");
    }
}
