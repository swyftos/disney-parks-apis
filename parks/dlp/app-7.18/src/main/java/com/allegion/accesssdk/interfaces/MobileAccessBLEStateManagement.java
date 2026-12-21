package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.managers.StateManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000bH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0012\u0010\t\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "", "currentState", "Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "getCurrentState", "()Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "isAuthenticated", "", "()Z", "isStateManagerInitialized", "authenticationCleared", "", "authenticationCompleted", "initializationCompleted", "transitionToState", "Lcom/allegion/accesssdk/managers/StateManager$TransitionResult;", "desiredState", "uninitializationCompleted", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface MobileAccessBLEStateManagement {
    void authenticationCleared();

    void authenticationCompleted();

    @NotNull
    MobileAccessBLEState getCurrentState();

    void initializationCompleted();

    boolean isAuthenticated();

    boolean isStateManagerInitialized();

    @NotNull
    StateManager.TransitionResult transitionToState(@NotNull MobileAccessBLEState desiredState);

    void uninitializationCompleted();
}
