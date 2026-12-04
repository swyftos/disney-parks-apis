package R0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.p0;
import java.util.ArrayList;

/* JADX INFO: compiled from: DefaultRenderersFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.mediacodec.g f3802b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3805e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3808h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3803c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3804d = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.media3.exoplayer.mediacodec.l f3806f = androidx.media3.exoplayer.mediacodec.l.f10953a;

    public d(Context context) {
        this.f3801a = context;
        this.f3802b = new androidx.media3.exoplayer.mediacodec.g(context);
    }

    @Override // R0.q
    public p0[] a(Handler handler, androidx.media3.exoplayer.video.i iVar, androidx.media3.exoplayer.audio.e eVar, Z0.h hVar, X0.b bVar) {
        Handler handler2;
        ArrayList<p0> arrayList = new ArrayList<>();
        i(this.f3801a, this.f3803c, this.f3806f, this.f3805e, handler, iVar, this.f3804d, arrayList);
        AudioSink audioSinkC = c(this.f3801a, this.f3807g, this.f3808h);
        if (audioSinkC != null) {
            handler2 = handler;
            b(this.f3801a, this.f3803c, this.f3806f, this.f3805e, audioSinkC, handler2, eVar, arrayList);
        } else {
            handler2 = handler;
        }
        h(this.f3801a, hVar, handler2.getLooper(), this.f3803c, arrayList);
        f(this.f3801a, bVar, handler2.getLooper(), this.f3803c, arrayList);
        d(this.f3801a, this.f3803c, arrayList);
        e(arrayList);
        g(this.f3801a, handler2, this.f3803c, arrayList);
        return (p0[]) arrayList.toArray(new p0[0]);
    }

    protected void b(Context context, int i5, androidx.media3.exoplayer.mediacodec.l lVar, boolean z4, AudioSink audioSink, Handler handler, androidx.media3.exoplayer.audio.e eVar, ArrayList<p0> arrayList) {
        int i6;
        int i7;
        int i8;
        arrayList.add(new androidx.media3.exoplayer.audio.l(context, j(), lVar, z4, handler, eVar, audioSink));
        if (i5 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i5 == 2) {
            size--;
        }
        try {
            try {
                i6 = size + 1;
                try {
                    arrayList.add(size, (p0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class).newInstance(context));
                    N0.m.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i6;
                    i6 = size;
                }
            } catch (Exception e5) {
                throw new RuntimeException("Error instantiating MIDI extension", e5);
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            try {
                i7 = i6 + 1;
                try {
                    arrayList.add(i6, (p0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                    N0.m.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused3) {
                    i6 = i7;
                    i7 = i6;
                }
            } catch (Exception e6) {
                throw new RuntimeException("Error instantiating Opus extension", e6);
            }
        } catch (ClassNotFoundException unused4) {
        }
        try {
            try {
                i8 = i7 + 1;
                try {
                    arrayList.add(i7, (p0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                    N0.m.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (ClassNotFoundException unused5) {
                    i7 = i8;
                    i8 = i7;
                }
            } catch (Exception e7) {
                throw new RuntimeException("Error instantiating FLAC extension", e7);
            }
        } catch (ClassNotFoundException unused6) {
        }
        try {
            arrayList.add(i8, (p0) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
            N0.m.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
        } catch (ClassNotFoundException unused7) {
        } catch (Exception e8) {
            throw new RuntimeException("Error instantiating FFmpeg extension", e8);
        }
    }

    protected AudioSink c(Context context, boolean z4, boolean z5) {
        return new DefaultAudioSink.f(context).k(z4).j(z5).i();
    }

    protected void d(Context context, int i5, ArrayList<p0> arrayList) {
        arrayList.add(new p018d1.b());
    }

    protected void e(ArrayList<p0> arrayList) {
        arrayList.add(new V0.e(V0.c.a.f4534a, null));
    }

    protected void f(Context context, X0.b bVar, Looper looper, int i5, ArrayList<p0> arrayList) {
        arrayList.add(new X0.c(bVar, looper));
    }

    protected void h(Context context, Z0.h hVar, Looper looper, int i5, ArrayList<p0> arrayList) {
        arrayList.add(new Z0.i(hVar, looper));
    }

    protected void i(Context context, int i5, androidx.media3.exoplayer.mediacodec.l lVar, boolean z4, Handler handler, androidx.media3.exoplayer.video.i iVar, long j5, ArrayList<p0> arrayList) {
        String str;
        int i6;
        int i7;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        arrayList.add(new androidx.media3.exoplayer.video.f(context, j(), lVar, j5, z4, handler, iVar, 50));
        if (i5 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i5 == 2) {
            size--;
        }
        try {
            try {
                i6 = size + 1;
                try {
                    arrayList.add(size, (p0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, androidx.media3.exoplayer.video.i.class, cls).newInstance(Long.valueOf(j5), handler, iVar, 50));
                    str = "DefaultRenderersFactory";
                    try {
                        N0.m.f(str, "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i6;
                        i6 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                }
            } catch (Exception e5) {
                throw new RuntimeException("Error instantiating VP9 extension", e5);
            }
        } catch (ClassNotFoundException unused3) {
            str = "DefaultRenderersFactory";
        }
        try {
            try {
                i7 = i6 + 1;
                try {
                    arrayList.add(i6, (p0) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, androidx.media3.exoplayer.video.i.class, cls).newInstance(Long.valueOf(j5), handler, iVar, 50));
                    N0.m.f(str, "Loaded Libgav1VideoRenderer.");
                } catch (ClassNotFoundException unused4) {
                    i6 = i7;
                    i7 = i6;
                }
            } catch (Exception e6) {
                throw new RuntimeException("Error instantiating AV1 extension", e6);
            }
        } catch (ClassNotFoundException unused5) {
        }
        try {
            arrayList.add(i7, (p0) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, androidx.media3.exoplayer.video.i.class, cls).newInstance(Long.valueOf(j5), handler, iVar, 50));
            N0.m.f(str, "Loaded FfmpegVideoRenderer.");
        } catch (ClassNotFoundException unused6) {
        } catch (Exception e7) {
            throw new RuntimeException("Error instantiating FFmpeg extension", e7);
        }
    }

    protected androidx.media3.exoplayer.mediacodec.h.b j() {
        return this.f3802b;
    }

    protected void g(Context context, Handler handler, int i5, ArrayList<p0> arrayList) {
    }
}
