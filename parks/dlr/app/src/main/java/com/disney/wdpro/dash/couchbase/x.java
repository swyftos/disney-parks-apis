package com.disney.wdpro.dash.couchbase;

import android.content.Context;
import androidx.appcompat.app.g;
import androidx.preference.j;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.park.fragments.e1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/util/x;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "a", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x {
    public static final int $stable = 0;

    @NotNull
    public static final x INSTANCE = new x();

    private x() {
    }

    public final void a(@NotNull Context context, @NotNull o crashHelper) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        try {
            String string = j.b(context).getString("appearance_preference", e1.STATUS_BAR_TEXT_STYLE_LIGHT);
            if (Intrinsics.areEqual(string, e1.STATUS_BAR_TEXT_STYLE_LIGHT)) {
                i = 1;
            } else {
                i = Intrinsics.areEqual(string, e1.STATUS_BAR_TEXT_STYLE_DARK) ? 2 : -1;
            }
            g.P(i);
        } catch (IllegalStateException e) {
            crashHelper.recordHandledException(e);
        } catch (SecurityException e2) {
            crashHelper.recordHandledException(e2);
        }
    }
}
