package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lx4 extends ec2 implements hc {
    public final /* synthetic */ ArrayList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx4(ArrayList arrayList) {
        super(0);
        this.b = arrayList;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((bd4) it.next()).n(sv3.LATEST).D(gb4.a));
        }
        jj3 jj3VarR = ae2.r(arrayList2, new rn4());
        jj3VarR.getClass();
        return new bu3(new ea1(jj3VarR).v(), 0L, TimeUnit.NANOSECONDS, null);
    }
}
