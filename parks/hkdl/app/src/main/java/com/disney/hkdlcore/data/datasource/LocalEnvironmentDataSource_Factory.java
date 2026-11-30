package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalEnvironmentDataSource_Factory implements e<LocalEnvironmentDataSource> {
    private final j<Context> applicationContextProvider;

    private LocalEnvironmentDataSource_Factory(j<Context> jVar) {
        this.applicationContextProvider = jVar;
    }

    public static LocalEnvironmentDataSource_Factory create(j<Context> jVar) {
        return new LocalEnvironmentDataSource_Factory(jVar);
    }

    public static LocalEnvironmentDataSource newInstance(Context context) {
        return new LocalEnvironmentDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalEnvironmentDataSource m266get() {
        return newInstance((Context) this.applicationContextProvider.get());
    }
}
