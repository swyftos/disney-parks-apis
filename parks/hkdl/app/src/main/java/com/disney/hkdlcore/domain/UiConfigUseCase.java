package com.disney.hkdlcore.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.data.repository.UiConfigRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/hkdlcore/domain/UiConfigUseCase;", C4Constants.LogDomain.DEFAULT, "uiConfigRepository", "Lcom/disney/hkdlcore/data/repository/UiConfigRepository;", "<init>", "(Lcom/disney/hkdlcore/data/repository/UiConfigRepository;)V", "getUiConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class UiConfigUseCase {
    public static final int $stable = 8;
    private final UiConfigRepository uiConfigRepository;

    @Inject
    public UiConfigUseCase(UiConfigRepository uiConfigRepository) {
        Intrinsics.checkNotNullParameter(uiConfigRepository, "uiConfigRepository");
        this.uiConfigRepository = uiConfigRepository;
    }

    public final OnePlatformUiConfig getUiConfig() {
        return this.uiConfigRepository.getLocalUiConfig();
    }
}
