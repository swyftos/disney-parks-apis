package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.delegates.CreateConnectedAccountDelegate;
import com.allegion.accesssdk.delegates.RetrieveConnectedAccountDelegate;
import com.allegion.accesssdk.models.requests.CreateConnectedAccountRequest;
import com.allegion.accesssdk.models.requests.EnrollmentRequest;
import com.allegion.accesssdk.models.requests.RetrieveConnectAccountRequest;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000fH&¨\u0006\u0010"}, d2 = {"Lcom/allegion/accesssdk/interfaces/EnrollmentManagement;", "", "createConnectedAccount", "", "createConnectedAccountRequest", "Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;", "completion", "Lcom/allegion/accesssdk/delegates/CreateConnectedAccountDelegate;", "enrollDevice", "request", "Lcom/allegion/accesssdk/models/requests/EnrollmentRequest;", "Lcom/allegion/accesssdk/interfaces/EnrollDeviceDelegate;", "retrieveConnectedAccount", "retrieveConnectAccountRequest", "Lcom/allegion/accesssdk/models/requests/RetrieveConnectAccountRequest;", "Lcom/allegion/accesssdk/delegates/RetrieveConnectedAccountDelegate;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface EnrollmentManagement {
    void createConnectedAccount(@NotNull CreateConnectedAccountRequest createConnectedAccountRequest, @NotNull CreateConnectedAccountDelegate completion);

    void enrollDevice(@NotNull EnrollmentRequest request, @NotNull EnrollDeviceDelegate completion);

    void retrieveConnectedAccount(@NotNull RetrieveConnectAccountRequest retrieveConnectAccountRequest, @NotNull RetrieveConnectedAccountDelegate completion);
}
