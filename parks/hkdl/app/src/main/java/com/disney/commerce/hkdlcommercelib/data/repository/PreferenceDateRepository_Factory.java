package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.PreferenceDateDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PreferenceDateRepository_Factory implements e<PreferenceDateRepository> {
    private final j<PreferenceDateDataSource> preferenceDateDataSourceProvider;

    private PreferenceDateRepository_Factory(j<PreferenceDateDataSource> jVar) {
        this.preferenceDateDataSourceProvider = jVar;
    }

    public static PreferenceDateRepository_Factory create(j<PreferenceDateDataSource> jVar) {
        return new PreferenceDateRepository_Factory(jVar);
    }

    public static PreferenceDateRepository newInstance(PreferenceDateDataSource preferenceDateDataSource) {
        return new PreferenceDateRepository(preferenceDateDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceDateRepository m23get() {
        return newInstance((PreferenceDateDataSource) this.preferenceDateDataSourceProvider.get());
    }
}
