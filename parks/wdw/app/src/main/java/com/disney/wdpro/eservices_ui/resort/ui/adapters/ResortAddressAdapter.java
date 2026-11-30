package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.databinding.ResortAddressInfoBinding;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ResortAddressAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortAddressView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ResortAddressItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortAddressAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortAddressAdapter$FacilityResortAddressSectionViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ResortAddressItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ResortAddressAdapterPresenter;", "presenter", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ResortAddressAdapterPresenter;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortAddressAdapter$FacilityResortAddressSectionViewHolder;", "holder", MMEConstants.ML_MODEL, "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortAddressAdapter$FacilityResortAddressSectionViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ResortAddressItem;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ResortAddressAdapterPresenter;", "FacilityResortAddressSectionViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortAddressAdapter implements com.disney.wdpro.commons.adapter.c<FacilityResortAddressSectionViewHolder, ResortAddressItem> {

    @NotNull
    private final ResortAddressAdapterPresenter presenter;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0097\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortAddressAdapter$FacilityResortAddressSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortAddressView;", "Lcom/disney/wdpro/eservices_ui/databinding/ResortAddressInfoBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortAddressAdapter;Lcom/disney/wdpro/eservices_ui/databinding/ResortAddressInfoBinding;)V", "", "text", "", "setResortAddress", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "resortAddress", "Landroid/widget/TextView;", "getResortAddress", "()Landroid/widget/TextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mResortAddressContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class FacilityResortAddressSectionViewHolder extends RecyclerView.g0 implements ResortAddressView {

        @NotNull
        private final ConstraintLayout mResortAddressContainer;

        @NotNull
        private final TextView resortAddress;
        final /* synthetic */ ResortAddressAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityResortAddressSectionViewHolder(@NotNull ResortAddressAdapter resortAddressAdapter, ResortAddressInfoBinding resortAddressInfoBinding) {
            super(resortAddressInfoBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortAddressInfoBinding, "binding");
            this.this$0 = resortAddressAdapter;
            TextView textView = resortAddressInfoBinding.resortAddress;
            Intrinsics.checkNotNullExpressionValue(textView, "resortAddress");
            this.resortAddress = textView;
            ConstraintLayout constraintLayout = resortAddressInfoBinding.resortAddressContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "resortAddressContainer");
            this.mResortAddressContainer = constraintLayout;
            constraintLayout.setVisibility(8);
        }

        @NotNull
        public TextView getResortAddress() {
            return this.resortAddress;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortAddressView
        public void setResortAddress(@Nullable String text) {
            getResortAddress().setText(text);
            this.mResortAddressContainer.setVisibility(0);
        }
    }

    @Inject
    public ResortAddressAdapter(@NotNull ResortAddressAdapterPresenter resortAddressAdapterPresenter) {
        Intrinsics.checkNotNullParameter(resortAddressAdapterPresenter, "presenter");
        this.presenter = resortAddressAdapterPresenter;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public FacilityResortAddressSectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ResortAddressInfoBinding resortAddressInfoBindingInflate = ResortAddressInfoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortAddressInfoBindingInflate, "inflate(...)");
        return new FacilityResortAddressSectionViewHolder(this, resortAddressInfoBindingInflate);
    }

    public void onBindViewHolder(@NotNull FacilityResortAddressSectionViewHolder holder, @NotNull ResortAddressItem model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        this.presenter.setViewAndModel(holder, model.getResortReservationModel());
    }
}
