package com.disney.wdpro.profile_ui.identity;

import androidx.lifecycle.m0;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.identity.events.IdentityEvent;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.UserMinimumProfile;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u000212J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\u000f\u0010\rJ\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0010\u001a\u00020\tH¦@¢\u0006\u0004\b\u0012\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u001b\u0010\u0017R\"\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0016\u0010'\u001a\u0004\u0018\u00010\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00063À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityInitializationListener;", "identityInitializationListener", "", "initialize", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityInitializationListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "()V", "", "forceRefresh", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getGuest", "serverUpdate", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "getToken", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "launchSecondarySignIn", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchIdentityFlow", "launchProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchReauth", "", "", "getStickyEventListenerIds", "()Ljava/util/Set;", "setStickyEventListenerIds", "(Ljava/util/Set;)V", "stickyEventListenerIds", "isLoggedIn", "()Z", "getGuestSwid", "()Ljava/lang/String;", "guestSwid", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "getUserMinimumProfile", "()Landroidx/lifecycle/m0;", "userMinimumProfile", "IdentityInitializationListener", "IdentityListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface IdentityManager {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityInitializationListener;", "", "onInitialized", "", "success", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface IdentityInitializationListener {
        void onInitialized(boolean success);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityInitializationListener;", "onLogout", "", "onTokenRefreshFailure", "onTokenRefreshSuccess", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface IdentityListener extends IdentityInitializationListener {
        void onLogout();

        void onTokenRefreshFailure();

        void onTokenRefreshSuccess();
    }

    static /* synthetic */ Object getGuest$default(IdentityManager identityManager, boolean z, Continuation continuation, int i, Object obj) throws IdentityException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGuest");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return identityManager.getGuest(z, continuation);
    }

    static /* synthetic */ Object getProfile$default(IdentityManager identityManager, boolean z, Continuation continuation, int i, Object obj) throws IdentityException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProfile");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return identityManager.getProfile(z, continuation);
    }

    static /* synthetic */ Object getToken$default(IdentityManager identityManager, boolean z, Continuation continuation, int i, Object obj) throws IdentityException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getToken");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return identityManager.getToken(z, continuation);
    }

    static /* synthetic */ Object launchIdentityFlow$default(IdentityManager identityManager, NewRelicLogger.EventData eventData, Continuation continuation, int i, Object obj) throws IdentityException {
        NewRelicLogger.EventData eventData2;
        IdentityManager identityManager2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchIdentityFlow");
        }
        if ((i & 1) != 0) {
            identityManager2 = identityManager;
            eventData2 = new NewRelicLogger.EventData(null, null, null, null, null, null, identityManager2, null, null, null, null, false, 4031, null);
        } else {
            eventData2 = eventData;
            identityManager2 = identityManager;
        }
        return identityManager2.launchIdentityFlow(eventData2, continuation);
    }

    static /* synthetic */ Object launchReauth$default(IdentityManager identityManager, NewRelicLogger.EventData eventData, Continuation continuation, int i, Object obj) throws IdentityException {
        NewRelicLogger.EventData eventData2;
        IdentityManager identityManager2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchReauth");
        }
        if ((i & 1) != 0) {
            identityManager2 = identityManager;
            eventData2 = new NewRelicLogger.EventData(null, null, null, null, null, null, identityManager2, null, null, null, null, false, 4031, null);
        } else {
            eventData2 = eventData;
            identityManager2 = identityManager;
        }
        return identityManager2.launchReauth(eventData2, continuation);
    }

    static /* synthetic */ Object launchSecondarySignIn$default(IdentityManager identityManager, NewRelicLogger.EventData eventData, Continuation continuation, int i, Object obj) throws IdentityException {
        NewRelicLogger.EventData eventData2;
        IdentityManager identityManager2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchSecondarySignIn");
        }
        if ((i & 1) != 0) {
            identityManager2 = identityManager;
            eventData2 = new NewRelicLogger.EventData(null, null, null, null, null, null, identityManager2, null, null, null, null, false, 4031, null);
        } else {
            eventData2 = eventData;
            identityManager2 = identityManager;
        }
        return identityManager2.launchSecondarySignIn(eventData2, continuation);
    }

    @Nullable
    Object getGuest(boolean z, @NotNull Continuation<? super IdentityGuest> continuation) throws IdentityException;

    @Nullable
    String getGuestSwid();

    @Nullable
    Object getProfile(boolean z, @NotNull Continuation<? super Profile> continuation) throws IdentityException;

    @NotNull
    Set<String> getStickyEventListenerIds();

    @Nullable
    Object getToken(boolean z, @NotNull Continuation<? super IdentityToken> continuation) throws IdentityException;

    @NotNull
    TrustLevel getTrustLevel();

    @NotNull
    m0<UserMinimumProfile> getUserMinimumProfile();

    @Nullable
    Object initialize(@NotNull IdentityInitializationListener identityInitializationListener, @NotNull Continuation<? super Unit> continuation);

    boolean isLoggedIn();

    @Nullable
    Object launchIdentityFlow(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException;

    @Nullable
    Object launchProfile(@NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException;

    @Nullable
    Object launchReauth(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException;

    @Nullable
    Object launchSecondarySignIn(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException;

    void logout();

    void setStickyEventListenerIds(@NotNull Set<String> set);
}
