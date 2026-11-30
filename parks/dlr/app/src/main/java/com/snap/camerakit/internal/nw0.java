package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nw0 extends hq1 {
    public final String d;
    public final byte[] e;
    public final Map f;
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw0(wb0 wb0Var, String str, byte[] bArr, Map map, String str2) {
        super(wb0Var, n36.CAMERA_KIT_CONNECTED_LENSES_JOIN_FIELD_NUMBER);
        vc0.j(wb0Var, "request");
        vc0.j(str, "description");
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        vc0.j(map, "metadata");
        vc0.j(str2, "contentType");
        this.d = str;
        this.e = bArr;
        this.f = map;
        this.g = str2;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final String a() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final byte[] b() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final String c() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final Map d() {
        return this.f;
    }
}
