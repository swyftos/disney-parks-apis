package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionTwoButtonDialogModel;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.ExperienceExpiredModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "", "RemoveProductDialog", "CloseDialog", "OfferExpiredDialog", "NoDialog", "OfferExpiredDialogObject", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$CloseDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$NoDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$OfferExpiredDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$OfferExpiredDialogObject;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$RemoveProductDialog;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ReviewDetailsDialogState {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$CloseDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "dialogModel", "Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel;", "onDismissListener", "Lkotlin/Function0;", "", "onBackListener", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDialogModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "getOnBackListener", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CloseDialog implements ReviewDetailsDialogState {
        public static final int $stable = 8;

        @NotNull
        private final OrionTwoButtonDialogModel dialogModel;

        @NotNull
        private final Function0<Unit> onBackListener;

        @NotNull
        private final Function0<Unit> onDismissListener;

        public CloseDialog(@NotNull OrionTwoButtonDialogModel orionTwoButtonDialogModel, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
            Intrinsics.checkNotNullParameter(orionTwoButtonDialogModel, "dialogModel");
            Intrinsics.checkNotNullParameter(function0, "onDismissListener");
            Intrinsics.checkNotNullParameter(function1, "onBackListener");
            this.dialogModel = orionTwoButtonDialogModel;
            this.onDismissListener = function0;
            this.onBackListener = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CloseDialog copy$default(CloseDialog closeDialog, OrionTwoButtonDialogModel orionTwoButtonDialogModel, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                orionTwoButtonDialogModel = closeDialog.dialogModel;
            }
            if ((i & 2) != 0) {
                function0 = closeDialog.onDismissListener;
            }
            if ((i & 4) != 0) {
                function1 = closeDialog.onBackListener;
            }
            return closeDialog.copy(orionTwoButtonDialogModel, function0, function1);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionTwoButtonDialogModel getDialogModel() {
            return this.dialogModel;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.onDismissListener;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.onBackListener;
        }

        @NotNull
        public final CloseDialog copy(@NotNull OrionTwoButtonDialogModel dialogModel, @NotNull Function0<Unit> onDismissListener, @NotNull Function0<Unit> onBackListener) {
            Intrinsics.checkNotNullParameter(dialogModel, "dialogModel");
            Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
            Intrinsics.checkNotNullParameter(onBackListener, "onBackListener");
            return new CloseDialog(dialogModel, onDismissListener, onBackListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloseDialog)) {
                return false;
            }
            CloseDialog closeDialog = (CloseDialog) other;
            return Intrinsics.areEqual(this.dialogModel, closeDialog.dialogModel) && Intrinsics.areEqual(this.onDismissListener, closeDialog.onDismissListener) && Intrinsics.areEqual(this.onBackListener, closeDialog.onBackListener);
        }

        @NotNull
        public final OrionTwoButtonDialogModel getDialogModel() {
            return this.dialogModel;
        }

        @NotNull
        public final Function0<Unit> getOnBackListener() {
            return this.onBackListener;
        }

        @NotNull
        public final Function0<Unit> getOnDismissListener() {
            return this.onDismissListener;
        }

        public int hashCode() {
            return (((this.dialogModel.hashCode() * 31) + this.onDismissListener.hashCode()) * 31) + this.onBackListener.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseDialog(dialogModel=" + this.dialogModel + ", onDismissListener=" + this.onDismissListener + ", onBackListener=" + this.onBackListener + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$NoDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoDialog implements ReviewDetailsDialogState {
        public static final int $stable = 0;

        @NotNull
        public static final NoDialog INSTANCE = new NoDialog();

        private NoDialog() {
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$OfferExpiredDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "dialogModel", "Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/ExperienceExpiredModel;", "onDismissListener", "Lkotlin/Function0;", "", "onBackListener", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/ExperienceExpiredModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDialogModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/ExperienceExpiredModel;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "getOnBackListener", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OfferExpiredDialog implements ReviewDetailsDialogState {
        public static final int $stable = 8;

        @NotNull
        private final ExperienceExpiredModel dialogModel;

        @NotNull
        private final Function0<Unit> onBackListener;

        @NotNull
        private final Function0<Unit> onDismissListener;

        public OfferExpiredDialog(@NotNull ExperienceExpiredModel experienceExpiredModel, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
            Intrinsics.checkNotNullParameter(experienceExpiredModel, "dialogModel");
            Intrinsics.checkNotNullParameter(function0, "onDismissListener");
            Intrinsics.checkNotNullParameter(function1, "onBackListener");
            this.dialogModel = experienceExpiredModel;
            this.onDismissListener = function0;
            this.onBackListener = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OfferExpiredDialog copy$default(OfferExpiredDialog offerExpiredDialog, ExperienceExpiredModel experienceExpiredModel, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                experienceExpiredModel = offerExpiredDialog.dialogModel;
            }
            if ((i & 2) != 0) {
                function0 = offerExpiredDialog.onDismissListener;
            }
            if ((i & 4) != 0) {
                function1 = offerExpiredDialog.onBackListener;
            }
            return offerExpiredDialog.copy(experienceExpiredModel, function0, function1);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExperienceExpiredModel getDialogModel() {
            return this.dialogModel;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.onDismissListener;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.onBackListener;
        }

        @NotNull
        public final OfferExpiredDialog copy(@NotNull ExperienceExpiredModel dialogModel, @NotNull Function0<Unit> onDismissListener, @NotNull Function0<Unit> onBackListener) {
            Intrinsics.checkNotNullParameter(dialogModel, "dialogModel");
            Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
            Intrinsics.checkNotNullParameter(onBackListener, "onBackListener");
            return new OfferExpiredDialog(dialogModel, onDismissListener, onBackListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferExpiredDialog)) {
                return false;
            }
            OfferExpiredDialog offerExpiredDialog = (OfferExpiredDialog) other;
            return Intrinsics.areEqual(this.dialogModel, offerExpiredDialog.dialogModel) && Intrinsics.areEqual(this.onDismissListener, offerExpiredDialog.onDismissListener) && Intrinsics.areEqual(this.onBackListener, offerExpiredDialog.onBackListener);
        }

        @NotNull
        public final ExperienceExpiredModel getDialogModel() {
            return this.dialogModel;
        }

        @NotNull
        public final Function0<Unit> getOnBackListener() {
            return this.onBackListener;
        }

        @NotNull
        public final Function0<Unit> getOnDismissListener() {
            return this.onDismissListener;
        }

        public int hashCode() {
            return (((this.dialogModel.hashCode() * 31) + this.onDismissListener.hashCode()) * 31) + this.onBackListener.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferExpiredDialog(dialogModel=" + this.dialogModel + ", onDismissListener=" + this.onDismissListener + ", onBackListener=" + this.onBackListener + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$OfferExpiredDialogObject;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OfferExpiredDialogObject implements ReviewDetailsDialogState {
        public static final int $stable = 0;

        @NotNull
        public static final OfferExpiredDialogObject INSTANCE = new OfferExpiredDialogObject();

        private OfferExpiredDialogObject() {
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState$RemoveProductDialog;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "dialogModel", "Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel;", "onDismissListener", "Lkotlin/Function0;", "", "onBackListener", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDialogModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionTwoButtonDialogModel;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "getOnBackListener", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RemoveProductDialog implements ReviewDetailsDialogState {
        public static final int $stable = 8;

        @NotNull
        private final OrionTwoButtonDialogModel dialogModel;

        @NotNull
        private final Function0<Unit> onBackListener;

        @NotNull
        private final Function0<Unit> onDismissListener;

        public RemoveProductDialog(@NotNull OrionTwoButtonDialogModel orionTwoButtonDialogModel, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
            Intrinsics.checkNotNullParameter(orionTwoButtonDialogModel, "dialogModel");
            Intrinsics.checkNotNullParameter(function0, "onDismissListener");
            Intrinsics.checkNotNullParameter(function1, "onBackListener");
            this.dialogModel = orionTwoButtonDialogModel;
            this.onDismissListener = function0;
            this.onBackListener = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RemoveProductDialog copy$default(RemoveProductDialog removeProductDialog, OrionTwoButtonDialogModel orionTwoButtonDialogModel, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                orionTwoButtonDialogModel = removeProductDialog.dialogModel;
            }
            if ((i & 2) != 0) {
                function0 = removeProductDialog.onDismissListener;
            }
            if ((i & 4) != 0) {
                function1 = removeProductDialog.onBackListener;
            }
            return removeProductDialog.copy(orionTwoButtonDialogModel, function0, function1);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionTwoButtonDialogModel getDialogModel() {
            return this.dialogModel;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.onDismissListener;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.onBackListener;
        }

        @NotNull
        public final RemoveProductDialog copy(@NotNull OrionTwoButtonDialogModel dialogModel, @NotNull Function0<Unit> onDismissListener, @NotNull Function0<Unit> onBackListener) {
            Intrinsics.checkNotNullParameter(dialogModel, "dialogModel");
            Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
            Intrinsics.checkNotNullParameter(onBackListener, "onBackListener");
            return new RemoveProductDialog(dialogModel, onDismissListener, onBackListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemoveProductDialog)) {
                return false;
            }
            RemoveProductDialog removeProductDialog = (RemoveProductDialog) other;
            return Intrinsics.areEqual(this.dialogModel, removeProductDialog.dialogModel) && Intrinsics.areEqual(this.onDismissListener, removeProductDialog.onDismissListener) && Intrinsics.areEqual(this.onBackListener, removeProductDialog.onBackListener);
        }

        @NotNull
        public final OrionTwoButtonDialogModel getDialogModel() {
            return this.dialogModel;
        }

        @NotNull
        public final Function0<Unit> getOnBackListener() {
            return this.onBackListener;
        }

        @NotNull
        public final Function0<Unit> getOnDismissListener() {
            return this.onDismissListener;
        }

        public int hashCode() {
            return (((this.dialogModel.hashCode() * 31) + this.onDismissListener.hashCode()) * 31) + this.onBackListener.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemoveProductDialog(dialogModel=" + this.dialogModel + ", onDismissListener=" + this.onDismissListener + ", onBackListener=" + this.onBackListener + ")";
        }
    }
}
