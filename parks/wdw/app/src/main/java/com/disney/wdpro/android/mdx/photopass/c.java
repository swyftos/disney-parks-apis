package com.disney.wdpro.android.mdx.photopass;

import android.content.Context;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.android.mdx.application.n;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements jm0.e<PhotoPassConfig> {
    private final j<Context> contextProvider;
    private final j<c5> mdxConfigProvider;
    private final b module;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final j<n> wdwNavigationEntriesProvider;

    private c(b bVar, j<Context> jVar, j<c5> jVar2, j<n> jVar3, j<TicketsAndPassesConfiguration> jVar4) {
        this.module = bVar;
        this.contextProvider = jVar;
        this.mdxConfigProvider = jVar2;
        this.wdwNavigationEntriesProvider = jVar3;
        this.ticketsAndPassesConfigurationProvider = jVar4;
    }

    public static c a(b bVar, j<Context> jVar, j<c5> jVar2, j<n> jVar3, j<TicketsAndPassesConfiguration> jVar4) {
        return new c(bVar, jVar, jVar2, jVar3, jVar4);
    }

    public static PhotoPassConfig c(b bVar, Context context, c5 c5Var, n nVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        return (PhotoPassConfig) i.e(bVar.b(context, c5Var, nVar, ticketsAndPassesConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassConfig get() {
        return c(this.module, (Context) this.contextProvider.get(), (c5) this.mdxConfigProvider.get(), (n) this.wdwNavigationEntriesProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get());
    }
}
