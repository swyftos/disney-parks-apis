package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.widget.ExpandableView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import jo.HowToGetFastPassItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00102\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/o0;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/o0$a;", "Ljo/w;", "Landroid/content/Context;", "context", "Lao/c;", "analyticsTracker", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Landroid/content/Context;Lao/c;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/utils/l;)V", "Landroid/view/View;", TtmlNode.RUBY_CONTAINER, "", "f", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "viewGroup", "e", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/o0$a;", "facetViewHolder", "howToGetFastPassItem", "b", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/o0$a;Ljo/w;)V", "Landroid/content/Context;", "Lao/c;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/utils/l;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o0 implements com.disney.wdpro.commons.adapter.c<a, HowToGetFastPassItem> {

    @NotNull
    private final ao.c analyticsTracker;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/o0$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/o0;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/support/widget/ExpandableView;", "expandableView", "Lcom/disney/wdpro/support/widget/ExpandableView;", "getExpandableView", "()Lcom/disney/wdpro/support/widget/ExpandableView;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.g0 {

        @NotNull
        private final ExpandableView expandableView;
        final /* synthetic */ o0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull o0 o0Var, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_how_to_get_fp, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = o0Var;
            ExpandableView expandableViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_fastpass_info_section);
            Intrinsics.checkNotNullExpressionValue(expandableViewFindViewById, "findViewById(...)");
            this.expandableView = expandableViewFindViewById;
        }

        @NotNull
        public final ExpandableView getExpandableView() {
            return this.expandableView;
        }
    }

    @Inject
    public o0(@NotNull Context context, @NotNull ao.c cVar, @NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "analyticsTracker");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.context = context;
        this.analyticsTracker = cVar;
        this.liveConfigurations = liveConfigurations;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(HowToGetFastPassItem howToGetFastPassItem, o0 o0Var, ExpandableView expandableView, boolean z) {
        o0Var.analyticsTracker.b(z ? "HowDoIGetAFastPass_Expand" : "HowDoIGetAFastPass_Collapse", new ao.g(howToGetFastPassItem.getFinderItem()));
    }

    private final void f(View container) {
        TextView textView = (TextView) container.findViewById(j2.detail_get_fp_text);
        if (textView != null) {
            com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
            String string = this.context.getString(n2.detail_get_fp_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(v4.b.a(lVar.c(string), 0));
            textView.setTypeface(com.disney.wdpro.support.font.a.e(this.context));
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a facetViewHolder, @NotNull final HowToGetFastPassItem howToGetFastPassItem) {
        String strC;
        FinderConfigurationModel.FinderStrings strings;
        Map detailStrings;
        Intrinsics.checkNotNullParameter(facetViewHolder, "facetViewHolder");
        Intrinsics.checkNotNullParameter(howToGetFastPassItem, "howToGetFastPassItem");
        View viewInflate = LayoutInflater.from(this.context).inflate(l2.expand_fp_sec, (ViewGroup) facetViewHolder.getExpandableView(), false);
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        if (finderConfiguration == null || (strings = finderConfiguration.getStrings()) == null || (detailStrings = strings.getDetailStrings()) == null || (strC = (String) detailStrings.get("howDoIGetAFassPassTicket")) == null) {
            com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
            String string = this.context.getString(n2.cb_detail_get_fp_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            strC = lVar.c(string);
        }
        String str = strC;
        facetViewHolder.getExpandableView().p(str, h2.ic_det_arrow_down_blue, h2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, f2.disney_blue), viewInflate, new i70.a(facetViewHolder.getExpandableView()));
        ExpandableView expandableView = facetViewHolder.getExpandableView();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        expandableView.setTitleContentDescription(lowerCase);
        Intrinsics.checkNotNull(viewInflate);
        f(viewInflate);
        facetViewHolder.getExpandableView().setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n0
            public final void a(ExpandableView expandableView2, boolean z) {
                o0.d(howToGetFastPassItem, this, expandableView2, z);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new a(this, viewGroup);
    }
}
