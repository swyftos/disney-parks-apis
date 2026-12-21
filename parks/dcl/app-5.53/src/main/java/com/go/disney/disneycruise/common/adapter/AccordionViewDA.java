package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AccordionViewState;
import com.go.disney.disneycruise.common.model.Collapsed;
import com.go.disney.disneycruise.common.model.Expanded;
import com.go.disney.disneycruise.common.view.AccordionView;
import com.go.disney.disneycruise.widget.AccordionViewStateListener;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccordionViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u0011B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/AccordionViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/AccordionViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/AccordionViewRM;", "onHyperlinkClickListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "accordionViewStateListener", "Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "accordionViewRM", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AccordionViewDA implements DelegateAdapter<ViewHolder, AccordionViewRM> {
    private final AccordionViewStateListener accordionViewStateListener;
    private final OnHyperlinkClickListener onHyperlinkClickListener;

    /* JADX WARN: Multi-variable type inference failed */
    public AccordionViewDA() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public AccordionViewDA(OnHyperlinkClickListener onHyperlinkClickListener, AccordionViewStateListener accordionViewStateListener) {
        this.onHyperlinkClickListener = onHyperlinkClickListener;
        this.accordionViewStateListener = accordionViewStateListener;
    }

    public /* synthetic */ AccordionViewDA(OnHyperlinkClickListener onHyperlinkClickListener, AccordionViewStateListener accordionViewStateListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : onHyperlinkClickListener, (i & 2) != 0 ? null : accordionViewStateListener);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.accordion_view_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, AccordionViewRM accordionViewRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(accordionViewRM);
    }

    /* JADX INFO: compiled from: AccordionViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/AccordionViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/AccordionViewDA;Landroid/view/View;)V", "bind", "", "accordionViewRM", "Lcom/go/disney/disneycruise/common/adapter/AccordionViewRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ AccordionViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(AccordionViewDA accordionViewDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = accordionViewDA;
        }

        public final void bind(AccordionViewRM accordionViewRM) {
            AccordionViewState collapsed;
            String titleContentDescription;
            Object obj = ((RecyclerView.ViewHolder) this).itemView;
            if (obj instanceof AccordionView) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.AccordionView");
                ((AccordionView) obj).setHyperLinkClickListener(this.this$0.onHyperlinkClickListener);
                Object obj2 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.AccordionView");
                ((AccordionView) obj2).setAccordionViewStateListener(this.this$0.accordionViewStateListener);
                if (accordionViewRM != null && (titleContentDescription = accordionViewRM.getTitleContentDescription()) != null) {
                    Object obj3 = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.AccordionView");
                    ((AccordionView) obj3).setTitleContentDescription(titleContentDescription);
                }
                Object obj4 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.AccordionView");
                AccordionView accordionView = (AccordionView) obj4;
                if (accordionViewRM != null && accordionViewRM.getExpanded()) {
                    collapsed = new Expanded(accordionViewRM.getTitle(), accordionViewRM.getMessage());
                } else {
                    collapsed = new Collapsed(accordionViewRM != null ? accordionViewRM.getTitle() : null, accordionViewRM != null ? accordionViewRM.getMessage() : null);
                }
                accordionView.render(collapsed);
            }
        }
    }
}
