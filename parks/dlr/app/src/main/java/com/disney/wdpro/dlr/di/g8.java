package com.disney.wdpro.dlr.di;

import com.disney.wdpro.my_plans_ui.adapter.TruncatedDlrResortDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g8 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final m7 module;
    private final tk0.j<TruncatedDlrResortDelegateAdapter> truncatedDlrResortAdapterProvider;

    private g8(m7 m7Var, tk0.j<TruncatedDlrResortDelegateAdapter> jVar) {
        this.module = m7Var;
        this.truncatedDlrResortAdapterProvider = jVar;
    }

    public static g8 a(m7 m7Var, tk0.j<TruncatedDlrResortDelegateAdapter> jVar) {
        return new g8(m7Var, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m7 m7Var, TruncatedDlrResortDelegateAdapter truncatedDlrResortDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(m7Var.P(truncatedDlrResortDelegateAdapter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (TruncatedDlrResortDelegateAdapter) this.truncatedDlrResortAdapterProvider.get());
    }
}
