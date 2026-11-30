package com.disney.wdpro.eservices_ui.resort.self_encode.utils;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/BannerAction;", "", "action", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "ENABLE_ROOM_ENTRY", ResortDetailViewModel.SELF_ENCODE_DISMISS_STATE, "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum BannerAction {
    ENABLE_ROOM_ENTRY("EnableRoomEntry"),
    DISMISS(OlciAnalyticsUtils.DISMISS_ACTION);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String action;

    BannerAction(String str) {
        this.action = str;
    }

    @NotNull
    public static EnumEntries<BannerAction> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }
}
