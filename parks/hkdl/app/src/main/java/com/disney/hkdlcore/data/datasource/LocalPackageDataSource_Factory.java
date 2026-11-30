package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalPackageDataSource_Factory implements e<LocalPackageDataSource> {
    private final j<Context> applicationContextProvider;

    private LocalPackageDataSource_Factory(j<Context> jVar) {
        this.applicationContextProvider = jVar;
    }

    public static LocalPackageDataSource_Factory create(j<Context> jVar) {
        return new LocalPackageDataSource_Factory(jVar);
    }

    public static LocalPackageDataSource newInstance(Context context) {
        return new LocalPackageDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalPackageDataSource m268get() {
        return newInstance((Context) this.applicationContextProvider.get());
    }
}
