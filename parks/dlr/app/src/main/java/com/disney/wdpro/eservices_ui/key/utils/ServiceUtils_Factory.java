package com.disney.wdpro.eservices_ui.key.utils;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ServiceUtils_Factory implements e<ServiceUtils> {
    private final j<Context> contextProvider;

    private ServiceUtils_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ServiceUtils_Factory create(j<Context> jVar) {
        return new ServiceUtils_Factory(jVar);
    }

    public static ServiceUtils newInstance(Context context) {
        return new ServiceUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ServiceUtils m94get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
