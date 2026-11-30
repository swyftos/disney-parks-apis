package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class w0 implements jm0.e<EntitlementLinkingConfiguration> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.d> mdxConfigProvider;
    private final m0 module;

    private w0(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.d> jVar) {
        this.module = m0Var;
        this.mdxConfigProvider = jVar;
    }

    public static w0 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.d> jVar) {
        return new w0(m0Var, jVar);
    }

    public static EntitlementLinkingConfiguration c(m0 m0Var, com.disney.wdpro.android.mdx.application.d dVar) {
        return (EntitlementLinkingConfiguration) jm0.i.e(m0Var.n(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntitlementLinkingConfiguration get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.d) this.mdxConfigProvider.get());
    }
}
