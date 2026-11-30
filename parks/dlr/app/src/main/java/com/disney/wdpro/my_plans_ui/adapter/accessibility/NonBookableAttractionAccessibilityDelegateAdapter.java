package com.disney.wdpro.my_plans_ui.adapter.accessibility;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.adapter.NonBookableAttractionDelegateAdapter;
import com.disney.wdpro.my_plans_ui.model.UINonBookableAttractionItem;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B%\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/accessibility/NonBookableAttractionAccessibilityDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableAttractionDelegateAdapter$NBEAttractionItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableAttractionDelegateAdapter;", "Lcom/disney/wdpro/my_plans_ui/model/UINonBookableAttractionItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/support/accessibility/e;", "Lcom/disney/wdpro/commons/adapter/g;", "groupAccessibilityProvider", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/support/accessibility/e;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableAttractionDelegateAdapter$NBEAttractionItemViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UINonBookableAttractionItem;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/support/accessibility/e;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NonBookableAttractionAccessibilityDelegateAdapter implements a<NonBookableAttractionDelegateAdapter.NBEAttractionItemViewHolder, UINonBookableAttractionItem> {

    @NotNull
    private final e<g> groupAccessibilityProvider;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    public NonBookableAttractionAccessibilityDelegateAdapter(@NotNull x xVar, @NotNull e<g> eVar, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(eVar, "groupAccessibilityProvider");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.time = xVar;
        this.groupAccessibilityProvider = eVar;
        this.myPlansRepository = myPlansRepository;
    }

    public void onBindViewHolderAccessibility(@NotNull NonBookableAttractionDelegateAdapter.NBEAttractionItemViewHolder holder, @NotNull UINonBookableAttractionItem item) {
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardConfig attractionCardConfig = this.myPlansRepository.getAttractionCardConfig();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        d dVar = new d(context);
        if (attractionCardConfig == null || (string = attractionCardConfig.getHeader()) == null) {
            string = context.getString(R.string.accessibility_my_plans_attraction);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        dVar.m(string);
        dVar.m(item.getName());
        dVar.m(item.getPark());
        if (!y.b(item.getLand())) {
            dVar.m(item.getLand());
        }
        String str = this.time.D().format(item.getStartDate());
        dVar.m(this.myPlansRepository.getString(context.getString(R.string.non_bookable_attraction_arrival_time)));
        dVar.f(str);
        if (item.getEndDate() != null && !Intrinsics.areEqual(str, this.time.D().format(item.getEndDate()))) {
            dVar.m(this.myPlansRepository.getString(context.getString(R.string.non_bookable_attraction_departure_time)));
            dVar.f(this.time.D().format(item.getEndDate()));
        }
        dVar.m(this.myPlansRepository.getString(context.getString(R.string.non_bookable_plan_for_label)));
        dVar.f(context.getResources().getQuantityString(R.plurals.number_of_guests, item.getGuestNumber(), Integer.valueOf(item.getGuestNumber())));
        dVar.m(this.myPlansRepository.getString(context.getString(R.string.accessibility_this_is_not_a_reservation)));
        dVar.m(String.valueOf(this.groupAccessibilityProvider.positionInGroup(item)));
        dVar.f(m.a(context.getString(R.string.cb_accessibility_of_suffix)));
        dVar.f(String.valueOf(this.groupAccessibilityProvider.size(item)));
        dVar.k(R.string.accessibility_button_suffix);
        ((RecyclerView.g0) holder).itemView.setContentDescription(dVar.toString());
    }
}
