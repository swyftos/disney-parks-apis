package com.disney.wdpro.park;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes22.dex */
public final class b4 implements jm0.e<AccessibilityManager> {
    private final jm0.j<Context> contextProvider;
    private final n1 module;

    private b4(n1 n1Var, jm0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static b4 a(n1 n1Var, jm0.j<Context> jVar) {
        return new b4(n1Var, jVar);
    }

    public static AccessibilityManager c(n1 n1Var, Context context) {
        return (AccessibilityManager) jm0.i.e(n1Var.M0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AccessibilityManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
