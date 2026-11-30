package com.disney.wdpro.mmdp.changetheme.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes21.dex */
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
