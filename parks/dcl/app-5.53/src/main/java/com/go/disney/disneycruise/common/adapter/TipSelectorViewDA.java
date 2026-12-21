package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.TipSelectorView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TipSelectorViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewRM;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Ljava/lang/Object;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewDA$ViewHolder;Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewRM;)V", "Ljava/lang/Object;", "getListener", "()Ljava/lang/Object;", "setListener", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nTipSelectorViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TipSelectorViewDA.kt\ncom/go/disney/disneycruise/common/adapter/TipSelectorViewDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class TipSelectorViewDA implements DelegateAdapter<ViewHolder, TipSelectorViewRM> {
    private Object listener;

    /* JADX WARN: Illegal instructions before constructor call */
    public TipSelectorViewDA() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    public TipSelectorViewDA(Object obj) {
        this.listener = obj;
    }

    public /* synthetic */ TipSelectorViewDA(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(R$layout.tip_selector_view_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, TipSelectorViewRM item) {
        if (item == null || holder == null) {
            return;
        }
        holder.bind(item, this.listener);
    }

    /* JADX INFO: compiled from: TipSelectorViewDA.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "tipSelectorViewRM", "Lcom/go/disney/disneycruise/common/adapter/TipSelectorViewRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nTipSelectorViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TipSelectorViewDA.kt\ncom/go/disney/disneycruise/common/adapter/TipSelectorViewDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.go.disney.disneycruise.common.view.TipSelectorView] */
        public final void bind(TipSelectorViewRM tipSelectorViewRM, Object listener) {
            Intrinsics.checkNotNullParameter(tipSelectorViewRM, "tipSelectorViewRM");
            Object obj = ((RecyclerView.ViewHolder) this).itemView;
            if (obj instanceof TipSelectorView) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.TipSelectorView");
                ?? r1 = (TipSelectorView) obj;
                r1.render(tipSelectorViewRM.getTipSelectorViewState());
                r1.setContentDescription(tipSelectorViewRM.getTipSelectorRootContentDescription());
                r1.setOtherAmountContentDescription(tipSelectorViewRM.getOtherAmountContentDescription());
                if (listener != null) {
                    r1.setTipSelectorListener(listener);
                }
            }
        }
    }
}
