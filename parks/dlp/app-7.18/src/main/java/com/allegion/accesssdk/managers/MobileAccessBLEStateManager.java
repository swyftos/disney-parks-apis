package com.allegion.accesssdk.managers;

import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\t\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/managers/MobileAccessBLEStateManager;", "Lcom/allegion/accesssdk/managers/StateManager;", "Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "initialState", "(Lcom/allegion/accesssdk/enums/MobileAccessBLEState;)V", "isAuthenticated", "", "()Z", "isStateManagerInitialized", "localIsAuthenticated", "localIsInitialized", "authenticationCleared", "", "authenticationCompleted", "initializationCompleted", "uninitializationCompleted", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MobileAccessBLEStateManager extends StateManager<MobileAccessBLEState> implements MobileAccessBLEStateManagement {
    private boolean localIsAuthenticated;
    private boolean localIsInitialized;

    /* JADX WARN: Illegal instructions before constructor call */
    public MobileAccessBLEStateManager() {
        MobileAccessBLEState mobileAccessBLEState = null;
        this(mobileAccessBLEState, 1, mobileAccessBLEState);
    }

    public /* synthetic */ MobileAccessBLEStateManager(MobileAccessBLEState mobileAccessBLEState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MobileAccessBLEState.IDLE : mobileAccessBLEState);
    }

    @Override // com.allegion.accesssdk.managers.StateManager, com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement
    public /* bridge */ /* synthetic */ MobileAccessBLEState getCurrentState() {
        return getCurrentState();
    }

    @Override // com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement
    public /* bridge */ /* synthetic */ StateManager.TransitionResult transitionToState(MobileAccessBLEState mobileAccessBLEState) {
        return transitionToState(mobileAccessBLEState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileAccessBLEStateManager(@NotNull MobileAccessBLEState mobileAccessBLEState) {
        super(mobileAccessBLEState);
        Intrinsics.checkNotNullParameter(mobileAccessBLEState, "initialState");
        MobileAccessBLEState mobileAccessBLEState2 = MobileAccessBLEState.AUTHENTICATING;
        MobileAccessBLEState mobileAccessBLEState3 = MobileAccessBLEState.IDLE;
        super.addTransition(mobileAccessBLEState2, CollectionsKt.listOf(mobileAccessBLEState3));
        MobileAccessBLEState mobileAccessBLEState4 = MobileAccessBLEState.UPDATING_CONNECTED_ACCOUNT_ACCESS_TOKEN;
        super.addTransition(mobileAccessBLEState4, CollectionsKt.listOf(mobileAccessBLEState3));
        MobileAccessBLEState mobileAccessBLEState5 = MobileAccessBLEState.RETRIEVING_ACCESS_RIGHTS;
        super.addTransition(mobileAccessBLEState5, CollectionsKt.listOf(mobileAccessBLEState3));
        MobileAccessBLEState mobileAccessBLEState6 = MobileAccessBLEState.SEARCHING_FOR_DEVICES;
        super.addTransition(mobileAccessBLEState6, CollectionsKt.listOf(mobileAccessBLEState3));
        MobileAccessBLEState mobileAccessBLEState7 = MobileAccessBLEState.CONNECTING_DEVICE;
        super.addTransition(mobileAccessBLEState7, CollectionsKt.listOf(mobileAccessBLEState3));
        MobileAccessBLEState mobileAccessBLEState8 = MobileAccessBLEState.RETRIEVING_ACCESS_PAYLOADS;
        super.addTransition(mobileAccessBLEState8, CollectionsKt.listOf(mobileAccessBLEState3));
        MobileAccessBLEState mobileAccessBLEState9 = MobileAccessBLEState.SENDING_DEVICE_PAYLOAD;
        super.addTransition(mobileAccessBLEState9, CollectionsKt.listOf(mobileAccessBLEState3));
        MobileAccessBLEState mobileAccessBLEState10 = MobileAccessBLEState.INITIALIZING;
        super.addTransition(mobileAccessBLEState10, CollectionsKt.listOf(mobileAccessBLEState3));
        MobileAccessBLEState mobileAccessBLEState11 = MobileAccessBLEState.UNINITIALIZING;
        super.addTransition(mobileAccessBLEState11, CollectionsKt.listOf(mobileAccessBLEState3));
        super.addTransition(mobileAccessBLEState3, CollectionsKt.listOf(new MobileAccessBLEState[]{mobileAccessBLEState2, mobileAccessBLEState10, mobileAccessBLEState4, mobileAccessBLEState5, mobileAccessBLEState6, mobileAccessBLEState7, mobileAccessBLEState8, mobileAccessBLEState9, mobileAccessBLEState11}));
    }

    @Override // com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement
    /* JADX INFO: renamed from: isAuthenticated, reason: from getter */
    public boolean getLocalIsAuthenticated() {
        return this.localIsAuthenticated;
    }

    @Override // com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement
    /* JADX INFO: renamed from: isStateManagerInitialized, reason: from getter */
    public boolean getLocalIsInitialized() {
        return this.localIsInitialized;
    }

    @Override // com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement
    public void authenticationCompleted() {
        this.localIsAuthenticated = true;
    }

    @Override // com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement
    public void authenticationCleared() {
        this.localIsAuthenticated = false;
    }

    @Override // com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement
    public void initializationCompleted() {
        this.localIsInitialized = true;
    }

    @Override // com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement
    public void uninitializationCompleted() {
        this.localIsInitialized = false;
    }
}
