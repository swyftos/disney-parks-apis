package com.snap.camerakit.internal;

import java.util.AbstractMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lh {
    public static final Logger d = Logger.getLogger(lh.class.getName());
    public static final lh e = new lh();
    public static final /* synthetic */ boolean f = true;
    public final ConcurrentSkipListMap a;
    public final ConcurrentHashMap b;
    public final ConcurrentHashMap c;

    public lh() {
        new ConcurrentSkipListMap();
        this.a = new ConcurrentSkipListMap();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static void a(AbstractMap abstractMap, dx0 dx0Var) {
        dx0 dx0Var2 = (dx0) abstractMap.remove(Long.valueOf(dx0Var.a().c));
        if (!f && dx0Var2 == null) {
            throw new AssertionError();
        }
    }
}
