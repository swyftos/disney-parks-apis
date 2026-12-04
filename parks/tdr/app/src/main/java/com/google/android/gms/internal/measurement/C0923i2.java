package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0923i2 implements InterfaceC0962n2 {
    private static final Map h = new S.a();
    public static final String[] i = {"key", "value"};
    private final ContentResolver a;
    private final Uri b;
    private final Runnable c;
    private final ContentObserver d;
    private final Object e;
    private volatile Map f;
    private final List g;

    private C0923i2(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C0915h2 c0915h2 = new C0915h2(this, null);
        this.d = c0915h2;
        this.e = new Object();
        this.g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.a = contentResolver;
        this.b = uri;
        this.c = runnable;
        contentResolver.registerContentObserver(uri, false, c0915h2);
    }

    public static C0923i2 b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C0923i2 c0923i2;
        synchronized (C0923i2.class) {
            Map map = h;
            c0923i2 = (C0923i2) map.get(uri);
            if (c0923i2 == null) {
                try {
                    C0923i2 c0923i3 = new C0923i2(contentResolver, uri, runnable);
                    try {
                        map.put(uri, c0923i3);
                    } catch (SecurityException unused) {
                    }
                    c0923i2 = c0923i3;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c0923i2;
    }

    static synchronized void e() {
        try {
            for (C0923i2 c0923i2 : h.values()) {
                c0923i2.a.unregisterContentObserver(c0923i2.d);
            }
            h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0962n2
    public final /* bridge */ /* synthetic */ Object a(String str) {
        return (String) c().get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map c() {
        ?? r0;
        Map map;
        Map map2 = this.f;
        ?? r1 = map2;
        if (map2 == null) {
            synchronized (this.e) {
                Map map3 = this.f;
                r0 = map3;
                if (map3 == null) {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) C0947l2.a(new InterfaceC0955m2() { // from class: com.google.android.gms.internal.measurement.g2
                                @Override // com.google.android.gms.internal.measurement.InterfaceC0955m2
                                public final Object zza() {
                                    return this.a.d();
                                }
                            });
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            map = null;
                        }
                        this.f = map;
                        AllowThreadDiskReads = map;
                        r0 = AllowThreadDiskReads;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        throw th;
                    }
                }
            }
            r1 = r0;
        }
        return r1 != 0 ? r1 : Collections.EMPTY_MAP;
    }

    final /* synthetic */ Map d() {
        Cursor cursorQuery = this.a.query(this.b, i, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            S.a aVar = count <= 256 ? new S.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void f() {
        synchronized (this.e) {
            this.f = null;
            this.c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0931j2) it.next()).zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
