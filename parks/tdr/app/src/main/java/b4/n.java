package B4;

import android.app.Application;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class n {
    private static String a;

    public static String a() {
        if (a == null) {
            a = Application.getProcessName();
        }
        return a;
    }
}
