package com.contentsquare.android.sdk;

import com.contentsquare.android.internal.core.telemetry.event.AppLifeCycleEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class F {

    @NotNull
    public final Function0<Long> a;

    @NotNull
    public final LinkedHashMap b;
    public long c;

    public F(int i) {
        E e = E.a;
        Intrinsics.checkNotNullParameter(e, "currentTime");
        this.a = e;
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
        com.contentsquare.android.internal.core.telemetry.event.a aVarA = appLifeCycleEvent2.a(appLifeCycleEvent);
        Intrinsics.checkNotNull(aVarA, "null cannot be cast to non-null type com.contentsquare.android.internal.core.telemetry.event.AppLifeCycleEvent");
        linkedHashMap.put(str, (AppLifeCycleEvent) aVarA);
    }
}
