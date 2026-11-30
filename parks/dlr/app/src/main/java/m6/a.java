package m6;

import android.os.Looper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface a extends e6.z.d, b7.l0, f7.d.a, q6.t {
    void a(n6.v.a aVar);

    void b(n6.v.a aVar);

    void c(androidx.media3.common.a aVar, l6.d dVar);

    void d(l6.c cVar);

    void e(l6.c cVar);

    void f(l6.c cVar);

    void g(androidx.media3.common.a aVar, l6.d dVar);

    void h(l6.c cVar);

    void j(b bVar);

    void l(List<b7.d0.b> list, b7.d0.b bVar);

    void n();

    void onAudioCodecError(Exception exc);

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDecoderReleased(String str);

    void onAudioPositionAdvancing(long j);

    void onAudioSinkError(Exception exc);

    void onAudioUnderrun(int i, long j, long j2);

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Object obj, long j);

    void onVideoCodecError(Exception exc);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoFrameProcessingOffset(long j, int i);

    void p(int i);

    void release();

    void s(int i, int i2, boolean z);

    void t(e6.z zVar, Looper looper);
}
