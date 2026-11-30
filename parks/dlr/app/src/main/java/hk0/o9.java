package hk0;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o9 extends Lambda implements Function1 {
    public static final o9 l = new o9();

    public o9() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TimeUnit timeUnit = (TimeUnit) obj;
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        return Long.valueOf(timeUnit == TimeUnit.NANOSECONDS ? SystemClock.elapsedRealtimeNanos() : timeUnit.convert(SystemClock.elapsedRealtime(), TimeUnit.MILLISECONDS));
    }
}
