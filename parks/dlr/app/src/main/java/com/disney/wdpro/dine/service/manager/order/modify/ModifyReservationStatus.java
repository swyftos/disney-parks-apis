package com.disney.wdpro.dine.service.manager.order.modify;

import com.disney.wdpro.dine.model.DineConflictReservationItem;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.service.model.dining.DiningOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "", "<init>", "()V", "Success", "ConflictReservation", "Continue", "FetchMealPeriodFail", "CheckConflictFail", "ExperienceConflict", "CreateOrderFail", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$CheckConflictFail;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$ConflictReservation;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$Continue;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$CreateOrderFail;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$ExperienceConflict;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$FetchMealPeriodFail;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$Success;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ModifyReservationStatus {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$CheckConflictFail;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckConflictFail extends ModifyReservationStatus {

        @NotNull
        public static final CheckConflictFail INSTANCE = new CheckConflictFail();

        private CheckConflictFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$ConflictReservation;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "model", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "dineConflictReservationItem", "Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "selectedMealType", "", "<init>", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/model/DineConflictReservationItem;Ljava/lang/String;)V", "getModel", "()Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "getDineConflictReservationItem", "()Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "getSelectedMealType", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ConflictReservation extends ModifyReservationStatus {

        @NotNull
        private final DineConflictReservationItem dineConflictReservationItem;

        @NotNull
        private final CreateDineOrderModel model;

        @NotNull
        private final String selectedMealType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictReservation(@NotNull CreateDineOrderModel createDineOrderModel, @NotNull DineConflictReservationItem dineConflictReservationItem, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(createDineOrderModel, "model");
            Intrinsics.checkNotNullParameter(dineConflictReservationItem, "dineConflictReservationItem");
            Intrinsics.checkNotNullParameter(str, "selectedMealType");
            this.model = createDineOrderModel;
            this.dineConflictReservationItem = dineConflictReservationItem;
            this.selectedMealType = str;
        }

        @NotNull
        public final DineConflictReservationItem getDineConflictReservationItem() {
            return this.dineConflictReservationItem;
        }

        @NotNull
        public final CreateDineOrderModel getModel() {
            return this.model;
        }

        @NotNull
        public final String getSelectedMealType() {
            return this.selectedMealType;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$Continue;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Continue extends ModifyReservationStatus {

        @NotNull
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$CreateOrderFail;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateOrderFail extends ModifyReservationStatus {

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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$ExperienceConflict;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "createDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "originalExperienceType", "", "newExperienceType", "hasConflict", "", "dineConflictReservationItem", "Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "selectedMealType", "<init>", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/dine/model/DineConflictReservationItem;Ljava/lang/String;)V", "getCreateDineOrderModel", "()Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "getOriginalExperienceType", "()Ljava/lang/String;", "getNewExperienceType", "getHasConflict", "()Z", "getDineConflictReservationItem", "()Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "getSelectedMealType", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ExperienceConflict extends ModifyReservationStatus {

        @NotNull
        private final CreateDineOrderModel createDineOrderModel;

        @NotNull
        private final DineConflictReservationItem dineConflictReservationItem;
        private final boolean hasConflict;

        @NotNull
        private final String newExperienceType;

        @NotNull
        private final String originalExperienceType;

        @NotNull
        private final String selectedMealType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperienceConflict(@NotNull CreateDineOrderModel createDineOrderModel, @NotNull String str, @NotNull String str2, boolean z, @NotNull DineConflictReservationItem dineConflictReservationItem, @NotNull String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
            Intrinsics.checkNotNullParameter(str, "originalExperienceType");
            Intrinsics.checkNotNullParameter(str2, "newExperienceType");
            Intrinsics.checkNotNullParameter(dineConflictReservationItem, "dineConflictReservationItem");
            Intrinsics.checkNotNullParameter(str3, "selectedMealType");
            this.createDineOrderModel = createDineOrderModel;
            this.originalExperienceType = str;
            this.newExperienceType = str2;
            this.hasConflict = z;
            this.dineConflictReservationItem = dineConflictReservationItem;
            this.selectedMealType = str3;
        }

        @NotNull
        public final CreateDineOrderModel getCreateDineOrderModel() {
            return this.createDineOrderModel;
        }

        @NotNull
        public final DineConflictReservationItem getDineConflictReservationItem() {
            return this.dineConflictReservationItem;
        }

        public final boolean getHasConflict() {
            return this.hasConflict;
        }

        @NotNull
        public final String getNewExperienceType() {
            return this.newExperienceType;
        }

        @NotNull
        public final String getOriginalExperienceType() {
            return this.originalExperienceType;
        }

        @NotNull
        public final String getSelectedMealType() {
            return this.selectedMealType;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$FetchMealPeriodFail;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchMealPeriodFail extends ModifyReservationStatus {

        @NotNull
        public static final FetchMealPeriodFail INSTANCE = new FetchMealPeriodFail();

        private FetchMealPeriodFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$Success;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "model", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "diningOrder", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "selectedMealType", "", "<init>", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/service/model/dining/DiningOrder;Ljava/lang/String;)V", "getModel", "()Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "getDiningOrder", "()Lcom/disney/wdpro/service/model/dining/DiningOrder;", "getSelectedMealType", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success extends ModifyReservationStatus {

        @NotNull
        private final DiningOrder diningOrder;

        @NotNull
        private final CreateDineOrderModel model;

        @NotNull
        private final String selectedMealType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull CreateDineOrderModel createDineOrderModel, @NotNull DiningOrder diningOrder, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(createDineOrderModel, "model");
            Intrinsics.checkNotNullParameter(diningOrder, "diningOrder");
            Intrinsics.checkNotNullParameter(str, "selectedMealType");
            this.model = createDineOrderModel;
            this.diningOrder = diningOrder;
            this.selectedMealType = str;
        }

        @NotNull
        public final DiningOrder getDiningOrder() {
            return this.diningOrder;
        }

        @NotNull
        public final CreateDineOrderModel getModel() {
            return this.model;
        }

        @NotNull
        public final String getSelectedMealType() {
            return this.selectedMealType;
        }
    }

    public /* synthetic */ ModifyReservationStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ModifyReservationStatus() {
    }
}
