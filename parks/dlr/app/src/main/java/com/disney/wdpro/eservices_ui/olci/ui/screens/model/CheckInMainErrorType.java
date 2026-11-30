package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "", "<init>", "()V", "NetworkConnectionError", "RoomCheckTravelPlanError", "StaticContentError", "CheckInError", "IncompleteCheckInInfoError", "SubmitCheckInInfoError", "WrongGuestError", "DpayError", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$CheckInError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$DpayError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$IncompleteCheckInInfoError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$NetworkConnectionError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$RoomCheckTravelPlanError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$StaticContentError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$SubmitCheckInInfoError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$WrongGuestError;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CheckInMainErrorType {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$CheckInError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckInError extends CheckInMainErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final CheckInError INSTANCE = new CheckInError();

        private CheckInError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$DpayError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DpayError extends CheckInMainErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final DpayError INSTANCE = new DpayError();

        private DpayError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$IncompleteCheckInInfoError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IncompleteCheckInInfoError extends CheckInMainErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final IncompleteCheckInInfoError INSTANCE = new IncompleteCheckInInfoError();

        private IncompleteCheckInInfoError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$NetworkConnectionError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NetworkConnectionError extends CheckInMainErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final NetworkConnectionError INSTANCE = new NetworkConnectionError();

        private NetworkConnectionError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$RoomCheckTravelPlanError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RoomCheckTravelPlanError extends CheckInMainErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final RoomCheckTravelPlanError INSTANCE = new RoomCheckTravelPlanError();

        private RoomCheckTravelPlanError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$StaticContentError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StaticContentError extends CheckInMainErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final StaticContentError INSTANCE = new StaticContentError();

        private StaticContentError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$SubmitCheckInInfoError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SubmitCheckInInfoError extends CheckInMainErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final SubmitCheckInInfoError INSTANCE = new SubmitCheckInInfoError();

        private SubmitCheckInInfoError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType$WrongGuestError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WrongGuestError extends CheckInMainErrorType {
        public static final int $stable = 0;

        @NotNull
        public static final WrongGuestError INSTANCE = new WrongGuestError();

        private WrongGuestError() {
            super(null);
        }
    }

    public /* synthetic */ CheckInMainErrorType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CheckInMainErrorType() {
    }
}
