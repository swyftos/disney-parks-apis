package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMEPItem;
import com.disney.wdpro.profile_ui.ui.views.AccessibilityStatefulBehavior;
import com.disney.wdpro.profile_ui.utils.ProfileUIViewUtils;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Deprecated(message = "")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter$LinkMEPViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMEPItem;", "Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter$OnLinkMEPClickListener;", "onLinkMEPClickListener", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter$OnLinkMEPClickListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter$LinkMEPViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter$LinkMEPViewHolder;Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMEPItem;)V", "Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter$OnLinkMEPClickListener;", "LinkMEPViewHolder", "OnLinkMEPClickListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkMEPDelegateAdapter implements com.disney.wdpro.commons.adapter.c<LinkMEPViewHolder, LinkMEPItem> {

    @NotNull
    private final OnLinkMEPClickListener onLinkMEPClickListener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter$LinkMEPViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parentView", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/profile_ui/ui/views/AccessibilityStatefulBehavior;", "linkMepText", "Lcom/disney/wdpro/profile_ui/ui/views/AccessibilityStatefulBehavior;", "getLinkMepText", "()Lcom/disney/wdpro/profile_ui/ui/views/AccessibilityStatefulBehavior;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMEPItem;", "item", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMEPItem;", "getItem", "()Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMEPItem;", "setItem", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMEPItem;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class LinkMEPViewHolder extends RecyclerView.g0 {
        public LinkMEPItem item;

        @NotNull
        private final AccessibilityStatefulBehavior linkMepText;
        final /* synthetic */ LinkMEPDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkMEPViewHolder(@NotNull final LinkMEPDelegateAdapter linkMEPDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_link_mep, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parentView");
            this.this$0 = linkMEPDelegateAdapter;
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.link_mep_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            String string = context.getString(R.string.profile_accessibility_link_mep_desc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(R.string.empty_string);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = context.getString(R.string.accessibility_button_suffix);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            AccessibilityStatefulBehavior accessibilityStatefulBehavior = new AccessibilityStatefulBehavior((TextView) viewFindViewById, string, string2, string3);
            this.linkMepText = accessibilityStatefulBehavior;
            accessibilityStatefulBehavior.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.adapters.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LinkMEPDelegateAdapter.LinkMEPViewHolder._init_$lambda$0(this.a, linkMEPDelegateAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(LinkMEPViewHolder linkMEPViewHolder, LinkMEPDelegateAdapter linkMEPDelegateAdapter, View view) {
            if (linkMEPViewHolder.getItem().isMepLinked()) {
                return;
            }
            linkMEPDelegateAdapter.onLinkMEPClickListener.onLinkMEPClick();
        }

        @NotNull
        public final LinkMEPItem getItem() {
            LinkMEPItem linkMEPItem = this.item;
            if (linkMEPItem != null) {
                return linkMEPItem;
            }
            Intrinsics.throwUninitializedPropertyAccessException("item");
            return null;
        }

        @NotNull
        public final AccessibilityStatefulBehavior getLinkMepText() {
            return this.linkMepText;
        }

        public final void setItem(@NotNull LinkMEPItem linkMEPItem) {
            Intrinsics.checkNotNullParameter(linkMEPItem, "<set-?>");
            this.item = linkMEPItem;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LinkMEPDelegateAdapter$OnLinkMEPClickListener;", "", "onLinkMEPClick", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnLinkMEPClickListener {
        void onLinkMEPClick();
    }

    public LinkMEPDelegateAdapter(@NotNull OnLinkMEPClickListener onLinkMEPClickListener) {
        Intrinsics.checkNotNullParameter(onLinkMEPClickListener, "onLinkMEPClickListener");
        this.onLinkMEPClickListener = onLinkMEPClickListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public LinkMEPViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new LinkMEPViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull LinkMEPViewHolder holder, @NotNull LinkMEPItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zIsMepLinked = item.isMepLinked();
        holder.setItem(item);
        holder.getLinkMepText().setEnabled(!zIsMepLinked);
        ProfileUIViewUtils.setTextAppearance(holder.getLinkMepText().getView(), zIsMepLinked ? R.style.TWDCFont_Heavy_C1_L : R.style.TWDCFont_Heavy_C1_N);
    }
}
