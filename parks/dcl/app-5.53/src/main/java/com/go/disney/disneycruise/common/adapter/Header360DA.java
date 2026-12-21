package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.view.Header360;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Header360DA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/Header360DA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/Header360DA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/Header360RM;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class Header360DA implements DelegateAdapter<ViewHolder, Header360RM> {
    private final DelegateClickEventListener delegateClickEventListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public Header360DA() {
        DelegateClickEventListener delegateClickEventListener = null;
        this(delegateClickEventListener, 1, delegateClickEventListener);
    }

    public Header360DA(DelegateClickEventListener delegateClickEventListener) {
        this.delegateClickEventListener = delegateClickEventListener;
    }

    public /* synthetic */ Header360DA(DelegateClickEventListener delegateClickEventListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : delegateClickEventListener);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, Header360RM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: Header360DA.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\u000eR\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/Header360DA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/Header360RM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/Header360DA;Landroid/view/ViewGroup;)V", "header360", "Lcom/go/disney/disneycruise/common/view/Header360;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/common/view/Header360;", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<Header360RM> {
        private final Header360 header360;
        final /* synthetic */ Header360DA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(Header360DA header360DA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_360_header_view);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = header360DA;
            this.header360 = (Header360) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.header360);
        }

        public void bind$dcl_commons_release(Header360RM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Header360 header360 = this.header360;
            final Header360DA header360DA = this.this$0;
            header360.render(item);
            final ActionEvent action = item.getAction();
            if (action != null) {
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.Header360DA$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Header360DA.ViewHolder.bind$lambda$2$lambda$1$lambda$0(header360DA, action, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2$lambda$1$lambda$0(Header360DA header360DA, ActionEvent actionEvent, View view) {
            DelegateClickEventListener delegateClickEventListener = header360DA.delegateClickEventListener;
            if (delegateClickEventListener != null) {
                delegateClickEventListener.onClickEvent(1117, actionEvent);
            }
        }
    }
}
