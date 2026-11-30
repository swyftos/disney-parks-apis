package com.disney.commerce.hkdlcommercelib.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalProfileSessionDataSource_Factory implements e<LocalProfileSessionDataSource> {
    private final j<Context> contextProvider;

    private LocalProfileSessionDataSource_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static LocalProfileSessionDataSource_Factory create(j<Context> jVar) {
        return new LocalProfileSessionDataSource_Factory(jVar);
    }

    public static LocalProfileSessionDataSource newInstance(Context context) {
        return new LocalProfileSessionDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalProfileSessionDataSource m11get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
