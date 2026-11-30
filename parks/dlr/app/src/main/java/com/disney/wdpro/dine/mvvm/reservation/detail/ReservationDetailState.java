package com.disney.wdpro.dine.mvvm.reservation.detail;

import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderRecyclerModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailModelWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0016\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0016\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./¨\u00060"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "", "<init>", "()V", "Initialized", "ExpandedDetails", "CollapsedDetails", "DisplayReservationActionsLoader", "SwapLoaderWithReservationActions", "DisplayCancelConfirmationLoader", "ShowCancelConfirmation", "HideCancelConfirmation", "ExpandAddOnDetails", "CollapseAddOnDetails", "ChangeFragmentTitle", "DisplayGenericPage", "CancelFailure", "EnableAdapterViews", "DisableAdapterViews", "ShowMenuHeader", "LoadFailure", "LoadReservationDetailsFailure", "ShowPlaceOrModifyBanner", "ShowFullScreenLoader", "HideFullScreenLoader", "CheckLocationPermission", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$CancelFailure;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ChangeFragmentTitle;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$CheckLocationPermission;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$CollapseAddOnDetails;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$CollapsedDetails;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$DisableAdapterViews;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$DisplayCancelConfirmationLoader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$DisplayGenericPage;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$DisplayReservationActionsLoader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$EnableAdapterViews;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ExpandAddOnDetails;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ExpandedDetails;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$HideCancelConfirmation;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$HideFullScreenLoader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$Initialized;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$LoadFailure;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$LoadReservationDetailsFailure;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ShowCancelConfirmation;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ShowFullScreenLoader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ShowMenuHeader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ShowPlaceOrModifyBanner;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$SwapLoaderWithReservationActions;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ReservationDetailState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$CancelFailure;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CancelFailure extends ReservationDetailState {

        @NotNull
        public static final CancelFailure INSTANCE = new CancelFailure();

        private CancelFailure() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ChangeFragmentTitle;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ChangeFragmentTitle extends ReservationDetailState {

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeFragmentTitle(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "title");
            this.title = str;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$CheckLocationPermission;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckLocationPermission extends ReservationDetailState {

        @NotNull
        public static final CheckLocationPermission INSTANCE = new CheckLocationPermission();

        private CheckLocationPermission() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$CollapseAddOnDetails;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CollapseAddOnDetails extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CollapseAddOnDetails(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$CollapsedDetails;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "expandableHeaderRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;)V", "getExpandableHeaderRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CollapsedDetails extends ReservationDetailState {

        @NotNull
        private final ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CollapsedDetails(@NotNull ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel) {
            super(null);
            Intrinsics.checkNotNullParameter(expandableHeaderRecyclerModel, "expandableHeaderRecyclerModel");
            this.expandableHeaderRecyclerModel = expandableHeaderRecyclerModel;
        }

        @NotNull
        public final ExpandableHeaderRecyclerModel getExpandableHeaderRecyclerModel() {
            return this.expandableHeaderRecyclerModel;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$DisableAdapterViews;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisableAdapterViews extends ReservationDetailState {

        @NotNull
        public static final DisableAdapterViews INSTANCE = new DisableAdapterViews();

        private DisableAdapterViews() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$DisplayCancelConfirmationLoader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayCancelConfirmationLoader extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayCancelConfirmationLoader(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$DisplayGenericPage;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayGenericPage extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayGenericPage(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$DisplayReservationActionsLoader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayReservationActionsLoader extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayReservationActionsLoader(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$EnableAdapterViews;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnableAdapterViews extends ReservationDetailState {

        @NotNull
        public static final EnableAdapterViews INSTANCE = new EnableAdapterViews();

        private EnableAdapterViews() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ExpandAddOnDetails;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ExpandAddOnDetails extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpandAddOnDetails(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ExpandedDetails;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ExpandedDetails extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpandedDetails(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$HideCancelConfirmation;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideCancelConfirmation extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HideCancelConfirmation(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$HideFullScreenLoader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideFullScreenLoader extends ReservationDetailState {

        @NotNull
        public static final HideFullScreenLoader INSTANCE = new HideFullScreenLoader();

        private HideFullScreenLoader() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$Initialized;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "Lro/x;", "finderItem", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "reservationDetailModelWrapper", "<init>", "(Lro/x;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "Lro/x;", "getFinderItem", "()Lro/x;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends ReservationDetailState {

        @Nullable
        private final x finderItem;

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(@Nullable x xVar, @NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.finderItem = xVar;
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @Nullable
        public final x getFinderItem() {
            return this.finderItem;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$LoadFailure;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadFailure extends ReservationDetailState {

        @NotNull
        public static final LoadFailure INSTANCE = new LoadFailure();

        private LoadFailure() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$LoadReservationDetailsFailure;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadReservationDetailsFailure extends ReservationDetailState {

        @NotNull
        public static final LoadReservationDetailsFailure INSTANCE = new LoadReservationDetailsFailure();

        private LoadReservationDetailsFailure() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ShowCancelConfirmation;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowCancelConfirmation extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowCancelConfirmation(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ShowFullScreenLoader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowFullScreenLoader extends ReservationDetailState {

        @NotNull
        public static final ShowFullScreenLoader INSTANCE = new ShowFullScreenLoader();

        private ShowFullScreenLoader() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ShowMenuHeader;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowMenuHeader extends ReservationDetailState {

        @NotNull
        public static final ShowMenuHeader INSTANCE = new ShowMenuHeader();

        private ShowMenuHeader() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$ShowPlaceOrModifyBanner;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowPlaceOrModifyBanner extends ReservationDetailState {

        @NotNull
        public static final ShowPlaceOrModifyBanner INSTANCE = new ShowPlaceOrModifyBanner();

        private ShowPlaceOrModifyBanner() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$SwapLoaderWithReservationActions;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SwapLoaderWithReservationActions extends ReservationDetailState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SwapLoaderWithReservationActions(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    public /* synthetic */ ReservationDetailState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ReservationDetailState() {
    }
}
