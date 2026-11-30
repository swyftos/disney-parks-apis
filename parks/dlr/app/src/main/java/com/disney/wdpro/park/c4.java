package com.disney.wdpro.park;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class c4 implements tk0.e<AccessibilityManager> {
    private final tk0.j<Context> contextProvider;
    private final n1 module;

    private c4(n1 n1Var, tk0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static c4 a(n1 n1Var, tk0.j<Context> jVar) {
        return new c4(n1Var, jVar);
    }

    public static AccessibilityManager c(n1 n1Var, Context context) {
        return (AccessibilityManager) tk0.i.e(n1Var.N0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AccessibilityManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
