package com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics;

import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/analytics/DasPartyCancelAnalyticsConstants;", "", "<init>", "()V", "KEY_TOTAL_PARTY_SIZE", "", "KEY_PARTY_SIZE", "ACTION_CANCEL_SELECT_ALL", "ACTION_CANCEL_DESELECT_ALL", "ACTION_SELECT_GUEST", "ACTION_DESELECT_GUEST", "ACTION_CONTINUE", "VALUE_PAGE_NAME", "VALUE_CANCEL_LINK_CATEGORY", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasPartyCancelAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_CANCEL_DESELECT_ALL = "Cancel_DeSelectAll";

    @NotNull
    public static final String ACTION_CANCEL_SELECT_ALL = "Cancel_SelectAll";

    @NotNull
    public static final String ACTION_CONTINUE = "Continue";

    @NotNull
    public static final String ACTION_DESELECT_GUEST = "DeSelect_Guest";

    @NotNull
    public static final String ACTION_SELECT_GUEST = "Select_Guest";

    @NotNull
    public static final DasPartyCancelAnalyticsConstants INSTANCE = new DasPartyCancelAnalyticsConstants();

    @NotNull
    public static final String KEY_PARTY_SIZE = "party.size";

    @NotNull
    public static final String KEY_TOTAL_PARTY_SIZE = "total.partysize";

    @NotNull
    public static final String VALUE_CANCEL_LINK_CATEGORY = "DASCancelSelection";

    @NotNull
    public static final String VALUE_PAGE_NAME = "tools/das/cancelselection";

    private DasPartyCancelAnalyticsConstants() {
    }
}
