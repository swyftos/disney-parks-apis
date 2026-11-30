package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnRecyclerModelWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.SelectedAddOnBottomSheetRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "", "<init>", "()V", "InitializeAdapter", "ShowSelectedAddOn", "ShowEditableAddOnSelection", "UpdateButtonState", "ShowCollapsedBottomSheet", "HideBottomSheet", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$HideBottomSheet;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$InitializeAdapter;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowCollapsedBottomSheet;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowEditableAddOnSelection;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowSelectedAddOn;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$UpdateButtonState;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AddOnState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$HideBottomSheet;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideBottomSheet extends AddOnState {

        @NotNull
        public static final HideBottomSheet INSTANCE = new HideBottomSheet();

        private HideBottomSheet() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$InitializeAdapter;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "modelWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnRecyclerModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnRecyclerModelWrapper;)V", "getModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnRecyclerModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InitializeAdapter extends AddOnState {

        @NotNull
        private final AddOnRecyclerModelWrapper modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitializeAdapter(@NotNull AddOnRecyclerModelWrapper addOnRecyclerModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(addOnRecyclerModelWrapper, "modelWrapper");
            this.modelWrapper = addOnRecyclerModelWrapper;
        }

        @NotNull
        public final AddOnRecyclerModelWrapper getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowCollapsedBottomSheet;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "addOnsSummary", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetSummary;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetSummary;)V", "getAddOnsSummary", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetSummary;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowCollapsedBottomSheet extends AddOnState {

        @NotNull
        private final AddOnBottomSheetSummary addOnsSummary;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowCollapsedBottomSheet(@NotNull AddOnBottomSheetSummary addOnBottomSheetSummary) {
            super(null);
            Intrinsics.checkNotNullParameter(addOnBottomSheetSummary, "addOnsSummary");
            this.addOnsSummary = addOnBottomSheetSummary;
        }

        @NotNull
        public final AddOnBottomSheetSummary getAddOnsSummary() {
            return this.addOnsSummary;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowEditableAddOnSelection;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "", "Lcom/disney/wdpro/commons/adapter/g;", "selectedAddOnModels", "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getSelectedAddOnModels", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowEditableAddOnSelection extends AddOnState {

        @NotNull
        private final List<com.disney.wdpro.commons.adapter.g> selectedAddOnModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ShowEditableAddOnSelection(@NotNull List<? extends com.disney.wdpro.commons.adapter.g> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "selectedAddOnModels");
            this.selectedAddOnModels = list;
        }

        @NotNull
        public final List<com.disney.wdpro.commons.adapter.g> getSelectedAddOnModels() {
            return this.selectedAddOnModels;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowSelectedAddOn;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "addOnInfo", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel;", "shouldUpdateBeEnabled", "", "buttonText", "", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel;ZLjava/lang/String;)V", "getAddOnInfo", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel;", "getShouldUpdateBeEnabled", "()Z", "getButtonText", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowSelectedAddOn extends AddOnState {

        @NotNull
        private final SelectedAddOnBottomSheetRecyclerModel addOnInfo;

        @NotNull
        private final String buttonText;
        private final boolean shouldUpdateBeEnabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowSelectedAddOn(@NotNull SelectedAddOnBottomSheetRecyclerModel selectedAddOnBottomSheetRecyclerModel, boolean z, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedAddOnBottomSheetRecyclerModel, "addOnInfo");
            Intrinsics.checkNotNullParameter(str, "buttonText");
            this.addOnInfo = selectedAddOnBottomSheetRecyclerModel;
            this.shouldUpdateBeEnabled = z;
            this.buttonText = str;
        }

        @NotNull
        public final SelectedAddOnBottomSheetRecyclerModel getAddOnInfo() {
            return this.addOnInfo;
        }

        @NotNull
        public final String getButtonText() {
            return this.buttonText;
        }

        public final boolean getShouldUpdateBeEnabled() {
            return this.shouldUpdateBeEnabled;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$UpdateButtonState;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "updateButtonEnabled", "", "updateButtonText", "", "<init>", "(ZLjava/lang/String;)V", "getUpdateButtonEnabled", "()Z", "getUpdateButtonText", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateButtonState extends AddOnState {
        private final boolean updateButtonEnabled;

        @NotNull
        private final String updateButtonText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateButtonState(boolean z, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "updateButtonText");
            this.updateButtonEnabled = z;
            this.updateButtonText = str;
        }

        public final boolean getUpdateButtonEnabled() {
            return this.updateButtonEnabled;
        }

        @NotNull
        public final String getUpdateButtonText() {
            return this.updateButtonText;
        }
    }

    public /* synthetic */ AddOnState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AddOnState() {
    }
}
