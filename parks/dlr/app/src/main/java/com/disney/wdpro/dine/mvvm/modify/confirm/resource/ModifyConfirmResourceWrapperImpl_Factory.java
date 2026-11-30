package com.disney.wdpro.dine.mvvm.modify.confirm.resource;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmResourceWrapperImpl_Factory implements e<ModifyConfirmResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private ModifyConfirmResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ModifyConfirmResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new ModifyConfirmResourceWrapperImpl_Factory(jVar);
    }

    public static ModifyConfirmResourceWrapperImpl newInstance(Context context) {
        return new ModifyConfirmResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyConfirmResourceWrapperImpl m317get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
