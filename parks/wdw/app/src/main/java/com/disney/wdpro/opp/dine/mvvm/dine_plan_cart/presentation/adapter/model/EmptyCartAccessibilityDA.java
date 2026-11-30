package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.EmptyCartDA;
import com.disney.wdpro.support.accessibility.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/EmptyCartAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "holder", "recyclerViewType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmptyCartAccessibilityDA implements a<EmptyCartDA.EmptyCartViewHolder, g> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull EmptyCartDA.EmptyCartViewHolder holder, @Nullable g recyclerViewType) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        d dVar = new d(context);
        View header = holder.getHeader();
        TextView textView = header instanceof TextView ? (TextView) header : null;
        dVar.f(String.valueOf(textView != null ? textView.getText() : null)).k(R.string.opp_dine_accessibility_header_suffix);
        holder.getHeader().setContentDescription(dVar.p());
        d dVar2 = new d(context);
        View subHeader = holder.getSubHeader();
        TextView textView2 = subHeader instanceof TextView ? (TextView) subHeader : null;
        dVar2.f(String.valueOf(textView2 != null ? textView2.getText() : null)).k(R.string.opp_dine_accessibility_sub_header_suffix);
        holder.getSubHeader().setContentDescription(dVar2.p());
        d dVar3 = new d(context);
        View viewMenuButton = holder.getViewMenuButton();
        TextView textView3 = viewMenuButton instanceof TextView ? (TextView) viewMenuButton : null;
        dVar3.f(String.valueOf(textView3 != null ? textView3.getText() : null)).k(R.string.opp_dine_accessibility_button_suffix);
        holder.getViewMenuButton().setContentDescription(dVar3.p());
    }
}
