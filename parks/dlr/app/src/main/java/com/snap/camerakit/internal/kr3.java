package com.snap.camerakit.internal;

import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kr3 extends ec2 implements fv3 {
    public final /* synthetic */ HashMap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr3(HashMap map) {
        super(2);
        this.b = map;
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        vc0.j(str, "lensId");
        vc0.j(str2, "contentDescription");
        this.b.put(str, str2);
        return u92.a;
    }
}
