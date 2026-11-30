package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.daohybrid.HybridUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutTrackActions;", "", "<init>", "()V", "FL_RESIDENT_VERIFICATION_START", "", "FL_RESIDENT_VERIFICATION_FINISH", "SUCCESS", "FAIL", HybridUtils.PDF_DISPLAY_ERROR_JS_BRIDGE_STATUS, "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutTrackActions {

    @NotNull
    public static final String CANCEL = "cancel";

    @NotNull
    public static final String FAIL = "fail";

    @NotNull
    public static final String FL_RESIDENT_VERIFICATION_FINISH = "FLResVerification_Finish";

    @NotNull
    public static final String FL_RESIDENT_VERIFICATION_START = "FLResVerification_Start";

    @NotNull
    public static final UniversalCheckoutTrackActions INSTANCE = new UniversalCheckoutTrackActions();

    @NotNull
    public static final String SUCCESS = "success";

    private UniversalCheckoutTrackActions() {
    }
}
