package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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

    public final void b(b5 b5Var, boolean z) {
        Intrinsics.checkNotNullParameter(b5Var, "target");
        this.a.edit().putLong(a(b5Var.c()), a(z)).apply();
    }

    public final long a(b5 b5Var) {
        Intrinsics.checkNotNullParameter(b5Var, "target");
        String str = "uri-" + b5Var.c().hashCode();
        long j = this.a.getLong(str, 0L);
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.a.edit().putLong(str, jNowInMilliseconds).apply();
        return Math.min(jNowInMilliseconds - j, 7200000L);
    }

    public final long a(b5 b5Var, boolean z) {
        Intrinsics.checkNotNullParameter(b5Var, "target");
        String strA = a(b5Var.c());
        long j = this.a.getLong(strA, a(z));
        this.a.edit().putLong(strA, 1 + j).apply();
        return j;
    }

    private final String a(String str) {
        return "uri-at-" + str.hashCode();
    }
}
