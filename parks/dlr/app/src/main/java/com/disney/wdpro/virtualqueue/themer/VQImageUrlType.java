package com.disney.wdpro.virtualqueue.themer;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/themer/VQImageUrlType;", "", "<init>", "(Ljava/lang/String;I)V", "DashboardBannerImageUrl", "HowToVisitImageUrl", "RedeemHeaderImageUrl", "RedeemImageUrl", "SelectQueueThumbUrl", "HubThumbUrlData", "HubBackgroundImageUrlData", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum VQImageUrlType {
    DashboardBannerImageUrl,
    HowToVisitImageUrl,
    RedeemHeaderImageUrl,
    RedeemImageUrl,
    SelectQueueThumbUrl,
    HubThumbUrlData,
    HubBackgroundImageUrlData;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<VQImageUrlType> getEntries() {
        return $ENTRIES;
    }
}
