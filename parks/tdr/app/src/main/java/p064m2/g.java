package p064m2;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.a;
import p019d2.l;

/* JADX INFO: compiled from: ProcessUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18251a = l.f("ProcessUtils");

    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    public static String a(Context context) {
        return Application.getProcessName();
    }

    public static boolean b(Context context, a aVar) {
        String strA = a(context);
        return !TextUtils.isEmpty(aVar.c()) ? TextUtils.equals(strA, aVar.c()) : TextUtils.equals(strA, context.getApplicationInfo().processName);
    }
}
