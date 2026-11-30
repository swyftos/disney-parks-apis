package com.disney.wdpro.mmdp.common.analytics;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/MmdpAnalyticsConstants;", "", "<init>", "()V", "KEY_LINK_CATEGORY", "", "KEY_PARTY_SIZE", "KEY_PRODUCTS", "KEY_AFFILIATION", "KEY_ASSET_ID", "KEY_MOD_TYPE", "VALUE_ENROLL_LINK_CATEGORY", "VALUE_MANAGE_LINK_CATEGORY", "ACTION_CLOSE", "ACTION_BACK", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpAnalyticsConstants {

    @NotNull
    public static final String ACTION_BACK = "Back";

    @NotNull
    public static final String ACTION_CLOSE = "Close";

    @NotNull
    public static final MmdpAnalyticsConstants INSTANCE = new MmdpAnalyticsConstants();

    @NotNull
    public static final String KEY_AFFILIATION = "affiliations";

    @NotNull
    public static final String KEY_ASSET_ID = "assetid";

    @NotNull
    public static final String KEY_LINK_CATEGORY = "link.category";

    @NotNull
    public static final String KEY_MOD_TYPE = "mod.type";

    @NotNull
    public static final String KEY_PARTY_SIZE = "party.size";

    @NotNull
    public static final String KEY_PRODUCTS = "&&products";

    @NotNull
    public static final String VALUE_ENROLL_LINK_CATEGORY = "DigitalPass";

    @NotNull
    public static final String VALUE_MANAGE_LINK_CATEGORY = "DigitalPassMod";

    private MmdpAnalyticsConstants() {
    }
}
