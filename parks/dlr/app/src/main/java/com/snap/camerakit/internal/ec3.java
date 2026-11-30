package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ec3 extends ec2 implements hx {
    public final /* synthetic */ Set b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec3(Set set) {
        super(1);
        this.b = set;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String str = (String) obj;
        vc0.j(str, "it");
        return Boolean.valueOf(!this.b.contains(str));
    }
}
