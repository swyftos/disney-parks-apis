package com.disney.hkdlcore.domain;

import com.disney.hkdlcore.data.repository.UiConfigRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class UiConfigUseCase_Factory implements e<UiConfigUseCase> {
    private final j<UiConfigRepository> uiConfigRepositoryProvider;

    private UiConfigUseCase_Factory(j<UiConfigRepository> jVar) {
        this.uiConfigRepositoryProvider = jVar;
    }

    public static UiConfigUseCase_Factory create(j<UiConfigRepository> jVar) {
        return new UiConfigUseCase_Factory(jVar);
    }

    public static UiConfigUseCase newInstance(UiConfigRepository uiConfigRepository) {
        return new UiConfigUseCase(uiConfigRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UiConfigUseCase m329get() {
        return newInstance((UiConfigRepository) this.uiConfigRepositoryProvider.get());
    }
}
