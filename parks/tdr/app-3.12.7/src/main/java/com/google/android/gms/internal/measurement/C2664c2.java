package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2664c2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static HashMap f27379f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Object f27384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f27385l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f27374a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f27375b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f27376c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f27377d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f27378e = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final HashMap f27380g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final HashMap f27381h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final HashMap f27382i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final HashMap f27383j = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String[] f27386m = new String[0];

    public static String a(ContentResolver contentResolver, String str, String str2) {
        synchronized (C2664c2.class) {
            try {
                String str3 = null;
                if (f27379f == null) {
                    f27378e.set(false);
                    f27379f = new HashMap();
                    f27384k = new Object();
                    f27385l = false;
                    contentResolver.registerContentObserver(f27374a, true, new C2656b2(null));
                } else if (f27378e.getAndSet(false)) {
                    f27379f.clear();
                    f27380g.clear();
                    f27381h.clear();
                    f27382i.clear();
                    f27383j.clear();
                    f27384k = new Object();
                    f27385l = false;
                }
                Object obj = f27384k;
                if (f27379f.containsKey(str)) {
                    String str4 = (String) f27379f.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                int length = f27386m.length;
                Cursor cursorQuery = contentResolver.query(f27374a, null, null, new String[]{str}, null);
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (!cursorQuery.moveToFirst()) {
                        c(obj, str, null);
                        return null;
                    }
                    String string = cursorQuery.getString(1);
                    if (string != null && string.equals(null)) {
                        string = null;
                    }
                    c(obj, str, string);
                    return string != null ? string : null;
                } finally {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void c(Object obj, String str, String str2) {
        synchronized (C2664c2.class) {
            try {
                if (obj == f27384k) {
                    f27379f.put(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
