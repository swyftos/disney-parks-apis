package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class s06 {
    public final Set a = Collections.newSetFromMap(new IdentityHashMap());

    public abstract void a();

    public final void b(Object obj, boolean z) {
        int size = this.a.size();
        if (z) {
            this.a.add(obj);
            if (size == 0) {
                a();
                return;
            }
            return;
        }
        if (this.a.remove(obj) && size == 1) {
            c();
        }
    }

    public abstract void c();
}
