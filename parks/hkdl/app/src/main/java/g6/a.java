package g6;

import android.os.Looper;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface a extends x5.z.d, z6.l0, androidx.media3.exoplayer.upstream.d.a, l6.t {
    void b(h6.v.a aVar);

    void c(Exception exc);

    void d(h6.v.a aVar);

    void e(String str);

    void f(String str, long j, long j2);

    void g(f6.c cVar);

    void h(Exception exc);

    void i(f6.c cVar);

    void j(androidx.media3.common.a aVar, f6.d dVar);

    void k(long j);

    void l(int i, long j, long j2);

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Object obj, long j);

    void onVideoCodecError(Exception exc);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoDisabled(f6.c cVar);

    void onVideoEnabled(f6.c cVar);

    void onVideoFrameProcessingOffset(long j, int i);

    void onVideoInputFormatChanged(androidx.media3.common.a aVar, f6.d dVar);

    void p(b bVar);

    void release();

    void s(b bVar);

    void t();

    void u(List<z6.d0.b> list, z6.d0.b bVar);

    void v(int i);

    void w(x5.z zVar, Looper looper);

    void y(int i, int i2, boolean z);
}
