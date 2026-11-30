package androidx.media3.exoplayer.offline;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface h {

    public interface a {
        void a(long j, long j2, float f);
    }

    void a(a aVar) throws InterruptedException, IOException;

    void cancel();

    void remove();
}
