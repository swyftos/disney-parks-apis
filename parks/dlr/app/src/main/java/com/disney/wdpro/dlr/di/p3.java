package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commons.config.CacheTTlConfigUtil;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.midichlorian.CacheSpec;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class p3 {
    @Singleton
    protected InvocationCache a(CacheTTlConfigUtil cacheTTlConfigUtil) {
        SimpleInvocationCacheLoader simpleInvocationCacheLoader = new SimpleInvocationCacheLoader();
        CacheSpec cacheSpec = new CacheSpec(cacheTTlConfigUtil.getDefaultRegionCache());
        cacheSpec.addCustomRegionSpec("MyPlans", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("PhotoPassDashBoard", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("PhotoPassGallery", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("PhotoPassEntitlements", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("virtual-queue-cache", "maximumSize=10000,expireAfterWrite=1m");
        cacheSpec.addCustomRegionSpec("CommerceBookingServices", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("parkReservations", "maximumSize=10000,expireAfterWrite=5m");
        return new InvocationCache(simpleInvocationCacheLoader, cacheSpec);
    }

    @Singleton
    protected un.h b(com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.u uVar, yn.i iVar, un.f fVar, un.k kVar) {
        ExperienceInfo.Config configuration;
        return (!uVar.getDiscoverySearchServiceEnabled() && ((configuration = iVar.getConfiguration()) == null || !aVar.b(configuration.getGeneralSection().getMinAppVersionDiscoverySearchService(), false))) ? kVar : fVar;
    }
}
