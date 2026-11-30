package at;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.support.widget.ExpandableView;
import ft.HowToGetFastPassItem;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.f2;
import ls.h2;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00102\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006 "}, d2 = {"Lat/m0;", "Lcom/disney/wdpro/commons/adapter/c;", "Lat/m0$a;", "Lft/w;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lps/c;", "analyticsTracker", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lbp/l;", "glueTextUtil", "<init>", "(Landroid/content/Context;Lps/c;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lbp/l;)V", "Landroid/view/View;", "container", "", "g", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "viewGroup", "f", "(Landroid/view/ViewGroup;)Lat/m0$a;", "facetViewHolder", "howToGetFastPassItem", "d", "(Lat/m0$a;Lft/w;)V", "Landroid/content/Context;", "Lps/c;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lbp/l;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m0 implements com.disney.wdpro.commons.adapter.c<a, HowToGetFastPassItem> {
    private final ps.c analyticsTracker;
    private final Context context;
    private final bp.l glueTextUtil;
    private final LiveConfigurations liveConfigurations;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lat/m0$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lat/m0;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/support/widget/ExpandableView;", "expandableView", "Lcom/disney/wdpro/support/widget/ExpandableView;", "f", "()Lcom/disney/wdpro/support/widget/ExpandableView;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.f0 {
        private final ExpandableView expandableView;
        final /* synthetic */ m0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m0 m0Var, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_how_to_get_fp, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = m0Var;
            ExpandableView expandableViewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_fastpass_info_section);
            Intrinsics.checkNotNullExpressionValue(expandableViewFindViewById, "findViewById(...)");
            this.expandableView = expandableViewFindViewById;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final ExpandableView getExpandableView() {
            return this.expandableView;
        }
    }

    @Inject
    public m0(Context context, ps.c cVar, LiveConfigurations liveConfigurations, bp.l lVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(cVar, "analyticsTracker");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.context = context;
        this.analyticsTracker = cVar;
        this.liveConfigurations = liveConfigurations;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(HowToGetFastPassItem howToGetFastPassItem, m0 m0Var, ExpandableView expandableView, boolean z) {
        m0Var.analyticsTracker.b(z ? "HowDoIGetAFastPass_Expand" : "HowDoIGetAFastPass_Collapse", new ps.f(howToGetFastPassItem.getFinderItem()));
    }

    private final void g(View container) {
        TextView textView = (TextView) container.findViewById(j2.detail_get_fp_text);
        if (textView != null) {
            bp.l lVar = this.glueTextUtil;
            String string = this.context.getString(n2.detail_get_fp_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(r4.b.a(lVar.c(string), 0));
            textView.setTypeface(com.disney.wdpro.support.font.a.d(this.context));
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a facetViewHolder, final HowToGetFastPassItem howToGetFastPassItem) {
        String strC;
        FinderConfigurationModel.FinderStrings strings;
        Map<String, String> detailStrings;
        Intrinsics.checkNotNullParameter(facetViewHolder, "facetViewHolder");
        Intrinsics.checkNotNullParameter(howToGetFastPassItem, "howToGetFastPassItem");
        View viewInflate = LayoutInflater.from(this.context).inflate(l2.expand_fp_sec, (ViewGroup) facetViewHolder.getExpandableView(), false);
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        if (finderConfiguration == null || (strings = finderConfiguration.getStrings()) == null || (detailStrings = strings.getDetailStrings()) == null || (strC = detailStrings.get(FinderConfigurationModel.HOW_DO_I_GET_FASTPASS_TICKET_KEY)) == null) {
            bp.l lVar = this.glueTextUtil;
            String string = this.context.getString(n2.cb_detail_get_fp_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            strC = lVar.c(string);
        }
        String str = strC;
        facetViewHolder.getExpandableView().j(str, h2.ic_det_arrow_down_blue, h2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, f2.disney_blue), viewInflate, new l70.a(facetViewHolder.getExpandableView()));
        ExpandableView expandableView = facetViewHolder.getExpandableView();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        expandableView.setTitleContentDescription(lowerCase);
        Intrinsics.checkNotNull(viewInflate);
        g(viewInflate);
        facetViewHolder.getExpandableView().setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: at.l0
            public final void a(ExpandableView expandableView2, boolean z) {
                m0.e(howToGetFastPassItem, this, expandableView2, z);
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new a(this, viewGroup);
    }
}
