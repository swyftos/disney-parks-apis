package com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal.adapter.OrionOneClickTermsAndConditionsAdapter;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/OrionOneClickLegalTermsViewWrapper;", MAAnalyticsSList.EMPTY, "termsAndConditionsRv", "Landroidx/recyclerview/widget/RecyclerView;", "termsAndConditionsAdapter", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/adapter/OrionOneClickTermsAndConditionsAdapter;", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/adapter/OrionOneClickTermsAndConditionsAdapter;)V", "submitItems", MAAnalyticsSList.EMPTY, "items", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getItemCount", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOneClickLegalTermsViewWrapper {

    @NotNull
    private final OrionOneClickTermsAndConditionsAdapter termsAndConditionsAdapter;

    @NotNull
    private final RecyclerView termsAndConditionsRv;

    public OrionOneClickLegalTermsViewWrapper(@NotNull RecyclerView recyclerView, @NotNull OrionOneClickTermsAndConditionsAdapter orionOneClickTermsAndConditionsAdapter) {
        Intrinsics.checkNotNullParameter(recyclerView, "termsAndConditionsRv");
        Intrinsics.checkNotNullParameter(orionOneClickTermsAndConditionsAdapter, "termsAndConditionsAdapter");
        this.termsAndConditionsRv = recyclerView;
        this.termsAndConditionsAdapter = orionOneClickTermsAndConditionsAdapter;
        recyclerView.setAdapter(orionOneClickTermsAndConditionsAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }

    public final int getItemCount() {
        return this.termsAndConditionsAdapter.getItemCount();
    }

    public final void submitItems(@NotNull List<? extends MADiffUtilAdapterItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.termsAndConditionsAdapter.submitList(items);
    }
}
