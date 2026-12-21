package com.adobe.marketing.mobile.services.ui.alert;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.services.ui.Alert;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.PresentationEventListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlertEventListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/alert/AlertEventListener;", "Lcom/adobe/marketing/mobile/services/ui/PresentationEventListener;", "Lcom/adobe/marketing/mobile/services/ui/Alert;", "onNegativeResponse", "", NotificationUtils.BODY_PARSE, "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "onPositiveResponse", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AlertEventListener extends PresentationEventListener<Alert> {
    void onNegativeResponse(Presentable<Alert> alert);

    void onPositiveResponse(Presentable<Alert> alert);
}
