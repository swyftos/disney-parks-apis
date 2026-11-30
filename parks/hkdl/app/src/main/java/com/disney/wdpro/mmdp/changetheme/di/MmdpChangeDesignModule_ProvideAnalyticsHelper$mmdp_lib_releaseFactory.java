package com.disney.wdpro.mmdp.changetheme.di;

import com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpChangeDesignModule_ProvideAnalyticsHelper$mmdp_lib_releaseFactory implements e<MmdpChangeThemeAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callerClassProvider;
    private final MmdpChangeDesignModule module;

    private MmdpChangeDesignModule_ProvideAnalyticsHelper$mmdp_lib_releaseFactory(MmdpChangeDesignModule mmdpChangeDesignModule, j<String> jVar, j<qm.j> jVar2) {
        this.module = mmdpChangeDesignModule;
        this.callerClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static MmdpChangeDesignModule_ProvideAnalyticsHelper$mmdp_lib_releaseFactory create(MmdpChangeDesignModule mmdpChangeDesignModule, j<String> jVar, j<qm.j> jVar2) {
        return new MmdpChangeDesignModule_ProvideAnalyticsHelper$mmdp_lib_releaseFactory(mmdpChangeDesignModule, jVar, jVar2);
    }

    public static MmdpChangeThemeAnalyticsHelper provideAnalyticsHelper$mmdp_lib_release(MmdpChangeDesignModule mmdpChangeDesignModule, String str, qm.j jVar) {
        return (MmdpChangeThemeAnalyticsHelper) i.e(mmdpChangeDesignModule.provideAnalyticsHelper$mmdp_lib_release(str, jVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpChangeThemeAnalyticsHelper m26get() {
        return provideAnalyticsHelper$mmdp_lib_release(this.module, (String) this.callerClassProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
