package xv;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t3 implements dl0.e<com.disney.wdpro.commons.h> {
    private final dl0.j<Context> contextProvider;
    private final c2 module;
    private final dl0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final dl0.j<com.disney.wdpro.commons.i> ticketSalesGeolocationConfigurationProvider;

    private t3(c2 c2Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.i> jVar2, dl0.j<RemoteConfiguration> jVar3) {
        this.module = c2Var;
        this.contextProvider = jVar;
        this.ticketSalesGeolocationConfigurationProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
    }

    public static t3 a(c2 c2Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.i> jVar2, dl0.j<RemoteConfiguration> jVar3) {
        return new t3(c2Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.h c(c2 c2Var, Context context, com.disney.wdpro.commons.i iVar, RemoteConfiguration remoteConfiguration) {
        return (com.disney.wdpro.commons.h) dl0.i.e(c2Var.Q(context, iVar, remoteConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.h get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.i) this.ticketSalesGeolocationConfigurationProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
