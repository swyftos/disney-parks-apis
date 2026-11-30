package com.disney.wdpro.dine.mvvm.common.viewmodel;

import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CommonActivityViewModel_Factory implements e<CommonActivityViewModel> {
    private final j<StickyEventBus> eventProvider;

    private CommonActivityViewModel_Factory(j<StickyEventBus> jVar) {
        this.eventProvider = jVar;
    }

    public static CommonActivityViewModel_Factory create(j<StickyEventBus> jVar) {
        return new CommonActivityViewModel_Factory(jVar);
    }

    public static CommonActivityViewModel newInstance(StickyEventBus stickyEventBus) {
        return new CommonActivityViewModel(stickyEventBus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonActivityViewModel m267get() {
        return newInstance((StickyEventBus) this.eventProvider.get());
    }
}
