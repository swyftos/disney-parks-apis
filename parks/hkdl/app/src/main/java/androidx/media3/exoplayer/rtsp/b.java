package androidx.media3.exoplayer.rtsp;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
interface b extends c6.g {

    public interface a {
        default a a() {
            return null;
        }

        b b(int i) throws IOException;
    }

    int b();

    String g();

    boolean j();

    s.b m();
}
