package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import android.content.Context;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsAccessibilitySectionViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsMapDirectionsCtaViewTypeProvider;
import com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider.MADetailsTimeViewTypesProvider;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADisabilityAccessServiceViewTypesProvider_Factory implements e<MADisabilityAccessServiceViewTypesProvider> {
    private final j<MADetailsAccessibilitySectionViewTypesProvider> accessibilityViewTypesProvider;
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;
    private final j<Context> contextProvider;
    private final j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> guestsMapperProvider;
    private final j<MADetailsMapDirectionsCtaViewTypeProvider> mapDirectionsCtaViewTypeProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<x> timeProvider;
    private final j<MADetailsTimeViewTypesProvider> timeViewTypesProvider;

    private MADisabilityAccessServiceViewTypesProvider_Factory(j<n> jVar, j<Context> jVar2, j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> jVar3, j<MADetailsAccessibilitySectionViewTypesProvider> jVar4, j<MADetailsTimeViewTypesProvider> jVar5, j<MADetailsMapDirectionsCtaViewTypeProvider> jVar6, j<x> jVar7, j<MAAssetCache<MADetailCMSDocument>> jVar8) {
        this.parkAppConfigurationProvider = jVar;
        this.contextProvider = jVar2;
        this.guestsMapperProvider = jVar3;
        this.accessibilityViewTypesProvider = jVar4;
        this.timeViewTypesProvider = jVar5;
        this.mapDirectionsCtaViewTypeProvider = jVar6;
        this.timeProvider = jVar7;
        this.assetCacheProvider = jVar8;
    }

    public static MADisabilityAccessServiceViewTypesProvider_Factory create(j<n> jVar, j<Context> jVar2, j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> jVar3, j<MADetailsAccessibilitySectionViewTypesProvider> jVar4, j<MADetailsTimeViewTypesProvider> jVar5, j<MADetailsMapDirectionsCtaViewTypeProvider> jVar6, j<x> jVar7, j<MAAssetCache<MADetailCMSDocument>> jVar8) {
        return new MADisabilityAccessServiceViewTypesProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static MADisabilityAccessServiceViewTypesProvider newInstance(n nVar, Context context, EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, MADetailsAccessibilitySectionViewTypesProvider mADetailsAccessibilitySectionViewTypesProvider, MADetailsTimeViewTypesProvider mADetailsTimeViewTypesProvider, MADetailsMapDirectionsCtaViewTypeProvider mADetailsMapDirectionsCtaViewTypeProvider, x xVar) {
        return new MADisabilityAccessServiceViewTypesProvider(nVar, context, entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, mADetailsAccessibilitySectionViewTypesProvider, mADetailsTimeViewTypesProvider, mADetailsMapDirectionsCtaViewTypeProvider, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADisabilityAccessServiceViewTypesProvider m134get() {
        MADisabilityAccessServiceViewTypesProvider mADisabilityAccessServiceViewTypesProviderNewInstance = newInstance((n) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get(), (EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper) this.guestsMapperProvider.get(), (MADetailsAccessibilitySectionViewTypesProvider) this.accessibilityViewTypesProvider.get(), (MADetailsTimeViewTypesProvider) this.timeViewTypesProvider.get(), (MADetailsMapDirectionsCtaViewTypeProvider) this.mapDirectionsCtaViewTypeProvider.get(), (x) this.timeProvider.get());
        MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector.injectAssetCache(mADisabilityAccessServiceViewTypesProviderNewInstance, (MAAssetCache) this.assetCacheProvider.get());
        return mADisabilityAccessServiceViewTypesProviderNewInstance;
    }
}
