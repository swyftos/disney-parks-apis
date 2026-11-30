package xv;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u1 implements dl0.e<LocationRegionsConfiguration> {
    private final dl0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final dl0.j<Context> contextProvider;
    private final s1 module;
    private final dl0.j<jw.j> settingsProvider;

    private u1(s1 s1Var, dl0.j<Context> jVar, dl0.j<jw.j> jVar2, dl0.j<com.disney.wdpro.park.analytics.i> jVar3) {
        this.module = s1Var;
        this.contextProvider = jVar;
        this.settingsProvider = jVar2;
        this.appInstanceIdProvider = jVar3;
    }

    public static u1 a(s1 s1Var, dl0.j<Context> jVar, dl0.j<jw.j> jVar2, dl0.j<com.disney.wdpro.park.analytics.i> jVar3) {
        return new u1(s1Var, jVar, jVar2, jVar3);
    }

    public static LocationRegionsConfiguration c(s1 s1Var, Context context, jw.j jVar, com.disney.wdpro.park.analytics.i iVar) {
        return (LocationRegionsConfiguration) dl0.i.e(s1Var.b(context, jVar, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationRegionsConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (jw.j) this.settingsProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get());
    }
}
