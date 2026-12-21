package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate;
import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegateHolder;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeOneTrustProfileSyncDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0017\u001a\u00020\rH\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/AtHomeOneTrustProfileSyncDelegate;", "Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegate;", "coordinator", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "consentTokenStorage", "Lcom/go/disney/disneycruise/util/ConsentTokenStorage;", "delegateHolder", "Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegateHolder;", "<init>", "(Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/util/ConsentTokenStorage;Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegateHolder;)V", "onPreferenceCenterConfirmChoices", "", "onEwcsSdkInitializedWithToken", "", "savePendingConsentChange", "purposeId", "", "consentStatus", "", "isUsUserWithoutConsentToken", "getPendingConsentChanges", "clearPendingConsentChanges", "hasPendingConsentSync", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeOneTrustProfileSyncDelegate implements OneTrustProfileSyncDelegate {
    public static final int $stable = 8;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final ConsentTokenStorage consentTokenStorage;
    private final EwcsIntegrationCoordinator coordinator;
    private final OneTrustProfileSyncDelegateHolder delegateHolder;

    @Inject
    public AtHomeOneTrustProfileSyncDelegate(EwcsIntegrationCoordinator ewcsIntegrationCoordinator, AtHomeConfigPreference atHomeConfigPreference, ConsentTokenStorage consentTokenStorage, OneTrustProfileSyncDelegateHolder oneTrustProfileSyncDelegateHolder) {
        Intrinsics.checkNotNullParameter(ewcsIntegrationCoordinator, "coordinator");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(consentTokenStorage, "consentTokenStorage");
        Intrinsics.checkNotNullParameter(oneTrustProfileSyncDelegateHolder, "delegateHolder");
        this.coordinator = ewcsIntegrationCoordinator;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.consentTokenStorage = consentTokenStorage;
        this.delegateHolder = oneTrustProfileSyncDelegateHolder;
        oneTrustProfileSyncDelegateHolder.setDelegate(this);
    }

    @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
    public void onPreferenceCenterConfirmChoices() {
        if (isUsUserWithoutConsentToken()) {
            this.coordinator.onPreferenceCenterConfirmChoices();
        }
    }

    @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
    public boolean onEwcsSdkInitializedWithToken() {
        return this.coordinator.onEwcsSdkInitializedWithToken();
    }

    @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
    public void savePendingConsentChange(String purposeId, int consentStatus) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        if (isUsUserWithoutConsentToken()) {
            this.atHomeConfigPreference.savePendingConsentChange(purposeId, consentStatus);
        }
    }

    private final boolean isUsUserWithoutConsentToken() {
        return Intrinsics.areEqual(this.atHomeConfigPreference.getCountryCode(), "US") && this.consentTokenStorage.get() == null;
    }

    @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
    public String getPendingConsentChanges() {
        return this.atHomeConfigPreference.getPendingConsentChanges();
    }

    @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
    public void clearPendingConsentChanges() {
        this.atHomeConfigPreference.clearPendingConsentChanges();
    }

    @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
    public boolean hasPendingConsentSync() {
        return this.coordinator.hasPendingConsentSync();
    }
}
