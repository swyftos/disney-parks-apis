package com.disney.wdpro.mmdp.changetheme.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpChangeDesignModule_ProvideAnalyticsCallerClass$mmdp_lib_releaseFactory implements e<String> {
    private final MmdpChangeDesignModule module;

    private MmdpChangeDesignModule_ProvideAnalyticsCallerClass$mmdp_lib_releaseFactory(MmdpChangeDesignModule mmdpChangeDesignModule) {
        this.module = mmdpChangeDesignModule;
    }

    public static MmdpChangeDesignModule_ProvideAnalyticsCallerClass$mmdp_lib_releaseFactory create(MmdpChangeDesignModule mmdpChangeDesignModule) {
        return new MmdpChangeDesignModule_ProvideAnalyticsCallerClass$mmdp_lib_releaseFactory(mmdpChangeDesignModule);
    }

    public static String provideAnalyticsCallerClass$mmdp_lib_release(MmdpChangeDesignModule mmdpChangeDesignModule) {
        return (String) i.e(mmdpChangeDesignModule.provideAnalyticsCallerClass$mmdp_lib_release());
    }

    public String get() {
        return provideAnalyticsCallerClass$mmdp_lib_release(this.module);
    }
}
