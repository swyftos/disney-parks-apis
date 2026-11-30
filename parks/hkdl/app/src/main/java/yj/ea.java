package yj;

import com.contentsquare.android.internal.core.telemetry.event.ApiUsageEvent;
import com.contentsquare.android.internal.core.telemetry.event.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ea<T extends com.contentsquare.android.internal.core.telemetry.event.a> {
    public final kn0.g<T> a;
    public final ln0.i<T> b;

    public ea() {
        kn0.g<T> gVarB = kn0.j.b(10, kn0.a.DROP_LATEST, (Function1) null, 4, (Object) null);
        this.a = gVarB;
        this.b = ln0.k.W(gVarB);
    }

    public final void a(ApiUsageEvent apiUsageEvent) {
        Intrinsics.checkNotNullParameter(apiUsageEvent, "event");
        this.a.d(apiUsageEvent);
    }
}
