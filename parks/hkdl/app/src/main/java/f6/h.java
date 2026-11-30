package f6;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.h2;
import h6.s0;
import h6.u0;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class h implements j0 {
    private final Context a;
    private final q6.j b;
    private boolean e;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean l;
    private int c = 0;
    private long d = 5000;
    private q6.v f = q6.v.a;
    private long k = -9223372036854775807L;

    public h(Context context) {
        this.a = context;
        this.b = new q6.j(context);
    }

    protected void a(Context context, int i, q6.v vVar, boolean z, h6.v vVar2, Handler handler, h6.u uVar, ArrayList<h2> arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i10;
        arrayList.add(new u0(context, m(), vVar, z, handler, uVar, vVar2));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (h2) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, h6.u.class, h6.v.class).newInstance(context, handler, uVar, vVar2));
                    z5.v.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i3 = i2 + 1;
                    try {
                        arrayList.add(i2, (h2) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, h6.u.class, h6.v.class).newInstance(handler, uVar, vVar2));
                        z5.v.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i2 = i3;
                        i3 = i2;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    try {
                        i4 = i3 + 1;
                        try {
                            arrayList.add(i3, (h2) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, h6.u.class, h6.v.class).newInstance(handler, uVar, vVar2));
                            z5.v.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i3 = i4;
                            i4 = i3;
                        }
                    } catch (ClassNotFoundException unused6) {
                    }
                    try {
                        try {
                            i5 = i4 + 1;
                            try {
                                arrayList.add(i4, (h2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, h6.u.class, h6.v.class).newInstance(handler, uVar, vVar2));
                                z5.v.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused7) {
                                i4 = i5;
                                i5 = i4;
                            }
                        } catch (ClassNotFoundException unused8) {
                        }
                        try {
                            try {
                                i10 = i5 + 1;
                                try {
                                    arrayList.add(i5, (h2) Class.forName("androidx.media3.decoder.iamf.LibiamfAudioRenderer").getConstructor(Context.class, Handler.class, h6.u.class, h6.v.class).newInstance(context, handler, uVar, vVar2));
                                    z5.v.f("DefaultRenderersFactory", "Loaded LibiamfAudioRenderer.");
                                } catch (ClassNotFoundException unused9) {
                                    i5 = i10;
                                    i10 = i5;
                                }
                            } catch (ClassNotFoundException unused10) {
                            }
                            try {
                                arrayList.add(i10, (h2) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, h6.u.class, h6.v.class).newInstance(handler, uVar, vVar2));
                                z5.v.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            } catch (ClassNotFoundException unused11) {
                            } catch (Exception e) {
                                throw new IllegalStateException("Error instantiating MPEG-H extension", e);
                            }
                        } catch (Exception e2) {
                            throw new IllegalStateException("Error instantiating IAMF extension", e2);
                        }
                    } catch (Exception e3) {
                        throw new IllegalStateException("Error instantiating FFmpeg extension", e3);
                    }
                } catch (Exception e4) {
                    throw new IllegalStateException("Error instantiating FLAC extension", e4);
                }
            } catch (Exception e5) {
                throw new IllegalStateException("Error instantiating Opus extension", e5);
            }
        } catch (Exception e6) {
            throw new IllegalStateException("Error instantiating MIDI extension", e6);
        }
    }

    protected h6.v b(Context context, boolean z, boolean z2) {
        return new s0.f(context).l(z).k(z2).g();
    }

    protected void c(Context context, int i, ArrayList<h2> arrayList) {
        arrayList.add(new d7.b());
    }

    @Override // f6.j0
    public h2[] createRenderers(Handler handler, c7.k0 k0Var, h6.u uVar, b7.h hVar, r6.b bVar) {
        Handler handler2;
        ArrayList<h2> arrayList = new ArrayList<>();
        j(this.a, this.c, this.f, this.e, handler, k0Var, this.d, arrayList);
        h6.v vVarB = b(this.a, this.g, this.h);
        if (vVarB != null) {
            handler2 = handler;
            a(this.a, this.c, this.f, this.e, vVarB, handler2, uVar, arrayList);
        } else {
            handler2 = handler;
        }
        i(this.a, hVar, handler2.getLooper(), this.c, arrayList);
        f(this.a, bVar, handler2.getLooper(), this.c, arrayList);
        c(this.a, this.c, arrayList);
        d(this.a, arrayList);
        g(this.a, handler2, this.c, arrayList);
        return (h2[]) arrayList.toArray(new h2[0]);
    }

    @Override // f6.j0
    public h2 createSecondaryRenderer(h2 h2Var, Handler handler, c7.k0 k0Var, h6.u uVar, b7.h hVar, r6.b bVar) {
        if (h2Var.e() == 2) {
            return h(h2Var, this.a, this.c, this.f, this.e, handler, k0Var, this.d);
        }
        return null;
    }

    protected void d(Context context, ArrayList<h2> arrayList) {
        e(arrayList);
    }

    @Deprecated
    protected void e(ArrayList<h2> arrayList) {
        arrayList.add(new p6.e(n(this.a), null));
    }

    protected void f(Context context, r6.b bVar, Looper looper, int i, ArrayList<h2> arrayList) {
        arrayList.add(new r6.c(bVar, looper));
        arrayList.add(new r6.c(bVar, looper));
    }

    protected void g(Context context, Handler handler, int i, ArrayList<h2> arrayList) {
    }

    protected h2 h(h2 h2Var, Context context, int i, q6.v vVar, boolean z, Handler handler, c7.k0 k0Var, long j) {
        if (!this.i || h2Var.getClass() != c7.k.class) {
            return null;
        }
        c7.k.d dVarP = new c7.k.d(context).s(m()).x(vVar).r(j).t(z).u(handler).v(k0Var).w(50).q(this.j).p(this.k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarP = dVarP.o(this.l);
        }
        return dVarP.n();
    }

    protected void i(Context context, b7.h hVar, Looper looper, int i, ArrayList<h2> arrayList) {
        arrayList.add(new b7.i(hVar, looper));
    }

    protected void j(Context context, int i, q6.v vVar, boolean z, Handler handler, c7.k0 k0Var, long j, ArrayList<h2> arrayList) {
        int i2;
        int i3;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        c7.k.d dVarP = new c7.k.d(context).s(m()).x(vVar).r(j).t(z).u(handler).v(k0Var).w(50).q(this.j).p(this.k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarP = dVarP.o(this.l);
        }
        arrayList.add(dVarP.n());
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (h2) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, c7.k0.class, cls).newInstance(Long.valueOf(j), handler, k0Var, 50));
                    z5.v.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i3 = i2 + 1;
                    try {
                        arrayList.add(i2, (h2) Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer").getConstructor(cls2, Handler.class, c7.k0.class, cls).newInstance(Long.valueOf(j), handler, k0Var, 50));
                        z5.v.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i2 = i3;
                        i3 = i2;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    arrayList.add(i3, (h2) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, c7.k0.class, cls).newInstance(Long.valueOf(j), handler, k0Var, 50));
                    z5.v.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                } catch (Exception e) {
                    throw new IllegalStateException("Error instantiating FFmpeg extension", e);
                }
            } catch (Exception e2) {
                throw new IllegalStateException("Error instantiating AV1 extension", e2);
            }
        } catch (Exception e3) {
            throw new IllegalStateException("Error instantiating VP9 extension", e3);
        }
    }

    public final h k() {
        this.b.c();
        return this;
    }

    public final h l() {
        this.b.d();
        return this;
    }

    protected q6.m.b m() {
        return this.b;
    }

    protected p6.b.a n(Context context) {
        return new p6.a.b(context);
    }

    public final h o(int i) {
        this.c = i;
        return this;
    }
}
