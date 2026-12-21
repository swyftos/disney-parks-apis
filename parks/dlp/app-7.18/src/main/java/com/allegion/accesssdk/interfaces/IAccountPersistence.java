package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.models.ConnectedAccount;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH&J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000bH&¨\u0006\u0016"}, d2 = {"Lcom/allegion/accesssdk/interfaces/IAccountPersistence;", "", "clear", "", "readAccountFromPersistentStorage", "readConnectedAccountsFromPersistentStorage", "removeAccount", "removeConnectedAccount", "retrieveAccount", "Lcom/allegion/accesssdk/models/Account;", "retrieveConnectedAccount", "Lcom/allegion/accesssdk/models/ConnectedAccount;", "connectedAccountIdentifier", "Ljava/util/UUID;", "retrieveConnectedAccounts", "", "()[Lcom/allegion/accesssdk/models/ConnectedAccount;", "storeAccount", "", AnalyticsConstants.ACCOUNT_CATEGORY, "storeConnectedAccount", "connectedAccount", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IAccountPersistence {
    void clear();

    void readAccountFromPersistentStorage();

    void readConnectedAccountsFromPersistentStorage();

    void removeAccount();

    void removeConnectedAccount();

    @NotNull
    Account retrieveAccount();

    @Nullable
    ConnectedAccount retrieveConnectedAccount(@NotNull UUID connectedAccountIdentifier);

    @NotNull
    ConnectedAccount[] retrieveConnectedAccounts();

    boolean storeAccount(@NotNull Account account);

    boolean storeConnectedAccount(@NotNull ConnectedAccount connectedAccount);
}
