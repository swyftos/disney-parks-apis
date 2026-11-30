package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qu extends ec2 implements hx {
    public final /* synthetic */ Map b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu(Map map) {
        super(1);
        this.b = map;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String str = (String) obj;
        vc0.j(str, "uri");
        return (gy) this.b.get(str);
    }
}
