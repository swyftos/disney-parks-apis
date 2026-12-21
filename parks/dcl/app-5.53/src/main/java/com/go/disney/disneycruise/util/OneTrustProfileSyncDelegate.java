package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneTrustProfileSyncDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000eJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\n\u0010\u000b\u001a\u0004\u0018\u00010\bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegate;", "", "onPreferenceCenterConfirmChoices", "", "onEwcsSdkInitializedWithToken", "", "savePendingConsentChange", "purposeId", "", "consentStatus", "", "getPendingConsentChanges", "clearPendingConsentChanges", "hasPendingConsentSync", "NoOp", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface OneTrustProfileSyncDelegate {
    void clearPendingConsentChanges();

    String getPendingConsentChanges();

    boolean hasPendingConsentSync();

    boolean onEwcsSdkInitializedWithToken();

    void onPreferenceCenterConfirmChoices();

    void savePendingConsentChange(String purposeId, int consentStatus);

    /* JADX INFO: compiled from: OneTrustProfileSyncDelegate.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegate$NoOp;", "Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegate;", "<init>", "()V", "onPreferenceCenterConfirmChoices", "", "onEwcsSdkInitializedWithToken", "", "savePendingConsentChange", "purposeId", "", "consentStatus", "", "getPendingConsentChanges", "clearPendingConsentChanges", "hasPendingConsentSync", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class NoOp implements OneTrustProfileSyncDelegate {
        public static final NoOp INSTANCE = new NoOp();

        @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
        public void clearPendingConsentChanges() {
        }

        @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
        public String getPendingConsentChanges() {
            return null;
        }

        @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
        public boolean hasPendingConsentSync() {
            return false;
        }

        @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
        public boolean onEwcsSdkInitializedWithToken() {
            return false;
        }

        @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
        public void onPreferenceCenterConfirmChoices() {
        }

        @Override // com.go.disney.disneycruise.util.OneTrustProfileSyncDelegate
        public void savePendingConsentChange(String purposeId, int consentStatus) {
            Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        }

        private NoOp() {
        }
    }
}
