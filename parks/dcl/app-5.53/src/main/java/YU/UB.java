package YU;

import FQF.TgU.HEh.FAz;
import android.util.Log;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class UB {
    static String eEgfUX;
    static FAz hATQQm;

    static {
        FnO(false);
    }

    UB() {
    }

    public static /* synthetic */ void FnO(boolean z) {
        if (z) {
            FnO(false);
        }
        eEgfUX = CircleProgressBar.zw("443=\u0001\u0004\u0015\u001f\u000e\f\u0011-7");
        hATQQm = CircleProgressBar.zw("443=\u0001\u0004\u0015\u001f\u000e\f\u0011-6\b");
    }

    private static String hDKXFj(Exception exc) {
        String stackTraceString = Log.getStackTraceString(exc);
        return (stackTraceString == null || stackTraceString.length() <= 500) ? stackTraceString : stackTraceString.substring(0, 500);
    }

    public static void logException(Exception exc) {
        try {
            if (UK.njjkDX.length() < 10000) {
                UK.njjkDX = ((String) UK.njjkDX) + ";" + M.encode(hDKXFj(exc));
            }
        } catch (Exception unused) {
        }
    }
}
