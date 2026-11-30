package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.AddCreditCardSectionBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u0012\u0012\b\u0012\u00060\u0003R\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0002B\u0011\b\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\u00102\u0006\u0010\u0011\u001a\u0002H\u000f2\u0006\u0010\u0012\u001a\u0002H\u0010H\u0016¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00060\u0003R\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewCardAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "", "getKey", "()I", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewCardAdapter extends CreditCardAdapter implements ReviewDelegateAdapter<CreditCardAdapter.CreditCardViewHolder, ReviewViewModel> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ReviewCardAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter.CreditCardViewHolder");
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel");
        bindViewHolder((CreditCardAdapter.CreditCardViewHolder) holder, (ReviewViewModel) item);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public CreditCardAdapter.CreditCardViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        AddCreditCardSectionBinding addCreditCardSectionBindingInflate = AddCreditCardSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(addCreditCardSectionBindingInflate, "inflate(...)");
        return new CreditCardAdapter.CreditCardViewHolder(this, addCreditCardSectionBindingInflate);
    }
}
