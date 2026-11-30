package at;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.views.CTASection;
import ft.ExpeditedAccessItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001a\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lat/b0;", "Lcom/disney/wdpro/commons/adapter/c;", "Lat/b0$b;", "Lft/r;", "Lqm/j;", "analyticsHelper", "<init>", "(Lqm/j;)V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lat/b0$b;", "holder", "item", "", "c", "(Lat/b0$b;Lft/r;)V", "Lqm/j;", "Lbp/l;", "glueTextUtil", "Lbp/l;", "getGlueTextUtil", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityExpeditedAccessDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityExpeditedAccessDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/FacilityExpeditedAccessDelegateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,209:1\n1915#2,2:210\n*S KotlinDebug\n*F\n+ 1 FacilityExpeditedAccessDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/FacilityExpeditedAccessDelegateAdapter\n*L\n87#1:210,2\n*E\n"})
public final class b0 implements com.disney.wdpro.commons.adapter.c<b, ExpeditedAccessItem> {
    private final qm.j analyticsHelper;

    @Inject
    public bp.l glueTextUtil;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0017\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\fR\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\"\u0010 \u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u000f\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0013R\"\u0010#\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\b\u001a\u0004\b$\u0010\n\"\u0004\b%\u0010\fR\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lat/b0$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "itemView", "<init>", "(Lat/b0;Landroid/view/View;)V", "Landroid/widget/LinearLayout;", "headerSection", "Landroid/widget/LinearLayout;", "getHeaderSection", "()Landroid/widget/LinearLayout;", "setHeaderSection", "(Landroid/widget/LinearLayout;)V", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "getHeader", "()Landroid/widget/TextView;", "setHeader", "(Landroid/widget/TextView;)V", "headerIcon", "getHeaderIcon", "setHeaderIcon", "partyTitle", "getPartyTitle", "setPartyTitle", "bottomCTASection", "getBottomCTASection", "setBottomCTASection", "bottomCTA", "getBottomCTA", "setBottomCTA", "bottomCTAIcon", "getBottomCTAIcon", "setBottomCTAIcon", "descriptionContainer", "getDescriptionContainer", "setDescriptionContainer", "Landroidx/recyclerview/widget/RecyclerView;", "rvPartyMembers", "Landroidx/recyclerview/widget/RecyclerView;", "getRvPartyMembers", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvPartyMembers", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/disney/wdpro/support/views/CTASection;", "ctaSection", "Lcom/disney/wdpro/support/views/CTASection;", "getCtaSection", "()Lcom/disney/wdpro/support/views/CTASection;", "setCtaSection", "(Lcom/disney/wdpro/support/views/CTASection;)V", "Landroid/view/ViewGroup;", "ctaSectionContainer", "Landroid/view/ViewGroup;", "getCtaSectionContainer", "()Landroid/view/ViewGroup;", "setCtaSectionContainer", "(Landroid/view/ViewGroup;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.f0 {
        private TextView bottomCTA;
        private TextView bottomCTAIcon;
        private LinearLayout bottomCTASection;
        private CTASection ctaSection;
        private ViewGroup ctaSectionContainer;
        private LinearLayout descriptionContainer;
        private TextView header;
        private TextView headerIcon;
        private LinearLayout headerSection;
        private TextView partyTitle;
        private RecyclerView rvPartyMembers;
        final /* synthetic */ b0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(b0 b0Var, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = b0Var;
            View viewFindViewById = view.findViewById(j2.lin_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.headerSection = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(j2.txt_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.header = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(j2.txt_header_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.headerIcon = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(j2.txt_party_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.partyTitle = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(j2.lin_bottom_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.bottomCTASection = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(j2.txt_bottom_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.bottomCTA = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(j2.txt_bottom_cta_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.bottomCTAIcon = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(j2.lin_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.descriptionContainer = (LinearLayout) viewFindViewById8;
            RecyclerView recyclerViewFindViewById = view.findViewById(j2.rv_sub_party_members);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.rvPartyMembers = recyclerViewFindViewById;
            CTASection cTASectionFindViewById = view.findViewById(j2.section_cta);
            Intrinsics.checkNotNullExpressionValue(cTASectionFindViewById, "findViewById(...)");
            this.ctaSection = cTASectionFindViewById;
            View viewFindViewById9 = view.findViewById(j2.section_cta_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.ctaSectionContainer = (ViewGroup) viewFindViewById9;
        }
    }

    @Inject
    public b0(qm.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        this.analyticsHelper = jVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, ExpeditedAccessItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        item.getViewModel().f();
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.finderitem_row_expedited_accesss, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(this, viewInflate);
    }
}
