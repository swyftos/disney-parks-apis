package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.mblecore.api.model.VmmsTokenListResponse;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VmmsTokenApiInvoker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mblecore/api/VmmsTokenApiInvoker;", "", "<init>", "()V", "retryCount", "", "isMaxRetryCountReached", "", "fetchTokens", "Lcom/disney/wdpro/mblecore/api/model/VmmsTokenListResponse;", "apiClient", "Lcom/disney/wdpro/mblecore/api/VmmsApiClient;", "swid", "", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VmmsTokenApiInvoker {
    private static final int MAX_RETRY_COUNT = 1;
    private int retryCount = 0;

    private final boolean isMaxRetryCountReached() {
        return this.retryCount >= MAX_RETRY_COUNT;
    }

    public final VmmsTokenListResponse fetchTokens(VmmsApiClient apiClient, String swid) throws Exception {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(swid, "swid");
        try {
            return apiClient.getTokens(swid);
        } catch (Exception e) {
            if (!((e instanceof IOException) | (e instanceof UnSuccessStatusException)) || isMaxRetryCountReached()) {
                throw e;
            }
            this.retryCount++;
            return fetchTokens(apiClient, swid);
        }
    }
}
