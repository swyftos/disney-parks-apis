package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidesCheckInErrorViewModelFactory implements e<r1> {
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidesCheckInErrorViewModelFactory(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar) {
        this.module = resortCheckInModule;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
    }

    public static ResortCheckInModule_ProvidesCheckInErrorViewModelFactory create(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar) {
        return new ResortCheckInModule_ProvidesCheckInErrorViewModelFactory(resortCheckInModule, jVar);
    }

    public static r1 providesCheckInErrorViewModel(ResortCheckInModule resortCheckInModule, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        return (r1) i.e(resortCheckInModule.providesCheckInErrorViewModel(checkInStaticCopiesLocalDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m139get() {
        return providesCheckInErrorViewModel(this.module, (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get());
    }
}
