package com.baidu.mapauto.auth.org.spongycastle.asn1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class w extends r implements p1 {
    public int a;
    public boolean b;
    public d c;

    public w(boolean z, int i, d dVar) {
        this.c = null;
        this.b = z;
        this.a = i;
        if (z) {
            this.c = dVar;
        } else {
            dVar.c();
            this.c = dVar;
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() {
        return this;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r g() {
        return new e1(this.b, this.a, this.c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r h() {
        return new n1(this.b, this.a, this.c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        int i = this.a;
        d dVar = this.c;
        return dVar != null ? dVar.hashCode() ^ i : i;
    }

    public final r i() {
        d dVar = this.c;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    public final int j() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sbA = com.baidu.mapauto.auth.b.a("[");
        sbA.append(this.a);
        sbA.append("]");
        sbA.append(this.c);
        return sbA.toString();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof w)) {
            return false;
        }
        w wVar = (w) rVar;
        if (this.a != wVar.a || this.b != wVar.b) {
            return false;
        }
        d dVar = this.c;
        if (dVar == null) {
            return wVar.c == null;
        }
        return dVar.c().equals(wVar.c.c());
    }
}
