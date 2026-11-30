package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import com.disney.hkdlcore.utilities.DataSourceUtils;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PreferenceDateDataSource_Factory implements e<PreferenceDateDataSource> {
    private final j<Context> contextProvider;
    private final j<DataSourceUtils> dataSourceUtilsProvider;

    private PreferenceDateDataSource_Factory(j<Context> jVar, j<DataSourceUtils> jVar2) {
        this.contextProvider = jVar;
        this.dataSourceUtilsProvider = jVar2;
    }

    public static PreferenceDateDataSource_Factory create(j<Context> jVar, j<DataSourceUtils> jVar2) {
        return new PreferenceDateDataSource_Factory(jVar, jVar2);
    }

    public static PreferenceDateDataSource newInstance(Context context, DataSourceUtils dataSourceUtils) {
        return new PreferenceDateDataSource(context, dataSourceUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceDateDataSource m272get() {
        return newInstance((Context) this.contextProvider.get(), (DataSourceUtils) this.dataSourceUtilsProvider.get());
    }
}
