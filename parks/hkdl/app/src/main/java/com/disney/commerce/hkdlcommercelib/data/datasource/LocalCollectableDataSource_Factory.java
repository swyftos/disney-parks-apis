package com.disney.commerce.hkdlcommercelib.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalCollectableDataSource_Factory implements e<LocalCollectableDataSource> {
    private final j<Context> applicationContextProvider;

    private LocalCollectableDataSource_Factory(j<Context> jVar) {
        this.applicationContextProvider = jVar;
    }

    public static LocalCollectableDataSource_Factory create(j<Context> jVar) {
        return new LocalCollectableDataSource_Factory(jVar);
    }

    public static LocalCollectableDataSource newInstance(Context context) {
        return new LocalCollectableDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalCollectableDataSource m10get() {
        return newInstance((Context) this.applicationContextProvider.get());
    }
}
