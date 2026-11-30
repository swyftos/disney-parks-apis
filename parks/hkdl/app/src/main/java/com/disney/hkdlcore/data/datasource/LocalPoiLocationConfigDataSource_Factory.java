package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalPoiLocationConfigDataSource_Factory implements e<LocalPoiLocationConfigDataSource> {
    private final j<Context> contextProvider;

    private LocalPoiLocationConfigDataSource_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static LocalPoiLocationConfigDataSource_Factory create(j<Context> jVar) {
        return new LocalPoiLocationConfigDataSource_Factory(jVar);
    }

    public static LocalPoiLocationConfigDataSource newInstance(Context context) {
        return new LocalPoiLocationConfigDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalPoiLocationConfigDataSource m269get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
