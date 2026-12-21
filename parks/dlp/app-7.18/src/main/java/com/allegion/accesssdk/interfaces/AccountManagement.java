package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.models.ConnectedAccount;
import com.allegion.accesssdk.models.EnrollmentResult;
import com.allegion.accesssdk.models.PlenaryCredentials;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000fH&J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0007H&J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/allegion/accesssdk/interfaces/AccountManagement;", "", "isConnectedAccountSelected", "", "()Z", "isEnrolled", "selectedConnectedAccount", "Lcom/allegion/accesssdk/models/ConnectedAccount;", "getSelectedConnectedAccount", "()Lcom/allegion/accesssdk/models/ConnectedAccount;", "clearSelectedAccount", "", "confirmEnrollment", "findConnectedAccount", "integrationId", "Ljava/util/UUID;", "assignmentIdentity", "", "retrieveAccount", "Lcom/allegion/accesssdk/models/Account;", "retrievePlenaryCredentials", "Lcom/allegion/accesssdk/models/PlenaryCredentials;", "selectConnectedAccount", "connectedAccountIdentifier", "storeConnectedAccount", "connectedAccount", "storeEnrollmentResult", "enrollmentResult", "Lcom/allegion/accesssdk/models/EnrollmentResult;", "updateAccessToken", "accessToken", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AccountManagement {
    void clearSelectedAccount();

    boolean confirmEnrollment();

    @NotNull
    ConnectedAccount findConnectedAccount(@NotNull UUID integrationId, @NotNull String assignmentIdentity);

    @Nullable
    ConnectedAccount getSelectedConnectedAccount();

    boolean isConnectedAccountSelected();

    boolean isEnrolled();

    @NotNull
    Account retrieveAccount();

    @NotNull
    PlenaryCredentials retrievePlenaryCredentials();

    void selectConnectedAccount(@NotNull UUID connectedAccountIdentifier);

    void storeConnectedAccount(@NotNull ConnectedAccount connectedAccount);

    void storeEnrollmentResult(@NotNull EnrollmentResult enrollmentResult);

    void updateAccessToken(@NotNull String accessToken);
}
