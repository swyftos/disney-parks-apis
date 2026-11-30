package at;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.chart.ForecastedWaitTimeView;
import ft.ForecastedWaitTimeItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lat/d1;", "Lcom/disney/wdpro/commons/adapter/c;", "Lat/d1$a;", "Lft/u;", "Lqm/j;", "analyticsHelper", "Lbp/l;", "glueTextUtil", "<init>", "(Lqm/j;Lbp/l;)V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lat/d1$a;", "holder", "item", "", "c", "(Lat/d1$a;Lft/u;)V", "Lqm/j;", "Lbp/l;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d1 implements com.disney.wdpro.commons.adapter.c<a, ForecastedWaitTimeItem> {
    private final qm.j analyticsHelper;
    private final bp.l glueTextUtil;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lat/d1$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "chart", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "f", "()Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "Landroid/widget/TextView;", "lblToday", "Landroid/widget/TextView;", "h", "()Landroid/widget/TextView;", "lblEstimateMayChange", "g", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.f0 {
        private final ForecastedWaitTimeView chart;
        private final TextView lblEstimateMayChange;
        private final TextView lblToday;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            ForecastedWaitTimeView forecastedWaitTimeViewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(j2.barChart);
            Intrinsics.checkNotNullExpressionValue(forecastedWaitTimeViewFindViewById, "findViewById(...)");
            this.chart = forecastedWaitTimeViewFindViewById;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(j2.lbl_today);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.lblToday = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(j2.lbl_estimate_may_change);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.lblEstimateMayChange = (TextView) viewFindViewById2;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final ForecastedWaitTimeView getChart() {
            return this.chart;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final TextView getLblEstimateMayChange() {
            return this.lblEstimateMayChange;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final TextView getLblToday() {
            return this.lblToday;
        }
    }

    @Inject
    public d1(qm.j jVar, bp.l lVar) {
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.analyticsHelper = jVar;
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, ForecastedWaitTimeItem item) {
        zs.n viewModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<y70.a> listO = (item == null || (viewModel = item.getViewModel()) == null) ? null : viewModel.o();
        if (listO != null) {
            holder.getChart().c(listO).d().b();
        }
        TextView lblToday = holder.getLblToday();
        bp.l lVar = this.glueTextUtil;
        String string = ((RecyclerView.f0) holder).itemView.getContext().getString(n2.cb_facility_detail_forecasted_wait_time_today);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ns.d.r(lblToday, lVar.c(string));
        TextView lblToday2 = holder.getLblToday();
        String string2 = ((RecyclerView.f0) holder).itemView.getContext().getString(n2.facility_detail_forecasted_wait_time_header_postfix);
        bp.l lVar2 = this.glueTextUtil;
        String string3 = ((RecyclerView.f0) holder).itemView.getContext().getString(n2.cb_facility_detail_forecasted_wait_time_today);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        lblToday2.setContentDescription(bp.m.e(string2, lVar2.c(string3)));
        TextView lblEstimateMayChange = holder.getLblEstimateMayChange();
        bp.l lVar3 = this.glueTextUtil;
        String string4 = ((RecyclerView.f0) holder).itemView.getContext().getString(n2.cb_facility_detail_wait_estimates_may_change);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        ns.d.r(lblEstimateMayChange, lVar3.c(string4));
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(l2.finderitem_row_forecasted_waittime, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
