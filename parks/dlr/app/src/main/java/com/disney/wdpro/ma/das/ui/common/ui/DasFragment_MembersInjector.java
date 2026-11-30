package com.disney.wdpro.ma.das.ui.common.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import dagger.android.f;
import dagger.android.support.d;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasFragment_MembersInjector implements sk0.b<DasFragment> {
    private final j<f<Object>> androidInjectorProvider;
    private final j<o> crashHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAHeaderHelper> snowballHeaderHelperProvider;

    private DasFragment_MembersInjector(j<f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<o> jVar4) {
        this.androidInjectorProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.snowballHeaderHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static sk0.b<DasFragment> create(j<f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<o> jVar4) {
        return new DasFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectCrashHelper(DasFragment dasFragment, o oVar) {
        dasFragment.crashHelper = oVar;
    }

    public static void injectRendererFactory(DasFragment dasFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        dasFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectSnowballHeaderHelper(DasFragment dasFragment, MAHeaderHelper mAHeaderHelper) {
        dasFragment.snowballHeaderHelper = mAHeaderHelper;
    }

    public void injectMembers(DasFragment dasFragment) {
        d.a(dasFragment, (f) this.androidInjectorProvider.get());
        injectRendererFactory(dasFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectSnowballHeaderHelper(dasFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        injectCrashHelper(dasFragment, (o) this.crashHelperProvider.get());
    }
}
