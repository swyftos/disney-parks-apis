package com.snap.camerakit.internal;

import android.animation.Animator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c65 extends zf5 {
    public final Animator a;

    public c65() {
        this.a = null;
    }

    @Override // com.snap.camerakit.internal.zf5
    public final Animator a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c65) && vc0.f(this.a, ((c65) obj).a);
    }

    public final int hashCode() {
        Animator animator = this.a;
        if (animator == null) {
            return 0;
        }
        return animator.hashCode();
    }

    public final String toString() {
        return "Hidden(animator=" + this.a + ')';
    }

    public c65(Animator animator) {
        this.a = animator;
    }
}
