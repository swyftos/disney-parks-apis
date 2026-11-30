package com.disney.hkdlcore.data.repository;

import com.disney.hkdlcore.data.datasource.LocalPreferenceDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PreferenceRepository_Factory implements e<PreferenceRepository> {
    private final j<LocalPreferenceDataSource> localPreferenceDataSourceProvider;

    private PreferenceRepository_Factory(j<LocalPreferenceDataSource> jVar) {
        this.localPreferenceDataSourceProvider = jVar;
    }

    public static PreferenceRepository_Factory create(j<LocalPreferenceDataSource> jVar) {
        return new PreferenceRepository_Factory(jVar);
    }

    public static PreferenceRepository newInstance(LocalPreferenceDataSource localPreferenceDataSource) {
        return new PreferenceRepository(localPreferenceDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceRepository m282get() {
        return newInstance((LocalPreferenceDataSource) this.localPreferenceDataSourceProvider.get());
    }
}
