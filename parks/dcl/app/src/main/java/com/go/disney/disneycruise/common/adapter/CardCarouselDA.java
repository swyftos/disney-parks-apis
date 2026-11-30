package com.go.disney.disneycruise.common.adapter;

import android.view.ViewGroup;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.view.CarouselView;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: CardCarouselDA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CardCarouselDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CardCarouselDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CardCarouselRM;", "delegateEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;)V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardCarouselDA implements DelegateAdapter<ViewHolder, CardCarouselRM> {
    private final DelegateCarouselEventListener delegateEventListener;

    public CardCarouselDA(DelegateCarouselEventListener delegateEventListener) {
        Intrinsics.checkNotNullParameter(delegateEventListener, "delegateEventListener");
        this.delegateEventListener = delegateEventListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, CardCarouselRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: CardCarouselDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CardCarouselDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CardCarouselRM;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CardCarouselDA;Landroid/view/ViewGroup;)V", Bind.ELEMENT, "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends LayoutViewHolder<CardCarouselRM> {
        final /* synthetic */ CardCarouselDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CardCarouselDA cardCarouselDA, ViewGroup parent) {
            super(parent, R$layout.layout_carousel_view);
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = cardCarouselDA;
        }

        public void bind$dcl_commons_release(CardCarouselRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            CarouselView carouselView = (CarouselView) this.itemView.findViewById(R$id.carouselView);
            carouselView.setEventListener(this.this$0.delegateEventListener);
            carouselView.render(item);
        }
    }
}
