package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableCopyParagraphView;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0015\u0016\u0017B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "", "layoutId", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieAdapterListener;", "norgieAdapterListener", "<init>", "(ILcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieAdapterListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewHolder;Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;)V", "I", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieAdapterListener;", "ExpandableNorgieAdapterListener", "ExpandableNorgieViewType", "ExpandableNorgieViewHolder", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpandableNorgieAdapter implements com.disney.wdpro.commons.adapter.c<ExpandableNorgieViewHolder, ExpandableNorgieViewType> {
    private final int layoutId;

    @Nullable
    private ExpandableNorgieAdapterListener norgieAdapterListener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieAdapterListener;", "", "onStateChanged", "", "firstTime", "", "item", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ExpandableNorgieAdapterListener {
        void onStateChanged(boolean firstTime, @Nullable ExpandableNorgieViewType item);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter;Landroid/view/ViewGroup;)V", "expandableLayout", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableCopyParagraphView;", "getExpandableLayout", "()Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableCopyParagraphView;", "item", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "getItem", "()Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "setItem", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ExpandableNorgieViewHolder extends FadeViewHolder {

        @NotNull
        private final ExpandableCopyParagraphView expandableLayout;

        @Nullable
        private ExpandableNorgieViewType item;
        final /* synthetic */ ExpandableNorgieAdapter this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ExpandableNorgieViewHolder(@NotNull final ExpandableNorgieAdapter expandableNorgieAdapter, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = expandableNorgieAdapter;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(expandableNorgieAdapter.layoutId, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            super(viewInflate);
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.expandable_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ExpandableCopyParagraphView expandableCopyParagraphView = (ExpandableCopyParagraphView) viewFindViewById;
            this.expandableLayout = expandableCopyParagraphView;
            expandableCopyParagraphView.setExpandedContentDescription(false);
            expandableCopyParagraphView.setOnExpandableViewToggleListener(new ExpandableLayout.OnExpandableViewToggleListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.ExpandableNorgieAdapter.ExpandableNorgieViewHolder.1
                private final void stateChanged(boolean firstTime, boolean expanded, ExpandableNorgieViewType item) {
                    item.setExpanded(expanded);
                    ExpandableNorgieViewHolder.this.getExpandableLayout().setExpandedContentDescription(expanded);
                    ExpandableNorgieAdapterListener expandableNorgieAdapterListener = expandableNorgieAdapter.norgieAdapterListener;
                    if (expandableNorgieAdapterListener != null) {
                        expandableNorgieAdapterListener.onStateChanged(firstTime, item);
                    }
                }

                @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.OnExpandableViewToggleListener
                public void onCollapsed(boolean firstTime) {
                    ExpandableNorgieViewType item = ExpandableNorgieViewHolder.this.getItem();
                    Intrinsics.checkNotNull(item);
                    stateChanged(firstTime, false, item);
                }

                @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.OnExpandableViewToggleListener
                public void onExpanded(boolean firstTime) {
                    ExpandableNorgieViewType item = ExpandableNorgieViewHolder.this.getItem();
                    Intrinsics.checkNotNull(item);
                    stateChanged(firstTime, true, item);
                }
            });
        }

        @NotNull
        public final ExpandableCopyParagraphView getExpandableLayout() {
            return this.expandableLayout;
        }

        @Nullable
        public final ExpandableNorgieViewType getItem() {
            return this.item;
        }

        public final void setItem(@Nullable ExpandableNorgieViewType expandableNorgieViewType) {
            this.item = expandableNorgieViewType;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "viewType", "", "<init>", "(I)V", "expanded", "", "getExpanded", "()Z", "setExpanded", "(Z)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ExpandableNorgieViewType extends FadeRecyclerViewType {
        private boolean expanded;

        public ExpandableNorgieViewType(int i) {
            super(i);
        }

        public final boolean getExpanded() {
            return this.expanded;
        }

        public final void setExpanded(boolean z) {
            this.expanded = z;
        }
    }

    public ExpandableNorgieAdapter(int i, @Nullable ExpandableNorgieAdapterListener expandableNorgieAdapterListener) {
        this.layoutId = i;
        this.norgieAdapterListener = expandableNorgieAdapterListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ExpandableNorgieViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ExpandableNorgieViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ExpandableNorgieViewHolder holder, @NotNull ExpandableNorgieViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setItem(item);
        holder.getExpandableLayout().toggleExpandedView(!item.getExpanded(), true);
        holder.changeFade(item.getFade());
    }

    public /* synthetic */ ExpandableNorgieAdapter(int i, ExpandableNorgieAdapterListener expandableNorgieAdapterListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : expandableNorgieAdapterListener);
    }
}
