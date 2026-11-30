package com.disney.wdpro.dine.mvvm.common.flow;

import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "", "<init>", "()V", "Success", "ConflictReservation", "ExperienceConflict", "FetchProfileFail", "AgeVerificationFail", "FetchMealPeriodFail", "CheckConflictFail", "CreateOrderFail", "FetchFinderItemFail", "Unknown", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$AgeVerificationFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$CheckConflictFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ConflictReservation;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$CreateOrderFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ExperienceConflict;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$FetchFinderItemFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$FetchMealPeriodFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$FetchProfileFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Success;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Unknown;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CreateOrderState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$AgeVerificationFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AgeVerificationFail extends CreateOrderState {

        @NotNull
        public static final AgeVerificationFail INSTANCE = new AgeVerificationFail();

        private AgeVerificationFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$CheckConflictFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckConflictFail extends CreateOrderState {

        @NotNull
        public static final CheckConflictFail INSTANCE = new CheckConflictFail();

        private CheckConflictFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ConflictReservation;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "model", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)V", "getModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ConflictReservation extends CreateOrderState {

        @NotNull
        private final ConflictResolutionModel model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictReservation(@NotNull ConflictResolutionModel conflictResolutionModel) {
            super(null);
            Intrinsics.checkNotNullParameter(conflictResolutionModel, "model");
            this.model = conflictResolutionModel;
        }

        @NotNull
        public final ConflictResolutionModel getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$CreateOrderFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateOrderFail extends CreateOrderState {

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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$FetchFinderItemFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchFinderItemFail extends CreateOrderState {

        @NotNull
        public static final FetchFinderItemFail INSTANCE = new FetchFinderItemFail();

        private FetchFinderItemFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$FetchMealPeriodFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchMealPeriodFail extends CreateOrderState {

        @NotNull
        public static final FetchMealPeriodFail INSTANCE = new FetchMealPeriodFail();

        private FetchMealPeriodFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$FetchProfileFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchProfileFail extends CreateOrderState {

        @NotNull
        public static final FetchProfileFail INSTANCE = new FetchProfileFail();

        private FetchProfileFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Success;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "model", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)V", "getModel", "()Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success extends CreateOrderState {

        @NotNull
        private final DineConfirmModel model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull DineConfirmModel dineConfirmModel) {
            super(null);
            Intrinsics.checkNotNullParameter(dineConfirmModel, "model");
            this.model = dineConfirmModel;
        }

        @NotNull
        public final DineConfirmModel getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Unknown;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unknown extends CreateOrderState {

        @NotNull
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
            super(null);
        }
    }

    public /* synthetic */ CreateOrderState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CreateOrderState() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ExperienceConflict;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "originalExperienceType", "", "newExperienceType", "hasConflict", "", "createDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)V", "getOriginalExperienceType", "()Ljava/lang/String;", "getNewExperienceType", "getHasConflict", "()Z", "getCreateDineOrderModel", "()Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "getConflictResolutionModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ExperienceConflict extends CreateOrderState {

        @Nullable
        private final ConflictResolutionModel conflictResolutionModel;

        @NotNull
        private final CreateDineOrderModel createDineOrderModel;
        private final boolean hasConflict;

        @NotNull
        private final String newExperienceType;

        @NotNull
        private final String originalExperienceType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperienceConflict(@NotNull String str, @NotNull String str2, boolean z, @NotNull CreateDineOrderModel createDineOrderModel, @Nullable ConflictResolutionModel conflictResolutionModel) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "originalExperienceType");
            Intrinsics.checkNotNullParameter(str2, "newExperienceType");
            Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
            this.originalExperienceType = str;
            this.newExperienceType = str2;
            this.hasConflict = z;
            this.createDineOrderModel = createDineOrderModel;
            this.conflictResolutionModel = conflictResolutionModel;
        }

        @Nullable
        public final ConflictResolutionModel getConflictResolutionModel() {
            return this.conflictResolutionModel;
        }

        @NotNull
        public final CreateDineOrderModel getCreateDineOrderModel() {
            return this.createDineOrderModel;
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

        public /* synthetic */ ExperienceConflict(String str, String str2, boolean z, CreateDineOrderModel createDineOrderModel, ConflictResolutionModel conflictResolutionModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, createDineOrderModel, (i & 16) != 0 ? null : conflictResolutionModel);
        }
    }
}
