package com.snap.camerakit.internal;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ax4 extends AbstractList {
    public final List a;
    public final dn4 b;

    public ax4(List list, dn4 dn4Var) {
        this.a = list;
        this.b = dn4Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.a(this.a.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }
}
