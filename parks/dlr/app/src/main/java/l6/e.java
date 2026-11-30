package l6;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.h2;
import h7.k0;
import java.util.ArrayList;
import n6.r0;
import n6.t0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class e implements b0 {
    private final Context a;
    private final u6.j b;
    private boolean e;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean l;
    private int c = 0;
    private long d = 5000;
    private u6.v f = u6.v.a;
    private long k = -9223372036854775807L;

    public e(Context context) {
        this.a = context;
        this.b = new u6.j(context);
    }

    @Override // l6.b0
    public h2[] a(Handler handler, k0 k0Var, n6.u uVar, d7.h hVar, v6.b bVar) {
        Handler handler2;
        ArrayList<h2> arrayList = new ArrayList<>();
        l(this.a, this.c, this.f, this.e, handler, k0Var, this.d, arrayList);
        n6.v vVarD = d(this.a, this.g, this.h);
        if (vVarD != null) {
            handler2 = handler;
            c(this.a, this.c, this.f, this.e, vVarD, handler2, uVar, arrayList);
        } else {
            handler2 = handler;
        }
        k(this.a, hVar, handler2.getLooper(), this.c, arrayList);
        h(this.a, bVar, handler2.getLooper(), this.c, arrayList);
        e(this.a, this.c, arrayList);
        f(this.a, arrayList);
        i(this.a, handler2, this.c, arrayList);
        return (h2[]) arrayList.toArray(new h2[0]);
    }

    @Override // l6.b0
    public h2 b(h2 h2Var, Handler handler, k0 k0Var, n6.u uVar, d7.h hVar, v6.b bVar) {
        if (h2Var.getTrackType() == 2) {
            return j(h2Var, this.a, this.c, this.f, this.e, handler, k0Var, this.d);
        }
        return null;
    }

    protected void c(Context context, int i, u6.v vVar, boolean z, n6.v vVar2, Handler handler, n6.u uVar, ArrayList<h2> arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i10;
        arrayList.add(new t0(context, m(), vVar, z, handler, uVar, vVar2));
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
                    arrayList.add(size, (h2) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, n6.u.class, n6.v.class).newInstance(context, handler, uVar, vVar2));
                    h6.t.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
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
                        arrayList.add(i2, (h2) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, n6.u.class, n6.v.class).newInstance(handler, uVar, vVar2));
                        h6.t.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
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
                            arrayList.add(i3, (h2) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, n6.u.class, n6.v.class).newInstance(handler, uVar, vVar2));
                            h6.t.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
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
                                arrayList.add(i4, (h2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, n6.u.class, n6.v.class).newInstance(handler, uVar, vVar2));
                                h6.t.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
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
                                    arrayList.add(i5, (h2) Class.forName("androidx.media3.decoder.iamf.LibiamfAudioRenderer").getConstructor(Context.class, Handler.class, n6.u.class, n6.v.class).newInstance(context, handler, uVar, vVar2));
                                    h6.t.f("DefaultRenderersFactory", "Loaded LibiamfAudioRenderer.");
                                } catch (ClassNotFoundException unused9) {
                                    i5 = i10;
                                    i10 = i5;
                                }
                            } catch (ClassNotFoundException unused10) {
                            }
                            try {
                                arrayList.add(i10, (h2) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, n6.u.class, n6.v.class).newInstance(handler, uVar, vVar2));
                                h6.t.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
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
        } catch (Exception e10) {
            throw new IllegalStateException("Error instantiating MIDI extension", e10);
        }
    }

    protected n6.v d(Context context, boolean z, boolean z2) {
        return new r0.f(context).i(z).h(z2).g();
    }

    protected void e(Context context, int i, ArrayList<h2> arrayList) {
        arrayList.add(new i7.b());
    }

    protected void f(Context context, ArrayList<h2> arrayList) {
        g(arrayList);
    }

    @Deprecated
    protected void g(ArrayList<h2> arrayList) {
        arrayList.add(new t6.e(n(this.a), null));
    }

    protected void h(Context context, v6.b bVar, Looper looper, int i, ArrayList<h2> arrayList) {
        arrayList.add(new v6.c(bVar, looper));
        arrayList.add(new v6.c(bVar, looper));
    }

    protected void i(Context context, Handler handler, int i, ArrayList<h2> arrayList) {
    }

    protected h2 j(h2 h2Var, Context context, int i, u6.v vVar, boolean z, Handler handler, k0 k0Var, long j) {
        if (!this.i || h2Var.getClass() != h7.k.class) {
            return null;
        }
        h7.k.d dVarP = new h7.k.d(context).s(m()).x(vVar).r(j).t(z).u(handler).v(k0Var).w(50).q(this.j).p(this.k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarP = dVarP.o(this.l);
        }
        return dVarP.n();
    }

    protected void k(Context context, d7.h hVar, Looper looper, int i, ArrayList<h2> arrayList) {
        arrayList.add(new d7.i(hVar, looper));
    }

    protected void l(Context context, int i, u6.v vVar, boolean z, Handler handler, k0 k0Var, long j, ArrayList<h2> arrayList) {
        int i2;
        int i3;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        h7.k.d dVarP = new h7.k.d(context).s(m()).x(vVar).r(j).t(z).u(handler).v(k0Var).w(50).q(this.j).p(this.k);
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
                    arrayList.add(size, (h2) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, k0.class, cls).newInstance(Long.valueOf(j), handler, k0Var, 50));
                    h6.t.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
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
                        arrayList.add(i2, (h2) Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer").getConstructor(cls2, Handler.class, k0.class, cls).newInstance(Long.valueOf(j), handler, k0Var, 50));
                        h6.t.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i2 = i3;
                        i3 = i2;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    arrayList.add(i3, (h2) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, k0.class, cls).newInstance(Long.valueOf(j), handler, k0Var, 50));
                    h6.t.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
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

    protected u6.m.b m() {
        return this.b;
    }

    protected t6.b.a n(Context context) {
        return new t6.a.b(context);
    }
}
