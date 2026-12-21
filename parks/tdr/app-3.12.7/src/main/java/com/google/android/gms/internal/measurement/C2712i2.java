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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2712i2 implements InterfaceC2751n2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f27470h = new S.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f27471i = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f27472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f27473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f27474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentObserver f27475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f27476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Map f27477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f27478g;

    private C2712i2(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C2704h2 c2704h2 = new C2704h2(this, null);
        this.f27475d = c2704h2;
        this.f27476e = new Object();
        this.f27478g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f27472a = contentResolver;
        this.f27473b = uri;
        this.f27474c = runnable;
        contentResolver.registerContentObserver(uri, false, c2704h2);
    }

    public static C2712i2 b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C2712i2 c2712i2;
        synchronized (C2712i2.class) {
            Map map = f27470h;
            c2712i2 = (C2712i2) map.get(uri);
            if (c2712i2 == null) {
                try {
                    C2712i2 c2712i3 = new C2712i2(contentResolver, uri, runnable);
                    try {
                        map.put(uri, c2712i3);
                    } catch (SecurityException unused) {
                    }
                    c2712i2 = c2712i3;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c2712i2;
    }

    static synchronized void e() {
        try {
            for (C2712i2 c2712i2 : f27470h.values()) {
                c2712i2.f27472a.unregisterContentObserver(c2712i2.f27475d);
            }
            f27470h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2751n2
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
        ?? r10;
        Map map;
        Map map2 = this.f27477f;
        ?? r11 = map2;
        if (map2 == null) {
            synchronized (this.f27476e) {
                Map map3 = this.f27477f;
                r10 = map3;
                if (map3 == null) {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) C2736l2.a(new InterfaceC2744m2() { // from class: com.google.android.gms.internal.measurement.g2
                                @Override // com.google.android.gms.internal.measurement.InterfaceC2744m2
                                public final Object zza() {
                                    return this.f27424a.d();
                                }
                            });
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            map = null;
                        }
                        this.f27477f = map;
                        AllowThreadDiskReads = map;
                        r10 = AllowThreadDiskReads;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        throw th;
                    }
                }
            }
            r11 = r10;
        }
        return r11 != 0 ? r11 : Collections.EMPTY_MAP;
    }

    final /* synthetic */ Map d() {
        Cursor cursorQuery = this.f27472a.query(this.f27473b, f27471i, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            Map aVar = count <= 256 ? new S.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void f() {
        synchronized (this.f27476e) {
            this.f27477f = null;
            this.f27474c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f27478g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2720j2) it.next()).zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
