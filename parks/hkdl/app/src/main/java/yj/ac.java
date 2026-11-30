package yj;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ac extends mi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(dj.e eVar, xi.b bVar) {
        super(eVar, bVar);
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        new aj.c("TelemetryLocalSubscriber");
    }

    @Override // yj.mi
    public final JSONObject b(rf rfVar) {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        return new JSONObject();
    }
}
