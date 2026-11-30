package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;", "", "<init>", "()V", "Loading", "FetchSeatingAreaDetailsSuccess", "FetchSeatingAreaDetailsFail", "CreateDineOrderSuccess", "ServiceError", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$CreateDineOrderSuccess;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$FetchSeatingAreaDetailsFail;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$FetchSeatingAreaDetailsSuccess;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$Loading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$ServiceError;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SeatingAreaState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$CreateDineOrderSuccess;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateDineOrderSuccess extends SeatingAreaState {

        @NotNull
        public static final CreateDineOrderSuccess INSTANCE = new CreateDineOrderSuccess();

        private CreateDineOrderSuccess() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$FetchSeatingAreaDetailsFail;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchSeatingAreaDetailsFail extends SeatingAreaState {

        @NotNull
        public static final FetchSeatingAreaDetailsFail INSTANCE = new FetchSeatingAreaDetailsFail();

        private FetchSeatingAreaDetailsFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$FetchSeatingAreaDetailsSuccess;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchSeatingAreaDetailsSuccess extends SeatingAreaState {

        @NotNull
        public static final FetchSeatingAreaDetailsSuccess INSTANCE = new FetchSeatingAreaDetailsSuccess();

        private FetchSeatingAreaDetailsSuccess() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$Loading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Loading extends SeatingAreaState {

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState$ServiceError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;", PassesResourceConstants.AddGuestsConstants.ERROR_TITLE, "", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ServiceError extends SeatingAreaState {

        @NotNull
        private final String errorMessage;

        @Nullable
        private final String errorTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServiceError(@Nullable String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, "errorMessage");
            this.errorTitle = str;
            this.errorMessage = str2;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Nullable
        public final String getErrorTitle() {
            return this.errorTitle;
        }
    }

    public /* synthetic */ SeatingAreaState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SeatingAreaState() {
    }
}
