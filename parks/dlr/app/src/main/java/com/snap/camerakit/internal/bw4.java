package com.snap.camerakit.internal;

import android.animation.Animator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bw4 extends zf5 {
    public final String a;
    public final Animator b;

    public bw4(String str, Animator animator) {
        vc0.j(str, "hint");
        this.a = str;
        this.b = animator;
    }

    @Override // com.snap.camerakit.internal.zf5
    public final Animator a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw4)) {
            return false;
        }
        bw4 bw4Var = (bw4) obj;
        return vc0.f(this.a, bw4Var.a) && vc0.f(this.b, bw4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Animator animator = this.b;
        return iHashCode + (animator == null ? 0 : animator.hashCode());
    }

    public final String toString() {
        return "Displayed(hint=" + this.a + ", animator=" + this.b + ')';
    }
}
