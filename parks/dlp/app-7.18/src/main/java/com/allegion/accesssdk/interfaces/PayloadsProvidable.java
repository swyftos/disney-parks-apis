package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.models.Payload;
import com.allegion.accesssdk.models.requests.PayloadsProvidableRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/allegion/accesssdk/interfaces/PayloadsProvidable;", "", "retrievePayloads", "", "Lcom/allegion/accesssdk/models/Payload;", "request", "Lcom/allegion/accesssdk/models/requests/PayloadsProvidableRequest;", "accountID", "Ljava/util/UUID;", "(Lcom/allegion/accesssdk/models/requests/PayloadsProvidableRequest;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface PayloadsProvidable {
    @Nullable
    Object retrievePayloads(@NotNull PayloadsProvidableRequest payloadsProvidableRequest, @NotNull UUID uuid, @NotNull Continuation<? super Payload[]> continuation);
}
