package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckInErrorViewModel_Factory implements e<CheckInErrorViewModel> {
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;

    private CheckInErrorViewModel_Factory(j<CheckInStaticCopiesLocalDataSource> jVar) {
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
    }

    public static CheckInErrorViewModel_Factory create(j<CheckInStaticCopiesLocalDataSource> jVar) {
        return new CheckInErrorViewModel_Factory(jVar);
    }

    public static CheckInErrorViewModel newInstance(CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        return new CheckInErrorViewModel(checkInStaticCopiesLocalDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInErrorViewModel m367get() {
        return newInstance((CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get());
    }
}
