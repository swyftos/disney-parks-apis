package at;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import ft.SpecialTicketsEventItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lat/o1;", "Lcom/disney/wdpro/commons/adapter/c;", "Lat/o1$a;", "Lft/h0;", "<init>", "()V", "", "url", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "f", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/view/ViewGroup;", "parent", "i", "(Landroid/view/ViewGroup;)Lat/o1$a;", "holder", "item", "", "g", "(Lat/o1$a;Lft/h0;)V", "ctaText", "detailName", "Lqm/l;", "d", "(Ljava/lang/String;Ljava/lang/String;)Lqm/l;", "Lqm/j;", "analyticsHelper", "Lqm/j;", "e", "()Lqm/j;", "setAnalyticsHelper", "(Lqm/j;)V", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o1 implements com.disney.wdpro.commons.adapter.c<a, SpecialTicketsEventItem> {

    @Inject
    public qm.j analyticsHelper;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lat/o1$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lat/o1;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setTitle", "(Landroid/widget/TextView;)V", UXProxyConstants.FlowControl.CONTENT_KEY, "g", "setContent", "Landroid/widget/Button;", "availableButton", "Landroid/widget/Button;", "f", "()Landroid/widget/Button;", "setAvailableButton", "(Landroid/widget/Button;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.f0 {
        private Button availableButton;
        private TextView content;
        final /* synthetic */ o1 this$0;
        private TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(o1 o1Var, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_special_tickets_event, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = o1Var;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(j2.special_ticket_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(j2.special_ticket_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.content = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.f0) this).itemView.findViewById(j2.special_ticket_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.availableButton = (Button) viewFindViewById3;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Button getAvailableButton() {
            return this.availableButton;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final TextView getContent() {
            return this.content;
        }

        public final TextView getTitle() {
            return this.title;
        }
    }

    @Inject
    public o1() {
    }

    private final IntentNavigationEntry f(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(intent).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(a aVar, o1 o1Var, String str, SpecialTicketsEventItem specialTicketsEventItem, String str2, View view) {
        zs.m mVarM;
        au.x xVarG;
        t80.d.b(aVar).c1(o1Var.f(str), specialTicketsEventItem);
        qm.j jVarE = o1Var.e();
        zs.n finderDetailViewModel = specialTicketsEventItem.getFinderDetailViewModel();
        jVarE.m(o1Var.d(str2, (finderDetailViewModel == null || (mVarM = finderDetailViewModel.m()) == null || (xVarG = mVarM.g()) == null) ? null : xVarG.getName()));
    }

    public final qm.l d(String ctaText, String detailName) {
        qm.l lVarD = new qm.l.a(Intrinsics.areEqual(ctaText, "Merchandise Mobile Checkout") ? "MerchandiseMobileCheckout" : "DetailPageCTA").c("link.category", "Finder").c("page.detailname", detailName).c("button.text", ctaText).d();
        Intrinsics.checkNotNullExpressionValue(lVarD, "build(...)");
        return lVarD;
    }

    public final qm.j e() {
        qm.j jVar = this.analyticsHelper;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final a holder, final SpecialTicketsEventItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        zs.n finderDetailViewModel = item.getFinderDetailViewModel();
        String strA = finderDetailViewModel != null ? finderDetailViewModel.A() : null;
        zs.n finderDetailViewModel2 = item.getFinderDetailViewModel();
        String strZ = finderDetailViewModel2 != null ? finderDetailViewModel2.z() : null;
        zs.n finderDetailViewModel3 = item.getFinderDetailViewModel();
        final String strY = finderDetailViewModel3 != null ? finderDetailViewModel3.y() : null;
        zs.n finderDetailViewModel4 = item.getFinderDetailViewModel();
        final String strX = finderDetailViewModel4 != null ? finderDetailViewModel4.x() : null;
        if (strA == null || strA.length() == 0) {
            holder.getTitle().setVisibility(8);
        } else {
            holder.getTitle().setText(strA);
            holder.getTitle().setVisibility(0);
        }
        if (strZ == null || strZ.length() == 0) {
            holder.getContent().setVisibility(8);
        } else {
            holder.getContent().setText(strZ);
            holder.getContent().setVisibility(0);
        }
        if (strY == null || strY.length() == 0 || strX == null || strX.length() == 0) {
            holder.getAvailableButton().setVisibility(8);
            return;
        }
        holder.getAvailableButton().setText(strY);
        holder.getAvailableButton().setVisibility(0);
        holder.getAvailableButton().setOnClickListener(new View.OnClickListener() { // from class: at.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o1.h(holder, this, strX, item, strY, view);
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(this, parent);
    }
}
