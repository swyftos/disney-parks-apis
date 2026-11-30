package com.disney.wdpro.eservices_ui.resort.config;

import androidx.lifecycle.r1;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideDTRFullScreenPlayerViewModelFactory implements e<r1> {
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideDTRFullScreenPlayerViewModelFactory(ResortDetailModule resortDetailModule) {
        this.module = resortDetailModule;
    }

    public static ResortDetailModule_ProvideDTRFullScreenPlayerViewModelFactory create(ResortDetailModule resortDetailModule) {
        return new ResortDetailModule_ProvideDTRFullScreenPlayerViewModelFactory(resortDetailModule);
    }

    public static r1 provideDTRFullScreenPlayerViewModel(ResortDetailModule resortDetailModule) {
        return (r1) i.e(resortDetailModule.provideDTRFullScreenPlayerViewModel());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m287get() {
        return provideDTRFullScreenPlayerViewModel(this.module);
    }
}
