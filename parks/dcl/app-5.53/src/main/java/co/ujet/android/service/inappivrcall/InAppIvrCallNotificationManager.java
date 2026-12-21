package co.ujet.android.service.inappivrcall;

import co.ujet.android.R;
import co.ujet.android.app.common.UjetNotificationManager;
import co.ujet.android.service.UjetInAppIvrCallService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InAppIvrCallNotificationManager extends UjetNotificationManager {
    public final UjetInAppIvrCallService d;
    public boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public InAppIvrCallNotificationManager(UjetInAppIvrCallService ujetInAppIvrCallService) {
        super(ujetInAppIvrCallService);
        this.d = ujetInAppIvrCallService;
        a("ujet_support_call_channel", R.string.ujet_ivr_call_support_call, 3);
    }
}
