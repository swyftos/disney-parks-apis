package ak;

import com.contentsquare.android.internal.core.telemetry.event.AppLifeCycleEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class p0 {

    @NotNull
    public final Function0<Long> a;

    @NotNull
    public final LinkedHashMap b;
    public long c;

    public p0(int i) {
        f0 f0Var = f0.l;
        Intrinsics.checkNotNullParameter(f0Var, "currentTime");
        this.a = f0Var;
        this.b = new LinkedHashMap();
    }

    public final void a(AppLifeCycleEvent appLifeCycleEvent) {
        AppLifeCycleEvent appLifeCycleEvent2 = (AppLifeCycleEvent) this.b.get(appLifeCycleEvent.a);
        if (appLifeCycleEvent2 == null) {
            this.b.put(appLifeCycleEvent.a, appLifeCycleEvent);
            return;
        }
        LinkedHashMap linkedHashMap = this.b;
        String str = appLifeCycleEvent.a;
        com.contentsquare.android.internal.core.telemetry.event.a aVarB = appLifeCycleEvent2.b(appLifeCycleEvent);
        Intrinsics.checkNotNull(aVarB, "null cannot be cast to non-null type com.contentsquare.android.internal.core.telemetry.event.AppLifeCycleEvent");
        linkedHashMap.put(str, (AppLifeCycleEvent) aVarB);
    }
}
