package com.snap.camerakit.internal;

import android.animation.AnimatorSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u96 extends ec2 implements hc {
    public final /* synthetic */ as0 b;
    public final /* synthetic */ AnimatorSet c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u96(as0 as0Var, AnimatorSet animatorSet) {
        super(0);
        this.b = as0Var;
        this.c = animatorSet;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        this.b.c = new c65(this.c);
        return u92.a;
    }
}
