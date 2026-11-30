package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class y0 {
    public static final a b = new a(null);
    private final SharedPreferences a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public y0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("persistent.com.braze.requests.metadata.last_req_at", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…LE, Context.MODE_PRIVATE)");
        this.a = sharedPreferences;
    }

    private final long a(boolean z) {
        return z ? 2L : 1L;
    }

    public final void b(b5 target, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.a.edit().putLong(a(target.c()), a(z)).apply();
    }

    public final long a(b5 target) {
        Intrinsics.checkNotNullParameter(target, "target");
        String str = "uri-" + target.c().hashCode();
        long j = this.a.getLong(str, 0L);
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.a.edit().putLong(str, jNowInMilliseconds).apply();
        return Math.min(jNowInMilliseconds - j, 7200000L);
    }

    public final long a(b5 target, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        String strA = a(target.c());
        long j = this.a.getLong(strA, a(z));
        this.a.edit().putLong(strA, 1 + j).apply();
        return j;
    }

    private final String a(String str) {
        return "uri-at-" + str.hashCode();
    }
}
