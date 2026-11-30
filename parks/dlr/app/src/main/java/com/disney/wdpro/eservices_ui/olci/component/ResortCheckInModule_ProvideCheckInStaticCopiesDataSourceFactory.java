package com.disney.wdpro.eservices_ui.olci.component;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCheckInStaticCopiesDataSourceFactory implements e<CheckInStaticCopiesLocalDataSource> {
    private final j<Context> contextProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideCheckInStaticCopiesDataSourceFactory(ResortCheckInModule resortCheckInModule, j<Context> jVar) {
        this.module = resortCheckInModule;
        this.contextProvider = jVar;
    }

    public static ResortCheckInModule_ProvideCheckInStaticCopiesDataSourceFactory create(ResortCheckInModule resortCheckInModule, j<Context> jVar) {
        return new ResortCheckInModule_ProvideCheckInStaticCopiesDataSourceFactory(resortCheckInModule, jVar);
    }

    public static CheckInStaticCopiesLocalDataSource provideCheckInStaticCopiesDataSource(ResortCheckInModule resortCheckInModule, Context context) {
        return (CheckInStaticCopiesLocalDataSource) i.e(resortCheckInModule.provideCheckInStaticCopiesDataSource(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInStaticCopiesLocalDataSource m107get() {
        return provideCheckInStaticCopiesDataSource(this.module, (Context) this.contextProvider.get());
    }
}
