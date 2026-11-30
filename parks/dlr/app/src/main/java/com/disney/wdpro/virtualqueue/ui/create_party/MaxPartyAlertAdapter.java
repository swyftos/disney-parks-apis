package com.disney.wdpro.virtualqueue.ui.create_party;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.databinding.VqCommonSectionHeaderBinding;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.SectionHeaderAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/MaxPartyAlertAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter;", "actions", "Lcom/disney/wdpro/virtualqueue/ui/create_party/MaxPartyAlertAdapter$MaxPartyAlertActions;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/MaxPartyAlertAdapter$MaxPartyAlertActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "onBindViewHolder", "", "holder", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "item", "Lcom/disney/wdpro/virtualqueue/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "MaxPartyAlertActions", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MaxPartyAlertAdapter extends SectionHeaderAdapter {
    public static final int $stable = 8;

    @NotNull
    private final MaxPartyAlertActions actions;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/MaxPartyAlertAdapter$MaxPartyAlertActions;", "", "getMaxPartySize", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MaxPartyAlertActions {
        int getMaxPartySize();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxPartyAlertAdapter(@NotNull MaxPartyAlertActions maxPartyAlertActions, @NotNull VirtualQueueThemer virtualQueueThemer) {
        super(virtualQueueThemer, null, 2, null);
        Intrinsics.checkNotNullParameter(maxPartyAlertActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.actions = maxPartyAlertActions;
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
        super.onBindViewHolder(holder, item);
        if ((holder instanceof SectionHeaderAdapter.SectionHeaderViewHolder ? (SectionHeaderAdapter.SectionHeaderViewHolder) holder : null) != null) {
            VqCommonSectionHeaderBinding binding = ((SectionHeaderAdapter.SectionHeaderViewHolder) holder).getBinding();
            binding.maxPartyWarningContainer.setVisibility(0);
            binding.topLine.setVisibility(8);
            binding.titleText.setVisibility(8);
            int maxPartySize = this.actions.getMaxPartySize();
            binding.maxPartyWarningIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.CreatePartyMaxPartyIcon, null, 2, null));
            String string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyMaxPartySizeExceededMessage, MapsKt.mapOf(TuplesKt.to("maxPartySize", Integer.valueOf(maxPartySize))), null, false, 12, null);
            String string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, string$default)), null, false, 12, null);
            binding.maxPartyWarningText.setText(string$default);
            handleAccessibilityUpdate(string$default2, holder, item);
        }
    }
}
