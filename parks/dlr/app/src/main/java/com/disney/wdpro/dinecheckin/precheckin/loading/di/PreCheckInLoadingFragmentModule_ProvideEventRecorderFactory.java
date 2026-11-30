package com.disney.wdpro.dinecheckin.precheckin.loading.di;

import com.disney.wdpro.dinecheckin.monitoring.precheckin.PreCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.precheckin.PreCheckInEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInLoadingFragmentModule_ProvideEventRecorderFactory implements e<PreCheckInEventRecorder> {
    private final j<PreCheckInEventRecorderImpl> implProvider;
    private final PreCheckInLoadingFragmentModule module;

    private PreCheckInLoadingFragmentModule_ProvideEventRecorderFactory(PreCheckInLoadingFragmentModule preCheckInLoadingFragmentModule, j<PreCheckInEventRecorderImpl> jVar) {
        this.module = preCheckInLoadingFragmentModule;
        this.implProvider = jVar;
    }

    public static PreCheckInLoadingFragmentModule_ProvideEventRecorderFactory create(PreCheckInLoadingFragmentModule preCheckInLoadingFragmentModule, j<PreCheckInEventRecorderImpl> jVar) {
        return new PreCheckInLoadingFragmentModule_ProvideEventRecorderFactory(preCheckInLoadingFragmentModule, jVar);
    }

    public static PreCheckInEventRecorder provideEventRecorder(PreCheckInLoadingFragmentModule preCheckInLoadingFragmentModule, PreCheckInEventRecorderImpl preCheckInEventRecorderImpl) {
        return (PreCheckInEventRecorder) i.e(preCheckInLoadingFragmentModule.provideEventRecorder(preCheckInEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreCheckInEventRecorder m159get() {
        return provideEventRecorder(this.module, (PreCheckInEventRecorderImpl) this.implProvider.get());
    }
}
