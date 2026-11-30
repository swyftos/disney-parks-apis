package com.disney.hkdlcore.data.repository;

import com.disney.hkdlcore.data.datasource.LocalUiConfigDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class UiConfigRepository_Factory implements e<UiConfigRepository> {
    private final j<LocalUiConfigDataSource> localUiConfigDataSourceProvider;

    private UiConfigRepository_Factory(j<LocalUiConfigDataSource> jVar) {
        this.localUiConfigDataSourceProvider = jVar;
    }

    public static UiConfigRepository_Factory create(j<LocalUiConfigDataSource> jVar) {
        return new UiConfigRepository_Factory(jVar);
    }

    public static UiConfigRepository newInstance(LocalUiConfigDataSource localUiConfigDataSource) {
        return new UiConfigRepository(localUiConfigDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UiConfigRepository m284get() {
        return newInstance((LocalUiConfigDataSource) this.localUiConfigDataSourceProvider.get());
    }
}
