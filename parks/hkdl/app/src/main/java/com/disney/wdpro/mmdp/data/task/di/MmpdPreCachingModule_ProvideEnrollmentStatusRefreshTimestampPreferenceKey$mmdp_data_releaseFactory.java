package com.disney.wdpro.mmdp.data.task.di;

import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmpdPreCachingModule_ProvideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_releaseFactory implements e<String> {
    private final MmpdPreCachingModule module;

    private MmpdPreCachingModule_ProvideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_releaseFactory(MmpdPreCachingModule mmpdPreCachingModule) {
        this.module = mmpdPreCachingModule;
    }

    public static MmpdPreCachingModule_ProvideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_releaseFactory create(MmpdPreCachingModule mmpdPreCachingModule) {
        return new MmpdPreCachingModule_ProvideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_releaseFactory(mmpdPreCachingModule);
    }

    public static String provideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_release(MmpdPreCachingModule mmpdPreCachingModule) {
        return (String) i.e(mmpdPreCachingModule.provideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_release());
    }

    public String get() {
        return provideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_release(this.module);
    }
}
