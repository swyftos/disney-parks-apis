package YU;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class UZ {
    private static final String VYuAUs = "UZ";

    public static void deletePreferenceValue(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0);
        if (sharedPreferences.contains(str)) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }
    }

    public static String getCurrentTimestamp() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static String installationTimestampDate(Application application) {
        String strZw = CircleProgressBar.zw("44");
        try {
            Context baseContext = application.getBaseContext();
            if (baseContext == null) {
                O.w(VYuAUs, CircleProgressBar.zw("Pkl{LE@JVHOq&PKNOJLVCM"), new Throwable[0]);
                return "";
            }
            SharedPreferences sharedPreferences = baseContext.getSharedPreferences(CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0);
            if (sharedPreferences.getString(CircleProgressBar.zw("pkl{LE@JVHOqYpKNOfl^CXOOS\\@"), "").isEmpty()) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(CircleProgressBar.zw("pkl{LE@JVHOqYpKNOfl^CXOOS\\@"), FY.encodeBase64(getCurrentTimestamp()));
                editorEdit.commit();
            }
            String strDecodeBase64 = FY.decodeBase64(sharedPreferences.getString(CircleProgressBar.zw("pkl{LE@JVHOqYpKNOfl^CXOOS\\@"), CircleProgressBar.zw("44")));
            deletePreferenceValue(application, CircleProgressBar.zw("pkl{LE@JVHOqYpKNOJLVCM"));
            return strDecodeBase64;
        } catch (Exception e) {
            O.w(VYuAUs, e.getMessage(), new Throwable[0]);
            return strZw;
        }
    }
}
