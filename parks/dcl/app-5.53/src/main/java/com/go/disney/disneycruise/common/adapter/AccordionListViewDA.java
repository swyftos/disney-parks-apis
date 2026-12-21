package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.AccordionListView;
import com.go.disney.disneycruise.widget.AccordionViewStateListener;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AccordionListViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u0011B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/AccordionListViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/AccordionListViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/AccordionListViewRM;", "onHyperlinkClickListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "accordionViewStateListener", "Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "accordionListViewRM", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AccordionListViewDA implements DelegateAdapter<ViewHolder, AccordionListViewRM> {
    private final AccordionViewStateListener accordionViewStateListener;
    private final OnHyperlinkClickListener onHyperlinkClickListener;

    /* JADX WARN: Multi-variable type inference failed */
    public AccordionListViewDA() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public AccordionListViewDA(OnHyperlinkClickListener onHyperlinkClickListener, AccordionViewStateListener accordionViewStateListener) {
        this.onHyperlinkClickListener = onHyperlinkClickListener;
        this.accordionViewStateListener = accordionViewStateListener;
    }

    public /* synthetic */ AccordionListViewDA(OnHyperlinkClickListener onHyperlinkClickListener, AccordionViewStateListener accordionViewStateListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : onHyperlinkClickListener, (i & 2) != 0 ? null : accordionViewStateListener);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.layout_accordion_list_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, AccordionListViewRM accordionListViewRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(accordionListViewRM);
    }

    /* JADX INFO: compiled from: AccordionListViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/AccordionListViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/AccordionListViewDA;Landroid/view/View;)V", "bind", "", "accordionListViewRM", "Lcom/go/disney/disneycruise/common/adapter/AccordionListViewRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nAccordionListViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccordionListViewDA.kt\ncom/go/disney/disneycruise/common/adapter/AccordionListViewDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ AccordionListViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(AccordionListViewDA accordionListViewDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = accordionListViewDA;
        }

        public final void bind(AccordionListViewRM accordionListViewRM) {
            List<AccordionViewRM> accordionViewRMs;
            Object obj = ((RecyclerView.ViewHolder) this).itemView;
            if (obj instanceof AccordionListView) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.AccordionListView");
                ((AccordionListView) obj).setHyperLinkClickListener(this.this$0.onHyperlinkClickListener);
                Object obj2 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.AccordionListView");
                ((AccordionListView) obj2).setAccordionViewStateListener(this.this$0.accordionViewStateListener);
                if (accordionListViewRM == null || (accordionViewRMs = accordionListViewRM.getAccordionViewRMs()) == null) {
                    return;
                }
                Object obj3 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.AccordionListView");
                ((AccordionListView) obj3).setAccordionList(accordionViewRMs);
            }
        }
    }
}
