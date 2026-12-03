package io.realm.internal;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: RealmCore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class n {
    private static final String a;
    private static final String b;
    private static final String c;
    private static boolean d;

    static {
        String str = File.separator;
        a = str;
        String str2 = File.pathSeparator;
        b = str2;
        c = "lib" + str2 + ".." + str + "lib";
        d = false;
    }

    public static synchronized void a(Context context) {
        if (d) {
            return;
        }
        e4.b.a(context, "realm-jni", "10.19.0");
        d = true;
    }
}
