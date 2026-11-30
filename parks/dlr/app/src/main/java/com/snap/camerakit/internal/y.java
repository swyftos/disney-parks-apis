package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y extends ju {
    public final ju b;
    public final gj5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ju juVar) {
        super(ej1.a(new StringBuilder("Fallback["), juVar.a, ", DIRECTORY]"));
        gj5 gj5Var = gj5.b;
        this.b = juVar;
        this.c = gj5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return vc0.f(this.b, yVar.b) && vc0.f(this.c, yVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // com.snap.camerakit.internal.ju
    public final String toString() {
        return "WithFallback(current=" + this.b + ", to=" + this.c + ')';
    }
}
