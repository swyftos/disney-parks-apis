package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n40 implements r9 {
    public final /* synthetic */ Iterable a;

    public n40(Iterable iterable) {
        this.a = iterable;
    }

    @Override // com.snap.camerakit.internal.r9
    public final Iterator iterator() {
        return this.a.iterator();
    }
}
