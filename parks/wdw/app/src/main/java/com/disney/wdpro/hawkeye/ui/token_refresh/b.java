package com.disney.wdpro.hawkeye.ui.token_refresh;

import com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k;
import com.disney.wdpro.hawkeye.headless.api.c;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements im0.b<HawkeyeTokenRefreshWorker> {
    private final j<c> headlessProvider;
    private final j<k> updateTokenCacheUseCaseProvider;

    public static void a(HawkeyeTokenRefreshWorker hawkeyeTokenRefreshWorker, c cVar) {
        hawkeyeTokenRefreshWorker.headless = cVar;
    }

    public static void b(HawkeyeTokenRefreshWorker hawkeyeTokenRefreshWorker, k kVar) {
        hawkeyeTokenRefreshWorker.updateTokenCacheUseCase = kVar;
    }
}
