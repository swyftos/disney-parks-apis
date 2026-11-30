package com.disney.wdpro.commerce.admissionsoverview.ui.delegates.accessibility;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionsHeaderDelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionsHeaderOverviewItem;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.util.b;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/accessibility/AdmissionHeaderDelegateAccessibilityAdapter;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsHeaderDelegateAdapter$AdmissionsHeaderViewHolder;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsHeaderDelegateAdapter$AdmissionsHeaderViewHolder;Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem;)V", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionHeaderDelegateAccessibilityAdapter implements a<AdmissionsHeaderDelegateAdapter.AdmissionsHeaderViewHolder, AdmissionsHeaderOverviewItem> {
    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull AdmissionsHeaderDelegateAdapter.AdmissionsHeaderViewHolder holder, @NotNull AdmissionsHeaderOverviewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getTitle().setContentDescription(new d(((RecyclerView.g0) holder).itemView.getContext()).f(item.getTitle()).m(((RecyclerView.g0) holder).itemView.getContext().getString(R.string.admissions_overview_heading_accessibility)).toString());
        b.C(holder.getHeroImage(), new String[]{y.b(item.getImageAlternateText()) ? holder.getHeroImageAltTextDefault() : item.getImageAlternateText()});
    }
}
