package ep;

import android.content.Context;
import androidx.appcompat.app.g;
import androidx.preference.j;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lb30/z;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lqm/n;", "crashHelper", "", "a", "(Landroid/content/Context;Lqm/n;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class z {
    public static final z INSTANCE = new z();

    private z() {
    }

    public final void a(Context context, n crashHelper) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        try {
            String string = j.b(context).getString("appearance_preference", "light");
            if (Intrinsics.areEqual(string, "light")) {
                i = 1;
            } else {
                i = Intrinsics.areEqual(string, "dark") ? 2 : -1;
            }
            g.N(i);
        } catch (IllegalStateException e) {
            crashHelper.recordHandledException(e);
        } catch (SecurityException e2) {
            crashHelper.recordHandledException(e2);
        }
    }
}
