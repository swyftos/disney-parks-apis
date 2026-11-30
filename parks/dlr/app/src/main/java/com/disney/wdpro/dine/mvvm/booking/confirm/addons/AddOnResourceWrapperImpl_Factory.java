package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnResourceWrapperImpl_Factory implements tk0.e<AddOnResourceWrapperImpl> {
    private final tk0.j<Context> contextProvider;

    private AddOnResourceWrapperImpl_Factory(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static AddOnResourceWrapperImpl_Factory create(tk0.j<Context> jVar) {
        return new AddOnResourceWrapperImpl_Factory(jVar);
    }

    public static AddOnResourceWrapperImpl newInstance(Context context) {
        return new AddOnResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnResourceWrapperImpl m102get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
