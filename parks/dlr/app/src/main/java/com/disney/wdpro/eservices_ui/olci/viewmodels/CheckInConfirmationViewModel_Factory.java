package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckInConfirmationViewModel_Factory implements e<CheckInConfirmationViewModel> {
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;

    private CheckInConfirmationViewModel_Factory(j<CheckInStaticCopiesLocalDataSource> jVar) {
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
    }

    public static CheckInConfirmationViewModel_Factory create(j<CheckInStaticCopiesLocalDataSource> jVar) {
        return new CheckInConfirmationViewModel_Factory(jVar);
    }

    public static CheckInConfirmationViewModel newInstance(CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        return new CheckInConfirmationViewModel(checkInStaticCopiesLocalDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInConfirmationViewModel m366get() {
        return newInstance((CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get());
    }
}
