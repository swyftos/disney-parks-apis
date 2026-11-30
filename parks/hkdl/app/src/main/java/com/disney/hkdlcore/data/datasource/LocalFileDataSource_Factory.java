package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalFileDataSource_Factory implements e<LocalFileDataSource> {
    private final j<Context> contextProvider;

    private LocalFileDataSource_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static LocalFileDataSource_Factory create(j<Context> jVar) {
        return new LocalFileDataSource_Factory(jVar);
    }

    public static LocalFileDataSource newInstance(Context context) {
        return new LocalFileDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalFileDataSource m267get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
