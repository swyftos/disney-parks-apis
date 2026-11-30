package xv;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lxv/x;", "", "<init>", "()V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lgs/c;", "b", "(Lcom/disney/wdpro/analytics/o;Lokhttp3/OkHttpClient;)Lgs/c;", "Landroid/content/Context;", "context", "Lgs/a;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;)Lgs/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x {
    public static final int $stable = 0;

    @NotNull
    public final gs.a a(@NotNull Context context, @NotNull com.disney.wdpro.analytics.o crashHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new gs.b(context, crashHelper);
    }

    @NotNull
    public final gs.c b(@NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        return new gs.d(okHttpClient, crashHelper);
    }
}
