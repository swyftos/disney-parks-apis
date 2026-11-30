package p4;

import android.content.Context;
import android.os.UserManager;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class o {

    static class a {
        static boolean a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    public static boolean a(Context context) {
        return a.a(context);
    }
}
