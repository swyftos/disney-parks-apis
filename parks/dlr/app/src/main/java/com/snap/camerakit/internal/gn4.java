package com.snap.camerakit.internal;

import java.io.Closeable;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gn4 implements Closeable {
    public final TimeUnit a;
    public final cx2 b;
    public final y22 c;
    public final LinkedHashMap d;
    public gc0 e;

    public gn4(TimeUnit timeUnit, a5 a5Var, cx2 cx2Var) {
        vc0.j(timeUnit, "timeUnit");
        this.a = timeUnit;
        this.b = cx2Var;
        this.c = a5Var.h;
        this.d = new LinkedHashMap();
    }

    public static final void a(gn4 gn4Var) {
        vc0.j(gn4Var, "this$0");
        gn4Var.b.a(i45.d(gn4Var.d));
        gn4Var.d.clear();
        gn4Var.e = null;
    }

    public static final void b(final gn4 gn4Var, String str) {
        vc0.j(gn4Var, "this$0");
        vc0.j(str, "$metric");
        LinkedHashMap linkedHashMap = gn4Var.d;
        Long l = (Long) linkedHashMap.get(str);
        linkedHashMap.put(str, Long.valueOf((l != null ? l.longValue() : 0L) + 1));
        if (gn4Var.e == null) {
            gn4Var.e = gn4Var.c.b(new Runnable() { // from class: com.snap.camerakit.internal.fn4
                @Override // java.lang.Runnable
                public final void run() {
                    gn4.a(this.a);
                }
            }, 1L, gn4Var.a);
        }
    }

    public final void c(final String str) {
        vc0.j(str, "metric");
        this.c.l(new Runnable() { // from class: com.snap.camerakit.internal.en4
            @Override // java.lang.Runnable
            public final void run() {
                gn4.b(this.a, str);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        gc0 gc0Var = this.e;
        if (gc0Var != null) {
            gc0Var.c();
        }
    }
}
