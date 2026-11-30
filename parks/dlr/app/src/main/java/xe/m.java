package xe;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class m {
    private static m a;

    private m() {
    }

    public static synchronized m a() {
        try {
            if (a == null) {
                a = new m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a;
    }

    public n b(Context context, we.a aVar) {
        if (androidx.core.content.a.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return n.precise;
        }
        if (androidx.core.content.a.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            return n.reduced;
        }
        aVar.a(we.b.permissionDenied);
        return null;
    }
}
