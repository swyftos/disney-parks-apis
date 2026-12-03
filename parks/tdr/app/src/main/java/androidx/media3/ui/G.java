package androidx.media3.ui;

/* JADX INFO: compiled from: TimeBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface G {

    /* JADX INFO: compiled from: TimeBar.java */
    public interface a {
        void B(G g5, long j5);

        void E(G g5, long j5);

        void G(G g5, long j5, boolean z4);
    }

    void a(a aVar);

    void b(long[] jArr, boolean[] zArr, int i5);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j5);

    void setDuration(long j5);

    void setEnabled(boolean z4);

    void setPosition(long j5);
}
