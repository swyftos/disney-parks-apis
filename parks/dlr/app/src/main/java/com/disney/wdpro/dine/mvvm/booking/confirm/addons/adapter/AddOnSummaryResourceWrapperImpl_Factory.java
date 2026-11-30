package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryResourceWrapperImpl_Factory implements e<AddOnSummaryResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private AddOnSummaryResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static AddOnSummaryResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new AddOnSummaryResourceWrapperImpl_Factory(jVar);
    }

    public static AddOnSummaryResourceWrapperImpl newInstance(Context context) {
        return new AddOnSummaryResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryResourceWrapperImpl m111get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
