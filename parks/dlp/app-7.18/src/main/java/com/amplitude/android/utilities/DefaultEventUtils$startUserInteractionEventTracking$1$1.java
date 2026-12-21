package com.amplitude.android.utilities;

import com.amplitude.android.Amplitude;
import com.amplitude.core.events.EventOptions;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
/* synthetic */ class DefaultEventUtils$startUserInteractionEventTracking$1$1 extends AdaptedFunctionReference implements Function2 {
    DefaultEventUtils$startUserInteractionEventTracking$1$1(Object obj) {
        super(2, obj, Amplitude.class, "track", "track(Ljava/lang/String;Ljava/util/Map;Lcom/amplitude/core/events/EventOptions;)Lcom/amplitude/core/Amplitude;", 8);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (Map) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map map) {
        Intrinsics.checkNotNullParameter(str, "p0");
        com.amplitude.core.Amplitude.track$default((Amplitude) ((AdaptedFunctionReference) this).receiver, str, map, (EventOptions) null, 4, (Object) null);
    }
}
