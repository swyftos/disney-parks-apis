package xv;

import com.disney.wdpro.commons.config.CacheTTlConfigUtil;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.midichlorian.CacheSpec;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lxv/r4;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;", "cacheTTlConfigUtil", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "a", "(Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;)Lcom/disney/wdpro/midichlorian/InvocationCache;", "Lbp/a;", "appVersionUtils", "Ly20/u;", "secretConfig", "Ljs/j;", "experienceRepository", "Lgs/f;", "discoverySearchManager", "Lgs/k;", "searchManager", "Lb30/j;", "geofencePolygonCoordinatesProvider", "Lgs/h;", "b", "(Lbp/a;Ly20/u;Ljs/j;Lgs/f;Lgs/k;Lb30/j;)Lgs/h;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r4 {
    @Singleton
    public final InvocationCache a(CacheTTlConfigUtil cacheTTlConfigUtil) {
        Intrinsics.checkNotNullParameter(cacheTTlConfigUtil, "cacheTTlConfigUtil");
        return new InvocationCache(new SimpleInvocationCacheLoader(), new CacheSpec("maximumSize=10000,expireAfterWrite=5m"));
    }

    @Singleton
    public final gs.h b(bp.a appVersionUtils, y20.u secretConfig, js.j experienceRepository, gs.f discoverySearchManager, gs.k searchManager, b30.j geofencePolygonCoordinatesProvider) {
        ExperienceInfo.Config configuration;
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(experienceRepository, "experienceRepository");
        Intrinsics.checkNotNullParameter(discoverySearchManager, "discoverySearchManager");
        Intrinsics.checkNotNullParameter(searchManager, "searchManager");
        Intrinsics.checkNotNullParameter(geofencePolygonCoordinatesProvider, "geofencePolygonCoordinatesProvider");
        gs.h hVar = discoverySearchManager;
        if (!secretConfig.K() && ((configuration = experienceRepository.getConfiguration()) == null || !appVersionUtils.b(configuration.getGeneralSection().getMinAppVersionDiscoverySearchService(), false))) {
            hVar = discoverySearchManager;
            hVar = searchManager;
        }
        hVar = discoverySearchManager;
        return new iw.a(hVar, geofencePolygonCoordinatesProvider);
    }
}
