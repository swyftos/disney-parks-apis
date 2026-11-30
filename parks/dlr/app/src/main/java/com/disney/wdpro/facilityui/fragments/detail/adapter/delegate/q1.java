package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.android.gms.common.internal.ImagesContract;
import javax.inject.Inject;
import jo.SpecialTicketsEventItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/q1;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/q1$a;", "Ljo/h0;", "<init>", "()V", "", ImagesContract.URL, "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "e", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/view/ViewGroup;", "parent", "h", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/q1$a;", "holder", "item", "", "f", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/q1$a;Ljo/h0;)V", "ctaText", "detailName", "Lcom/disney/wdpro/analytics/m;", "b", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/analytics/m;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "d", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q1 implements com.disney.wdpro.commons.adapter.c<a, SpecialTicketsEventItem> {

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/q1$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/q1;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setTitle", "(Landroid/widget/TextView;)V", "content", "d", "setContent", "Landroid/widget/Button;", "availableButton", "Landroid/widget/Button;", "c", "()Landroid/widget/Button;", "setAvailableButton", "(Landroid/widget/Button;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.g0 {

        @NotNull
        private Button availableButton;

        @NotNull
        private TextView content;
        final /* synthetic */ q1 this$0;

        @NotNull
        private TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull q1 q1Var, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_special_tickets_event, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = q1Var;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(j2.special_ticket_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(j2.special_ticket_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.content = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(j2.special_ticket_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.availableButton = (Button) viewFindViewById3;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Button getAvailableButton() {
            return this.availableButton;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextView getContent() {
            return this.content;
        }

        @NotNull
        public final TextView getTitle() {
            return this.title;
        }
    }

    @Inject
    public q1() {
    }

    private final IntentNavigationEntry e(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(a aVar, q1 q1Var, String str, SpecialTicketsEventItem specialTicketsEventItem, String str2, View view) {
        com.disney.wdpro.facilityui.fragments.detail.p pVarM;
        ro.x xVarG;
        com.disney.wdpro.support.recyclerview.h.d(aVar).onItemClicked(q1Var.e(str), specialTicketsEventItem);
        com.disney.wdpro.analytics.k kVarD = q1Var.d();
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = specialTicketsEventItem.getFinderDetailViewModel();
        kVarD.l(q1Var.b(str2, (finderDetailViewModel == null || (pVarM = finderDetailViewModel.m()) == null || (xVarG = pVarM.g()) == null) ? null : xVarG.getName()));
    }

    @NotNull
    public final com.disney.wdpro.analytics.m b(@Nullable String ctaText, @Nullable String detailName) {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(Intrinsics.areEqual(ctaText, "Merchandise Mobile Checkout") ? "MerchandiseMobileCheckout" : "DetailPageCTA").c(AnalyticsConstants.LINK_CATEGORY, "Finder").c("page.detailname", detailName).c("button.text", ctaText).d();
        Intrinsics.checkNotNullExpressionValue(mVarD, "build(...)");
        return mVarD;
    }

    @NotNull
    public final com.disney.wdpro.analytics.k d() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final a holder, @NotNull final SpecialTicketsEventItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = item.getFinderDetailViewModel();
        String strA = finderDetailViewModel != null ? finderDetailViewModel.A() : null;
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel2 = item.getFinderDetailViewModel();
        String strZ = finderDetailViewModel2 != null ? finderDetailViewModel2.z() : null;
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel3 = item.getFinderDetailViewModel();
        final String strY = finderDetailViewModel3 != null ? finderDetailViewModel3.y() : null;
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel4 = item.getFinderDetailViewModel();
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
        holder.getAvailableButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q1.g(holder, this, strX, item, strY, view);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(this, parent);
    }
}
