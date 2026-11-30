package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class a0 implements jm0.e<com.disney.wdpro.commons.h> {
    private final jm0.j<Context> contextProvider;
    private final w module;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<com.disney.wdpro.commons.i> ticketSalesGeolocationConfigurationProvider;

    private a0(w wVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.i> jVar2, jm0.j<RemoteConfiguration> jVar3) {
        this.module = wVar;
        this.contextProvider = jVar;
        this.ticketSalesGeolocationConfigurationProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
    }

    public static a0 a(w wVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.i> jVar2, jm0.j<RemoteConfiguration> jVar3) {
        return new a0(wVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.h c(w wVar, Context context, com.disney.wdpro.commons.i iVar, RemoteConfiguration remoteConfiguration) {
        return (com.disney.wdpro.commons.h) jm0.i.e(wVar.d(context, iVar, remoteConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.h get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.i) this.ticketSalesGeolocationConfigurationProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
