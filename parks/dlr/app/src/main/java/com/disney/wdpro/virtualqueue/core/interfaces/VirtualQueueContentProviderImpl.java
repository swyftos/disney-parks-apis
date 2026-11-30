package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016JE\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueContentProviderImpl;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueContentProvider;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "<init>", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "groupDisplayName", "", VirtualQueueConstants.CONTENT_ID, "joinDeeplink", "groupingType", "groupingIdentifier", "isAnonymous", "", "isPlanningPartyPreselectionEnabled", "completionDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Ljava/lang/String;", "pnoOrDowntimeContent", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VQDowntimeStatus;", "isQueueInDowntime", "isSummoned", "isPositionImpactedByPno", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueContentProviderImpl implements VirtualQueueContentProvider {
    public static final int $stable = 8;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Inject
    public VirtualQueueContentProviderImpl(@NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.vqThemer = virtualQueueThemer;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProvider
    @NotNull
    public String groupDisplayName(@Nullable String contentId, @Nullable String groupDisplayName) {
        VirtualQueueThemer virtualQueueThemer = this.vqThemer;
        VQStringType vQStringType = VQStringType.TipboardGroupingName;
        if (groupDisplayName == null) {
            groupDisplayName = "";
        }
        return VirtualQueueThemer.getString$default(virtualQueueThemer, vQStringType, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.GROUP_NAME_PARAM, groupDisplayName)), contentId == null ? "" : contentId, false, 8, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProvider
    @NotNull
    public String joinDeeplink(@Nullable String contentId, @NotNull String groupingType, @NotNull String groupingIdentifier, @Nullable Boolean isAnonymous, @Nullable Boolean isPlanningPartyPreselectionEnabled, @Nullable String completionDeeplink) {
        VQStringType vQStringType;
        Intrinsics.checkNotNullParameter(groupingType, "groupingType");
        Intrinsics.checkNotNullParameter(groupingIdentifier, "groupingIdentifier");
        if (Intrinsics.areEqual(groupingType, VirtualQueueConstants.JOIN_DEEPLINK_HUB)) {
            vQStringType = VQStringType.TipboardGroupingLinkHub;
        } else {
            vQStringType = Intrinsics.areEqual(groupingType, VirtualQueueConstants.JOIN_DEEPLINK_MULTIPLE) ? VQStringType.TipboardGroupingLinkMultiple : VQStringType.TipboardGroupingLinkSingle;
        }
        VQStringType vQStringType2 = vQStringType;
        Pair pair = TuplesKt.to(VirtualQueueConstants.JOIN_DEEPLINK_GROUPING_IDENTIFIER_PARAM, groupingIdentifier);
        Pair pair2 = TuplesKt.to("isAnonymous", Intrinsics.areEqual(isAnonymous, Boolean.TRUE) ? "yes" : "no");
        Pair pair3 = TuplesKt.to("isPlanningPartyPreselectionEnabled", String.valueOf(isPlanningPartyPreselectionEnabled));
        if (completionDeeplink == null) {
            completionDeeplink = "";
        }
        return VirtualQueueThemer.getString$default(this.vqThemer, vQStringType2, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("completionDeepLink", completionDeeplink)}), contentId == null ? "" : contentId, false, 8, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProvider
    @Nullable
    public VQDowntimeStatus pnoOrDowntimeContent(@Nullable String contentId, boolean isQueueInDowntime, boolean isSummoned, boolean isPositionImpactedByPno) {
        if (!isPositionImpactedByPno || isSummoned) {
            if (isQueueInDowntime && isSummoned) {
                return new VQDowntimeStatus(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.PositionDowntimeAlert, contentId == null ? "" : contentId, false, 4, null), this.vqThemer.getPeptasiaIcon(VQIconType.CommonWarningIcon, contentId != null ? contentId : "").toString(), null, null, 12, null);
            }
            return null;
        }
        String string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.PnoMessage, contentId == null ? "" : contentId, false, 4, null);
        String string = this.vqThemer.getPeptasiaIcon(VQIconType.PositionBackupGroupIcon, contentId == null ? "" : contentId).toString();
        String string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.InfoLinkText, contentId == null ? "" : contentId, false, 4, null);
        return string$default2.length() == 0 ? new VQDowntimeStatus(string$default, string, null, null, 12, null) : new VQDowntimeStatus(string$default, string, string$default2, VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.InfoLinkUrl, contentId == null ? "" : contentId, false, 4, null));
    }
}
