package xv;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lxv/d0;", "Ln80/a;", "<init>", "()V", "", NotificationCenterActivity.NOTIFICATION_ID, "", "extraData", "name", "Ln80/c;", "tabType", "Ln80/e;", "reservationLinkingCallBack", "", "a", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ln80/c;Ln80/e;)V", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d0 implements n80.a {
    public void a(String id, Map<String, String> extraData, String name, n80.c tabType, n80.e reservationLinkingCallBack) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(reservationLinkingCallBack, "reservationLinkingCallBack");
    }
}
