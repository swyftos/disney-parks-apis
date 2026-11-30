package hk0;

import android.media.AudioRecord;
import android.media.AudioTimestamp;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bm extends uk {
    public static final AtomicInteger x = new AtomicInteger(0);
    public static final AtomicInteger y = new AtomicInteger(0);
    public final m3 d;
    public final i6 e;
    public final long f;
    public final va g;
    public final ym h;
    public bg i;
    public zd j;
    public final byte[] k;
    public int l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile long p;
    public boolean q;
    public boolean r;
    public long s;
    public long t;
    public final dg u;
    public final z9 v;
    public boolean w;

    public bm(jf jfVar, ym ymVar, va vaVar, i6 i6Var, dg dgVar, z9 z9Var, e eVar) throws IOException, to {
        super(jfVar);
        this.l = 0;
        this.m = 0;
        this.n = false;
        this.o = false;
        this.p = Long.MIN_VALUE;
        this.q = false;
        this.r = false;
        this.w = false;
        this.d = new m3("AudioRecorder", jfVar);
        this.g = vaVar;
        this.e = i6Var;
        this.u = dgVar;
        this.k = new byte[2048];
        this.h = ymVar;
        int iE = e(f(ymVar), ymVar);
        if (iE != -2 && iE != -1) {
            this.i = new ve().a(44100, 16, 2, iE);
            dgVar.d().a(iE);
        }
        bg bgVar = this.i;
        if (bgVar == null || bgVar.d() == 0) {
            m3.b("Failed to initialize AudioRecorder with the config: %s", ymVar);
            d();
            throw new to(String.format("AudioRecord uninitialized (initializedAudioRecorderCount=%d, activeAudioRecorderCount=%d)", Integer.valueOf(x.intValue()), Integer.valueOf(y.intValue())), (Throwable) null, rn.AUDIO_RECORDER_UNINITIALIZED);
        }
        x.incrementAndGet();
        m3.b("Succeed to initialize AudioRecorder with the config: %s", ymVar);
        this.f = ymVar.a(2048) / 1000;
        this.v = z9Var;
    }

    public static int f(ym ymVar) {
        ymVar.getClass();
        return AudioRecord.getMinBufferSize(44100, 16, 2);
    }

    public static /* synthetic */ String h(int i, int i2) {
        return "minBufferSize: " + i + ", preferredBufferSize: " + i2;
    }

    public static /* synthetic */ String j(int i) {
        return "acutal padded size: " + i;
    }

    @Override // hk0.uk
    public final String a() {
        return this.d.a;
    }

    @Override // hk0.uk
    public final void d() throws IOException {
        m3 m3Var = this.d;
        Object[] objArr = {Boolean.valueOf(this.o), Boolean.valueOf(this.q)};
        m3Var.getClass();
        m3.b("Release, isAudioRecordStarted=%b, isAudioRecordStopped=%b", objArr);
        bg bgVar = this.i;
        if (bgVar != null) {
            bgVar.a();
            this.i = null;
        }
        this.j = null;
        x.decrementAndGet();
        va vaVar = this.g;
        if (vaVar != null) {
            ((ad) vaVar).c();
        }
    }

    public final int e(final int i, ym ymVar) {
        ymVar.getClass();
        final int i2 = (int) ((((long) 88200) * 100) / 1000);
        if ((i2 & 1) == 1) {
            i2++;
        }
        m3 m3Var = this.d;
        Function0 message = new Function0() { // from class: hk0.am
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return bm.h(i, i2);
            }
        };
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        return Math.max(i, i2);
    }

    public final int g(byte[] bArr, int i) throws in {
        ((ob) this.e).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = 0;
        while (i2 < i) {
            if (((x8) this.j).j()) {
                byte[] bArr2 = bArr;
                int i3 = ((x8) this.j).i(bArr2, i2, i - i2, this.h.a(this.l), 0);
                this.l += i3;
                i2 += i3;
                bArr = bArr2;
            } else {
                ((ob) this.e).getClass();
                if (System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                    break;
                }
            }
        }
        return i2;
    }

    public final void i(int i) throws in {
        this.v.getClass();
        long jG = this.u.g() - Math.max(this.t, this.p);
        this.h.getClass();
        int i2 = (int) ((((long) 88200) * jG) / 1000);
        if ((i2 & 1) == 1) {
            i2++;
        }
        int i3 = (i2 - i) - this.l;
        if (i3 > 0) {
            final int iG = g(new byte[i3], i3);
            this.m += iG;
            m3 m3Var = this.d;
            Function0 message = new Function0() { // from class: hk0.zl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return bm.j(iG);
                }
            };
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
        }
        m3 m3Var2 = this.d;
        Object[] objArr = {Integer.valueOf(i3), Integer.valueOf(i), Long.valueOf(jG)};
        m3Var2.getClass();
        m3.b("Handle first frame, paddingBufferSize=%d, bytesRead=%d, audioRecordCompensationDurationMs=%d", objArr);
    }

    public final uj k() throws in {
        long jA = this.h.a(this.l) / 1000;
        if (this.u.g() - Math.max(this.s, this.p) <= this.f + jA || !((x8) this.j).j()) {
            return uj.NO_OP;
        }
        int i = ((x8) this.j).i(new byte[2048], 0, 2048, jA, 0);
        this.l += i;
        this.m += i;
        return uj.FRAME_PROCESSED;
    }

    public final void l() {
        m3 m3Var = this.d;
        Object[] objArr = {Boolean.valueOf(this.o)};
        m3Var.getClass();
        m3.b("Start recording, mAudioRecordStarted = %b", objArr);
        com.google.common.base.s.z(!this.o, "Cannot start. Already started.");
        com.google.common.base.s.t(this.i, "Cannot start. Already released.");
        this.s = this.u.g();
        dg dgVar = this.u;
        xa event = xa.SIGNAL_TO_START;
        dgVar.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        dgVar.f(event, dgVar.g());
        va vaVar = this.g;
        if (vaVar != null) {
            this.h.getClass();
            x9 audioFormat = new x9(1, 2);
            ad adVar = (ad) vaVar;
            Intrinsics.checkNotNullParameter(audioFormat, "audioFormat");
            adVar.c = adVar.a.connectInput(new wb(audioFormat, adVar));
        }
        this.n = true;
        this.r = false;
        this.u.f.b = TimeUnit.NANOSECONDS.toMillis(((ob) this.e).b());
        this.i.e();
        int iIncrementAndGet = y.incrementAndGet();
        if (iIncrementAndGet != 1) {
            m3 m3Var2 = this.d;
            Object[] objArr2 = {Integer.valueOf(iIncrementAndGet)};
            m3Var2.getClass();
            m3.b("startRecording(): The active audio recorder count is %d", objArr2);
            if (this.i.c() != 3) {
                this.w = true;
            }
        }
        this.t = this.u.g();
        dg dgVar2 = this.u;
        xa event2 = xa.STARTED;
        dgVar2.getClass();
        Intrinsics.checkNotNullParameter(event2, "event");
        dgVar2.f(event2, dgVar2.g());
        this.o = true;
    }

    public final boolean m() throws in {
        m3 m3Var = this.d;
        Object[] objArr = {Boolean.valueOf(this.q), Boolean.valueOf(this.i == null)};
        m3Var.getClass();
        m3.b("Stop recording, mAudioRecordStopped = %b, mAudioRecordIsNull = %b", objArr);
        com.google.common.base.s.t(this.i, "Cannot stop. Already released.");
        com.google.common.base.s.z(!this.q, "Cannot stop. Already stopped.");
        if (this.o) {
            this.i.b();
            this.q = true;
            dg dgVar = this.u;
            xa event = xa.STOPPED;
            dgVar.getClass();
            Intrinsics.checkNotNullParameter(event, "event");
            dgVar.f(event, dgVar.g());
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            if (this.i.e(audioTimestamp) == 0) {
                this.u.f.f = TimeUnit.NANOSECONDS.toMillis(audioTimestamp.nanoTime);
                dg dgVar2 = this.u;
                ym ymVar = this.h;
                dgVar2.getClass();
                this.u.f.e = dg.a(audioTimestamp, ymVar);
            }
            int iDecrementAndGet = y.decrementAndGet();
            if (iDecrementAndGet != 0) {
                m3 m3Var2 = this.d;
                Object[] objArr2 = {Integer.valueOf(iDecrementAndGet)};
                m3Var2.getClass();
                m3.b("stop(): The active audio recorder count is %d", objArr2);
            }
        }
        long jA = this.h.a(this.l);
        if (((x8) this.j).j()) {
            zd zdVar = this.j;
            byte[] bArr = this.k;
            ((x8) zdVar).i(bArr, 0, bArr.length, jA, 4);
            m3 m3Var3 = this.d;
            Object[] objArr3 = {Long.valueOf(jA)};
            m3Var3.getClass();
            m3.b("Send EOS frame with, presentationTimeUs=%d", objArr3);
        } else {
            this.d.getClass();
            m3.b("Cannot send EOF due to AudioReceiver cannot receive frame", new Object[0]);
        }
        return !this.w;
    }
}
