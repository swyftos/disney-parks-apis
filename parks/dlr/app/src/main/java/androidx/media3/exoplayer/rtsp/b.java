package androidx.media3.exoplayer.rtsp;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
interface b extends j6.f {

    public interface a {
        default a a() {
            return null;
        }

        b b(int i) throws IOException;
    }

    boolean c();

    s.b e();

    int getLocalPort();

    String getTransport();
}
