package A4;

import android.app.Application;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f176a;

    public static String a() {
        if (f176a == null) {
            f176a = Application.getProcessName();
        }
        return f176a;
    }
}
