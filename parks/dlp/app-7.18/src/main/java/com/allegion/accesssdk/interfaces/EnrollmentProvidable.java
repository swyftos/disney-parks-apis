package com.allegion.accesssdk.interfaces;

import com.allegion.accesshub.models.CreateAccountMAHResponse;
import com.allegion.accesshub.models.RegisterDeviceMAHResponse;
import com.allegion.accesshub.models.RegisterDeviceMAHWebRequest;
import com.allegion.accesshub.models.RetrieveConnectedAccountMAHResponse;
import com.allegion.accesssdk.models.requests.CreateConnectedAccountRequest;
import com.allegion.accesssdk.models.requests.RetrieveConnectAccountRequest;
import com.allegion.accesssdk.models.responses.CreateConnectedAccountResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/allegion/accesssdk/interfaces/EnrollmentProvidable;", "", "createAccount", "Lcom/allegion/accesshub/models/CreateAccountMAHResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createConnectedAccount", "Lcom/allegion/accesssdk/models/responses/CreateConnectedAccountResponse;", "request", "Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;", "(Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDevice", "Lcom/allegion/accesshub/models/RegisterDeviceMAHResponse;", "registerDeviceRequest", "Lcom/allegion/accesshub/models/RegisterDeviceMAHWebRequest;", "(Lcom/allegion/accesshub/models/RegisterDeviceMAHWebRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveConnectedAccount", "Lcom/allegion/accesshub/models/RetrieveConnectedAccountMAHResponse;", "retrieveConnectAccountRequest", "Lcom/allegion/accesssdk/models/requests/RetrieveConnectAccountRequest;", "(Lcom/allegion/accesssdk/models/requests/RetrieveConnectAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface EnrollmentProvidable {
    @Nullable
    Object createAccount(@NotNull Continuation<? super CreateAccountMAHResponse> continuation);

    @Nullable
    Object createConnectedAccount(@NotNull CreateConnectedAccountRequest createConnectedAccountRequest, @NotNull Continuation<? super CreateConnectedAccountResponse> continuation);

    @Nullable
    Object registerDevice(@NotNull RegisterDeviceMAHWebRequest registerDeviceMAHWebRequest, @NotNull Continuation<? super RegisterDeviceMAHResponse> continuation);

    @Nullable
    Object retrieveConnectedAccount(@NotNull RetrieveConnectAccountRequest retrieveConnectAccountRequest, @NotNull Continuation<? super RetrieveConnectedAccountMAHResponse> continuation);
}
