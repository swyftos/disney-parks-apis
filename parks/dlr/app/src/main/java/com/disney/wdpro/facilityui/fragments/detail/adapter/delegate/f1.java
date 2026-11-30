package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.chart.ForecastedWaitTimeView;
import java.util.List;
import javax.inject.Inject;
import jo.ForecastedWaitTimeItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/f1;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/f1$a;", "Ljo/u;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/utils/l;)V", "Landroid/view/ViewGroup;", "parent", "b", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/f1$a;", "holder", "item", "", "a", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/f1$a;Ljo/u;)V", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/utils/l;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f1 implements com.disney.wdpro.commons.adapter.c<a, ForecastedWaitTimeItem> {

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/f1$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "chart", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "c", "()Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "Landroid/widget/TextView;", "lblToday", "Landroid/widget/TextView;", "e", "()Landroid/widget/TextView;", "lblEstimateMayChange", "d", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.g0 {

        @NotNull
        private final ForecastedWaitTimeView chart;

        @NotNull
        private final TextView lblEstimateMayChange;

        @NotNull
        private final TextView lblToday;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            ForecastedWaitTimeView forecastedWaitTimeViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(j2.barChart);
            Intrinsics.checkNotNullExpressionValue(forecastedWaitTimeViewFindViewById, "findViewById(...)");
            this.chart = forecastedWaitTimeViewFindViewById;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(j2.lbl_today);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.lblToday = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(j2.lbl_estimate_may_change);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.lblEstimateMayChange = (TextView) viewFindViewById2;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ForecastedWaitTimeView getChart() {
            return this.chart;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextView getLblEstimateMayChange() {
            return this.lblEstimateMayChange;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextView getLblToday() {
            return this.lblToday;
        }
    }

    @Inject
    public f1(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.analyticsHelper = kVar;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, @Nullable ForecastedWaitTimeItem item) {
        com.disney.wdpro.facilityui.fragments.detail.q viewModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<o70.a> listO = (item == null || (viewModel = item.getViewModel()) == null) ? null : viewModel.o();
        if (listO != null) {
            holder.getChart().c(listO).d().b();
        }
        TextView lblToday = holder.getLblToday();
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        String string = ((RecyclerView.g0) holder).itemView.getContext().getString(n2.cb_facility_detail_forecasted_wait_time_today);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        com.disney.wdpro.facilityui.adapters.d.r(lblToday, lVar.c(string));
        TextView lblToday2 = holder.getLblToday();
        String string2 = ((RecyclerView.g0) holder).itemView.getContext().getString(n2.facility_detail_forecasted_wait_time_header_postfix);
        com.disney.wdpro.commons.utils.l lVar2 = this.glueTextUtil;
        String string3 = ((RecyclerView.g0) holder).itemView.getContext().getString(n2.cb_facility_detail_forecasted_wait_time_today);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        lblToday2.setContentDescription(com.disney.wdpro.commons.utils.m.e(string2, new Object[]{lVar2.c(string3)}));
        TextView lblEstimateMayChange = holder.getLblEstimateMayChange();
        com.disney.wdpro.commons.utils.l lVar3 = this.glueTextUtil;
        String string4 = ((RecyclerView.g0) holder).itemView.getContext().getString(n2.cb_facility_detail_wait_estimates_may_change);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        com.disney.wdpro.facilityui.adapters.d.r(lblEstimateMayChange, lVar3.c(string4));
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@Nullable ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(l2.finderitem_row_forecasted_waittime, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
