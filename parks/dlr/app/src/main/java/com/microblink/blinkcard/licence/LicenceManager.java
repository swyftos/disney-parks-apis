package com.microblink.blinkcard.licence;

import android.content.Context;
import android.content.res.AssetManager;
import android.webkit.URLUtil;
import android.widget.Toast;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import dg0.e4;
import dg0.f3;
import dg0.f4;
import dg0.l3;
import dg0.l6;
import dg0.p4;
import dg0.q;
import dg0.s4;
import dg0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class LicenceManager {
    public static boolean a = true;
    public static String b;

    static {
        l3.b();
    }

    public static void a(String str, String str2, Context context) {
        d(nativeSetBase64LibraryLicenseKey(str, str2), context);
        c(context);
    }

    public static s4 b(String str) {
        int iNativeSubmitServerPermission = nativeSubmitServerPermission(str);
        int i = 0;
        boolean z = iNativeSubmitServerPermission == -1;
        if (!z) {
            i = iNativeSubmitServerPermission >= q.a(5).length ? 3 : q.a(5)[iNativeSubmitServerPermission];
        }
        return new s4(z, nativeGetLease() * 1000, i);
    }

    public static void c(Context context) {
        if (b != null) {
            if (!RightsManager.d(Right.ALLOW_PING_PROXY) && !RightsManager.d(Right.ALLOW_BALTAZAR_PROXY)) {
                throw new InvalidLicenceKeyException("Microblink proxy is not enabled but proxy URL is set!");
            }
            if (!RightsManager.d(Right.PING_USED) && !RightsManager.d(Right.IS_ONLINE)) {
                throw new InvalidLicenceKeyException("Microblink proxy URL is set but it won't be used because ping and online license check are disabled. Check your license.");
            }
        }
        p4 p4VarA = p4.a();
        String str = b;
        p4VarA.getClass();
        p4VarA.a = new e4(context);
        p4VarA.b = new l6();
        p4VarA.c = true;
        if (str != null && RightsManager.d(Right.ALLOW_PING_PROXY)) {
            f4 f4Var = p4VarA.a.a;
            if (!URLUtil.isHttpsUrl(str)) {
                throw new IllegalArgumentException("Ping proxy URL must use HTTPS protocol.");
            }
            StringBuilder sb = new StringBuilder(str);
            if (sb.charAt(sb.length() - 1) != '/') {
                sb.append('/');
            }
            sb.append("api/v2/ping");
            f4Var.a = sb.toString();
            f4Var.b = sb.replace(sb.length() - 11, sb.length(), "api/v2/ping;multi").toString();
        }
        e4 e4Var = p4.a().a;
        if (e4Var == null) {
            throw new IllegalStateException("PingManager.setup wasn't called and pingRepository instance is null.");
        }
        e4Var.a();
        (e() ? w2.a : f3.a).b(b, context);
    }

    public static void d(String str, Context context) {
        if (str != null) {
            throw new InvalidLicenceKeyException(str);
        }
        if (RightsManager.d(Right.IS_TRIAL) && a) {
            Toast.makeText(context, "Using trial license!", 1).show();
        }
    }

    public static boolean e() {
        return nativeIsLicenceOnline();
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
}
