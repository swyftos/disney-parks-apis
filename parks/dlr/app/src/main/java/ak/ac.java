package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class ac extends mi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(@NotNull fj.e eVar, @NotNull zi.b bVar) {
        super(eVar, bVar);
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        new cj.c("TelemetryLocalSubscriber");
    }

    @Override // ak.mi
    @NotNull
    public final JSONObject b(@NotNull rf rfVar) {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        return new JSONObject();
    }
}
