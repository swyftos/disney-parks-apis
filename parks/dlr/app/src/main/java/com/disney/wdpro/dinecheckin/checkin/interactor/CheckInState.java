package com.disney.wdpro.dinecheckin.checkin.interactor;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.service.model.dining.DiningItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "", "<init>", "()V", "UpdateCheckInStatus", "HideCheckInStatus", "DisplayErrorBanner", "CheckInUnavailable", "CheckInRetryExceed", "NotAllowedDialog", "LocationPermissionPrompt", "CheckInReservation", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$CheckInReservation;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$CheckInRetryExceed;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$CheckInUnavailable;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$DisplayErrorBanner;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$HideCheckInStatus;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$LocationPermissionPrompt;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$NotAllowedDialog;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$UpdateCheckInStatus;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CheckInState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$CheckInReservation;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckInReservation extends CheckInState {
        public static final int $stable = 0;

        @NotNull
        public static final CheckInReservation INSTANCE = new CheckInReservation();

        private CheckInReservation() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$CheckInRetryExceed;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckInRetryExceed extends CheckInState {
        public static final int $stable = 0;

        @NotNull
        public static final CheckInRetryExceed INSTANCE = new CheckInRetryExceed();

        private CheckInRetryExceed() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$CheckInUnavailable;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "checkInModel", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;)V", "getCheckInModel", "()Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckInUnavailable extends CheckInState {
        public static final int $stable = 0;

        @NotNull
        private final ReservationDetailCheckInSectionDelegateAdapter.Model checkInModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInUnavailable(@NotNull ReservationDetailCheckInSectionDelegateAdapter.Model model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "checkInModel");
            this.checkInModel = model;
        }

        @NotNull
        public final ReservationDetailCheckInSectionDelegateAdapter.Model getCheckInModel() {
            return this.checkInModel;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$DisplayErrorBanner;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayErrorBanner extends CheckInState {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayErrorBanner(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "message");
            this.title = str;
            this.message = str2;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$HideCheckInStatus;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideCheckInStatus extends CheckInState {
        public static final int $stable = 0;

        @NotNull
        public static final HideCheckInStatus INSTANCE = new HideCheckInStatus();

        private HideCheckInStatus() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$LocationPermissionPrompt;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "subTitle", "headerTitle", "<init>", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDiningItem", "()Lcom/disney/wdpro/service/model/dining/DiningItem;", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getHeaderTitle", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LocationPermissionPrompt extends CheckInState {
        public static final int $stable = 8;

        @NotNull
        private final DiningItem diningItem;

        @NotNull
        private final String headerTitle;

        @NotNull
        private final String subTitle;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocationPermissionPrompt(@NotNull DiningItem diningItem, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(diningItem, "diningItem");
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "subTitle");
            Intrinsics.checkNotNullParameter(str3, "headerTitle");
            this.diningItem = diningItem;
            this.title = str;
            this.subTitle = str2;
            this.headerTitle = str3;
        }

        @NotNull
        public final DiningItem getDiningItem() {
            return this.diningItem;
        }

        @NotNull
        public final String getHeaderTitle() {
            return this.headerTitle;
        }

        @NotNull
        public final String getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$NotAllowedDialog;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotAllowedDialog extends CheckInState {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotAllowedDialog(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "message");
            this.title = str;
            this.message = str2;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$UpdateCheckInStatus;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "model", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "session", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", EventConstantsKt.CHECK_IN_STATUS, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;)V", "getModel", "()Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "getSession", "()Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "getStatus", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateCheckInStatus extends CheckInState {
        public static final int $stable = 8;

        @Nullable
        private final ReservationDetailCheckInSectionDelegateAdapter.Model model;

        @Nullable
        private final CheckInSession session;

        @Nullable
        private final CheckInStatusResponse status;

        public UpdateCheckInStatus(@Nullable ReservationDetailCheckInSectionDelegateAdapter.Model model, @Nullable CheckInSession checkInSession, @Nullable CheckInStatusResponse checkInStatusResponse) {
            super(null);
            this.model = model;
            this.session = checkInSession;
            this.status = checkInStatusResponse;
        }

        @Nullable
        public final ReservationDetailCheckInSectionDelegateAdapter.Model getModel() {
            return this.model;
        }

        @Nullable
        public final CheckInSession getSession() {
            return this.session;
        }

        @Nullable
        public final CheckInStatusResponse getStatus() {
            return this.status;
        }

        public /* synthetic */ UpdateCheckInStatus(ReservationDetailCheckInSectionDelegateAdapter.Model model, CheckInSession checkInSession, CheckInStatusResponse checkInStatusResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(model, (i & 2) != 0 ? null : checkInSession, checkInStatusResponse);
        }
    }

    public /* synthetic */ CheckInState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CheckInState() {
    }
}
