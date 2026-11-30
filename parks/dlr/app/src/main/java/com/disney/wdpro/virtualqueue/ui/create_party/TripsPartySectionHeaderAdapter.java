package com.disney.wdpro.virtualqueue.ui.create_party;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsPartySectionHeaderAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter;", "actions", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsPartySectionHeaderAdapter$YourTripPartyActions;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsPartySectionHeaderAdapter$YourTripPartyActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "onCreateViewHolder", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsPartySectionHeaderAdapter$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "item", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "YourTripPartyActions", "ViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripsPartySectionHeaderAdapter extends SectionHeaderAdapter {
    public static final int $stable = 8;

    @NotNull
    private final YourTripPartyActions actions;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsPartySectionHeaderAdapter$ViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyYourPartyHeaderBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyYourPartyHeaderBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyYourPartyHeaderBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCreatePartyYourPartyHeaderBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull VqCreatePartyYourPartyHeaderBinding vqCreatePartyYourPartyHeaderBinding) {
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

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsPartySectionHeaderAdapter$YourTripPartyActions;", "", "getYourPartySize", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface YourTripPartyActions {
        int getYourPartySize();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsPartySectionHeaderAdapter(@NotNull YourTripPartyActions yourTripPartyActions, @NotNull VirtualQueueThemer virtualQueueThemer) {
        super(virtualQueueThemer, null, 2, null);
        Intrinsics.checkNotNullParameter(yourTripPartyActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.actions = yourTripPartyActions;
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
        if ((holder instanceof ViewHolder ? (ViewHolder) holder : null) != null) {
            VqCreatePartyYourPartyHeaderBinding binding = ((ViewHolder) holder).getBinding();
            int yourPartySize = this.actions.getYourPartySize();
            binding.titleText.setText(item.getHeaderString());
            binding.titleText.setVisibility(item.getHideHeaderText() ? 8 : 0);
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, String.valueOf(yourPartySize)));
            if (yourPartySize > 0) {
                binding.titleCountText.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyYourPartySizeHeader, mapMapOf, null, false, 12, null));
                binding.titleCountText.setVisibility(0);
            } else {
                binding.titleCountText.setVisibility(8);
            }
            binding.topLine.setVisibility(8);
            binding.bottomShadow.setVisibility(8);
            holder.setAnimate(true);
            handleAccessibilityUpdate(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyTripPartyTitleAccessibility, mapMapOf, null, false, 12, null), holder, item);
            binding.sectionHeader.setImportantForAccessibility(item.getHideHeaderText() ? 2 : 1);
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter, com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCreatePartyYourPartyHeaderBinding vqCreatePartyYourPartyHeaderBindingInflate = VqCreatePartyYourPartyHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCreatePartyYourPartyHeaderBindingInflate, "inflate(...)");
        return new ViewHolder(vqCreatePartyYourPartyHeaderBindingInflate);
    }
}
