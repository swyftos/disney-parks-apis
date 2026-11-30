package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$EventPayload;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class u6 extends g6 {

    @NotNull
    public final SessionRecordingV1$EventPayload.a b;
    public int c;

    public u6(SessionRecordingV1$EventPayload.b bVar) {
        SessionRecordingV1$EventPayload.a aVarG = SessionRecordingV1$EventPayload.g();
        Intrinsics.checkNotNullExpressionValue(aVarG, "newBuilder()");
        System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(aVarG, "payload");
        Intrinsics.checkNotNullParameter(bVar, "position");
        this.b = aVarG;
        aVarG.w("1");
        aVarG.v(bVar);
    }
}
