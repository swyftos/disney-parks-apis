package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class an extends b92 implements uc, wh1, g64 {
    public final int g;
    public final int h;

    public an(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.g = i;
        this.h = 0;
    }

    @Override // com.snap.camerakit.internal.uc
    public final int b() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.b92
    public final wh1 c() {
        ez1.a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        boolean z = obj instanceof an;
        if (z) {
            an anVar = (an) obj;
            return this.d.equals(anVar.d) && this.e.equals(anVar.e) && this.h == anVar.h && this.g == anVar.g && vc0.f(this.b, anVar.b) && d().equals(anVar.d());
        }
        if (!z) {
            return false;
        }
        wh1 wh1VarC = this.a;
        if (wh1VarC == null) {
            wh1VarC = c();
            this.a = wh1VarC;
        }
        return obj.equals(wh1VarC);
    }

    public final int hashCode() {
        d();
        return this.e.hashCode() + c21.a(this.d, d().hashCode() * 31, 31);
    }

    public final String toString() {
        wh1 wh1VarC = this.a;
        if (wh1VarC == null) {
            wh1VarC = c();
            this.a = wh1VarC;
        }
        if (wh1VarC != this) {
            return wh1VarC.toString();
        }
        return "<init>".equals(this.d) ? "constructor (Kotlin reflection is not available)" : ej1.a(new StringBuilder("function "), this.d, " (Kotlin reflection is not available)");
    }
}
