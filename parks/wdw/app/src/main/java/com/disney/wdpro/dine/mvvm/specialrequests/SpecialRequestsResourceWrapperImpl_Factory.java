package com.disney.wdpro.dine.mvvm.specialrequests;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public SpecialRequestsResourceWrapperImpl m515get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
