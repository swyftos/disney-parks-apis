package p148l2;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.a;
import p030c2.l;

/* JADX INFO: compiled from: ProcessUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47373a = l.f("ProcessUtils");

    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    public static String a(Context context) {
        return Application.getProcessName();
    }

    public static boolean b(Context context, a aVar) {
        String strA = a(context);
        return !TextUtils.isEmpty(aVar.c()) ? TextUtils.equals(strA, aVar.c()) : TextUtils.equals(strA, context.getApplicationInfo().processName);
    }
}
