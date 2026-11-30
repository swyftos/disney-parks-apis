package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g02 extends ja2 {
    public final tb0 a;
    public final String b;
    public final String c;
    public final byte[] d;
    public final String e;
    public final Map f;
    public final int g;

    public /* synthetic */ g02(tb0 tb0Var, String str, String str2, byte[] bArr, String str3, Map map, int i, int i2) {
        this(tb0Var, str, str2, bArr, str3, (i & 32) != 0 ? bi.a : map, n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER);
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

    public g02(tb0 tb0Var, String str, String str2, byte[] bArr, String str3, Map map, int i) {
        vc0.j(tb0Var, "requestId");
        vc0.j(str, "uri");
        vc0.j(str2, "description");
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        vc0.j(str3, "contentType");
        vc0.j(map, "metadata");
        this.a = tb0Var;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = str3;
        this.f = map;
        this.g = i;
    }
}
