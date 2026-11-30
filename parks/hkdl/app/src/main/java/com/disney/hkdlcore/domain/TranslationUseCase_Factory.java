package com.disney.hkdlcore.domain;

import com.disney.hkdlcore.data.repository.DataFileRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class TranslationUseCase_Factory implements e<TranslationUseCase> {
    private final j<DataFileRepository> dataFileRepositoryProvider;

    private TranslationUseCase_Factory(j<DataFileRepository> jVar) {
        this.dataFileRepositoryProvider = jVar;
    }

    public static TranslationUseCase_Factory create(j<DataFileRepository> jVar) {
        return new TranslationUseCase_Factory(jVar);
    }

    public static TranslationUseCase newInstance(DataFileRepository dataFileRepository) {
        return new TranslationUseCase(dataFileRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TranslationUseCase m328get() {
        return newInstance((DataFileRepository) this.dataFileRepositoryProvider.get());
    }
}
