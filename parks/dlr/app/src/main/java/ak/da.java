package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public abstract class da {
    private long a;

    public final long a() {
        return this.a;
    }

    public final void b(long j) {
        this.a = j;
    }

    @NotNull
    public abstract SessionRecordingV1$Event c();
}
