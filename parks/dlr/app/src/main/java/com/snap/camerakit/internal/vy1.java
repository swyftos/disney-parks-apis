package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vy1 extends vi2 {
    public final kw0 c;
    public final Map d;

    public vy1(kw0 kw0Var, Map map) {
        super(kw0Var, map);
        this.c = kw0Var;
        this.d = map;
    }

    @Override // com.snap.camerakit.internal.vi2
    public final kw0 a() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.vi2
    public final Map b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy1)) {
            return false;
        }
        vy1 vy1Var = (vy1) obj;
        return vc0.f(this.c, vy1Var.c) && vc0.f(this.d, vy1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "Filled(defaultHintId=" + this.c + ", hintTranslations=" + this.d + ')';
    }
}
