package eb0;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class l0 {
    private static g0 a;

    public static synchronized g0 a(Context context) {
        try {
            if (a == null) {
                w wVar = new w(null);
                wVar.a(new i(fb0.b0.a(context)));
                a = wVar.b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
