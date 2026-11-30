package ak;

import com.contentsquare.android.internal.core.telemetry.event.ApiUsageEvent;
import com.contentsquare.android.internal.core.telemetry.event.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ea<T extends com.contentsquare.android.internal.core.telemetry.event.a> {

    @NotNull
    public final ym0.g<T> a;

    @NotNull
    public final zm0.i<T> b;

    public ea() {
        ym0.g<T> gVarB = ym0.j.b(10, ym0.a.DROP_LATEST, (Function1) null, 4, (Object) null);
        this.a = gVarB;
        this.b = zm0.k.X(gVarB);
    }

    public final void a(@NotNull ApiUsageEvent apiUsageEvent) {
        Intrinsics.checkNotNullParameter(apiUsageEvent, "event");
        this.a.e(apiUsageEvent);
    }
}
