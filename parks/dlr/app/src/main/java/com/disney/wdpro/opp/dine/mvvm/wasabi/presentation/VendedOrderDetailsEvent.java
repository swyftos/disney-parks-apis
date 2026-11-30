package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ErrorEncountered", "InlineErrorDisplayed", "QrReady", "CancelTapped", "AutomaticRetryLoading", "AutomaticRetryFailed", "PickupFlowTerminated", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$AutomaticRetryFailed;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$AutomaticRetryLoading;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$CancelTapped;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$ErrorEncountered;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$InlineErrorDisplayed;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$PickupFlowTerminated;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$QrReady;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VendedOrderDetailsEvent {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$AutomaticRetryFailed;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "body", "showCancelButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getBody", "getShowCancelButton", "()Z", "component1", "component2", "component3", "copy", "equals", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AutomaticRetryFailed implements VendedOrderDetailsEvent {
        public static final int $stable = 0;

        @NotNull
        private final String body;
        private final boolean showCancelButton;

        @NotNull
        private final String title;

        public AutomaticRetryFailed(@NotNull String str, @NotNull String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "body");
            this.title = str;
            this.body = str2;
            this.showCancelButton = z;
        }

        public static /* synthetic */ AutomaticRetryFailed copy$default(AutomaticRetryFailed automaticRetryFailed, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = automaticRetryFailed.title;
            }
            if ((i & 2) != 0) {
                str2 = automaticRetryFailed.body;
            }
            if ((i & 4) != 0) {
                z = automaticRetryFailed.showCancelButton;
            }
            return automaticRetryFailed.copy(str, str2, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getShowCancelButton() {
            return this.showCancelButton;
        }

        @NotNull
        public final AutomaticRetryFailed copy(@NotNull String title, @NotNull String body, boolean showCancelButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            return new AutomaticRetryFailed(title, body, showCancelButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutomaticRetryFailed)) {
                return false;
            }
            AutomaticRetryFailed automaticRetryFailed = (AutomaticRetryFailed) other;
            return Intrinsics.areEqual(this.title, automaticRetryFailed.title) && Intrinsics.areEqual(this.body, automaticRetryFailed.body) && this.showCancelButton == automaticRetryFailed.showCancelButton;
        }

        @NotNull
        public final String getBody() {
            return this.body;
        }

        public final boolean getShowCancelButton() {
            return this.showCancelButton;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + Boolean.hashCode(this.showCancelButton);
        }

        @NotNull
        public String toString() {
            return "AutomaticRetryFailed(title=" + this.title + ", body=" + this.body + ", showCancelButton=" + this.showCancelButton + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$AutomaticRetryLoading;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", "<init>", "()V", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AutomaticRetryLoading implements VendedOrderDetailsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final AutomaticRetryLoading INSTANCE = new AutomaticRetryLoading();

        private AutomaticRetryLoading() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof AutomaticRetryLoading);
        }

        public int hashCode() {
            return 562775320;
        }

        @NotNull
        public String toString() {
            return "AutomaticRetryLoading";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$CancelTapped;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", "<init>", "()V", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CancelTapped implements VendedOrderDetailsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final CancelTapped INSTANCE = new CancelTapped();

        private CancelTapped() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof CancelTapped);
        }

        public int hashCode() {
            return 676707245;
        }

        @NotNull
        public String toString() {
            return "CancelTapped";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$ErrorEncountered;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorEncountered implements VendedOrderDetailsEvent {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        public ErrorEncountered(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
        }

        public static /* synthetic */ ErrorEncountered copy$default(ErrorEncountered errorEncountered, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorEncountered.message;
            }
            return errorEncountered.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final ErrorEncountered copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ErrorEncountered(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorEncountered) && Intrinsics.areEqual(this.message, ((ErrorEncountered) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorEncountered(message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$InlineErrorDisplayed;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "body", "showCancelButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getBody", "getShowCancelButton", "()Z", "component1", "component2", "component3", "copy", "equals", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InlineErrorDisplayed implements VendedOrderDetailsEvent {
        public static final int $stable = 0;

        @NotNull
        private final String body;
        private final boolean showCancelButton;

        @NotNull
        private final String title;

        public InlineErrorDisplayed(@NotNull String str, @NotNull String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "body");
            this.title = str;
            this.body = str2;
            this.showCancelButton = z;
        }

        public static /* synthetic */ InlineErrorDisplayed copy$default(InlineErrorDisplayed inlineErrorDisplayed, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = inlineErrorDisplayed.title;
            }
            if ((i & 2) != 0) {
                str2 = inlineErrorDisplayed.body;
            }
            if ((i & 4) != 0) {
                z = inlineErrorDisplayed.showCancelButton;
            }
            return inlineErrorDisplayed.copy(str, str2, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getShowCancelButton() {
            return this.showCancelButton;
        }

        @NotNull
        public final InlineErrorDisplayed copy(@NotNull String title, @NotNull String body, boolean showCancelButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            return new InlineErrorDisplayed(title, body, showCancelButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InlineErrorDisplayed)) {
                return false;
            }
            InlineErrorDisplayed inlineErrorDisplayed = (InlineErrorDisplayed) other;
            return Intrinsics.areEqual(this.title, inlineErrorDisplayed.title) && Intrinsics.areEqual(this.body, inlineErrorDisplayed.body) && this.showCancelButton == inlineErrorDisplayed.showCancelButton;
        }

        @NotNull
        public final String getBody() {
            return this.body;
        }

        public final boolean getShowCancelButton() {
            return this.showCancelButton;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + Boolean.hashCode(this.showCancelButton);
        }

        @NotNull
        public String toString() {
            return "InlineErrorDisplayed(title=" + this.title + ", body=" + this.body + ", showCancelButton=" + this.showCancelButton + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$PickupFlowTerminated;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", WasabiAnalyticsHelper.KEY_ORDER_STATE, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(I)V", "getOrderState", "()I", "component1", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PickupFlowTerminated implements VendedOrderDetailsEvent {
        public static final int $stable = 0;
        private final int orderState;

        public PickupFlowTerminated(int i) {
            this.orderState = i;
        }

        public static /* synthetic */ PickupFlowTerminated copy$default(PickupFlowTerminated pickupFlowTerminated, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pickupFlowTerminated.orderState;
            }
            return pickupFlowTerminated.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getOrderState() {
            return this.orderState;
        }

        @NotNull
        public final PickupFlowTerminated copy(int orderState) {
            return new PickupFlowTerminated(orderState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PickupFlowTerminated) && this.orderState == ((PickupFlowTerminated) other).orderState;
        }

        public final int getOrderState() {
            return this.orderState;
        }

        public int hashCode() {
            return Integer.hashCode(this.orderState);
        }

        @NotNull
        public String toString() {
            return "PickupFlowTerminated(orderState=" + this.orderState + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent$QrReady;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", "<init>", "()V", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QrReady implements VendedOrderDetailsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final QrReady INSTANCE = new QrReady();

        private QrReady() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof QrReady);
        }

        public int hashCode() {
            return -536353381;
        }

        @NotNull
        public String toString() {
            return "QrReady";
        }
    }
}
