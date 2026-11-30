package ep;

import android.content.Context;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dl0.e;
import dl0.j;
import java.util.UUID;
import qm.n;

/* JADX INFO: renamed from: b30.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class C0093w implements e<v> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<UUID> appSessionIDProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<n> crashHelperProvider;
    private final j<w> finderDatabaseProvider;
    private final j<l> locationMonitorProvider;
    private final j<r> mapConfigurationProvider;
    private final j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final j<o20.j> speedTrackerProvider;

    private C0093w(j<com.disney.wdpro.commons.n> jVar, j<qm.j> jVar2, j<n> jVar3, j<Context> jVar4, j<AuthenticationManager> jVar5, j<o20.j> jVar6, j<l> jVar7, j<r> jVar8, j<UUID> jVar9, j<w> jVar10) {
        this.parkAppConfigurationProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.contextProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.speedTrackerProvider = jVar6;
        this.locationMonitorProvider = jVar7;
        this.mapConfigurationProvider = jVar8;
        this.appSessionIDProvider = jVar9;
        this.finderDatabaseProvider = jVar10;
    }

    public static C0093w a(j<com.disney.wdpro.commons.n> jVar, j<qm.j> jVar2, j<n> jVar3, j<Context> jVar4, j<AuthenticationManager> jVar5, j<o20.j> jVar6, j<l> jVar7, j<r> jVar8, j<UUID> jVar9, j<w> jVar10) {
        return new C0093w(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static v c(com.disney.wdpro.commons.n nVar, qm.j jVar, n nVar2, Context context, AuthenticationManager authenticationManager, o20.j jVar2, l lVar, r rVar, UUID uuid, w wVar) {
        return new v(nVar, jVar, nVar2, context, authenticationManager, jVar2, lVar, rVar, uuid, wVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (n) this.crashHelperProvider.get(), (Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (o20.j) this.speedTrackerProvider.get(), (l) this.locationMonitorProvider.get(), (r) this.mapConfigurationProvider.get(), (UUID) this.appSessionIDProvider.get(), (w) this.finderDatabaseProvider.get());
    }
}
