package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/z;", "", "<init>", "()V", "", "ID_QUERY_PARAM", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class z {
    public static final z INSTANCE = new z();
    private static final String ID_QUERY_PARAM = NotificationCenterActivity.NOTIFICATION_ID;

    private z() {
    }

    public final String a() {
        return ID_QUERY_PARAM;
    }
}
