package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zm3 {
    public static final Logger c = Logger.getLogger(zm3.class.getName());
    public static zm3 d;
    public final LinkedHashSet a = new LinkedHashSet();
    public List b = Collections.EMPTY_LIST;

    public final tg0 a() {
        List list;
        synchronized (this) {
            list = this.b;
        }
        if (list.isEmpty()) {
            return null;
        }
        return (tg0) list.get(0);
    }

    public final synchronized void b(tg0 tg0Var) {
        tg0Var.getClass();
        this.a.add(tg0Var);
    }

    public final synchronized void c() {
        ArrayList arrayList = new ArrayList(this.a);
        Collections.sort(arrayList, Collections.reverseOrder(new d23()));
        this.b = Collections.unmodifiableList(arrayList);
    }
}
