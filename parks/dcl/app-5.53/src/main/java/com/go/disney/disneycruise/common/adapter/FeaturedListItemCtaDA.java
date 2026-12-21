package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.view.FeaturedListItemCta;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeaturedListItemCtaDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaRM;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "actionsListener", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", "getActionsListener", "()Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", "setActionsListener", "(Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "ActionsListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FeaturedListItemCtaDA implements DelegateAdapter<ViewHolder, FeaturedListItemCtaRM> {
    private ActionsListener actionsListener;
    private final DelegateClickEventListener delegateClickEventListener;

    /* JADX INFO: compiled from: FeaturedListItemCtaDA.kt */
    @Deprecated(message = "Use DelegateClickEventListener instead.")
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", "", "onFeaturedListItemCtaClicked", "", "item", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ActionsListener {
        void onFeaturedListItemCtaClicked(FeaturedListItemCtaRM item);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeaturedListItemCtaDA() {
        DelegateClickEventListener delegateClickEventListener = null;
        this(delegateClickEventListener, 1, delegateClickEventListener);
    }

    public FeaturedListItemCtaDA(DelegateClickEventListener delegateClickEventListener) {
        this.delegateClickEventListener = delegateClickEventListener;
    }

    public /* synthetic */ FeaturedListItemCtaDA(DelegateClickEventListener delegateClickEventListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : delegateClickEventListener);
    }

    public final ActionsListener getActionsListener() {
        return this.actionsListener;
    }

    public final void setActionsListener(ActionsListener actionsListener) {
        this.actionsListener = actionsListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, FeaturedListItemCtaRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: FeaturedListItemCtaDA.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\u000eR\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA;Landroid/view/ViewGroup;)V", "featuredListItemCta", "Lcom/go/disney/disneycruise/common/view/FeaturedListItemCta;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/common/view/FeaturedListItemCta;", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<FeaturedListItemCtaRM> {
        private final FeaturedListItemCta featuredListItemCta;
        final /* synthetic */ FeaturedListItemCtaDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FeaturedListItemCtaDA featuredListItemCtaDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_common_featured_list_item);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = featuredListItemCtaDA;
            this.featuredListItemCta = (FeaturedListItemCta) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.featured_list_item_cta);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.go.disney.disneycruise.common.view.FeaturedListItemCta] */
        public void bind$dcl_commons_release(final FeaturedListItemCtaRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ?? r0 = this.featuredListItemCta;
            final FeaturedListItemCtaDA featuredListItemCtaDA = this.this$0;
            r0.setTitle(item.getTitle());
            r0.setIcon(item.getIcon());
            r0.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeaturedListItemCtaDA.ViewHolder.bind$lambda$3$lambda$1(featuredListItemCtaDA, item, view);
                }
            });
            if (item.getContentDescription() != null) {
                r0.setContentDescription(item.getContentDescription());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3$lambda$1(FeaturedListItemCtaDA featuredListItemCtaDA, FeaturedListItemCtaRM featuredListItemCtaRM, View view) {
            DelegateClickEventListener delegateClickEventListener;
            ActionsListener actionsListener = featuredListItemCtaDA.getActionsListener();
            if (actionsListener != null) {
                actionsListener.onFeaturedListItemCtaClicked(featuredListItemCtaRM);
            }
            Template414 action = featuredListItemCtaRM.getAction();
            if (action == null || (delegateClickEventListener = featuredListItemCtaDA.delegateClickEventListener) == null) {
                return;
            }
            delegateClickEventListener.onClickEvent(1104, action);
        }
    }
}
