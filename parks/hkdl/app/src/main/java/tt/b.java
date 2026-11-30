package tt;

import android.content.Context;
import android.content.Intent;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.support.ftue.FtueActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ltt/b;", "Lh/a;", "", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "input", "Landroid/content/Intent;", "d", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "resultCode", "intent", "e", "(ILandroid/content/Intent;)Ljava/lang/Integer;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends h.a<String, Integer> {
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String input) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(input, "input");
        return FtueActivity.a.b(FtueActivity.Companion, context, input, (String) null, false, 12, (Object) null);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer c(int resultCode, Intent intent) {
        return Integer.valueOf(resultCode);
    }
}
