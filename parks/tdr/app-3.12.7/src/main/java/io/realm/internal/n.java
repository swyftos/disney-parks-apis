package io.realm.internal;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: RealmCore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f34848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f34849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f34850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f34851d;

    static {
        String str = File.separator;
        f34848a = str;
        String str2 = File.pathSeparator;
        f34849b = str2;
        f34850c = "lib" + str2 + ".." + str + "lib";
        f34851d = false;
    }

    public static synchronized void a(Context context) {
        if (f34851d) {
            return;
        }
        p045d4.b.a(context, "realm-jni", "10.19.0");
        f34851d = true;
    }
}
