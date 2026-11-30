package com.disney.wdpro.base_sales_ui_lib.utils;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class NetworkUtils_Factory implements e<NetworkUtils> {
    private final j<Context> appContextProvider;

    private NetworkUtils_Factory(j<Context> jVar) {
        this.appContextProvider = jVar;
    }

    public static NetworkUtils_Factory create(j<Context> jVar) {
        return new NetworkUtils_Factory(jVar);
    }

    public static NetworkUtils newInstance(Context context) {
        return new NetworkUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NetworkUtils m255get() {
        return newInstance((Context) this.appContextProvider.get());
    }
}
