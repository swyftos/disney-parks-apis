package tt;

import android.content.Context;
import com.baidu.location.LocationClient;
import com.baidu.mapapi.SDKInitializer;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Ltt/a;", "Lg/a;", "", "Lo80/b;", "mapFeatureToggle", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Lo80/b;Landroid/content/Context;)V", UXProxyConstants.Telemetry.RESULT_KEY, "", "b", "(I)V", "Lo80/b;", "Landroid/content/Context;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements g.a<Integer> {
    private final Context context;
    private final o80.b mapFeatureToggle;

    public a(o80.b bVar, Context context) {
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.mapFeatureToggle = bVar;
        this.context = context;
    }

    public /* bridge */ /* synthetic */ void a(Object obj) {
        b(((Number) obj).intValue());
    }

    public void b(int result) {
        if (result != -1) {
            if (result == 0 || result == 99) {
                this.mapFeatureToggle.b(false);
                return;
            }
            return;
        }
        this.mapFeatureToggle.b(true);
        SDKInitializer.setAgreePrivacy(this.context.getApplicationContext(), true);
        SDKInitializer.initialize(this.context.getApplicationContext());
        LocationClient.setAgreePrivacy(true);
    }
}
