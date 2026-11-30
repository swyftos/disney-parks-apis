package androidx.media3.exoplayer.upstream;

import c6.u;
import java.io.FileNotFoundException;
import java.io.IOException;
import x5.w;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class j implements k {
    private static final int DEFAULT_BEHAVIOR_MIN_LOADABLE_RETRY_COUNT = -1;
    public static final long DEFAULT_LOCATION_EXCLUSION_MS = 300000;
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT = 3;
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT_PROGRESSIVE_LIVE = 6;

    @Deprecated
    public static final long DEFAULT_TRACK_BLACKLIST_MS = 60000;
    public static final long DEFAULT_TRACK_EXCLUSION_MS = 60000;
    private final int minimumLoadableRetryCount;

    public j() {
        this(-1);
    }

    private boolean isAnyCauseNonRetriable(Throwable th2) {
        while (th2 != null) {
            if (isNonRetriableException(th2)) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    private boolean isNonRetriableException(Throwable th2) {
        if ((th2 instanceof w) || (th2 instanceof FileNotFoundException) || (th2 instanceof c6.r) || (th2 instanceof m.h)) {
            return true;
        }
        return (th2 instanceof c6.h) && ((c6.h) th2).a == 2008;
    }

    @Override // androidx.media3.exoplayer.upstream.k
    public k.b getFallbackSelectionFor(k.a aVar, k.c cVar) {
        if (!isEligibleForFallback(cVar.c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new k.b(1, DEFAULT_LOCATION_EXCLUSION_MS);
        }
        if (aVar.a(2)) {
            return new k.b(2, 60000L);
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.upstream.k
    public int getMinimumLoadableRetryCount(int i) {
        int i2 = this.minimumLoadableRetryCount;
        if (i2 == -1) {
            return i == 7 ? 6 : 3;
        }
        return i2;
    }

    @Override // androidx.media3.exoplayer.upstream.k
    public long getRetryDelayMsFor(k.c cVar) {
        if (isAnyCauseNonRetriable(cVar.c)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.d - 1) * 1000, 5000);
    }

    protected boolean isEligibleForFallback(IOException iOException) {
        if (!(iOException instanceof u)) {
            return false;
        }
        int i = ((u) iOException).d;
        return i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503;
    }

    public j(int i) {
        this.minimumLoadableRetryCount = i;
    }
}
