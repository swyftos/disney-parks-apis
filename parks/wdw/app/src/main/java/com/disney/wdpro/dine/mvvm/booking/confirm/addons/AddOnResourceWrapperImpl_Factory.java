package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.content.Context;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnResourceWrapperImpl_Factory implements jm0.e<AddOnResourceWrapperImpl> {
    private final jm0.j<Context> contextProvider;

    private AddOnResourceWrapperImpl_Factory(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static AddOnResourceWrapperImpl_Factory create(jm0.j<Context> jVar) {
        return new AddOnResourceWrapperImpl_Factory(jVar);
    }

    public static AddOnResourceWrapperImpl newInstance(Context context) {
        return new AddOnResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnResourceWrapperImpl m140get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
