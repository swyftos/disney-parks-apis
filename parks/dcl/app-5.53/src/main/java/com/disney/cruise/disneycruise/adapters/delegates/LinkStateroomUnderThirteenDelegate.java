package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.LinkStateroomUnderThirteenRM;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.widget.IconRightLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkStateroomUnderThirteenDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$ViewHolder;", "Lcom/disney/cruise/disneycruise/adapters/LinkStateroomUnderThirteenRM;", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$OnInteractionListener;", "listener", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$OnInteractionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$ViewHolder;", "holder", "linkStateroomUnderThirteenRM", "", "onBindViewHolder", "(Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$ViewHolder;Lcom/disney/cruise/disneycruise/adapters/LinkStateroomUnderThirteenRM;)V", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$OnInteractionListener;", "getListener", "()Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$OnInteractionListener;", "setListener", "OnInteractionListener", "ViewHolder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LinkStateroomUnderThirteenDelegate implements DelegateAdapter<ViewHolder, LinkStateroomUnderThirteenRM> {
    private OnInteractionListener listener;

    /* JADX INFO: compiled from: LinkStateroomUnderThirteenDelegate.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$OnInteractionListener;", "", "onViewClickListener", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnInteractionListener {
        void onViewClickListener();
    }

    public LinkStateroomUnderThirteenDelegate(OnInteractionListener onInteractionListener) {
        Intrinsics.checkNotNullParameter(onInteractionListener, "listener");
        this.listener = onInteractionListener;
    }

    public final OnInteractionListener getListener() {
        return this.listener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, LinkStateroomUnderThirteenRM linkStateroomUnderThirteenRM) {
        if (holder != null) {
            holder.bind();
        }
    }

    /* JADX INFO: compiled from: LinkStateroomUnderThirteenDelegate.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomUnderThirteenDelegate;Landroid/view/ViewGroup;)V", "", "bind", "()V", "Lcom/go/disney/disneycruise/widget/IconRightLink;", "whereDoIFindCTA", "Lcom/go/disney/disneycruise/widget/IconRightLink;", "getWhereDoIFindCTA", "()Lcom/go/disney/disneycruise/widget/IconRightLink;", "setWhereDoIFindCTA", "(Lcom/go/disney/disneycruise/widget/IconRightLink;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "accessibilityContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getAccessibilityContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setAccessibilityContainer", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private ConstraintLayout accessibilityContainer;
        final /* synthetic */ LinkStateroomUnderThirteenDelegate this$0;
        private IconRightLink whereDoIFindCTA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(LinkStateroomUnderThirteenDelegate linkStateroomUnderThirteenDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_link_stateroom, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = linkStateroomUnderThirteenDelegate;
            IconRightLink iconRightLinkFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.cta_where_do_i_find);
            Intrinsics.checkNotNullExpressionValue(iconRightLinkFindViewById, "findViewById(...)");
            this.whereDoIFindCTA = iconRightLinkFindViewById;
            ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.accessibility_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.accessibilityContainer = constraintLayoutFindViewById;
        }

        public final ConstraintLayout getAccessibilityContainer() {
            return this.accessibilityContainer;
        }

        public final void bind() {
            ConstraintLayout constraintLayout = this.accessibilityContainer;
            constraintLayout.setContentDescription(constraintLayout.getContext().getString(R$string.you_re_almost_there) + "\n" + this.accessibilityContainer.getContext().getString(R$string.error_text_description));
            this.accessibilityContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomUnderThirteenDelegate$ViewHolder$bind$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    this.this$0.getAccessibilityContainer().sendAccessibilityEvent(8);
                    this.this$0.getAccessibilityContainer().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
            IconRightLink iconRightLink = this.whereDoIFindCTA;
            final LinkStateroomUnderThirteenDelegate linkStateroomUnderThirteenDelegate = this.this$0;
            iconRightLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomUnderThirteenDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LinkStateroomUnderThirteenDelegate.ViewHolder.bind$lambda$0(linkStateroomUnderThirteenDelegate, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(LinkStateroomUnderThirteenDelegate linkStateroomUnderThirteenDelegate, View view) {
            linkStateroomUnderThirteenDelegate.getListener().onViewClickListener();
        }
    }
}
