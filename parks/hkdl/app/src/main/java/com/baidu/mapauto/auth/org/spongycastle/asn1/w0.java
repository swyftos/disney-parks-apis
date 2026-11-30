package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w0 implements o {
    public o1 a;

    public w0(o1 o1Var) {
        this.a = o1Var;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() throws IOException {
        return new v0(this.a.c());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.o
    public final InputStream b() {
        return this.a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.d
    public final r c() {
        try {
            return a();
        } catch (IOException e) {
            StringBuilder sbA = com.baidu.mapauto.auth.b.a("IOException converting stream to byte array: ");
            sbA.append(e.getMessage());
            throw new q(sbA.toString(), e);
        }
    }
}
