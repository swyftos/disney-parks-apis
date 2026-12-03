package D4;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c {
    private static final c b = new c();
    private b a = null;

    public static b a(Context context) {
        return b.b(context);
    }

    public final synchronized b b(Context context) {
        try {
            if (this.a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.a = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
