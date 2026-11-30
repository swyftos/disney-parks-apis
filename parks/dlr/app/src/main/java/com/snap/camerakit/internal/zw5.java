package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zw5 {
    public static final Logger c = Logger.getLogger(zw5.class.getName());
    public static zw5 d;
    public static final List e;
    public final LinkedHashSet a = new LinkedHashSet();
    public final LinkedHashMap b = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        try {
            boolean z = c13.a;
            arrayList.add(c13.class);
        } catch (ClassNotFoundException e2) {
            c.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e2);
        }
        try {
            arrayList.add(pe0.class);
        } catch (ClassNotFoundException e3) {
            c.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e3);
        }
        e = Collections.unmodifiableList(arrayList);
    }

    public final synchronized void a() {
        this.b.clear();
        for (vc5 vc5Var : this.a) {
            String strC = vc5Var.c();
            if (((vc5) this.b.get(strC)) == null) {
                this.b.put(strC, vc5Var);
            }
        }
    }

    public final synchronized void b(vc5 vc5Var) {
        vc5Var.getClass();
        this.a.add(vc5Var);
    }
}
