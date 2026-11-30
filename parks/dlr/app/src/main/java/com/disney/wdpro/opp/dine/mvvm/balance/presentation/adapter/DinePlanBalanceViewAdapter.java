package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.DinePlanBalanceRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceViewAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewActions;", "dinePlanBalanceFaqViewActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewActions;)V", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;", "dinePlanBalanceWrapper", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "showBalance", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanBalanceViewAdapter extends b {
    public static final int $stable = 8;

    public DinePlanBalanceViewAdapter(@Nullable Context context, @Nullable DinePlanBalanceFaqDA.DinePlanBalanceFaqViewActions dinePlanBalanceFaqViewActions) {
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(DinePlanBalanceDA.VIEW_TYPE, new DinePlanBalanceDA(context));
        ((e) this).delegateAdapters.k(DinePlanBalanceUpdatedDA.VIEW_TYPE, new DinePlanBalanceUpdatedDA());
        ((e) this).delegateAdapters.k(DinePlanBalanceInfoDA.VIEW_TYPE, new DinePlanBalanceInfoDA());
        ((e) this).delegateAdapters.k(DinePlanBalanceFaqDA.VIEW_TYPE, new DinePlanBalanceFaqDA(dinePlanBalanceFaqViewActions));
        m1 m1Var2 = new m1(0, 1, (DefaultConstructorMarker) null);
        ((b) this).accessibilityDelegateAdapters = m1Var2;
        m1Var2.k(DinePlanBalanceDA.VIEW_TYPE, new DinePlanBalanceAccessibilityDA());
        ((b) this).accessibilityDelegateAdapters.k(DinePlanBalanceFaqDA.VIEW_TYPE, new DinePlanBalanceFaqAccessibilityDA());
    }

    public final void showBalance(@NotNull DinePlanBalanceRecyclerModelWrapper dinePlanBalanceWrapper) {
        Intrinsics.checkNotNullParameter(dinePlanBalanceWrapper, "dinePlanBalanceWrapper");
        ((e) this).items.clear();
        ((e) this).items.add(dinePlanBalanceWrapper.getDinePlanBalanceUpdatedRecyclerModel());
        ((e) this).items.addAll(dinePlanBalanceWrapper.getDinePlanBalanceRecyclerModel());
        ((e) this).items.add(dinePlanBalanceWrapper.getDinePlanBalanceInfoRecyclerModel());
        ((e) this).items.add(dinePlanBalanceWrapper.getDinePlanBalanceFaqRecyclerModel());
        notifyDataSetChanged();
    }
}
