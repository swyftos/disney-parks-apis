package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.view.InfoTitleWithListView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InfoTitleWithListViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u000fB\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001e\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewRM;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "infoTitleWithListViewRM", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class InfoTitleWithListViewDA implements DelegateAdapter<ViewHolder, InfoTitleWithListViewRM> {
    private final DelegateClickEventListener delegateClickEventListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public InfoTitleWithListViewDA() {
        DelegateClickEventListener delegateClickEventListener = null;
        this(delegateClickEventListener, 1, delegateClickEventListener);
    }

    public InfoTitleWithListViewDA(DelegateClickEventListener delegateClickEventListener) {
        this.delegateClickEventListener = delegateClickEventListener;
    }

    public /* synthetic */ InfoTitleWithListViewDA(DelegateClickEventListener delegateClickEventListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : delegateClickEventListener);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.layout_info_title_with_list_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, InfoTitleWithListViewRM infoTitleWithListViewRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(infoTitleWithListViewRM);
    }

    /* JADX INFO: compiled from: InfoTitleWithListViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewDA;Landroid/view/View;)V", "bind", "", "infoTitleWithListViewRM", "Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nInfoTitleWithListViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfoTitleWithListViewDA.kt\ncom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ InfoTitleWithListViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(InfoTitleWithListViewDA infoTitleWithListViewDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = infoTitleWithListViewDA;
        }

        public final void bind(InfoTitleWithListViewRM infoTitleWithListViewRM) {
            String label;
            Object obj = ((RecyclerView.ViewHolder) this).itemView;
            if (!(obj instanceof InfoTitleWithListView) || infoTitleWithListViewRM == null) {
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.InfoTitleWithListView");
            ((InfoTitleWithListView) obj).setHeader(infoTitleWithListViewRM.getHeader());
            Object obj2 = ((RecyclerView.ViewHolder) this).itemView;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.InfoTitleWithListView");
            InfoTitleWithListView infoTitleWithListView = (InfoTitleWithListView) obj2;
            AssemblyButtonModel cta = infoTitleWithListViewRM.getCta();
            infoTitleWithListView.setCta((cta == null || (label = cta.getLabel()) == null) ? null : StringUtils.toHexIcon(label));
            Object obj3 = ((RecyclerView.ViewHolder) this).itemView;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.InfoTitleWithListView");
            ((InfoTitleWithListView) obj3).setCtaClickListener(this.this$0.delegateClickEventListener, infoTitleWithListViewRM.getCta());
            List<? extends RecyclerViewType> listItemWithPayForViewRMs = infoTitleWithListViewRM.getListItemWithPayForViewRMs();
            if (listItemWithPayForViewRMs != null) {
                Object obj4 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.InfoTitleWithListView");
                ((InfoTitleWithListView) obj4).setItems(listItemWithPayForViewRMs);
            }
            String ctaContentDescription = infoTitleWithListViewRM.getCtaContentDescription();
            if (ctaContentDescription != null) {
                Object obj5 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.InfoTitleWithListView");
                ((InfoTitleWithListView) obj5).setCtaContentDescription(ctaContentDescription);
            }
            String headerContentDescription = infoTitleWithListViewRM.getHeaderContentDescription();
            if (headerContentDescription != null) {
                Object obj6 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.InfoTitleWithListView");
                ((InfoTitleWithListView) obj6).setHeaderContentDescription(headerContentDescription);
            }
            Integer ctaId = infoTitleWithListViewRM.getCtaId();
            if (ctaId != null) {
                int iIntValue = ctaId.intValue();
                Object obj7 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.InfoTitleWithListView");
                ((InfoTitleWithListView) obj7).setCtaId(iIntValue);
            }
            Integer headerId = infoTitleWithListViewRM.getHeaderId();
            if (headerId != null) {
                int iIntValue2 = headerId.intValue();
                Object obj8 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.InfoTitleWithListView");
                ((InfoTitleWithListView) obj8).setTitleViewId(iIntValue2);
            }
        }
    }
}
