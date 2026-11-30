package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u6 extends g6 {
    public final SessionRecordingV1.EventPayload.a b;
    public int c;

    public u6(SessionRecordingV1.EventPayload.b bVar) {
        SessionRecordingV1.EventPayload.a aVarH = SessionRecordingV1.EventPayload.h();
        Intrinsics.checkNotNullExpressionValue(aVarH, "newBuilder()");
        System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(aVarH, "payload");
        Intrinsics.checkNotNullParameter(bVar, "position");
        this.b = aVarH;
        aVarH.v("1");
        aVarH.u(bVar);
    }
}
