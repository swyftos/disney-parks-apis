package ci;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import yj.da;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lci/e;", "Lyj/da;", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event;", "baseEvent", "<init>", "(Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event;)V", "c", "()Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event;", "b", "Lcom/contentsquare/proto/sessionreplay/v1/SessionRecordingV1$Event;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e extends da {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SessionRecordingV1.Event baseEvent;

    public e(SessionRecordingV1.Event event) {
        Intrinsics.checkNotNullParameter(event, "baseEvent");
        this.baseEvent = event;
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c, reason: from getter */
    public SessionRecordingV1.Event getBaseEvent() {
        return this.baseEvent;
    }
}
