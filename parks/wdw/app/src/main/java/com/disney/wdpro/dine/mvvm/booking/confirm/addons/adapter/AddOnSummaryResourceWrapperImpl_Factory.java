package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public AddOnSummaryResourceWrapperImpl m150get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
