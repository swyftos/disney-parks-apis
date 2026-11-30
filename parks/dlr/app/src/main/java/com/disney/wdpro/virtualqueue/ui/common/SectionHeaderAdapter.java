package com.disney.wdpro.virtualqueue.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.virtualqueue.core.fragments.HubLandingFragment;
import com.disney.wdpro.virtualqueue.databinding.VqCommonSectionHeaderBinding;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0003\u0014\u0015\u0016B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u001c\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/sticky_headers/ViewTypeStickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "actions", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderActions;", "<init>", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderActions;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "onBindStickyHeaderViewHolder", "type", "SectionHeaderActions", "SectionHeaderViewItem", "SectionHeaderViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SectionHeaderAdapter extends AccessibleAdapter implements ViewTypeStickyHeaderDelegateAdapter<AnimateRecyclerViewHolder, SectionHeaderViewItem> {
    public static final int $stable = 8;

    @Nullable
    private final SectionHeaderActions actions;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderActions;", "", "isGuestSelected", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SectionHeaderActions {
        boolean isGuestSelected();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonSectionHeaderBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCommonSectionHeaderBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonSectionHeaderBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SectionHeaderViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCommonSectionHeaderBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public SectionHeaderViewHolder(@NotNull VqCommonSectionHeaderBinding vqCommonSectionHeaderBinding) {
            Intrinsics.checkNotNullParameter(vqCommonSectionHeaderBinding, "binding");
            LinearLayout root = vqCommonSectionHeaderBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCommonSectionHeaderBinding;
        }

        @NotNull
        public final VqCommonSectionHeaderBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "viewType", "", "headerString", "", "<init>", "(ILjava/lang/String;)V", "getHeaderString$virtual_queue_lib_release", "()Ljava/lang/String;", "setHeaderString$virtual_queue_lib_release", "(Ljava/lang/String;)V", "hideHeaderText", "", "getHideHeaderText", "()Z", "setHideHeaderText", "(Z)V", "getViewType", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SectionHeaderViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private String headerString;
        private boolean hideHeaderText;
        private final int viewType;

        public SectionHeaderViewItem(int i, @NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "headerString");
            this.viewType = i;
            this.headerString = str;
        }

        @NotNull
        /* JADX INFO: renamed from: getHeaderString$virtual_queue_lib_release, reason: from getter */
        public final String getHeaderString() {
            return this.headerString;
        }

        public final boolean getHideHeaderText() {
            return this.hideHeaderText;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return this.viewType;
        }

        public final void setHeaderString$virtual_queue_lib_release(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.headerString = str;
        }

        public final void setHideHeaderText(boolean z) {
            this.hideHeaderText = z;
        }
    }

    public SectionHeaderAdapter(@NotNull VirtualQueueThemer virtualQueueThemer, @Nullable SectionHeaderActions sectionHeaderActions) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.vqThemer = virtualQueueThemer;
        this.actions = sectionHeaderActions;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(@Nullable AnimateRecyclerViewHolder holder, @Nullable SectionHeaderViewItem type) {
        if (type != null) {
            if ((holder instanceof SectionHeaderViewHolder ? (SectionHeaderViewHolder) holder : null) != null) {
                onBindViewHolder(holder, type);
                SectionHeaderViewHolder sectionHeaderViewHolder = (SectionHeaderViewHolder) holder;
                VqCommonSectionHeaderBinding binding = sectionHeaderViewHolder.getBinding();
                binding.topLine.setVisibility(8);
                if (!type.getHideHeaderText()) {
                    binding.bottomShadow.setVisibility(0);
                }
                sectionHeaderViewHolder.setAnimate(false);
            }
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCommonSectionHeaderBinding vqCommonSectionHeaderBindingInflate = VqCommonSectionHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCommonSectionHeaderBindingInflate, "inflate(...)");
        return new SectionHeaderViewHolder(vqCommonSectionHeaderBindingInflate);
    }

    public /* synthetic */ SectionHeaderAdapter(VirtualQueueThemer virtualQueueThemer, SectionHeaderActions sectionHeaderActions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(virtualQueueThemer, (i & 2) != 0 ? null : sectionHeaderActions);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, @NotNull SectionHeaderViewItem item) {
        String headerString;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((holder instanceof SectionHeaderViewHolder ? (SectionHeaderViewHolder) holder : null) != null) {
            handleAccessibilityUpdate(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonHeadingAccessibility, MapsKt.mapOf(TuplesKt.to(HubLandingFragment.HEADER_TITLE, item.getHeaderString())), null, false, 12, null), holder, item);
            VqCommonSectionHeaderBinding binding = ((SectionHeaderViewHolder) holder).getBinding();
            TextView textView = binding.titleText;
            SectionHeaderActions sectionHeaderActions = this.actions;
            if (sectionHeaderActions != null && !sectionHeaderActions.isGuestSelected() && item.getViewType() == 10033) {
                headerString = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.AlternateNotInPartyHeader, null, false, 6, null);
            } else {
                headerString = item.getHeaderString();
            }
            textView.setText(headerString);
            binding.titleText.setVisibility(item.getHideHeaderText() ? 8 : 0);
            binding.topLine.setVisibility(0);
            binding.bottomShadow.setVisibility(8);
            holder.setAnimate(true);
            binding.sectionHeader.setImportantForAccessibility(item.getHideHeaderText() ? 2 : 1);
        }
    }
}
