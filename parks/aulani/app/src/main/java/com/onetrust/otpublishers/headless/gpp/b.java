package com.onetrust.otpublishers.headless.gpp;

import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public static String a(int i) {
        ArrayList arrayList = new ArrayList();
        if (i >= 1) {
            arrayList.add(1);
            int i2 = 2;
            if (i >= 2) {
                arrayList.add(2);
                while (true) {
                    int i3 = i2 - 1;
                    int i4 = i2 - 2;
                    if (i < ((Integer) arrayList.get(i4)).intValue() + ((Integer) arrayList.get(i3)).intValue()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i4)).intValue() + ((Integer) arrayList.get(i3)).intValue()));
                    i2++;
                }
            }
        }
        StringBuilder sb = new StringBuilder(AdobeNotificationTrackingHelper.ACTION_OPENED);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            int iIntValue = ((Integer) arrayList.get(size)).intValue();
            if (i >= iIntValue) {
                sb.insert(0, AdobeNotificationTrackingHelper.ACTION_OPENED);
                i -= iIntValue;
            } else {
                sb.insert(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            }
        }
        return sb.toString();
    }
}
