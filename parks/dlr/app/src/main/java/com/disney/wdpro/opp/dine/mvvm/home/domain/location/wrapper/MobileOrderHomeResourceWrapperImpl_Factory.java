package com.disney.wdpro.opp.dine.mvvm.home.domain.location.wrapper;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeResourceWrapperImpl_Factory implements e<MobileOrderHomeResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private MobileOrderHomeResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static MobileOrderHomeResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new MobileOrderHomeResourceWrapperImpl_Factory(jVar);
    }

    public static MobileOrderHomeResourceWrapperImpl newInstance(Context context) {
        return new MobileOrderHomeResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeResourceWrapperImpl m160get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
