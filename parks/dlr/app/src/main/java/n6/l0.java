package n6;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class l0 implements f {
    public static boolean l = false;
    private final Context a;
    private final BiConsumer<AudioTrack.Builder, f.g> b;
    private final r0.d c;
    private final r0.b d;
    private final c e;
    private h6.s<f.InterfaceC0268f> f;
    private h6.g g;
    private n6.b h;
    private n6.c i;
    private Looper j;
    private Context k;

    public static final class b {
        private final Context a;
        private BiConsumer<AudioTrack.Builder, f.g> b;
        private r0.b c;
        private r0.d d;
        private n6.b e;

        public b(Context context) {
            this.a = context != null ? context.getApplicationContext() : null;
            this.d = r0.d.a;
            if (context == null) {
                this.e = n6.b.c;
            }
        }

        static /* synthetic */ r0.e f(b bVar) {
            bVar.getClass();
            return null;
        }

        public l0 g() {
            if (this.c == null) {
                this.c = new o0(this.a);
            }
            return new l0(this);
        }

        b h(n6.b bVar) {
            if (this.a == null) {
                this.e = bVar;
            }
            return this;
        }

        public b i(r0.b bVar) {
            this.c = bVar;
            return this;
        }

        public b j(r0.d dVar) {
            this.d = dVar;
            return this;
        }

        b k(r0.e eVar) {
            return this;
        }
    }

    private final class c implements b0.b {
        private c() {
        }

        @Override // n6.b0.b
        public void a() {
            if (l0.this.i != null) {
                l0 l0Var = l0.this;
                n6.b bVar = n6.b.c;
                l0Var.h = bVar;
                l0.this.i.g(bVar);
            }
        }

        @Override // n6.b0.b
        public void b(AudioDeviceInfo audioDeviceInfo) {
            if (l0.this.i != null) {
                l0.this.i.j(audioDeviceInfo);
            }
        }
    }

    private int i(int i) {
        return h6.q0.M(i);
    }

    private AudioAttributes j(e6.c cVar, boolean z) {
        return z ? l() : cVar.a();
    }

    private int k(int i, int i2, int i3) {
        int minBufferSize = AudioTrack.getMinBufferSize(i, i2, i3);
        com.google.common.base.s.y(minBufferSize != -2);
        return minBufferSize;
    }

    private AudioAttributes l() {
        return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
    }

    private int m(f.c cVar) {
        androidx.media3.common.a aVar = cVar.a;
        if (!Objects.equals(aVar.o, "audio/raw")) {
            return this.h.l(aVar, cVar.b) ? 2 : 0;
        }
        int i = aVar.I;
        if (i == 2) {
            return 2;
        }
        if (!cVar.d) {
            return 0;
        }
        if (h6.q0.J0(i)) {
            return Build.VERSION.SDK_INT < h6.q0.K(aVar.I) ? 0 : 2;
        }
        h6.t.h("ATAudioOutputProvider", "Invalid PCM encoding: " + aVar.I);
        return 0;
    }

    private static String n(Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    private void p(f.c cVar) {
        Context context;
        q();
        n6.c cVar2 = this.i;
        if (cVar2 == null && (context = this.a) != null) {
            n6.c cVar3 = new n6.c(context, new n6.c.e() { // from class: n6.j0
                @Override // n6.c.e
                public final void a(b bVar) {
                    this.a.o(bVar);
                }
            }, cVar.b, cVar.c);
            this.i = cVar3;
            this.h = cVar3.h();
        } else if (cVar2 != null) {
            AudioDeviceInfo audioDeviceInfo = cVar.c;
            if (audioDeviceInfo != null) {
                cVar2.j(audioDeviceInfo);
            }
            this.i.i(cVar.b);
        }
        com.google.common.base.s.s(this.h);
    }

    private void q() {
        if (this.a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.j;
        com.google.common.base.s.E(looper == null || looper == looperMyLooper, "AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", n(looper), n(looperMyLooper));
        this.j = looperMyLooper;
    }

    @Override // n6.f
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b0 g(f.g gVar) throws f.e {
        Context context;
        try {
            int i = gVar.h;
            if (gVar.i == -1 || this.a == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context2 = this.k;
                if (context2 == null || context2.getDeviceId() != gVar.i) {
                    this.k = this.a.createDeviceContext(gVar.i);
                }
                context = this.k;
                i = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(j(gVar.g, gVar.d)).setAudioFormat(new AudioFormat.Builder().setSampleRate(gVar.b).setChannelMask(gVar.c).setEncoding(gVar.a).build()).setTransferMode(1).setBufferSizeInBytes(gVar.f).setSessionId(i);
            int i2 = Build.VERSION.SDK_INT;
            sessionId.setOffloadedPlayback(gVar.e);
            if (i2 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            BiConsumer<AudioTrack.Builder, f.g> biConsumer = this.b;
            if (biConsumer != null) {
                biConsumer.accept(sessionId, gVar);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new b0(audioTrackBuild, gVar, this.e, this.g);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new f.e();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new f.e(e);
        }
    }

    @Override // n6.f
    public void d(h6.g gVar) {
        this.g = gVar;
    }

    @Override // n6.f
    public f.g e(f.c cVar) throws f.b {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int iN0;
        boolean z2;
        androidx.media3.common.a aVar = cVar.a;
        p(cVar);
        if (Objects.equals(aVar.o, "audio/raw")) {
            com.google.common.base.s.d(h6.q0.J0(aVar.I));
            int i5 = aVar.I;
            i = aVar.H;
            i4 = i(aVar.G);
            iN0 = h6.q0.n0(i5, aVar.G);
            z = cVar.e;
            i2 = i5;
            z2 = false;
            i3 = 0;
        } else {
            i = aVar.H;
            d dVarA = cVar.f ? this.d.a(aVar, cVar.b) : d.d;
            if (cVar.f && dVarA.a) {
                int iF = e6.v.f((String) com.google.common.base.s.s(aVar.o), aVar.k);
                int i10 = i(aVar.G);
                z2 = dVarA.b;
                z = true;
                i3 = 1;
                i2 = iF;
                i4 = i10;
                iN0 = -1;
            } else {
                Pair<Integer, Integer> pairI = this.h.i(aVar, cVar.b);
                if (pairI == null) {
                    throw new f.b("Unable to configure passthrough for: " + aVar);
                }
                int iIntValue = ((Integer) pairI.first).intValue();
                int iIntValue2 = ((Integer) pairI.second).intValue();
                z = cVar.e;
                i2 = iIntValue;
                i3 = 2;
                i4 = iIntValue2;
                iN0 = -1;
                z2 = false;
            }
        }
        int i11 = aVar.j;
        if (Objects.equals(aVar.o, "audio/vnd.dts.hd;profile=lbr") && i11 == -1) {
            i11 = 768000;
        }
        int i12 = i11;
        int iA = cVar.j;
        if (iA == -1) {
            int i13 = i;
            iA = this.c.a(k(i, i4, i2), i2, i3, iN0 != -1 ? iN0 : 1, i13, i12, z ? 8.0d : 1.0d);
            i = i13;
        }
        return new f.g.a().t(i).p(i4).q(i2).o(iA).n(cVar.g).m(cVar.b).r(i3 == 1).s(cVar.i).v(z).u(z2).w(cVar.h).l();
    }

    @Override // n6.f
    public void f(f.InterfaceC0268f interfaceC0268f) {
        q();
        if (this.f == null) {
            h6.s<f.InterfaceC0268f> sVar = new h6.s<>(Thread.currentThread());
            this.f = sVar;
            sVar.l(false);
        }
        this.f.c(interfaceC0268f);
    }

    @Override // n6.f
    public f.d h(f.c cVar) {
        p(cVar);
        d dVarA = this.d.a(cVar.a, cVar.b);
        return new f.d.a().f(m(cVar)).g(dVarA.a).h(dVarA.b).i(dVarA.c).e();
    }

    void o(n6.b bVar) {
        q();
        n6.b bVar2 = this.h;
        if (bVar2 == null || bVar.equals(bVar2)) {
            return;
        }
        this.h = bVar;
        h6.s<f.InterfaceC0268f> sVar = this.f;
        if (sVar != null) {
            sVar.k(new h6.s.a() { // from class: n6.k0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((f.InterfaceC0268f) obj).a();
                }
            });
        }
    }

    @Override // n6.f
    public void release() {
        h6.s<f.InterfaceC0268f> sVar = this.f;
        if (sVar != null) {
            sVar.h();
        }
        n6.c cVar = this.i;
        if (cVar != null) {
            cVar.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private l0(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.d = (r0.b) com.google.common.base.s.s(bVar.c);
        this.c = bVar.d;
        this.h = bVar.e;
        b.f(bVar);
        this.e = bVar.a != null ? new c() : null;
        this.g = h6.g.a;
    }
}
