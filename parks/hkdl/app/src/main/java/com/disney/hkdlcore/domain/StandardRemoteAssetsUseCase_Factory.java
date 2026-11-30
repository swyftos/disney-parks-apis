package com.disney.hkdlcore.domain;

import com.disney.hkdlcore.data.repository.StandardRemoteAssetsRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class StandardRemoteAssetsUseCase_Factory implements e<StandardRemoteAssetsUseCase> {
    private final j<StandardRemoteAssetsRepository> standardRemoteAssetsRepositoryProvider;

    private StandardRemoteAssetsUseCase_Factory(j<StandardRemoteAssetsRepository> jVar) {
        this.standardRemoteAssetsRepositoryProvider = jVar;
    }

    public static StandardRemoteAssetsUseCase_Factory create(j<StandardRemoteAssetsRepository> jVar) {
        return new StandardRemoteAssetsUseCase_Factory(jVar);
    }

    public static StandardRemoteAssetsUseCase newInstance(StandardRemoteAssetsRepository standardRemoteAssetsRepository) {
        return new StandardRemoteAssetsUseCase(standardRemoteAssetsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StandardRemoteAssetsUseCase m326get() {
        return newInstance((StandardRemoteAssetsRepository) this.standardRemoteAssetsRepositoryProvider.get());
    }
}
