package com.disney.wdpro.commerce.admissionsoverview.ui.delegates.accessibility;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionOverviewItemDelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionOverviewItem;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.util.b;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/accessibility/AdmissionOverviewItemDelegateAccessibilityAdapter;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemViewHolder;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemViewHolder;Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem;)V", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionOverviewItemDelegateAccessibilityAdapter implements a<AdmissionOverviewItemDelegateAdapter.AdmissionOverviewItemViewHolder, AdmissionOverviewItem> {
    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull AdmissionOverviewItemDelegateAdapter.AdmissionOverviewItemViewHolder holder, @NotNull AdmissionOverviewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (b.u(((RecyclerView.g0) holder).itemView.getContext()).w()) {
            if (holder.getStartingFromPrice().getVisibility() == 0) {
                if (!y.b(holder.getStartingFromPrice().getText().toString())) {
                    b.h(holder.getStartingFromPrice(), holder.getStartingFromPrice().getText().toString());
                }
            } else if (!y.b(holder.getSubtitle().getText().toString())) {
                b.h(holder.getSubtitle(), holder.getSubtitle().getText().toString());
            }
        }
        holder.getTitle().setContentDescription(new d(((RecyclerView.g0) holder).itemView.getContext()).f(item.getTitle()).m(((RecyclerView.g0) holder).itemView.getContext().getString(R.string.admissions_overview_heading_accessibility)).toString());
    }
}
