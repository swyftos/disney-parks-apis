package YU;

import FQF.TgU.HEh.FAz;
import android.util.Log;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.Constants;

/* JADX INFO: loaded from: classes.dex */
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
                UK.njjkDX = ((String) UK.njjkDX) + Constants.SEMICOLON + M.encode(hDKXFj(exc));
            }
        } catch (Exception unused) {
        }
    }
}
