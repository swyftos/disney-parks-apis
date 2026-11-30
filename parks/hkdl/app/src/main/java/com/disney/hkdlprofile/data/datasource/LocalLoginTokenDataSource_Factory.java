package com.disney.hkdlprofile.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class LocalLoginTokenDataSource_Factory implements e<LocalLoginTokenDataSource> {
    private final j<Context> applicationContextProvider;

    private LocalLoginTokenDataSource_Factory(j<Context> jVar) {
        this.applicationContextProvider = jVar;
    }

    public static LocalLoginTokenDataSource_Factory create(j<Context> jVar) {
        return new LocalLoginTokenDataSource_Factory(jVar);
    }

    public static LocalLoginTokenDataSource newInstance(Context context) {
        return new LocalLoginTokenDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalLoginTokenDataSource m3get() {
        return newInstance((Context) this.applicationContextProvider.get());
    }
}
