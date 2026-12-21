package com.allegion.accesssdk.delegates;

import com.allegion.accesshub.models.RetrieveConnectedAccountMAHResponse;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/allegion/accesssdk/delegates/RetrieveConnectedAccountDelegate;", "", "retrieveConnectedAccount", "", "succeeded", "Lcom/allegion/accesshub/models/RetrieveConnectedAccountMAHResponse;", "failed", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface RetrieveConnectedAccountDelegate {
    void retrieveConnectedAccount(@NotNull RetrieveConnectedAccountMAHResponse succeeded);

    void retrieveConnectedAccount(@NotNull MobileAccessException failed);
}
