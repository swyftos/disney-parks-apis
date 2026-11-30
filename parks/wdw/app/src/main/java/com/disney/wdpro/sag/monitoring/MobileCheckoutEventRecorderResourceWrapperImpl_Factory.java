package com.disney.wdpro.sag.monitoring;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class MobileCheckoutEventRecorderResourceWrapperImpl_Factory implements e<MobileCheckoutEventRecorderResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private MobileCheckoutEventRecorderResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static MobileCheckoutEventRecorderResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new MobileCheckoutEventRecorderResourceWrapperImpl_Factory(jVar);
    }

    public static MobileCheckoutEventRecorderResourceWrapperImpl newInstance(Context context) {
        return new MobileCheckoutEventRecorderResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutEventRecorderResourceWrapperImpl m153get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
