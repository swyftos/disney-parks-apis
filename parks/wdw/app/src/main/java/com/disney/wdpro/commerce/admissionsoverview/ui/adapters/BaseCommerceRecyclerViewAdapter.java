package com.disney.wdpro.commerce.admissionsoverview.ui.adapters;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionOverviewItemDelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionsHeaderDelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.accessibility.AdmissionHeaderDelegateAccessibilityAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.accessibility.AdmissionOverviewItemDelegateAccessibilityAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionOverviewItem;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionsHeaderOverviewItem;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0011*\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0015\u0010\u0010R2\u0010\u0019\u001a\u0012\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0018\u0018\u00010\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/BaseCommerceRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "recyclerViewType", "indexOf", "(I)I", "removeItemViewPosition", "(I)V", "T", "getViewTypeByPosition$admissions_overview_commerce_ui_release", "(I)Lcom/disney/wdpro/commons/adapter/g;", "getViewTypeByPosition", "removeListView$admissions_overview_commerce_ui_release", "removeListView", "Landroidx/collection/m1;", "Lcom/disney/wdpro/commons/adapter/a;", "accessibilityDelegateAdapters", "Landroidx/collection/m1;", "getAccessibilityDelegateAdapters$admissions_overview_commerce_ui_release", "()Landroidx/collection/m1;", "setAccessibilityDelegateAdapters$admissions_overview_commerce_ui_release", "(Landroidx/collection/m1;)V", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseCommerceRecyclerViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCommerceRecyclerViewAdapter.kt\ncom/disney/wdpro/commerce/admissionsoverview/ui/adapters/BaseCommerceRecyclerViewAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1869#2,2:74\n1869#2,2:76\n*S KotlinDebug\n*F\n+ 1 BaseCommerceRecyclerViewAdapter.kt\ncom/disney/wdpro/commerce/admissionsoverview/ui/adapters/BaseCommerceRecyclerViewAdapter\n*L\n45#1:74,2\n66#1:76,2\n*E\n"})
public class BaseCommerceRecyclerViewAdapter extends e<g> {

    @Nullable
    private m1<a<?, ?>> accessibilityDelegateAdapters;

    @Nullable
    public final m1<a<?, ?>> getAccessibilityDelegateAdapters$admissions_overview_commerce_ui_release() {
        return this.accessibilityDelegateAdapters;
    }

    @Nullable
    public final <T extends g> T getViewTypeByPosition$admissions_overview_commerce_ui_release(int position) {
        if (position == -1) {
            return null;
        }
        return this.items.get(position);
    }

    public final int indexOf(int recyclerViewType) {
        Collection collection = this.items;
        Intrinsics.checkNotNullExpressionValue(collection, HybridUtilities.PARAM_KEY_ITEMS);
        IntIterator it = CollectionsKt.getIndices(collection).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            if (((g) this.items.get(iNextInt)).getViewType() == recyclerViewType) {
                return iNextInt;
            }
        }
        return -1;
    }

    @Override // com.disney.wdpro.commons.adapter.e
    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, position);
        m1<a<?, ?>> m1Var = this.accessibilityDelegateAdapters;
        if (m1Var != null) {
            Intrinsics.checkNotNull(m1Var);
            a aVar = (a) m1Var.e(getItemViewType(position));
            if (holder instanceof AdmissionsHeaderDelegateAdapter.AdmissionsHeaderViewHolder) {
                Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.ui.delegates.accessibility.AdmissionHeaderDelegateAccessibilityAdapter");
                Object obj = this.items.get(position);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionsHeaderOverviewItem");
                ((AdmissionHeaderDelegateAccessibilityAdapter) aVar).onBindViewHolderAccessibility((AdmissionsHeaderDelegateAdapter.AdmissionsHeaderViewHolder) holder, (AdmissionsHeaderOverviewItem) obj);
                return;
            }
            if (holder instanceof AdmissionOverviewItemDelegateAdapter.AdmissionOverviewItemViewHolder) {
                Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.ui.delegates.accessibility.AdmissionOverviewItemDelegateAccessibilityAdapter");
                Object obj2 = this.items.get(position);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionOverviewItem");
                ((AdmissionOverviewItemDelegateAccessibilityAdapter) aVar).onBindViewHolderAccessibility((AdmissionOverviewItemDelegateAdapter.AdmissionOverviewItemViewHolder) holder, (AdmissionOverviewItem) obj2);
            }
        }
    }

    public final void removeItemViewPosition(int position) {
        if (position != -1) {
            this.items.remove(position);
            notifyItemRemoved(position);
        }
    }

    public final void removeListView$admissions_overview_commerce_ui_release(int recyclerViewType) {
        ArrayList<g> arrayListJ = q1.j(this.items);
        if (arrayListJ != null) {
            for (g gVar : arrayListJ) {
                if (gVar != null && gVar.getViewType() == recyclerViewType) {
                    removeItemViewPosition(indexOf(recyclerViewType));
                }
            }
        }
    }

    public final void setAccessibilityDelegateAdapters$admissions_overview_commerce_ui_release(@Nullable m1<a<?, ?>> m1Var) {
        this.accessibilityDelegateAdapters = m1Var;
    }
}
