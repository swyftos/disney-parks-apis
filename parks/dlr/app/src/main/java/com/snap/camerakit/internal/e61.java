package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e61 extends hq1 {
    public final String d;
    public final byte[] e;
    public final Map f;
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e61(wb0 wb0Var) {
        super(wb0Var, n36.SHOP_KIT_PRODUCT_IMPRESSION_FIELD_NUMBER);
        byte[] bArr = ru2.a;
        bi biVar = bi.a;
        this.d = "UriHandler not found";
        this.e = bArr;
        this.f = biVar;
        this.g = Utils.Str.EMPTY_STRING;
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
