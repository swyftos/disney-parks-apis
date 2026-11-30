package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnlocationservice.Analytics;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eg1 extends hq1 {
    public final int d;
    public final String e;
    public final byte[] f;
    public final Map g;
    public final String h;

    public /* synthetic */ eg1(wb0 wb0Var, int i, String str, byte[] bArr, Map map, int i2) {
        this(wb0Var, i, str, (i2 & 8) != 0 ? ru2.a : bArr, (i2 & 16) != 0 ? bi.a : map, Utils.Str.EMPTY_STRING);
    }

    @Override // com.snap.camerakit.internal.ja2
    public final String a() {
        return this.h;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final byte[] b() {
        return this.f;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final String c() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final Map d() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.hq1, com.snap.camerakit.internal.ja2
    public final int f() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(wb0 wb0Var, int i, String str, byte[] bArr, Map map, String str2) {
        super(wb0Var, i);
        vc0.j(wb0Var, "request");
        vc0.j(str, "description");
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        vc0.j(map, "metadata");
        vc0.j(str2, "contentType");
        this.d = i;
        this.e = str;
        this.f = bArr;
        this.g = map;
        this.h = str2;
    }
}
