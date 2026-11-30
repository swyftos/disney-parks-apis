package com.disney.wdpr_digital_key_plugin.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/utils/ButtonActionNames;", "", "<init>", "()V", "LEARN_MORE", "", "ENABLE_LOCATION_PERMISSION", "RETRY_REGISTRATION", "RETRY_ACTIVATION", "RETRY_UNLOCK_DOOR", "CALL_GUEST_SERVICES", "OPT_IN_APPROVED", "OPT_IN_DENIED", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ButtonActionNames {
    public static final String CALL_GUEST_SERVICES = "callGuestServices";
    public static final String ENABLE_LOCATION_PERMISSION = "enableLocationPermission";
    public static final ButtonActionNames INSTANCE = new ButtonActionNames();
    public static final String LEARN_MORE = "learnMore";
    public static final String OPT_IN_APPROVED = "optInApproved";
    public static final String OPT_IN_DENIED = "optInDenied";
    public static final String RETRY_ACTIVATION = "retryActivation";
    public static final String RETRY_REGISTRATION = "retryRegistration";
    public static final String RETRY_UNLOCK_DOOR = "retryUnlockDoor";

    private ButtonActionNames() {
    }
}
