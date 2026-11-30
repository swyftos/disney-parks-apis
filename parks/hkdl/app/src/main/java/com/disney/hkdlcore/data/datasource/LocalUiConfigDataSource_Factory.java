package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalUiConfigDataSource_Factory implements e<LocalUiConfigDataSource> {
    private final j<Context> contextProvider;

    private LocalUiConfigDataSource_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static LocalUiConfigDataSource_Factory create(j<Context> jVar) {
        return new LocalUiConfigDataSource_Factory(jVar);
    }

    public static LocalUiConfigDataSource newInstance(Context context) {
        return new LocalUiConfigDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalUiConfigDataSource m271get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
