package b7;

/* JADX INFO: loaded from: classes13.dex */
public interface c1 {

    public interface a<T extends c1> {
        void d(T t);
    }

    boolean b(androidx.media3.exoplayer.k1 k1Var);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j);
}
