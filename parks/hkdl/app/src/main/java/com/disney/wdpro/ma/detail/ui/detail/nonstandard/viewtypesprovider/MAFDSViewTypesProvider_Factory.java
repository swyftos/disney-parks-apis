package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import android.content.Context;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsAccessibilitySectionViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsMapDirectionsCtaViewTypeProvider;
import com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider.MADetailsTimeViewTypesProvider;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAFDSViewTypesProvider_Factory implements e<MAFDSViewTypesProvider> {
    private final j<MADetailsAccessibilitySectionViewTypesProvider> accessibilityViewTypesProvider;
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;
    private final j<Context> contextProvider;
    private final j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> guestsMapperProvider;
    private final j<MADetailsMapDirectionsCtaViewTypeProvider> mapDirectionsCtaViewTypeProvider;
    private final j<MADetailsTimeViewTypesProvider> timeViewTypesProvider;

    private MAFDSViewTypesProvider_Factory(j<Context> jVar, j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> jVar2, j<MADetailsAccessibilitySectionViewTypesProvider> jVar3, j<MADetailsTimeViewTypesProvider> jVar4, j<MADetailsMapDirectionsCtaViewTypeProvider> jVar5, j<MAAssetCache<MADetailCMSDocument>> jVar6) {
        this.contextProvider = jVar;
        this.guestsMapperProvider = jVar2;
        this.accessibilityViewTypesProvider = jVar3;
        this.timeViewTypesProvider = jVar4;
        this.mapDirectionsCtaViewTypeProvider = jVar5;
        this.assetCacheProvider = jVar6;
    }

    public static MAFDSViewTypesProvider_Factory create(j<Context> jVar, j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> jVar2, j<MADetailsAccessibilitySectionViewTypesProvider> jVar3, j<MADetailsTimeViewTypesProvider> jVar4, j<MADetailsMapDirectionsCtaViewTypeProvider> jVar5, j<MAAssetCache<MADetailCMSDocument>> jVar6) {
        return new MAFDSViewTypesProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MAFDSViewTypesProvider newInstance(Context context, EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, MADetailsAccessibilitySectionViewTypesProvider mADetailsAccessibilitySectionViewTypesProvider, MADetailsTimeViewTypesProvider mADetailsTimeViewTypesProvider, MADetailsMapDirectionsCtaViewTypeProvider mADetailsMapDirectionsCtaViewTypeProvider) {
        return new MAFDSViewTypesProvider(context, entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, mADetailsAccessibilitySectionViewTypesProvider, mADetailsTimeViewTypesProvider, mADetailsMapDirectionsCtaViewTypeProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFDSViewTypesProvider m135get() {
        MAFDSViewTypesProvider mAFDSViewTypesProviderNewInstance = newInstance((Context) this.contextProvider.get(), (EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper) this.guestsMapperProvider.get(), (MADetailsAccessibilitySectionViewTypesProvider) this.accessibilityViewTypesProvider.get(), (MADetailsTimeViewTypesProvider) this.timeViewTypesProvider.get(), (MADetailsMapDirectionsCtaViewTypeProvider) this.mapDirectionsCtaViewTypeProvider.get());
        MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector.injectAssetCache(mAFDSViewTypesProviderNewInstance, (MAAssetCache) this.assetCacheProvider.get());
        return mAFDSViewTypesProviderNewInstance;
    }
}
