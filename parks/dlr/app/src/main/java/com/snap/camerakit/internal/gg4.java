package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gg4 {
    public ArrayList a = new ArrayList();
    public volatile bt3 b = bt3.IDLE;

    public final void a(bt3 bt3Var) {
        gt0.a(bt3Var, "newState");
        if (this.b == bt3Var || this.b == bt3.SHUTDOWN) {
            return;
        }
        this.b = bt3Var;
        if (this.a.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.a;
        this.a = new ArrayList();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }
}
