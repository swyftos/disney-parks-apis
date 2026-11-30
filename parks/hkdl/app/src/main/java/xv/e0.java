package xv;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lxv/e0;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hKDLProfileConfiguration", "La30/a;", "a", "(Landroid/content/Context;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;)La30/a;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e0 {
    public final a30.a a(Context context, HKDLProfileConfiguration hKDLProfileConfiguration) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "hKDLProfileConfiguration");
        return new pv.k(context, hKDLProfileConfiguration);
    }
}
