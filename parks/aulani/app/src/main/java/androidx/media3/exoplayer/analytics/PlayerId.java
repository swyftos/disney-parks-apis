package androidx.media3.exoplayer.analytics;

import android.media.metrics.LogSessionId;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public final class PlayerId {
    private final LogSessionIdApi31 logSessionIdApi31 = new LogSessionIdApi31();
    public final String name;
    public static final PlayerId UNSET = new PlayerId("");
    public static final PlayerId PRELOAD = new PlayerId("preload");

    public PlayerId(String str) {
        this.name = str;
    }

    public synchronized LogSessionId getLogSessionId() {
        return ((LogSessionIdApi31) Preconditions.checkNotNull(this.logSessionIdApi31)).logSessionId;
    }

    public synchronized void setLogSessionId(LogSessionId logSessionId) {
        ((LogSessionIdApi31) Preconditions.checkNotNull(this.logSessionIdApi31)).setLogSessionId(logSessionId);
    }

    private static final class LogSessionIdApi31 {
        public LogSessionId logSessionId = LogSessionId.LOG_SESSION_ID_NONE;

        public void setLogSessionId(LogSessionId logSessionId) {
            Preconditions.checkState(this.logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE));
            this.logSessionId = logSessionId;
        }
    }
}
