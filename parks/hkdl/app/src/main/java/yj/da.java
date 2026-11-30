package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class da {
    private long a;

    public final long a() {
        return this.a;
    }

    public final void b(long j) {
        this.a = j;
    }

    public abstract SessionRecordingV1.Event c();
}
