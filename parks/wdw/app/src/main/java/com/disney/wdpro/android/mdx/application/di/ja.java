package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class ja implements jm0.e<TicketsAndPassesConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<c5> mdxConfigProvider;
    private final ha module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.n> wdwNavigationEntriesProviderLazyProvider;

    private ja(ha haVar, jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar3) {
        this.module = haVar;
        this.contextProvider = jVar;
        this.mdxConfigProvider = jVar2;
        this.wdwNavigationEntriesProviderLazyProvider = jVar3;
    }

    public static ja a(ha haVar, jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar3) {
        return new ja(haVar, jVar, jVar2, jVar3);
    }

    public static TicketsAndPassesConfiguration c(ha haVar, Context context, c5 c5Var, im0.a<com.disney.wdpro.android.mdx.application.n> aVar) {
        return (TicketsAndPassesConfiguration) jm0.i.e(haVar.b(context, c5Var, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (c5) this.mdxConfigProvider.get(), jm0.d.c(this.wdwNavigationEntriesProviderLazyProvider));
    }
}
