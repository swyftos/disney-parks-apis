package jt;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljt/a;", "Ljt/c;", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lau/x;", "facility", "", "facilityName", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "a", "(Landroid/content/Context;Lau/x;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements c {
    @Override // jt.c
    public IntentNavigationEntry a(Context context, au.x facility, String facilityName) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(facility, "facility");
        IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(FinderDetailsActivity.INSTANCE.d(context, facility, facilityName)).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }
}
