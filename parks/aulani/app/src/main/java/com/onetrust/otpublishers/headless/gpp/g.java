package com.onetrust.otpublishers.headless.gpp;

import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g {
    public static final Pattern a = Pattern.compile("^[0-1]*$", 2);

    public static String a(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        while (i > 0) {
            if ((i & 1) == 1) {
                sb.insert(0, AdobeNotificationTrackingHelper.ACTION_OPENED);
            } else {
                sb.insert(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            }
            i >>= 1;
        }
        while (sb.length() < i2) {
            sb.insert(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        }
        return sb.toString();
    }
}
