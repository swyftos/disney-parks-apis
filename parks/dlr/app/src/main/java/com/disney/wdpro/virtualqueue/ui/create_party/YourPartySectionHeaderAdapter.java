package com.disney.wdpro.virtualqueue.ui.create_party;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.virtualqueue.core.fragments.HubLandingFragment;
import com.disney.wdpro.virtualqueue.databinding.VqCreatePartyYourPartyHeaderBinding;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/YourPartySectionHeaderAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter;", "actions", "Lcom/disney/wdpro/virtualqueue/ui/create_party/YourPartySectionHeaderAdapter$YourPartyActions;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/YourPartySectionHeaderAdapter$YourPartyActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "onCreateViewHolder", "Lcom/disney/wdpro/virtualqueue/ui/create_party/YourPartySectionHeaderAdapter$YourPartySectionHeaderViewHolder;", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "item", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "YourPartyActions", "YourPartySectionHeaderViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class YourPartySectionHeaderAdapter extends SectionHeaderAdapter {
    public static final int $stable = 8;

    @NotNull
    private final YourPartyActions actions;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/YourPartySectionHeaderAdapter$YourPartyActions;", "", "getYourPartySize", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface YourPartyActions {
        int getYourPartySize();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/YourPartySectionHeaderAdapter$YourPartySectionHeaderViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyYourPartyHeaderBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyYourPartyHeaderBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyYourPartyHeaderBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class YourPartySectionHeaderViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCreatePartyYourPartyHeaderBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public YourPartySectionHeaderViewHolder(@NotNull VqCreatePartyYourPartyHeaderBinding vqCreatePartyYourPartyHeaderBinding) {
            Intrinsics.checkNotNullParameter(vqCreatePartyYourPartyHeaderBinding, "binding");
            LinearLayout root = vqCreatePartyYourPartyHeaderBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCreatePartyYourPartyHeaderBinding;
        }

        @NotNull
        public final VqCreatePartyYourPartyHeaderBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YourPartySectionHeaderAdapter(@NotNull YourPartyActions yourPartyActions, @NotNull VirtualQueueThemer virtualQueueThemer) {
        super(virtualQueueThemer, null, 2, null);
        Intrinsics.checkNotNullParameter(yourPartyActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.actions = yourPartyActions;
        this.vqThemer = virtualQueueThemer;
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter, com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter, com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, @NotNull SectionHeaderAdapter.SectionHeaderViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((holder instanceof YourPartySectionHeaderViewHolder ? (YourPartySectionHeaderViewHolder) holder : null) != null) {
            VqCreatePartyYourPartyHeaderBinding binding = ((YourPartySectionHeaderViewHolder) holder).getBinding();
            int yourPartySize = this.actions.getYourPartySize();
            binding.titleText.setText(item.getHeaderString());
            binding.titleText.setVisibility(item.getHideHeaderText() ? 8 : 0);
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, String.valueOf(yourPartySize)));
            binding.titleCountText.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyYourPartySizeHeader, mapMapOf, null, false, 12, null));
            binding.topLine.setVisibility(0);
            binding.bottomShadow.setVisibility(8);
            holder.setAnimate(true);
            handleAccessibilityUpdate(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonHeadingAccessibility, MapsKt.mapOf(TuplesKt.to(HubLandingFragment.HEADER_TITLE, VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyYourPartyHeaderAccessibility, mapMapOf, null, false, 12, null))), null, false, 12, null), holder, item);
            binding.sectionHeader.setImportantForAccessibility(item.getHideHeaderText() ? 2 : 1);
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter, com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    @NotNull
    public YourPartySectionHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCreatePartyYourPartyHeaderBinding vqCreatePartyYourPartyHeaderBindingInflate = VqCreatePartyYourPartyHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCreatePartyYourPartyHeaderBindingInflate, "inflate(...)");
        return new YourPartySectionHeaderViewHolder(vqCreatePartyYourPartyHeaderBindingInflate);
    }
}
