package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vl0 extends ja2 {
    public final tb0 a;
    public final String b;
    public final String c;
    public final byte[] d;
    public final String e;
    public final Map f;
    public final int g;

    public vl0(tb0 tb0Var, String str, byte[] bArr, String str2) {
        bi biVar = bi.a;
        this.a = tb0Var;
        this.b = str;
        this.c = Utils.Str.EMPTY_STRING;
        this.d = bArr;
        this.e = str2;
        this.f = biVar;
        this.g = 499;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final String a() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final byte[] b() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final String c() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final Map d() {
        return this.f;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final tb0 e() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final int f() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final String g() {
        return this.b;
    }
}
