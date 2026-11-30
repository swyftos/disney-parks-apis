package androidx.media3.ui;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface e0 {

    public interface a {
        void a(e0 e0Var, long j);

        void m(e0 e0Var, long j);

        void n(e0 e0Var, long j, boolean z);
    }

    void a(long[] jArr, boolean[] zArr, int i);

    void b(a aVar);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
