package com.disney.wdpro.dinecheckin.walkup;

import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListActivityViewModel_Factory implements tk0.e<WalkUpListActivityViewModel> {
    private final j<DateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<WalkUpListActivityNavigator> navigatorProvider;

    private WalkUpListActivityViewModel_Factory(j<WalkUpListActivityNavigator> jVar, j<DateTimeResourceWrapper> jVar2) {
        this.navigatorProvider = jVar;
        this.dateTimeResourceWrapperProvider = jVar2;
    }

    public static WalkUpListActivityViewModel_Factory create(j<WalkUpListActivityNavigator> jVar, j<DateTimeResourceWrapper> jVar2) {
        return new WalkUpListActivityViewModel_Factory(jVar, jVar2);
    }

    public static WalkUpListActivityViewModel newInstance(WalkUpListActivityNavigator walkUpListActivityNavigator, DateTimeResourceWrapper dateTimeResourceWrapper) {
        return new WalkUpListActivityViewModel(walkUpListActivityNavigator, dateTimeResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListActivityViewModel m174get() {
        return newInstance((WalkUpListActivityNavigator) this.navigatorProvider.get(), (DateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get());
    }
}
