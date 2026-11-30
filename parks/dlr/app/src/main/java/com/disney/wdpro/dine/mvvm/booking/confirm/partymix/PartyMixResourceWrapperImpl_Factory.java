package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class PartyMixResourceWrapperImpl_Factory implements tk0.e<PartyMixResourceWrapperImpl> {
    private final tk0.j<Context> contextProvider;

    private PartyMixResourceWrapperImpl_Factory(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static PartyMixResourceWrapperImpl_Factory create(tk0.j<Context> jVar) {
        return new PartyMixResourceWrapperImpl_Factory(jVar);
    }

    public static PartyMixResourceWrapperImpl newInstance(Context context) {
        return new PartyMixResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyMixResourceWrapperImpl m143get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
