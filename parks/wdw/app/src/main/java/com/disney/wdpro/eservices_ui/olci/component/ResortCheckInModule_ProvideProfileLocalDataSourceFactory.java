package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvideProfileLocalDataSourceFactory implements e<ProfileLocalDataSource> {
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideProfileLocalDataSourceFactory(ResortCheckInModule resortCheckInModule) {
        this.module = resortCheckInModule;
    }

    public static ResortCheckInModule_ProvideProfileLocalDataSourceFactory create(ResortCheckInModule resortCheckInModule) {
        return new ResortCheckInModule_ProvideProfileLocalDataSourceFactory(resortCheckInModule);
    }

    public static ProfileLocalDataSource provideProfileLocalDataSource(ResortCheckInModule resortCheckInModule) {
        return (ProfileLocalDataSource) i.e(resortCheckInModule.provideProfileLocalDataSource());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileLocalDataSource m24get() {
        return provideProfileLocalDataSource(this.module);
    }
}
