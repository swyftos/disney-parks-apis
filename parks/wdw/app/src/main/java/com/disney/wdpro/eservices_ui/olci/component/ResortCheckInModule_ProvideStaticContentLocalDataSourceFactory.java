package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvideStaticContentLocalDataSourceFactory implements e<StaticContentLocalDataSource> {
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideStaticContentLocalDataSourceFactory(ResortCheckInModule resortCheckInModule) {
        this.module = resortCheckInModule;
    }

    public static ResortCheckInModule_ProvideStaticContentLocalDataSourceFactory create(ResortCheckInModule resortCheckInModule) {
        return new ResortCheckInModule_ProvideStaticContentLocalDataSourceFactory(resortCheckInModule);
    }

    public static StaticContentLocalDataSource provideStaticContentLocalDataSource(ResortCheckInModule resortCheckInModule) {
        return (StaticContentLocalDataSource) i.e(resortCheckInModule.provideStaticContentLocalDataSource());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StaticContentLocalDataSource m33get() {
        return provideStaticContentLocalDataSource(this.module);
    }
}
