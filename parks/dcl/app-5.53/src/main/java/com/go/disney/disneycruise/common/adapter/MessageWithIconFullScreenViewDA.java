package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.MessageWithIconViewState;
import com.go.disney.disneycruise.common.view.MessageWithIconView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MessageWithIconFullScreenViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u000eB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MessageWithIconFullScreenViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/MessageWithIconFullScreenViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/MessageWithIconFullScreenViewRM;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "messageWithIconViewRM", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MessageWithIconFullScreenViewDA implements DelegateAdapter<ViewHolder, MessageWithIconFullScreenViewRM>, Delegate<ViewHolder, MessageWithIconFullScreenViewRM> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.message_with_icon_full_screen_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, MessageWithIconFullScreenViewRM messageWithIconViewRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(messageWithIconViewRM);
    }

    /* JADX INFO: compiled from: MessageWithIconFullScreenViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MessageWithIconFullScreenViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/MessageWithIconFullScreenViewDA;Landroid/view/View;)V", "bind", "", "messageWithIconViewRM", "Lcom/go/disney/disneycruise/common/adapter/MessageWithIconFullScreenViewRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nMessageWithIconFullScreenViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageWithIconFullScreenViewDA.kt\ncom/go/disney/disneycruise/common/adapter/MessageWithIconFullScreenViewDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ MessageWithIconFullScreenViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(MessageWithIconFullScreenViewDA messageWithIconFullScreenViewDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = messageWithIconFullScreenViewDA;
        }

        public final void bind(MessageWithIconFullScreenViewRM messageWithIconViewRM) {
            MessageWithIconViewState messageWithIconViewState;
            if (!(((RecyclerView.ViewHolder) this).itemView instanceof MessageWithIconView) || messageWithIconViewRM == null || (messageWithIconViewState = messageWithIconViewRM.getMessageWithIconViewState()) == null) {
                return;
            }
            Object obj = ((RecyclerView.ViewHolder) this).itemView;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.MessageWithIconView");
            ((MessageWithIconView) obj).render(messageWithIconViewState);
        }
    }
}
