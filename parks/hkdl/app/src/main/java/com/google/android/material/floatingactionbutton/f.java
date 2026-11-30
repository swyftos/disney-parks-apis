package com.google.android.material.floatingactionbutton;

import aa0.h;
import android.animation.Animator;
import android.animation.AnimatorSet;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
interface f {
    List<Animator.AnimatorListener> c();

    h d();

    boolean e();

    int f();

    void g(h hVar);

    AnimatorSet h();

    void i(ExtendedFloatingActionButton.l lVar);

    void j();

    void onAnimationCancel();

    void onAnimationEnd();

    void onAnimationStart(Animator animator);
}
