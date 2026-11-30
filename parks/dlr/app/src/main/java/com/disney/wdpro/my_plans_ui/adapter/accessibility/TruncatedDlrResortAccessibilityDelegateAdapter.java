package com.disney.wdpro.my_plans_ui.adapter.accessibility;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.adapter.TruncatedDlrResortDelegateAdapter;
import com.disney.wdpro.my_plans_ui.model.UITruncatedDlrResortItem;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u001d\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/accessibility/TruncatedDlrResortAccessibilityDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortViewHolder;", "Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter;", "Lcom/disney/wdpro/my_plans_ui/model/UITruncatedDlrResortItem;", "Lcom/disney/wdpro/support/accessibility/e;", "Lcom/disney/wdpro/commons/adapter/g;", "groupAccessibilityProvider", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/support/accessibility/e;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UITruncatedDlrResortItem;)V", "Lcom/disney/wdpro/support/accessibility/e;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TruncatedDlrResortAccessibilityDelegateAdapter implements a<TruncatedDlrResortDelegateAdapter.TruncatedDlrResortViewHolder, UITruncatedDlrResortItem> {

    @NotNull
    private final e<g> groupAccessibilityProvider;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    public TruncatedDlrResortAccessibilityDelegateAdapter(@NotNull e<g> eVar, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(eVar, "groupAccessibilityProvider");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.groupAccessibilityProvider = eVar;
        this.myPlansRepository = myPlansRepository;
    }

    public void onBindViewHolderAccessibility(@NotNull TruncatedDlrResortDelegateAdapter.TruncatedDlrResortViewHolder holder, @NotNull UITruncatedDlrResortItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        this.myPlansRepository.getResortTruncatedCardConfig();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        d dVar = new d(context);
        dVar.f(this.myPlansRepository.getString(context.getString(R.string.resort_staying_at)));
        dVar.f(item.getName());
        dVar.m(String.valueOf(this.groupAccessibilityProvider.positionInGroup(item)));
        dVar.f(m.a(context.getString(R.string.cb_accessibility_of_suffix)));
        dVar.f(String.valueOf(this.groupAccessibilityProvider.size(item)));
        dVar.k(R.string.accessibility_button_suffix);
        ((RecyclerView.g0) holder).itemView.setContentDescription(dVar.toString());
    }
}
