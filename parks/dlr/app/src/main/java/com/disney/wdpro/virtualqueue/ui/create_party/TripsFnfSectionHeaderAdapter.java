package com.disney.wdpro.virtualqueue.ui.create_party;

import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil;
import com.disney.wdpro.virtualqueue.databinding.VqTripsFnfSectionHeaderBinding;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleAdapter;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0002\u0014\u0015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u001c\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsFnfSectionHeaderAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/sticky_headers/ViewTypeStickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "actions", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsFnfSectionHeaderAdapter$TripsFnfActions;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsFnfSectionHeaderAdapter$TripsFnfActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "onBindStickyHeaderViewHolder", "type", "TripsFnfActions", "TripsFnfViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripsFnfSectionHeaderAdapter extends AccessibleAdapter implements ViewTypeStickyHeaderDelegateAdapter<AnimateRecyclerViewHolder, SectionHeaderAdapter.SectionHeaderViewItem> {
    public static final int $stable = 8;

    @NotNull
    private final TripsFnfActions actions;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsFnfSectionHeaderAdapter$TripsFnfActions;", "", "onFnfToggleExpanded", "", "isFnfExpanded", "", "hasTripPartySection", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TripsFnfActions {
        /* JADX INFO: renamed from: hasTripPartySection */
        boolean getHasPreExistingTripParty();

        /* JADX INFO: renamed from: isFnfExpanded */
        boolean getFnfExpanded();

        void onFnfToggleExpanded();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsFnfSectionHeaderAdapter$TripsFnfViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqTripsFnfSectionHeaderBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqTripsFnfSectionHeaderBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqTripsFnfSectionHeaderBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TripsFnfViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqTripsFnfSectionHeaderBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public TripsFnfViewHolder(@NotNull VqTripsFnfSectionHeaderBinding vqTripsFnfSectionHeaderBinding) {
            Intrinsics.checkNotNullParameter(vqTripsFnfSectionHeaderBinding, "binding");
            LinearLayout root = vqTripsFnfSectionHeaderBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqTripsFnfSectionHeaderBinding;
        }

        @NotNull
        public final VqTripsFnfSectionHeaderBinding getBinding() {
            return this.binding;
        }
    }

    public TripsFnfSectionHeaderAdapter(@NotNull TripsFnfActions tripsFnfActions, @NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(tripsFnfActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.actions = tripsFnfActions;
        this.vqThemer = virtualQueueThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0$0(TripsFnfSectionHeaderAdapter tripsFnfSectionHeaderAdapter, View view) {
        tripsFnfSectionHeaderAdapter.actions.onFnfToggleExpanded();
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(@Nullable AnimateRecyclerViewHolder holder, @Nullable SectionHeaderAdapter.SectionHeaderViewItem type) {
        if (type != null) {
            if ((holder instanceof TripsFnfViewHolder ? (TripsFnfViewHolder) holder : null) != null) {
                onBindViewHolder(holder, type);
                TripsFnfViewHolder tripsFnfViewHolder = (TripsFnfViewHolder) holder;
                VqTripsFnfSectionHeaderBinding binding = tripsFnfViewHolder.getBinding();
                binding.topLine.setVisibility(8);
                if (!type.getHideHeaderText()) {
                    binding.bottomShadow.setVisibility(0);
                }
                tripsFnfViewHolder.setAnimate(false);
            }
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqTripsFnfSectionHeaderBinding vqTripsFnfSectionHeaderBindingInflate = VqTripsFnfSectionHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqTripsFnfSectionHeaderBindingInflate, "inflate(...)");
        return new TripsFnfViewHolder(vqTripsFnfSectionHeaderBindingInflate);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, @NotNull SectionHeaderAdapter.SectionHeaderViewItem item) {
        String string$default;
        final String string$default2;
        Spanned peptasiaIcon$default;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((holder instanceof TripsFnfViewHolder ? (TripsFnfViewHolder) holder : null) != null) {
            final boolean fnfExpanded = this.actions.getFnfExpanded();
            boolean hasPreExistingTripParty = this.actions.getHasPreExistingTripParty();
            VqTripsFnfSectionHeaderBinding binding = ((TripsFnfViewHolder) holder).getBinding();
            binding.titleText.setText(item.getHeaderString());
            binding.titleText.setVisibility(item.getHideHeaderText() ? 8 : 0);
            binding.topLine.setVisibility(8);
            binding.bottomShadow.setVisibility(8);
            holder.setAnimate(true);
            if (hasPreExistingTripParty) {
                if (fnfExpanded) {
                    peptasiaIcon$default = VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.CreatePartyDownArrowIcon, null, 2, null);
                } else {
                    peptasiaIcon$default = VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.CreatePartyRightArrowIcon, null, 2, null);
                }
                binding.chevron.setText(peptasiaIcon$default);
                binding.chevron.setRotation(0.0f);
                binding.chevron.setVisibility(0);
                binding.sectionHeader.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.create_party.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TripsFnfSectionHeaderAdapter.onBindViewHolder$lambda$0$0$0(this.a, view);
                    }
                });
                binding.sectionHeader.setClickable(true);
            } else {
                binding.chevron.setVisibility(8);
                binding.sectionHeader.setOnClickListener(null);
                binding.sectionHeader.setClickable(false);
            }
            if (hasPreExistingTripParty) {
                if (fnfExpanded) {
                    string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyOpenAccessibility, null, false, 6, null);
                } else {
                    string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyCloseAccessibilityAndroid, null, false, 6, null);
                }
                if (fnfExpanded) {
                    string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripFnfCollapsibleDoubleTapCloseHintAccessibility, null, false, 6, null);
                } else {
                    string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripFnfCollapsibleDoubleTapOpenHintAccessibility, null, false, 6, null);
                }
                handleAccessibilityUpdate(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripFnfTitle, null, false, 6, null) + TicketsAndPassesAccessibilityUtil.LABEL_SEPARATOR + string$default, holder, item);
                binding.sectionHeader.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.virtualqueue.ui.create_party.TripsFnfSectionHeaderAdapter$onBindViewHolder$1$1$2
                    @Override // android.view.View.AccessibilityDelegate
                    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.setHeading(true);
                        info.addAction(fnfExpanded ? new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE.getId(), string$default2) : new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND.getId(), string$default2));
                    }
                });
            } else {
                handleAccessibilityUpdate(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripFnfTitle, null, false, 6, null), holder, item);
                binding.sectionHeader.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.virtualqueue.ui.create_party.TripsFnfSectionHeaderAdapter$onBindViewHolder$1$1$3
                    @Override // android.view.View.AccessibilityDelegate
                    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.setHeading(true);
                    }
                });
            }
            binding.sectionHeader.setImportantForAccessibility(item.getHideHeaderText() ? 2 : 1);
        }
    }
}
