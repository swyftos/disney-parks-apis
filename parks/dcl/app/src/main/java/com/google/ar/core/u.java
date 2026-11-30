package com.google.ar.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: InstallActivity.java */
/* JADX INFO: loaded from: classes6.dex */
final class u extends AnimatorListenerAdapter {
    final /* synthetic */ InstallActivity a;

    u(InstallActivity installActivity) {
        this.a = installActivity;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.a();
    }
}
