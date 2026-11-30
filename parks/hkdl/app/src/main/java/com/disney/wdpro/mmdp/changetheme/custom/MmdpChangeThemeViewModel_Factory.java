package com.disney.wdpro.mmdp.changetheme.custom;

import com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper;
import com.disney.wdpro.mmdp.changetheme.factory.MmdpChangeDesignCategoryModelsFactory;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignContentRespository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpChangeThemeViewModel_Factory implements e<MmdpChangeThemeViewModel> {
    private final j<MmdpChangeThemeAnalyticsHelper> analyticsHelperProvider;
    private final j<MmdpSelectYourDesignContentRespository> changeDesignContentRepositoryProvider;
    private final j<n> crashHelperProvider;
    private final j<MmdpChangeDesignCategoryModelsFactory> designCategoryModelsFactoryProvider;
    private final j<MmdpThemesCache> themesCacheProvider;

    private MmdpChangeThemeViewModel_Factory(j<MmdpSelectYourDesignContentRespository> jVar, j<MmdpThemesCache> jVar2, j<MmdpChangeDesignCategoryModelsFactory> jVar3, j<MmdpChangeThemeAnalyticsHelper> jVar4, j<n> jVar5) {
        this.changeDesignContentRepositoryProvider = jVar;
        this.themesCacheProvider = jVar2;
        this.designCategoryModelsFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static MmdpChangeThemeViewModel_Factory create(j<MmdpSelectYourDesignContentRespository> jVar, j<MmdpThemesCache> jVar2, j<MmdpChangeDesignCategoryModelsFactory> jVar3, j<MmdpChangeThemeAnalyticsHelper> jVar4, j<n> jVar5) {
        return new MmdpChangeThemeViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MmdpChangeThemeViewModel newInstance(MmdpSelectYourDesignContentRespository mmdpSelectYourDesignContentRespository, MmdpThemesCache mmdpThemesCache, MmdpChangeDesignCategoryModelsFactory mmdpChangeDesignCategoryModelsFactory, MmdpChangeThemeAnalyticsHelper mmdpChangeThemeAnalyticsHelper, n nVar) {
        return new MmdpChangeThemeViewModel(mmdpSelectYourDesignContentRespository, mmdpThemesCache, mmdpChangeDesignCategoryModelsFactory, mmdpChangeThemeAnalyticsHelper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpChangeThemeViewModel m18get() {
        return newInstance((MmdpSelectYourDesignContentRespository) this.changeDesignContentRepositoryProvider.get(), (MmdpThemesCache) this.themesCacheProvider.get(), (MmdpChangeDesignCategoryModelsFactory) this.designCategoryModelsFactoryProvider.get(), (MmdpChangeThemeAnalyticsHelper) this.analyticsHelperProvider.get(), (n) this.crashHelperProvider.get());
    }
}
