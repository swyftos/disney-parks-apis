package com.disney.wdpro.dine.mvvm.specialrequests;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestsResourceWrapperImpl_Factory implements e<SpecialRequestsResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private SpecialRequestsResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static SpecialRequestsResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new SpecialRequestsResourceWrapperImpl_Factory(jVar);
    }

    public static SpecialRequestsResourceWrapperImpl newInstance(Context context) {
        return new SpecialRequestsResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestsResourceWrapperImpl m440get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
