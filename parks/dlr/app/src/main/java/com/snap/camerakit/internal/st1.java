package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class st1 {
    public final tb0 a;
    public final gr b;
    public final boolean c;
    public final qt5 d;
    public final vj1 e;
    public final boolean f;
    public final t95 g;
    public final byte[] h;
    public final byte[] i;
    public final td2 j;
    public final Integer k;
    public final boolean l;

    public st1(tb0 tb0Var, gr grVar, boolean z, qt5 qt5Var, vj1 vj1Var, boolean z2, t95 t95Var, byte[] bArr, byte[] bArr2, td2 td2Var, Integer num, boolean z3) {
        vc0.j(tb0Var, "id");
        vc0.j(qt5Var, "apiLevel");
        vc0.j(vj1Var, "publicApiUserDataAccess");
        vc0.j(t95Var, "applicationStrategy");
        vc0.j(td2Var, "renderInfo");
        this.a = tb0Var;
        this.b = grVar;
        this.c = z;
        this.d = qt5Var;
        this.e = vj1Var;
        this.f = z2;
        this.g = t95Var;
        this.h = bArr;
        this.i = bArr2;
        this.j = td2Var;
        this.k = num;
        this.l = z3;
    }

    public static st1 a(st1 st1Var, ea4 ea4Var, t95 t95Var, byte[] bArr, td2 td2Var, int i) {
        tb0 tb0Var = st1Var.a;
        gr grVar = ea4Var;
        if ((i & 2) != 0) {
            grVar = st1Var.b;
        }
        gr grVar2 = grVar;
        boolean z = st1Var.c;
        qt5 qt5Var = st1Var.d;
        vj1 vj1Var = st1Var.e;
        boolean z2 = st1Var.f;
        t95 t95Var2 = (i & 64) != 0 ? st1Var.g : t95Var;
        byte[] bArr2 = (i & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0 ? st1Var.h : bArr;
        byte[] bArr3 = st1Var.i;
        td2 td2Var2 = (i & 512) != 0 ? st1Var.j : td2Var;
        Integer num = st1Var.k;
        boolean z3 = st1Var.l;
        vc0.j(tb0Var, "id");
        vc0.j(grVar2, "contentUri");
        vc0.j(qt5Var, "apiLevel");
        vc0.j(vj1Var, "publicApiUserDataAccess");
        vc0.j(t95Var2, "applicationStrategy");
        vc0.j(td2Var2, "renderInfo");
        return new st1(tb0Var, grVar2, z, qt5Var, vj1Var, z2, t95Var2, bArr2, bArr3, td2Var2, num, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!st1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.FilterApplicator.FilterRequest");
        st1 st1Var = (st1) obj;
        return vc0.f(this.a, st1Var.a) && vc0.f(this.b, st1Var.b) && this.c == st1Var.c && this.d == st1Var.d && this.e == st1Var.e && this.f == st1Var.f && this.g == st1Var.g && Arrays.equals(this.h, st1Var.h) && Arrays.equals(this.i, st1Var.i) && vc0.f(this.j, st1Var.j) && vc0.f(this.k, st1Var.k) && this.l == st1Var.l;
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ((Boolean.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + ((Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        byte[] bArr = this.h;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        byte[] bArr2 = this.i;
        int iHashCode3 = (this.j.hashCode() + ((iHashCode2 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0)) * 31)) * 31;
        Integer num = this.k;
        return Boolean.hashCode(this.l) + ((iHashCode3 + (num != null ? num.intValue() : 0)) * 31);
    }

    public final String toString() {
        return "FilterRequest(id=" + this.a + ", contentUri=" + this.b + ", isContentArchive=" + this.c + ", apiLevel=" + this.d + ", publicApiUserDataAccess=" + this.e + ", watermark=" + this.f + ", applicationStrategy=" + this.g + ", launchData=" + Arrays.toString(this.h) + ", serializedData=" + Arrays.toString(this.i) + ", renderInfo=" + this.j + ", persistentStorageSizeBytes=" + this.k + ", underDevelopment=" + this.l + ')';
    }
}
