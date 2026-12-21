package C4;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f1000b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f1001a = null;

    public static b a(Context context) {
        return f1000b.b(context);
    }

    public final synchronized b b(Context context) {
        try {
            if (this.f1001a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f1001a = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f1001a;
    }
}
