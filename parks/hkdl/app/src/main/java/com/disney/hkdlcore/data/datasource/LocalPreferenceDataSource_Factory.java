package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalPreferenceDataSource_Factory implements e<LocalPreferenceDataSource> {
    private final j<Context> contextProvider;

    private LocalPreferenceDataSource_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static LocalPreferenceDataSource_Factory create(j<Context> jVar) {
        return new LocalPreferenceDataSource_Factory(jVar);
    }

    public static LocalPreferenceDataSource newInstance(Context context) {
        return new LocalPreferenceDataSource(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalPreferenceDataSource m270get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
