package com.disney.wdpro.eservices_ui.olci.ui.adapters.common;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import com.disney.wdpro.eservices_ui.olci.databinding.PetPolicySectionBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0007R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0007R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter;", "", "<init>", "()V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter$PetPolicyAdapterListener;", "holder", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter$PetPolicyViewHolder;", "setListener", "", "bindViewHolder", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/OlciViewModel;", "PetPolicyViewHolder", "PetPolicyAdapterListener", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PetPolicyAdapter {
    public static final int $stable = 8;

    @Nullable
    private PetPolicyViewHolder holder;

    @Nullable
    private PetPolicyAdapterListener listener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter$PetPolicyAdapterListener;", "", "onAddPetPolicyTap", "", "onEditPetPolicyTap", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PetPolicyAdapterListener {
        void onAddPetPolicyTap();

        void onEditPetPolicyTap();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter$PetPolicyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/PetPolicySectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/PetPolicySectionBinding;)V", "Landroidx/appcompat/widget/AppCompatTextView;", "petPolicyTitle", "Landroidx/appcompat/widget/AppCompatTextView;", "getPetPolicyTitle", "()Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/widget/Button;", "btnEditPetPolicy", "Landroid/widget/Button;", "getBtnEditPetPolicy", "()Landroid/widget/Button;", "petPolicyInformation", "getPetPolicyInformation", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PetPolicyViewHolder extends RecyclerView.g0 {

        @NotNull
        private final Button btnEditPetPolicy;

        @NotNull
        private final AppCompatTextView petPolicyInformation;

        @NotNull
        private final AppCompatTextView petPolicyTitle;
        final /* synthetic */ PetPolicyAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PetPolicyViewHolder(@NotNull final PetPolicyAdapter petPolicyAdapter, PetPolicySectionBinding petPolicySectionBinding) {
            super(petPolicySectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(petPolicySectionBinding, "binding");
            this.this$0 = petPolicyAdapter;
            AppCompatTextView appCompatTextView = petPolicySectionBinding.petPolicyTitle;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "petPolicyTitle");
            this.petPolicyTitle = appCompatTextView;
            Button button = petPolicySectionBinding.btnEditPetPolicy;
            Intrinsics.checkNotNullExpressionValue(button, "btnEditPetPolicy");
            this.btnEditPetPolicy = button;
            AppCompatTextView appCompatTextView2 = petPolicySectionBinding.petPolicyInformation;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "petPolicyInformation");
            this.petPolicyInformation = appCompatTextView2;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.common.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PetPolicyAdapter.PetPolicyViewHolder._init_$lambda$0(petPolicyAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(PetPolicyAdapter petPolicyAdapter, View view) {
            PetPolicyAdapterListener petPolicyAdapterListener = petPolicyAdapter.listener;
            if (petPolicyAdapterListener != null) {
                petPolicyAdapterListener.onEditPetPolicyTap();
            }
        }

        @NotNull
        public final Button getBtnEditPetPolicy() {
            return this.btnEditPetPolicy;
        }

        @NotNull
        public final AppCompatTextView getPetPolicyInformation() {
            return this.petPolicyInformation;
        }

        @NotNull
        public final AppCompatTextView getPetPolicyTitle() {
            return this.petPolicyTitle;
        }
    }

    public final void bindViewHolder(@NotNull PetPolicyViewHolder holder, @NotNull OlciViewModel viewModel) {
        String description;
        PetInfo petInfo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.holder = holder;
        PetPolicySection petPolicySection = viewModel.getPetPolicySection();
        holder.getPetPolicyTitle().setText(petPolicySection.getSections().getTitle());
        AppCompatTextView petPolicyInformation = holder.getPetPolicyInformation();
        PetPolicyInfo petPolicyInfo = viewModel.getPetPolicyInfo();
        Integer numValueOf = (petPolicyInfo == null || (petInfo = petPolicyInfo.getPetInfo()) == null) ? null : Integer.valueOf(petInfo.getPetCount());
        if (numValueOf == null || numValueOf.intValue() <= 0) {
            description = petPolicySection.getSections().getDescription();
        } else {
            String additionalInformationText = petPolicySection.getSections().getAdditionalInformationText();
            String string = holder.getPetPolicyInformation().getContext().getString(R.string.pet_count_will_card);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            description = StringsKt.replace$default(additionalInformationText, string, String.valueOf(numValueOf.intValue()), false, 4, (Object) null);
        }
        petPolicyInformation.setText(description);
        holder.getBtnEditPetPolicy().setContentDescription(holder.getBtnEditPetPolicy().getContext().getString(0, petPolicySection.getSections().getTitleAccessibility()));
    }

    public final void setListener(@Nullable PetPolicyAdapterListener listener) {
        this.listener = listener;
    }
}
