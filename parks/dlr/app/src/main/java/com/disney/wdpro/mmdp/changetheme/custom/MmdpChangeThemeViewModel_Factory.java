package com.disney.wdpro.mmdp.changetheme.custom;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper;
import com.disney.wdpro.mmdp.changetheme.factory.MmdpChangeDesignCategoryModelsFactory;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignContentRespository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpChangeThemeViewModel_Factory implements e<MmdpChangeThemeViewModel> {
    private final j<MmdpChangeThemeAnalyticsHelper> analyticsHelperProvider;
    private final j<MmdpSelectYourDesignContentRespository> changeDesignContentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MmdpChangeDesignCategoryModelsFactory> designCategoryModelsFactoryProvider;
    private final j<MmdpThemesCache> themesCacheProvider;

    private MmdpChangeThemeViewModel_Factory(j<MmdpSelectYourDesignContentRespository> jVar, j<MmdpThemesCache> jVar2, j<MmdpChangeDesignCategoryModelsFactory> jVar3, j<MmdpChangeThemeAnalyticsHelper> jVar4, j<o> jVar5) {
        this.changeDesignContentRepositoryProvider = jVar;
        this.themesCacheProvider = jVar2;
        this.designCategoryModelsFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static MmdpChangeThemeViewModel_Factory create(j<MmdpSelectYourDesignContentRespository> jVar, j<MmdpThemesCache> jVar2, j<MmdpChangeDesignCategoryModelsFactory> jVar3, j<MmdpChangeThemeAnalyticsHelper> jVar4, j<o> jVar5) {
        return new MmdpChangeThemeViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MmdpChangeThemeViewModel newInstance(MmdpSelectYourDesignContentRespository mmdpSelectYourDesignContentRespository, MmdpThemesCache mmdpThemesCache, MmdpChangeDesignCategoryModelsFactory mmdpChangeDesignCategoryModelsFactory, MmdpChangeThemeAnalyticsHelper mmdpChangeThemeAnalyticsHelper, o oVar) {
        return new MmdpChangeThemeViewModel(mmdpSelectYourDesignContentRespository, mmdpThemesCache, mmdpChangeDesignCategoryModelsFactory, mmdpChangeThemeAnalyticsHelper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpChangeThemeViewModel m18get() {
        return newInstance((MmdpSelectYourDesignContentRespository) this.changeDesignContentRepositoryProvider.get(), (MmdpThemesCache) this.themesCacheProvider.get(), (MmdpChangeDesignCategoryModelsFactory) this.designCategoryModelsFactoryProvider.get(), (MmdpChangeThemeAnalyticsHelper) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
