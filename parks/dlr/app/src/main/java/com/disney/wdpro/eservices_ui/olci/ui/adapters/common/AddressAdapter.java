package com.disney.wdpro.eservices_ui.olci.ui.adapters.common;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressSection;
import com.disney.wdpro.eservices_ui.olci.databinding.InfoAddressSectionBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0007R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0007R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter;", "", "<init>", "()V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressAdapterListener;", "holder", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressViewHolder;", "setListener", "", "bindViewHolder", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/OlciViewModel;", "showAddressDetails", "firstLineText", "", "secondLineText", "thirdLineText", "AddressViewHolder", "AddressAdapterListener", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AddressAdapter {
    public static final int $stable = 8;

    @Nullable
    private AddressViewHolder holder;

    @Nullable
    private AddressAdapterListener listener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressAdapterListener;", "", "onAddAddressPressed", "", "onEditAddressTap", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AddressAdapterListener {
        void onAddAddressPressed();

        void onEditAddressTap();
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001a¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/InfoAddressSectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/InfoAddressSectionBinding;)V", "", "hideAddAddressPanel", "()V", "showAddressDetailsPanel", "showAddressSecondLine", "hideAddressSecondLine", "", "firstLineText", "setFirstLineText", "(Ljava/lang/String;)V", "secondLineText", "setSecondLineText", "thirdLineText", "setThirdLineText", "Landroidx/constraintlayout/widget/Group;", "vgAddAddressContainer", "Landroidx/constraintlayout/widget/Group;", "vgAddressDetailsContainer", "Landroidx/appcompat/widget/AppCompatTextView;", "addressTitle", "Landroidx/appcompat/widget/AppCompatTextView;", "getAddressTitle", "()Landroidx/appcompat/widget/AppCompatTextView;", "tvAddressDetailsFirstLine", "tvAddressDetailsSecondLine", "tvAddressDetailsThirdLine", "Landroid/widget/Button;", "btnEditAddress", "Landroid/widget/Button;", "getBtnEditAddress", "()Landroid/widget/Button;", "btnAddAddress", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AddressViewHolder extends RecyclerView.g0 {

        @NotNull
        private final AppCompatTextView addressTitle;

        @NotNull
        private final AppCompatTextView btnAddAddress;

        @NotNull
        private final Button btnEditAddress;
        final /* synthetic */ AddressAdapter this$0;

        @NotNull
        private final AppCompatTextView tvAddressDetailsFirstLine;

        @NotNull
        private final AppCompatTextView tvAddressDetailsSecondLine;

        @NotNull
        private final AppCompatTextView tvAddressDetailsThirdLine;

        @NotNull
        private final Group vgAddAddressContainer;

        @NotNull
        private final Group vgAddressDetailsContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddressViewHolder(@NotNull final AddressAdapter addressAdapter, InfoAddressSectionBinding infoAddressSectionBinding) {
            super(infoAddressSectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(infoAddressSectionBinding, "binding");
            this.this$0 = addressAdapter;
            Group group = infoAddressSectionBinding.requiredInfoAddressAddAddressContainer;
            Intrinsics.checkNotNullExpressionValue(group, "requiredInfoAddressAddAddressContainer");
            this.vgAddAddressContainer = group;
            Group group2 = infoAddressSectionBinding.requiredInfoAddressDetailsPanel;
            Intrinsics.checkNotNullExpressionValue(group2, "requiredInfoAddressDetailsPanel");
            this.vgAddressDetailsContainer = group2;
            AppCompatTextView appCompatTextView = infoAddressSectionBinding.requiredAddressTitle;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "requiredAddressTitle");
            this.addressTitle = appCompatTextView;
            AppCompatTextView appCompatTextView2 = infoAddressSectionBinding.requiredAddressFirstLine;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "requiredAddressFirstLine");
            this.tvAddressDetailsFirstLine = appCompatTextView2;
            AppCompatTextView appCompatTextView3 = infoAddressSectionBinding.requiredAddressSecondLine;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "requiredAddressSecondLine");
            this.tvAddressDetailsSecondLine = appCompatTextView3;
            AppCompatTextView appCompatTextView4 = infoAddressSectionBinding.requiredAddressThirdLine;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView4, "requiredAddressThirdLine");
            this.tvAddressDetailsThirdLine = appCompatTextView4;
            Button button = infoAddressSectionBinding.btnEditAddress;
            Intrinsics.checkNotNullExpressionValue(button, "btnEditAddress");
            this.btnEditAddress = button;
            AppCompatTextView appCompatTextView5 = infoAddressSectionBinding.addAddressBtn;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView5, "addAddressBtn");
            this.btnAddAddress = appCompatTextView5;
            appCompatTextView5.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.common.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddressAdapter.AddressViewHolder._init_$lambda$0(addressAdapter, view);
                }
            });
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.common.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddressAdapter.AddressViewHolder._init_$lambda$1(addressAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(AddressAdapter addressAdapter, View view) {
            AddressAdapterListener addressAdapterListener = addressAdapter.listener;
            if (addressAdapterListener != null) {
                addressAdapterListener.onAddAddressPressed();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(AddressAdapter addressAdapter, View view) {
            AddressAdapterListener addressAdapterListener = addressAdapter.listener;
            if (addressAdapterListener != null) {
                addressAdapterListener.onEditAddressTap();
            }
        }

        @NotNull
        public final AppCompatTextView getAddressTitle() {
            return this.addressTitle;
        }

        @NotNull
        public final Button getBtnEditAddress() {
            return this.btnEditAddress;
        }

        public final void hideAddAddressPanel() {
            this.vgAddAddressContainer.setVisibility(8);
        }

        public final void hideAddressSecondLine() {
            this.tvAddressDetailsSecondLine.setVisibility(8);
        }

        public final void setFirstLineText(@NotNull String firstLineText) {
            Intrinsics.checkNotNullParameter(firstLineText, "firstLineText");
            this.tvAddressDetailsFirstLine.setText(firstLineText);
        }

        public final void setSecondLineText(@NotNull String secondLineText) {
            Intrinsics.checkNotNullParameter(secondLineText, "secondLineText");
            this.tvAddressDetailsSecondLine.setText(secondLineText);
        }

        public final void setThirdLineText(@NotNull String thirdLineText) {
            Intrinsics.checkNotNullParameter(thirdLineText, "thirdLineText");
            this.tvAddressDetailsThirdLine.setText(thirdLineText);
        }

        public final void showAddressDetailsPanel() {
            this.vgAddressDetailsContainer.setVisibility(0);
            this.tvAddressDetailsSecondLine.setVisibility(0);
        }

        public final void showAddressSecondLine() {
            this.tvAddressDetailsSecondLine.setVisibility(0);
        }
    }

    private final void showAddressDetails(String firstLineText, String secondLineText, String thirdLineText) {
        Button btnEditAddress;
        AddressViewHolder addressViewHolder = this.holder;
        if (addressViewHolder != null) {
            addressViewHolder.hideAddAddressPanel();
        }
        AddressViewHolder addressViewHolder2 = this.holder;
        if (addressViewHolder2 != null) {
            addressViewHolder2.showAddressDetailsPanel();
        }
        AddressViewHolder addressViewHolder3 = this.holder;
        if (addressViewHolder3 != null) {
            addressViewHolder3.setFirstLineText(firstLineText);
        }
        AddressViewHolder addressViewHolder4 = this.holder;
        if (addressViewHolder4 != null) {
            addressViewHolder4.setSecondLineText(secondLineText);
        }
        AddressViewHolder addressViewHolder5 = this.holder;
        if (addressViewHolder5 != null) {
            addressViewHolder5.setThirdLineText(thirdLineText);
        }
        if (secondLineText.length() == 0) {
            AddressViewHolder addressViewHolder6 = this.holder;
            if (addressViewHolder6 != null) {
                addressViewHolder6.hideAddressSecondLine();
            }
        } else {
            AddressViewHolder addressViewHolder7 = this.holder;
            if (addressViewHolder7 != null) {
                addressViewHolder7.showAddressSecondLine();
            }
        }
        AddressViewHolder addressViewHolder8 = this.holder;
        if (addressViewHolder8 == null || (btnEditAddress = addressViewHolder8.getBtnEditAddress()) == null) {
            return;
        }
        btnEditAddress.setVisibility(0);
    }

    public final void bindViewHolder(@NotNull AddressViewHolder holder, @NotNull OlciViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.holder = holder;
        ReservationAddressSection reservationAddressSection = viewModel.getReservationAddressSection();
        holder.getAddressTitle().setText(reservationAddressSection.getTitle());
        holder.getAddressTitle().setContentDescription(reservationAddressSection.getTitleAccessibility());
        holder.getBtnEditAddress().setContentDescription(holder.getBtnEditAddress().getContext().getString(0, reservationAddressSection.getTitleAccessibility()));
        if (viewModel.hasAddress()) {
            String firstLineAddress = viewModel.getFirstLineAddress();
            Intrinsics.checkNotNullExpressionValue(firstLineAddress, "getFirstLineAddress(...)");
            String secondLineAddress = viewModel.getSecondLineAddress();
            Intrinsics.checkNotNullExpressionValue(secondLineAddress, "getSecondLineAddress(...)");
            String thirdLineAddress = viewModel.getThirdLineAddress();
            Intrinsics.checkNotNullExpressionValue(thirdLineAddress, "getThirdLineAddress(...)");
            showAddressDetails(firstLineAddress, secondLineAddress, thirdLineAddress);
        }
    }

    public final void setListener(@Nullable AddressAdapterListener listener) {
        this.listener = listener;
    }
}
