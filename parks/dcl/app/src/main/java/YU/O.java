package YU;

import android.util.Log;
import com.couchbase.lite.internal.core.C4Constants;

/* JADX INFO: loaded from: classes.dex */
public class O {
    private static final O ASkEYG = new O();
    private int UeHNQE = 5;

    public O() {
        XHwPef();
    }

    private void XHwPef() {
        this.UeHNQE = 3;
    }

    public static void d(String str, String str2, Throwable... thArr) {
        getInstance().naCGOS(3, str, str2, thArr);
    }

    public static void e(String str, String str2, Throwable... thArr) {
        getInstance().naCGOS(6, str, str2, thArr);
    }

    private void eUStmS(int i, String str, String str2) {
        String str3;
        String str4 = Z.UqJ("[HO5") + str;
        if (str2.length() <= 4000) {
            Log.println(i, str4, str2);
            return;
        }
        int length = str2.length() / C4Constants.WebSocketError.USER;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = i2 + 1;
            int i4 = i3 * C4Constants.WebSocketError.USER;
            if (i4 >= str2.length()) {
                str3 = Z.UqJ("Idm{\r") + i2 + Z.UqJ("#%") + str2.substring(i2 * C4Constants.WebSocketError.USER);
            } else {
                str3 = Z.UqJ("Idm{\r") + i2 + Z.UqJ("#%") + str2.substring(i2 * C4Constants.WebSocketError.USER, i4);
            }
            Log.println(i, str4, str3);
            i2 = i3;
        }
    }

    public static O getInstance() {
        return ASkEYG;
    }

    public static void i(String str, String str2, Throwable... thArr) {
        getInstance().naCGOS(4, str, str2, thArr);
    }

    private void naCGOS(int i, String str, String str2, Throwable... thArr) {
        if (i < this.UeHNQE) {
            return;
        }
        if (thArr.length <= 0) {
            eUStmS(i, str, str2);
            return;
        }
        eUStmS(i, str, str2 + '\n' + Log.getStackTraceString(thArr[0]));
    }

    public static void w(String str, String str2, Throwable... thArr) {
        getInstance().naCGOS(5, str, str2, thArr);
    }
}
