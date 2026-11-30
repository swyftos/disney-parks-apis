package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import android.content.Context;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsAccessibilitySectionViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsMapDirectionsCtaViewTypeProvider;
import com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider.MADetailsTimeViewTypesProvider;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardInventoryViewTypesProvider_Factory implements e<MANonStandardInventoryViewTypesProvider> {
    private final j<MADetailsAccessibilitySectionViewTypesProvider> accessibilityViewTypesProvider;
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;
    private final j<Context> contextProvider;
    private final j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> guestsMapperProvider;
    private final j<MADetailsMapDirectionsCtaViewTypeProvider> mapDirectionsCtaViewTypeProvider;
    private final j<ParkDestinationSpecificHandler> parkDestinationHandlerProvider;
    private final j<MADetailsTimeViewTypesProvider> timeViewTypesProvider;

    private MANonStandardInventoryViewTypesProvider_Factory(j<Context> jVar, j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> jVar2, j<MADetailsAccessibilitySectionViewTypesProvider> jVar3, j<MADetailsTimeViewTypesProvider> jVar4, j<MADetailsMapDirectionsCtaViewTypeProvider> jVar5, j<ParkDestinationSpecificHandler> jVar6, j<MAAssetCache<MADetailCMSDocument>> jVar7) {
        this.contextProvider = jVar;
        this.guestsMapperProvider = jVar2;
        this.accessibilityViewTypesProvider = jVar3;
        this.timeViewTypesProvider = jVar4;
        this.mapDirectionsCtaViewTypeProvider = jVar5;
        this.parkDestinationHandlerProvider = jVar6;
        this.assetCacheProvider = jVar7;
    }

    public static MANonStandardInventoryViewTypesProvider_Factory create(j<Context> jVar, j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> jVar2, j<MADetailsAccessibilitySectionViewTypesProvider> jVar3, j<MADetailsTimeViewTypesProvider> jVar4, j<MADetailsMapDirectionsCtaViewTypeProvider> jVar5, j<ParkDestinationSpecificHandler> jVar6, j<MAAssetCache<MADetailCMSDocument>> jVar7) {
        return new MANonStandardInventoryViewTypesProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MANonStandardInventoryViewTypesProvider newInstance(Context context, EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, MADetailsAccessibilitySectionViewTypesProvider mADetailsAccessibilitySectionViewTypesProvider, MADetailsTimeViewTypesProvider mADetailsTimeViewTypesProvider, MADetailsMapDirectionsCtaViewTypeProvider mADetailsMapDirectionsCtaViewTypeProvider, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        return new MANonStandardInventoryViewTypesProvider(context, entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, mADetailsAccessibilitySectionViewTypesProvider, mADetailsTimeViewTypesProvider, mADetailsMapDirectionsCtaViewTypeProvider, parkDestinationSpecificHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANonStandardInventoryViewTypesProvider m136get() {
        MANonStandardInventoryViewTypesProvider mANonStandardInventoryViewTypesProviderNewInstance = newInstance((Context) this.contextProvider.get(), (EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper) this.guestsMapperProvider.get(), (MADetailsAccessibilitySectionViewTypesProvider) this.accessibilityViewTypesProvider.get(), (MADetailsTimeViewTypesProvider) this.timeViewTypesProvider.get(), (MADetailsMapDirectionsCtaViewTypeProvider) this.mapDirectionsCtaViewTypeProvider.get(), (ParkDestinationSpecificHandler) this.parkDestinationHandlerProvider.get());
        MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector.injectAssetCache(mANonStandardInventoryViewTypesProviderNewInstance, (MAAssetCache) this.assetCacheProvider.get());
        return mANonStandardInventoryViewTypesProviderNewInstance;
    }
}
