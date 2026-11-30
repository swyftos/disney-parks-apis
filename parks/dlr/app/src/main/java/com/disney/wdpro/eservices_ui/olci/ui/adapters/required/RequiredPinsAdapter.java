package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.ReviewAccountPinsBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PinsRecyclerAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u0012\u0012\b\u0012\u00060\u0003R\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0002B\u0011\b\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\u00060\u0003R\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J)\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0014\u001a\u0002H\u00122\u0006\u0010\u0015\u001a\u0002H\u0013H\u0016¢\u0006\u0002\u0010\u0016R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredPinsAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinsViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "", "getKey", "()I", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequiredPinsAdapter extends PinsRecyclerAdapter implements RequiredDelegateAdapter<PinsRecyclerAdapter.PinsViewHolder, RequiredViewModel> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public RequiredPinsAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public int getKey() {
        return 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PinsRecyclerAdapter.PinsViewHolder");
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel");
        bindViewHolder((PinsRecyclerAdapter.PinsViewHolder) holder, (RequiredViewModel) item);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    @NotNull
    public PinsRecyclerAdapter.PinsViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ReviewAccountPinsBinding reviewAccountPinsBindingInflate = ReviewAccountPinsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(reviewAccountPinsBindingInflate, "inflate(...)");
        return new PinsRecyclerAdapter.PinsViewHolder(this, reviewAccountPinsBindingInflate);
    }
}
