package com.go.disney.disneycruise.onboard.folio.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioDownloadState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState;", "", "<init>", "()V", "GuestFolioDownloadSuccess", "GuestFolioDownloadError", "GuestFolioDownloadHasCache", "GuestFolioDownloadLoading", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState$GuestFolioDownloadError;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState$GuestFolioDownloadHasCache;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState$GuestFolioDownloadLoading;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState$GuestFolioDownloadSuccess;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class FolioDownloadState {
    public /* synthetic */ FolioDownloadState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: FolioDownloadState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState$GuestFolioDownloadSuccess;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState;", "<init>", "()V", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class GuestFolioDownloadSuccess extends FolioDownloadState {
        public static final GuestFolioDownloadSuccess INSTANCE = new GuestFolioDownloadSuccess();

        private GuestFolioDownloadSuccess() {
            super(null);
        }
    }

    private FolioDownloadState() {
    }

    /* JADX INFO: compiled from: FolioDownloadState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState$GuestFolioDownloadError;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState;", AnalyticsConstants.WEB_FLOW_ERROR, "", "isServiceError", "", "<init>", "(Ljava/lang/String;Z)V", "getError", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class GuestFolioDownloadError extends FolioDownloadState {
        private final String error;
        private final boolean isServiceError;

        /* JADX WARN: Illegal instructions before constructor call */
        public GuestFolioDownloadError() {
            String str = null;
            this(str, false, 3, str);
        }

        public static /* synthetic */ GuestFolioDownloadError copy$default(GuestFolioDownloadError guestFolioDownloadError, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestFolioDownloadError.error;
            }
            if ((i & 2) != 0) {
                z = guestFolioDownloadError.isServiceError;
            }
            return guestFolioDownloadError.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsServiceError() {
            return this.isServiceError;
        }

        public final GuestFolioDownloadError copy(String error, boolean isServiceError) {
            return new GuestFolioDownloadError(error, isServiceError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestFolioDownloadError)) {
                return false;
            }
            GuestFolioDownloadError guestFolioDownloadError = (GuestFolioDownloadError) other;
            return Intrinsics.areEqual(this.error, guestFolioDownloadError.error) && this.isServiceError == guestFolioDownloadError.isServiceError;
        }

        public int hashCode() {
            String str = this.error;
            return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isServiceError);
        }

        public String toString() {
            return "GuestFolioDownloadError(error=" + this.error + ", isServiceError=" + this.isServiceError + ")";
        }

        public GuestFolioDownloadError(String str, boolean z) {
            super(null);
            this.error = str;
            this.isServiceError = z;
        }

        public /* synthetic */ GuestFolioDownloadError(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? true : z);
        }

        public final String getError() {
            return this.error;
        }

        public final boolean isServiceError() {
            return this.isServiceError;
        }
    }

    /* JADX INFO: compiled from: FolioDownloadState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState$GuestFolioDownloadHasCache;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState;", "<init>", "()V", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class GuestFolioDownloadHasCache extends FolioDownloadState {
        public static final GuestFolioDownloadHasCache INSTANCE = new GuestFolioDownloadHasCache();

        private GuestFolioDownloadHasCache() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FolioDownloadState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState$GuestFolioDownloadLoading;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState;", "<init>", "()V", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class GuestFolioDownloadLoading extends FolioDownloadState {
        public static final GuestFolioDownloadLoading INSTANCE = new GuestFolioDownloadLoading();

        private GuestFolioDownloadLoading() {
            super(null);
        }
    }
}
