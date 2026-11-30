package com.disney.wdpro.dine.service.manager.order.booking;

import com.disney.wdpro.dine.model.DineConflictReservationItem;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.service.model.dining.DiningOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "", "<init>", "()V", "Success", "Continue", "ConflictReservation", "FetchProfileFail", "AgeVerificationFail", "FetchMealPeriodFail", "CheckConflictFail", "CreateOrderFail", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$AgeVerificationFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$CheckConflictFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$ConflictReservation;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Continue;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$CreateOrderFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$FetchMealPeriodFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$FetchProfileFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Success;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BookingReservationStatus {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$AgeVerificationFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AgeVerificationFail extends BookingReservationStatus {

        @NotNull
        public static final AgeVerificationFail INSTANCE = new AgeVerificationFail();

        private AgeVerificationFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$CheckConflictFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckConflictFail extends BookingReservationStatus {

        @NotNull
        public static final CheckConflictFail INSTANCE = new CheckConflictFail();

        private CheckConflictFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$ConflictReservation;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "createDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "selectedMealType", "", "dineConflictReservationItem", "Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "<init>", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineConflictReservationItem;)V", "getCreateDineOrderModel", "()Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "getSelectedMealType", "()Ljava/lang/String;", "getDineConflictReservationItem", "()Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ConflictReservation extends BookingReservationStatus {

        @NotNull
        private final CreateDineOrderModel createDineOrderModel;

        @NotNull
        private final DineConflictReservationItem dineConflictReservationItem;

        @NotNull
        private final String selectedMealType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictReservation(@NotNull CreateDineOrderModel createDineOrderModel, @NotNull String str, @NotNull DineConflictReservationItem dineConflictReservationItem) {
            super(null);
            Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
            Intrinsics.checkNotNullParameter(str, "selectedMealType");
            Intrinsics.checkNotNullParameter(dineConflictReservationItem, "dineConflictReservationItem");
            this.createDineOrderModel = createDineOrderModel;
            this.selectedMealType = str;
            this.dineConflictReservationItem = dineConflictReservationItem;
        }

        @NotNull
        public final CreateDineOrderModel getCreateDineOrderModel() {
            return this.createDineOrderModel;
        }

        @NotNull
        public final DineConflictReservationItem getDineConflictReservationItem() {
            return this.dineConflictReservationItem;
        }

        @NotNull
        public final String getSelectedMealType() {
            return this.selectedMealType;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Continue;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Continue extends BookingReservationStatus {

        @NotNull
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$CreateOrderFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateOrderFail extends BookingReservationStatus {

        @Nullable
        private final Throwable throwable;

        public CreateOrderFail(@Nullable Throwable th) {
            super(null);
            this.throwable = th;
        }

        @Nullable
        public final Throwable getThrowable() {
            return this.throwable;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$FetchMealPeriodFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchMealPeriodFail extends BookingReservationStatus {

        @NotNull
        public static final FetchMealPeriodFail INSTANCE = new FetchMealPeriodFail();

        private FetchMealPeriodFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$FetchProfileFail;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchProfileFail extends BookingReservationStatus {

        @NotNull
        public static final FetchProfileFail INSTANCE = new FetchProfileFail();

        private FetchProfileFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Success;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "createDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "diningOrder", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "mealPeriodMealType", "", "<init>", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/service/model/dining/DiningOrder;Ljava/lang/String;)V", "getCreateDineOrderModel", "()Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "getDiningOrder", "()Lcom/disney/wdpro/service/model/dining/DiningOrder;", "getMealPeriodMealType", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success extends BookingReservationStatus {

        @NotNull
        private final CreateDineOrderModel createDineOrderModel;

        @NotNull
        private final DiningOrder diningOrder;

        @NotNull
        private final String mealPeriodMealType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull CreateDineOrderModel createDineOrderModel, @NotNull DiningOrder diningOrder, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
            Intrinsics.checkNotNullParameter(diningOrder, "diningOrder");
            Intrinsics.checkNotNullParameter(str, "mealPeriodMealType");
            this.createDineOrderModel = createDineOrderModel;
            this.diningOrder = diningOrder;
            this.mealPeriodMealType = str;
        }

        @NotNull
        public final CreateDineOrderModel getCreateDineOrderModel() {
            return this.createDineOrderModel;
        }

        @NotNull
        public final DiningOrder getDiningOrder() {
            return this.diningOrder;
        }

        @NotNull
        public final String getMealPeriodMealType() {
            return this.mealPeriodMealType;
        }
    }

    public /* synthetic */ BookingReservationStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BookingReservationStatus() {
    }
}
