package com.disney.wdpro.ma.das.ui.common.analytics;

import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalyticsConstants;", "", "<init>", "()V", "KEY_LINK_CATEGORY", "", "KEY_PAGE_DETAIL_NAME", "KEY_ALERT_TITLE", "KEY_ALERT_MESSAGE", "KEY_CONFLICT_MESSAGE", "KEY_ONE_SOURCE_ID", "KEY_SEARCH_PARTY_SIZE", "KEY_ENTITY_TYPE", "KEY_LOCATION", "VALUE_DAS_LINK_CATEGORY", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasCommonAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final DasCommonAnalyticsConstants INSTANCE = new DasCommonAnalyticsConstants();

    @NotNull
    public static final String KEY_ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String KEY_ALERT_TITLE = "alert.title";

    @NotNull
    public static final String KEY_CONFLICT_MESSAGE = "conflict.message";

    @NotNull
    public static final String KEY_ENTITY_TYPE = "entity.type";

    @NotNull
    public static final String KEY_LINK_CATEGORY = "link.category";

    @NotNull
    public static final String KEY_LOCATION = "location";

    @NotNull
    public static final String KEY_ONE_SOURCE_ID = "onesourceid";

    @NotNull
    public static final String KEY_PAGE_DETAIL_NAME = "page.detailname";

    @NotNull
    public static final String KEY_SEARCH_PARTY_SIZE = "search.partysize";

    @NotNull
    public static final String VALUE_DAS_LINK_CATEGORY = "DAS";

    private DasCommonAnalyticsConstants() {
    }
}
