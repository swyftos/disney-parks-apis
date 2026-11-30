package com.disney.myaulanimobile_goo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationDismissedReceiver.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/myaulanimobile_goo/NotificationDismissedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NotificationDismissedReceiver extends BroadcastReceiver {
    private static final String TAG = "NotificationDismissedReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString("_dId", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = extras.getString("_mId", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = extras.getString("sendingSystem");
            boolean z = string3 != null && Intrinsics.areEqual(string3, "ACC");
            HashMap map = new HashMap();
            if (string.length() <= 0 || string2.length() <= 0) {
                return;
            }
            HashMap map2 = map;
            map2.put("deliveryId", string);
            map2.put("broadlogId", string2);
            map2.put("action", AdobeNotificationTrackingHelper.ACTION_OPENED);
            MobileCore.trackAction(z ? "tracking" : "trackingACC", map2);
            if (z) {
                map2.put("_dId", string);
                map2.put("_mId", string2);
                CampaignClassic.trackNotificationClick(map2);
                CampaignClassic.trackNotificationReceive(map2);
            }
        }
    }
}
