package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.httpclient.g;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u0004\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\t*\u00020\u00012\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u0014H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0014H&¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H&¢\u0006\u0004\b*\u0010\u0012J\u000f\u0010+\u001a\u00020&H&¢\u0006\u0004\b+\u0010,ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "user", "", "storeUserData", "(Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;)V", "getUserData", "()Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "T", "compactProfile", "storeCompactProfile", "(Ljava/lang/Object;)V", "Ljava/lang/Class;", "type", "getCompactProfile", "(Ljava/lang/Class;)Ljava/lang/Object;", "deleteCompactProfile", "()V", "deleteUserData", "", "appName", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "data", "storeApplicationData", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;)V", "getApplicationData", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "deleteApplicationData", "(Ljava/lang/String;)V", CreditCardViewModel.CLIENT_ID, "Lcom/disney/wdpro/httpclient/authentication/PublicToken;", CreditCardViewModel.SESSION_TOKEN, "storePublicToken", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/authentication/PublicToken;)V", "getPublicToken", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/PublicToken;", "deletePublicToken", "Lcom/disney/wdpro/httpclient/g;", "sessionEvent", "setSessionEvent", "(Lcom/disney/wdpro/httpclient/g;)V", "resetSessionEvent", "getSessionEvent", "()Lcom/disney/wdpro/httpclient/g;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UserDataStorage {
    void deleteApplicationData(@NotNull String appName);

    void deleteCompactProfile();

    void deletePublicToken(@NotNull String clientId);

    void deleteUserData();

    @Nullable
    DisneyApplications getApplicationData(@NotNull String appName);

    @Nullable
    <T> T getCompactProfile(@NotNull Class<?> type);

    @Nullable
    PublicToken getPublicToken(@NotNull String clientId);

    @NotNull
    g getSessionEvent();

    @Nullable
    DisneyUser getUserData();

    void resetSessionEvent();

    void setSessionEvent(@NotNull g sessionEvent);

    void storeApplicationData(@NotNull String appName, @NotNull DisneyApplications data);

    <T> void storeCompactProfile(@NotNull T compactProfile);

    void storePublicToken(@NotNull String clientId, @NotNull PublicToken token);

    void storeUserData(@NotNull DisneyUser user);
}
