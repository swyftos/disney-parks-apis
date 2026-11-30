package com.disney.wdpro.dinecheckin.checkin.di;

import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInActivityModule_ProvideMixedAnalyticsHelperFactory implements e<MixedAnalyticsHelper> {
    private final j<MixedAnalyticsHelperImpl> implProvider;
    private final CheckInActivityModule module;

    private CheckInActivityModule_ProvideMixedAnalyticsHelperFactory(CheckInActivityModule checkInActivityModule, j<MixedAnalyticsHelperImpl> jVar) {
        this.module = checkInActivityModule;
        this.implProvider = jVar;
    }

    public static CheckInActivityModule_ProvideMixedAnalyticsHelperFactory create(CheckInActivityModule checkInActivityModule, j<MixedAnalyticsHelperImpl> jVar) {
        return new CheckInActivityModule_ProvideMixedAnalyticsHelperFactory(checkInActivityModule, jVar);
    }

    public static MixedAnalyticsHelper provideMixedAnalyticsHelper(CheckInActivityModule checkInActivityModule, MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl) {
        return (MixedAnalyticsHelper) i.e(checkInActivityModule.provideMixedAnalyticsHelper(mixedAnalyticsHelperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MixedAnalyticsHelper m18get() {
        return provideMixedAnalyticsHelper(this.module, (MixedAnalyticsHelperImpl) this.implProvider.get());
    }
}
