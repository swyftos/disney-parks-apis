package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class oa implements tk0.e<com.disney.wdpro.commons.h> {
    private final tk0.j<Context> contextProvider;
    private final ma module;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<com.disney.wdpro.commons.i> ticketSalesGeolocationConfigurationProvider;

    private oa(ma maVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.i> jVar2, tk0.j<RemoteConfiguration> jVar3) {
        this.module = maVar;
        this.contextProvider = jVar;
        this.ticketSalesGeolocationConfigurationProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
    }

    public static oa a(ma maVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.i> jVar2, tk0.j<RemoteConfiguration> jVar3) {
        return new oa(maVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.h c(ma maVar, Context context, com.disney.wdpro.commons.i iVar, RemoteConfiguration remoteConfiguration) {
        return (com.disney.wdpro.commons.h) tk0.i.e(maVar.c(context, iVar, remoteConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.h get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.i) this.ticketSalesGeolocationConfigurationProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
