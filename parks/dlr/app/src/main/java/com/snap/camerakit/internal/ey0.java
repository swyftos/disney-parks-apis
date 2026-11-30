package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ey0 implements ct {
    public final /* synthetic */ ArrayList a;

    public ey0(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.snap.camerakit.internal.ct
    public final wj3 a(Iterable iterable) {
        vc0.j(iterable, "events");
        ArrayList arrayList = this.a;
        wj3 wj3VarM = wj3.m(iterable);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wj3VarM = wj3VarM.f(new bo0((ct) it.next()));
        }
        return wj3VarM;
    }
}
