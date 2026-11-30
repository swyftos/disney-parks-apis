package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a extends r {
    public final boolean a;
    public final int b;
    public final byte[] c;

    public a(boolean z, int i, byte[] bArr) {
        this.a = z;
        this.b = i;
        this.c = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof a)) {
            return false;
        }
        a aVar = (a) rVar;
        return this.a == aVar.a && this.b == aVar.b && com.baidu.mapauto.auth.org.spongycastle.util.a.a(this.c, aVar.c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        return u1.a(this.c.length) + u1.b(this.b) + this.c.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return this.a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        boolean z = this.a;
        return com.baidu.mapauto.auth.org.spongycastle.util.a.b(this.c) ^ ((z ? 1 : 0) ^ this.b);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public void a(p pVar) throws IOException {
        int i = this.a ? 96 : 64;
        int i2 = this.b;
        byte[] bArr = this.c;
        pVar.a(i, i2);
        pVar.b(bArr.length);
        pVar.a.write(bArr);
    }
}
