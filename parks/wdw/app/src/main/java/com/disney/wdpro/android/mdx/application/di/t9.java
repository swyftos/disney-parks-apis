package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commons.config.CacheTTlConfigUtil;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.midichlorian.CacheSpec;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClient;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class t9 {
    @Singleton
    public InvocationCache a(CacheTTlConfigUtil cacheTTlConfigUtil) {
        SimpleInvocationCacheLoader simpleInvocationCacheLoader = new SimpleInvocationCacheLoader();
        CacheSpec cacheSpec = new CacheSpec(cacheTTlConfigUtil.getDefaultRegionCache());
        cacheSpec.addDefaultSpec(com.disney.wdpro.android.mdx.business.my_plan.a.class, "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addDefaultSpec(FriendsAndFamilyApiClient.class, "maximumSize=10000,expireAfterWrite=10h");
        cacheSpec.addDefaultSpec(FriendApiClient.class, "maximumSize=10000,expireAfterWrite=30m,refreshAfterWrite=15m");
        cacheSpec.addCustomRegionSpec("MyPlans", "maximumSize=10000,expireAfterWrite=30m,refreshAfterWrite=15m");
        cacheSpec.addCustomRegionSpec("PhotoPassDashBoard", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("PhotoPassGallery", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("PhotoPassEntitlements", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("PhotoPassPreviewWall", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("StorybookingCacheRegion", "maximumSize=10000,expireAfterWrite=30m");
        cacheSpec.addCustomRegionSpec("virtual-queue-cache", "maximumSize=10000,expireAfterWrite=1m");
        cacheSpec.addCustomRegionSpec("CommerceBookingServices", "maximumSize=10000,expireAfterWrite=30m");
        return new InvocationCache(simpleInvocationCacheLoader, cacheSpec);
    }

    @Singleton
    protected ko.h b(com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.u uVar, oo.j jVar, ko.f fVar, ko.k kVar) {
        ExperienceInfo.Config configuration;
        return (!uVar.r() && ((configuration = jVar.getConfiguration()) == null || !aVar.b(configuration.getGeneralSection().getMinAppVersionDiscoverySearchService(), false))) ? kVar : fVar;
    }
}
