package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i91 implements l45 {
    public final Iterable a;

    public i91(Iterable iterable) {
        this.a = iterable;
    }

    @Override // com.snap.camerakit.internal.l45
    public final Object build() {
        Iterable iterable = this.a;
        ArrayList arrayList = new ArrayList(t26.e(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add((d03) ((l45) it.next()).build());
        }
        return new lz0(arrayList);
    }
}
