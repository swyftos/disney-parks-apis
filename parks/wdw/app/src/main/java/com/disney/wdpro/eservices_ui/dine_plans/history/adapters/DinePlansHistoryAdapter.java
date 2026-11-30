package com.disney.wdpro.eservices_ui.dine_plans.history.adapters;

import android.content.Context;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansHistoryDetails;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.delegate.DateHeaderAdapter;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.delegate.HistoryRedeemedEntitlementDelegateAdapter;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.delegate.HistoryRefundedEntitlementDelegateAdapter;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.delegate.LastUpdatedDelegateAdapter;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryRedeemedViewModel;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryRefundedViewModel;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistoryAdapterView;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistorySection;
import com.disney.wdpro.support.sticky_header.l;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 .2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001.B\u0019\b\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010#J\u001b\u0010'\u001a\u00020\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistoryAdapterView;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapterPresenter;", "presenter", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapterPresenter;Landroid/content/Context;)V", "", "type", "Lcom/disney/wdpro/commons/adapter/g;", "getSectionByViewType", "(I)Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "section", "", "addSection", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;)V", "item", "addItem", "(Lcom/disney/wdpro/commons/adapter/g;)V", "position", "getHeaderType", "(I)I", "", "isHeader", "(I)Z", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "getNextHeaderOffset", "()I", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;", "historyDetails", "setHistoryDetails", "(Ljava/util/List;)V", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapterPresenter;", "Landroid/content/Context;", "", "sections", "Ljava/util/List;", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlansHistoryAdapter extends b implements l<RecyclerView.g0>, DinePlansHistoryAdapterView {
    public static final int DATE_VIEW_TYPE = 1000;
    public static final int ENTITLEMENT_REDEEMED_VIEW_TYPE = 2000;
    public static final int ENTITLEMENT_REFUNDED_VIEW_TYPE = 3000;
    public static final int LAST_UPDATED_VIEW_TYPE = 4000;

    @NotNull
    private final Context context;

    @NotNull
    private final DinePlansHistoryAdapterPresenter presenter;

    @NotNull
    private final List<DinePlansHistorySection> sections;

    @Inject
    public DinePlansHistoryAdapter(@NotNull DinePlansHistoryAdapterPresenter dinePlansHistoryAdapterPresenter, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(dinePlansHistoryAdapterPresenter, "presenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.presenter = dinePlansHistoryAdapterPresenter;
        this.context = context;
        this.sections = new ArrayList();
        dinePlansHistoryAdapterPresenter.setView(this);
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(DATE_VIEW_TYPE, new f(R.layout.dining_plan_history_item));
        m1Var.k(ENTITLEMENT_REDEEMED_VIEW_TYPE, new HistoryRedeemedEntitlementDelegateAdapter());
        m1Var.k(3000, new HistoryRefundedEntitlementDelegateAdapter());
        m1Var.k(4000, new LastUpdatedDelegateAdapter());
    }

    private final g getSectionByViewType(int type) {
        return DinePlansHistorySection.INSTANCE.findSectionByViewType(this.sections, type);
    }

    @Override // com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistoryAdapterView
    public void addItem(@NotNull g item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ((e) this).items.add(item);
    }

    @Override // com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistoryAdapterView
    public void addSection(@NotNull DinePlansHistorySection section) {
        Intrinsics.checkNotNullParameter(section, "section");
        ((e) this).delegateAdapters.k(section.getViewType(), new DateHeaderAdapter());
        this.sections.add(section);
        if (section.isEmpty()) {
            return;
        }
        ((e) this).items.add(section);
        ((e) this).items.addAll(section.getItems());
    }

    public int getHeaderType(int position) {
        g gVar = (g) ((e) this).items.get(position);
        if (gVar instanceof DineHistoryRedeemedViewModel) {
            DinePlansHistorySection dinePlansHistorySectionFindSectionContaining = DinePlansHistorySection.INSTANCE.findSectionContaining(this.sections, gVar);
            if (dinePlansHistorySectionFindSectionContaining != null) {
                return dinePlansHistorySectionFindSectionContaining.getViewType();
            }
            return -1;
        }
        if (!(gVar instanceof DineHistoryRefundedViewModel)) {
            if (gVar instanceof DinePlansHistorySection) {
                return ((DinePlansHistorySection) gVar).getViewType();
            }
            return -1;
        }
        DinePlansHistorySection dinePlansHistorySectionFindSectionContaining2 = DinePlansHistorySection.INSTANCE.findSectionContaining(this.sections, gVar);
        if (dinePlansHistorySectionFindSectionContaining2 != null) {
            return dinePlansHistorySectionFindSectionContaining2.getViewType();
        }
        return -1;
    }

    public int getNextHeaderOffset() {
        return this.context.getResources().getDimensionPixelOffset(R.dimen.sticky_shadow_height);
    }

    public boolean isHeader(int position) {
        return ((e) this).items.get(position) instanceof DinePlansHistorySection;
    }

    public void onBindHeaderViewHolder(@Nullable RecyclerView.g0 viewHolder, int type) {
        c cVar;
        g sectionByViewType = getSectionByViewType(type);
        if (sectionByViewType == null || (cVar = (c) ((e) this).delegateAdapters.e(sectionByViewType.getViewType())) == null) {
            return;
        }
        cVar.onBindViewHolder(viewHolder, sectionByViewType);
    }

    public void onBindStickyHeaderViewHolder(@Nullable RecyclerView.g0 viewHolder, int type) {
        g sectionByViewType = getSectionByViewType(type);
        if (sectionByViewType != null) {
            Object objE = ((e) this).delegateAdapters.e(sectionByViewType.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((com.disney.wdpro.support.sticky_header.f) objE).onBindStickyHeaderViewHolder(viewHolder, sectionByViewType);
        }
    }

    public final void setHistoryDetails(@NotNull List<? extends DinePlansHistoryDetails> historyDetails) {
        Intrinsics.checkNotNullParameter(historyDetails, "historyDetails");
        clearItemsAndNotify();
        this.presenter.setHistoryDetails(historyDetails);
    }
}
