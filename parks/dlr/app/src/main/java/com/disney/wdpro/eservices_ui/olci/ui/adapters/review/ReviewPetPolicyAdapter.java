package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.PetPolicySectionBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PetPolicyAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u0012\u0012\b\u0012\u00060\u0003R\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0002B\t\b\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u000b\u001a\u00060\u0003R\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0016J)\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u00112\u0006\u0010\u0012\u001a\u0002H\u00102\u0006\u0010\u0013\u001a\u0002H\u0011H\u0016¢\u0006\u0002\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewPetPolicyAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter$PetPolicyViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "<init>", "()V", BuildConfig.FLAVOR, "", "getKey", "()I", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewPetPolicyAdapter extends PetPolicyAdapter implements ReviewDelegateAdapter<PetPolicyAdapter.PetPolicyViewHolder, ReviewViewModel> {
    public static final int $stable = 8;

    @Inject
    public ReviewPetPolicyAdapter() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PetPolicyAdapter.PetPolicyViewHolder");
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel");
        bindViewHolder((PetPolicyAdapter.PetPolicyViewHolder) holder, (ReviewViewModel) item);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public PetPolicyAdapter.PetPolicyViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PetPolicySectionBinding petPolicySectionBindingInflate = PetPolicySectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(petPolicySectionBindingInflate, "inflate(...)");
        return new PetPolicyAdapter.PetPolicyViewHolder(this, petPolicySectionBindingInflate);
    }
}
