package com.disney.wdpro.opp.dine.review.adapter;

import android.view.View;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.review.model.SipAndSavorRecyclerModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA;", "Lcom/disney/wdpro/opp/dine/review/model/SipAndSavorRecyclerModel;", "<init>", "()V", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ViewHolder;Lcom/disney/wdpro/opp/dine/review/model/SipAndSavorRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SipAndSavorAccessibilityDA implements com.disney.wdpro.commons.adapter.a<SipAndSavorDA.ViewHolder, SipAndSavorRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@Nullable SipAndSavorDA.ViewHolder holder, @Nullable SipAndSavorRecyclerModel item) {
        View view;
        View view2;
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d((holder == null || (view2 = holder.getView()) == null) ? null : view2.getContext());
        dVar.f(item != null ? item.getContentText() : null);
        dVar.m(item != null ? item.getLearnMoreText() : null);
        dVar.k(R.string.opp_dine_accessibility_link_suffix);
        if (holder != null) {
            holder.setAccessibilityContent(dVar.p());
        }
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d((holder == null || (view = holder.getView()) == null) ? null : view.getContext());
        dVar2.f(item != null ? item.getHeaderText() : null);
        if (holder != null) {
            holder.setAccessibilityToHeader(dVar2.p());
        }
    }
}
