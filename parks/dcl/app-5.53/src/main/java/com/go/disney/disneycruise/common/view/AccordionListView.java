package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.AccordionViewDA;
import com.go.disney.disneycruise.common.adapter.AccordionViewRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerDA;
import com.go.disney.disneycruise.common.model.AccordionViewState;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.util.CommonDividerItemDecoration;
import com.go.disney.disneycruise.widget.AccordionViewStateListener;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccordionListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/common/view/AccordionListView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "addDividerItemDecoration", "()V", "hyperlinkClickListener", "setHyperLinkClickListener", "(Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;)V", "accordionViewStateListener", "setAccordionViewStateListener", "(Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;)V", "", "Lcom/go/disney/disneycruise/common/adapter/AccordionViewRM;", "accordionViewRMs", "setAccordionList", "(Ljava/util/List;)V", "", "url", "onHyperlinkClicked", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/AccordionViewState;", "accordionViewState", "onToggle", "(Lcom/go/disney/disneycruise/common/model/AccordionViewState;)V", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "accordionListAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AccordionListView extends RecyclerView implements OnHyperlinkClickListener, AccordionViewStateListener {
    private final DclBaseAdapter accordionListAdapter;
    private AccordionViewStateListener accordionViewStateListener;
    private OnHyperlinkClickListener hyperlinkClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AccordionListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(159, new AccordionViewDA(this, this)), TuplesKt.to(103, new ListItemDividerDA())});
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DclBaseAdapter dclBaseAdapter = new DclBaseAdapter(mapMapOf, context2);
        this.accordionListAdapter = dclBaseAdapter;
        setAdapter(dclBaseAdapter);
        addDividerItemDecoration();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addDividerItemDecoration() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addItemDecoration(new CommonDividerItemDecoration(context, true));
    }

    public final void setHyperLinkClickListener(OnHyperlinkClickListener hyperlinkClickListener) {
        this.hyperlinkClickListener = hyperlinkClickListener;
    }

    public final void setAccordionViewStateListener(AccordionViewStateListener accordionViewStateListener) {
        this.accordionViewStateListener = accordionViewStateListener;
    }

    public final void setAccordionList(List<AccordionViewRM> accordionViewRMs) {
        Intrinsics.checkNotNullParameter(accordionViewRMs, "accordionViewRMs");
        this.accordionListAdapter.setItems(accordionViewRMs);
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
        OnHyperlinkClickListener onHyperlinkClickListener = this.hyperlinkClickListener;
        if (onHyperlinkClickListener != null) {
            onHyperlinkClickListener.onHyperlinkClicked(url);
        }
    }

    @Override // com.go.disney.disneycruise.widget.AccordionViewStateListener
    public void onToggle(AccordionViewState accordionViewState) {
        Intrinsics.checkNotNullParameter(accordionViewState, "accordionViewState");
        AccordionViewStateListener accordionViewStateListener = this.accordionViewStateListener;
        if (accordionViewStateListener != null) {
            accordionViewStateListener.onToggle(accordionViewState);
        }
    }
}
