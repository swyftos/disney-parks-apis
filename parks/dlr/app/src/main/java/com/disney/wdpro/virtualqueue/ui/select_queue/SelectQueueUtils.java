package com.disney.wdpro.virtualqueue.ui.select_queue;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.databinding.VqSelectQueueItemBinding;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueUtils;", "", "<init>", "()V", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectQueueUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueUtils$Companion;", "", "<init>", "()V", "setupHeightRestrictions", "", "facility", "Lcom/disney/wdpro/facility/model/Facility;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "holder", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewHolder;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String setupHeightRestrictions(@Nullable Facility facility, @NotNull Queue queue, @NotNull SelectQueueCardAdapter.SelectQueueCardViewHolder holder, @NotNull VirtualQueueThemer vqThemer) {
            VirtualQueueThemer virtualQueueThemer;
            List<FacilityFacet> facets;
            Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            String string$default = "";
            if (facility != null && (facets = facility.getFacets()) != null) {
                for (FacilityFacet facilityFacet : facets) {
                    if (Intrinsics.areEqual(facilityFacet.getCategory(), "height")) {
                        string$default = facilityFacet.getValue();
                        Intrinsics.checkNotNullExpressionValue(string$default, "getValue(...)");
                    }
                }
            }
            if (string$default.length() == 0) {
                virtualQueueThemer = vqThemer;
                string$default = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.SelectQueueHeightRestrictions, queue.getContentId(), false, 4, null);
            } else {
                virtualQueueThemer = vqThemer;
            }
            VqSelectQueueItemBinding binding = holder.getBinding();
            if (string$default.length() > 0) {
                binding.heightRestrictions.setVisibility(0);
                binding.heightRestrictions.setText(string$default);
            } else {
                binding.heightRestrictions.setVisibility(8);
            }
            String string$default2 = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.SelectQueueInchesAccessibility, queue.getContentId(), false, 4, null);
            return VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.SelectQueueGuestMustBeAccessibility, MapsKt.mapOf(TuplesKt.to("heightRestriction", StringsKt.replace$default(string$default, VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.SelectQueueInchesToReplaceAccessibility, queue.getContentId(), false, 4, null), string$default2, false, 4, (Object) null))), null, false, 12, null);
        }

        private Companion() {
        }
    }
}
