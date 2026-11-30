package com.microblink.blinkcard.licence;

import android.content.Context;
import android.webkit.URLUtil;
import android.widget.Toast;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import xg0.d4;
import xg0.e3;
import xg0.e4;
import xg0.k3;
import xg0.k6;
import xg0.o4;
import xg0.q;
import xg0.r4;
import xg0.v2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class LicenceManager {
    public static boolean a = true;
    public static String b;

    static {
        k3.b();
    }

    public static void a(String str, String str2, Context context) {
        d(nativeSetBase64LibraryLicenseKey(str, str2), context);
        c(context);
    }

    public static r4 b(String str) {
        int iNativeSubmitServerPermission = nativeSubmitServerPermission(str);
        int i = 0;
        boolean z = iNativeSubmitServerPermission == -1;
        if (!z) {
            i = iNativeSubmitServerPermission >= q.a(5).length ? 3 : q.a(5)[iNativeSubmitServerPermission];
        }
        return new r4(z, nativeGetLease() * 1000, i);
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
        o4 o4VarA = o4.a();
        String str = b;
        o4VarA.getClass();
        o4VarA.a = new d4(context);
        o4VarA.b = new k6();
        o4VarA.c = true;
        if (str != null && RightsManager.d(Right.ALLOW_PING_PROXY)) {
            e4 e4Var = o4VarA.a.a;
            if (!URLUtil.isHttpsUrl(str)) {
                throw new IllegalArgumentException("Ping proxy URL must use HTTPS protocol.");
            }
            StringBuilder sb = new StringBuilder(str);
            if (sb.charAt(sb.length() - 1) != '/') {
                sb.append('/');
            }
            sb.append("api/v2/ping");
            e4Var.a = sb.toString();
            e4Var.b = sb.replace(sb.length() - 11, sb.length(), "api/v2/ping;multi").toString();
        }
        d4 d4Var = o4.a().a;
        if (d4Var == null) {
            throw new IllegalStateException("PingManager.setup wasn't called and pingRepository instance is null.");
        }
        d4Var.a();
        (e() ? v2.a : e3.a).b(b, context);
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

    private static native int nativeSubmitServerPermission(String str);
}
