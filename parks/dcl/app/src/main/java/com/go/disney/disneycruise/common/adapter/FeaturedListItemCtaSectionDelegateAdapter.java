package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.common.view.FeaturedListItemCtaSection;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.xdatalayout.packet.DataLayout;

/* JADX INFO: compiled from: FeaturedListItemCtaSectionDelegateAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0013\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDelegateAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionRM;", "actionsListener", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;)V", "getActionsListener", "()Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeaturedListItemCtaSectionDelegateAdapter implements DelegateAdapter<ViewHolder, FeaturedListItemCtaSectionRM> {
    private final FeaturedListItemCtaDA.ActionsListener actionsListener;

    @Inject
    public FeaturedListItemCtaSectionDelegateAdapter(FeaturedListItemCtaDA.ActionsListener actionsListener) {
        this.actionsListener = actionsListener;
    }

    public final FeaturedListItemCtaDA.ActionsListener getActionsListener() {
        return this.actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, FeaturedListItemCtaSectionRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: FeaturedListItemCtaSectionDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDelegateAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionRM;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDelegateAdapter;Landroid/view/ViewGroup;)V", "featuredListItemCtaSection", "Lcom/go/disney/disneycruise/common/view/FeaturedListItemCtaSection;", Bind.ELEMENT, "", DataLayout.Section.ELEMENT, "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends LayoutViewHolder<FeaturedListItemCtaSectionRM> {
        private final FeaturedListItemCtaSection featuredListItemCtaSection;
        final /* synthetic */ FeaturedListItemCtaSectionDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FeaturedListItemCtaSectionDelegateAdapter featuredListItemCtaSectionDelegateAdapter, ViewGroup parent) {
            super(parent, R$layout.layout_featured_list_item_cta_section);
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = featuredListItemCtaSectionDelegateAdapter;
            View viewFindViewById = this.itemView.findViewById(R$id.moreFeaturedListItemCtaSection);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.featuredListItemCtaSection = (FeaturedListItemCtaSection) viewFindViewById;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void bind$dcl_commons_release(FeaturedListItemCtaSectionRM section) {
            Intrinsics.checkNotNullParameter(section, "section");
            if (this.this$0.getActionsListener() != null) {
                this.featuredListItemCtaSection.setActionListener(this.this$0.getActionsListener());
            }
            FeaturedListItemCtaSection featuredListItemCtaSection = this.featuredListItemCtaSection;
            List<RecyclerViewType> featireListItemCta = section.getFeatireListItemCta();
            Intrinsics.checkNotNull(featireListItemCta, "null cannot be cast to non-null type kotlin.collections.List<com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaRM>");
            featuredListItemCtaSection.setItemList(featireListItemCta);
        }
    }
}
