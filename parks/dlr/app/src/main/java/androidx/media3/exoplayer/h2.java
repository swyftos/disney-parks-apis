package androidx.media3.exoplayer;

import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface h2 extends f2.b {

    public interface a {
        void a();

        void onWakeup();
    }

    void disable();

    i2 getCapabilities();

    l6.y getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    b7.b1 getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    void i(long j, boolean z) throws m;

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void k(l6.a0 a0Var, androidx.media3.common.a[] aVarArr, b7.b1 b1Var, long j, boolean z, boolean z2, long j2, long j3, b7.d0.b bVar) throws m;

    void maybeThrowStreamError() throws IOException;

    void o(e6.d0 d0Var);

    default void p() {
    }

    void q(androidx.media3.common.a[] aVarArr, b7.b1 b1Var, long j, long j2, b7.d0.b bVar) throws m;

    default void release() {
    }

    void render(long j, long j2) throws m;

    void reset();

    default boolean s(long j) {
        return false;
    }

    void setCurrentStreamFinal();

    default void setPlaybackSpeed(float f, float f2) throws m {
    }

    void start() throws m;

    void stop();

    default long u(long j, long j2) {
        if (getState() != 1) {
            return ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT;
        }
        if (isReady() || isEnded()) {
            return 1000000L;
        }
        return ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT;
    }

    void w(int i, m6.k2 k2Var, h6.g gVar);
}
