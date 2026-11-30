package co.ujet.android.service.inappivrcall;

import co.ujet.android.R;
import co.ujet.android.app.common.UjetNotificationManager;
import co.ujet.android.service.UjetInAppIvrCallService;

/* JADX INFO: loaded from: classes2.dex */
public class InAppIvrCallNotificationManager extends UjetNotificationManager {
    public final UjetInAppIvrCallService d;
    public boolean e;

    public InAppIvrCallNotificationManager(UjetInAppIvrCallService ujetInAppIvrCallService) {
        super(ujetInAppIvrCallService);
        this.d = ujetInAppIvrCallService;
        a("ujet_support_call_channel", R.string.ujet_ivr_call_support_call, 3);
    }
}
