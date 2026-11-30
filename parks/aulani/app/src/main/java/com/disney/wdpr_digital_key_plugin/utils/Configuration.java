package com.disney.wdpr_digital_key_plugin.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/utils/Configuration;", "", "<init>", "()V", "guestServicesPhone", "", "getGuestServicesPhone", "()Ljava/lang/String;", "setGuestServicesPhone", "(Ljava/lang/String;)V", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class Configuration {
    public static final Configuration INSTANCE = new Configuration();
    private static String guestServicesPhone;

    private Configuration() {
    }

    public final String getGuestServicesPhone() {
        return guestServicesPhone;
    }

    public final void setGuestServicesPhone(String str) {
        guestServicesPhone = str;
    }
}
