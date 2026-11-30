package com.disney.wdpro.ma.orion.ui.common.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFragment_MembersInjector implements b<OrionFragment> {
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private OrionFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static b<OrionFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4) {
        return new OrionFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectBannerFactory(OrionFragment orionFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionFragment.bannerFactory = bannerFactory;
    }

    public static void injectCrashHelper(OrionFragment orionFragment, o oVar) {
        orionFragment.crashHelper = oVar;
    }

    public static void injectNavHeaderHelper(OrionFragment orionFragment, MAHeaderHelper mAHeaderHelper) {
        orionFragment.navHeaderHelper = mAHeaderHelper;
    }

    public static void injectRendererFactory(OrionFragment orionFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public void injectMembers(OrionFragment orionFragment) {
        injectRendererFactory(orionFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectNavHeaderHelper(orionFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        injectBannerFactory(orionFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectCrashHelper(orionFragment, (o) this.crashHelperProvider.get());
    }
}
