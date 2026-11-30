package com.disney.wdpro.ma.orion.ui.common.constants;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/constants/OrionCommonConstants;", "", "<init>", "()V", "GUEST_LINKED_RESULT_CODE", "", "LINK_GUEST_REQUEST_CODE", "EVENT_SINK_CLOSED_ACTION", "", "EVENT_SINK_SUCCESS_ACTION", "MIN_APP_VERSION_FOR_UNIFIED_CHECKOUT_FP_PRODUCT_ANDROID", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCommonConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String EVENT_SINK_CLOSED_ACTION = "MAFlutter: PAM eventSink closed.";

    @NotNull
    public static final String EVENT_SINK_SUCCESS_ACTION = "MAFlutter: PAM eventSink Success.";
    public static final int GUEST_LINKED_RESULT_CODE = 100300;

    @NotNull
    public static final OrionCommonConstants INSTANCE = new OrionCommonConstants();
    public static final int LINK_GUEST_REQUEST_CODE = 100301;

    @NotNull
    public static final String MIN_APP_VERSION_FOR_UNIFIED_CHECKOUT_FP_PRODUCT_ANDROID = "minAppVersionForUnifiedCheckoutFPProductAndroid";

    private OrionCommonConstants() {
    }
}
