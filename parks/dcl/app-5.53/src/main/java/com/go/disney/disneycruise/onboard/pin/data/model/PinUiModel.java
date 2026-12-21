package com.go.disney.disneycruise.onboard.pin.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PinUiModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/model/PinUiModel;", "", "<init>", "()V", "ShowPinCreation", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "Lcom/go/disney/disneycruise/onboard/pin/data/model/PinUiModel$Error;", "Lcom/go/disney/disneycruise/onboard/pin/data/model/PinUiModel$ShowPinCreation;", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class PinUiModel {
    public /* synthetic */ PinUiModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: PinUiModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/model/PinUiModel$ShowPinCreation;", "Lcom/go/disney/disneycruise/onboard/pin/data/model/PinUiModel;", "launch", "", "<init>", "(Z)V", "getLaunch", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class ShowPinCreation extends PinUiModel {
        private final boolean launch;

        public ShowPinCreation() {
            this(false, 1, null);
        }

        public static /* synthetic */ ShowPinCreation copy$default(ShowPinCreation showPinCreation, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = showPinCreation.launch;
            }
            return showPinCreation.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLaunch() {
            return this.launch;
        }

        public final ShowPinCreation copy(boolean launch) {
            return new ShowPinCreation(launch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowPinCreation) && this.launch == ((ShowPinCreation) other).launch;
        }

        public int hashCode() {
            return Boolean.hashCode(this.launch);
        }

        public String toString() {
            return "ShowPinCreation(launch=" + this.launch + ")";
        }

        public ShowPinCreation(boolean z) {
            super(null);
            this.launch = z;
        }

        public /* synthetic */ ShowPinCreation(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z);
        }

        public final boolean getLaunch() {
            return this.launch;
        }
    }

    private PinUiModel() {
    }

    /* JADX INFO: compiled from: PinUiModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/model/PinUiModel$Error;", "Lcom/go/disney/disneycruise/onboard/pin/data/model/PinUiModel;", "title", "", "message", "<init>", "(II)V", "getTitle", "()I", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Error extends PinUiModel {
        private final int message;
        private final int title;

        public static /* synthetic */ Error copy$default(Error error, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = error.title;
            }
            if ((i3 & 2) != 0) {
                i2 = error.message;
            }
            return error.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMessage() {
            return this.message;
        }

        public final Error copy(int title, int message) {
            return new Error(title, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.title == error.title && this.message == error.message;
        }

        public int hashCode() {
            return (Integer.hashCode(this.title) * 31) + Integer.hashCode(this.message);
        }

        public String toString() {
            return "Error(title=" + this.title + ", message=" + this.message + ")";
        }

        public Error(int i, int i2) {
            super(null);
            this.title = i;
            this.message = i2;
        }

        public final int getMessage() {
            return this.message;
        }

        public final int getTitle() {
            return this.title;
        }
    }
}
