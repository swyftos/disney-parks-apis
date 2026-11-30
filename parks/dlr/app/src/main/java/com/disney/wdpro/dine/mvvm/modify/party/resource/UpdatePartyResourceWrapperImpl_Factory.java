package com.disney.wdpro.dine.mvvm.modify.party.resource;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyResourceWrapperImpl_Factory implements e<UpdatePartyResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private UpdatePartyResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static UpdatePartyResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new UpdatePartyResourceWrapperImpl_Factory(jVar);
    }

    public static UpdatePartyResourceWrapperImpl newInstance(Context context) {
        return new UpdatePartyResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdatePartyResourceWrapperImpl m352get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
