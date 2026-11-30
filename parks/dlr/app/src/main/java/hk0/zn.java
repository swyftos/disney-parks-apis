package hk0;

import android.media.AudioRecord;
import android.media.audiofx.NoiseSuppressor;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zn implements e0 {
    public final dg a;
    public final i6 b;
    public final z9 c;
    public final m3 d;
    public bg f;
    public ym g;
    public NoiseSuppressor h;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public final vp n;
    public final x4.i e = new x4.i(20);
    public final AtomicBoolean i = new AtomicBoolean(false);

    public zn(jf jfVar, dg dgVar, i6 i6Var, z9 z9Var, e eVar) {
        this.a = dgVar;
        this.b = i6Var;
        this.c = z9Var;
        this.d = new m3("AudioRecorderSource", jfVar);
        vp vpVarP = vp.p();
        Intrinsics.checkNotNullExpressionValue(vpVarP, "create<AudioData>()");
        this.n = vpVarP;
    }

    public static final int b(zn znVar) {
        ym ymVar = znVar.g;
        ym ymVar2 = null;
        if (ymVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
            ymVar = null;
        }
        ymVar.getClass();
        ym ymVar3 = znVar.g;
        if (ymVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
            ymVar3 = null;
        }
        ymVar3.getClass();
        ym ymVar4 = znVar.g;
        if (ymVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
        } else {
            ymVar2 = ymVar4;
        }
        ymVar2.getClass();
        int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
        int iA = znVar.a(100L);
        m3 m3Var = znVar.d;
        y7 message = new y7(minBufferSize, iA);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        return Math.max(minBufferSize, iA);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    public static final void f(zn znVar) throws y3 {
        bg bgVar;
        boolean z;
        d dVar = (d) znVar.e.acquire();
        if (dVar == null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(2048);
            Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(MEDIACODEC_MAX_AUDIO_FRAME_SIZE)");
            dVar = new d(znVar, byteBufferAllocateDirect);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        ym ymVar = null;
        if (znVar.j != 0) {
            bgVar = znVar.f;
            if (bgVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
                bgVar = null;
            }
            ByteBuffer byteBuffer = dVar.a;
            intRef.element = bgVar.c(byteBuffer, byteBuffer.remaining());
            z = true;
        } else {
            bg bgVar2 = znVar.f;
            if (bgVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
                bgVar2 = null;
            }
            if (bgVar2.f()) {
                bg bgVar3 = znVar.f;
                if (bgVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
                    bgVar3 = null;
                }
                ByteBuffer byteBuffer2 = dVar.a;
                intRef.element = bgVar3.d(byteBuffer2, byteBuffer2.remaining());
                z = false;
            } else {
                bgVar = znVar.f;
                if (bgVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
                    bgVar = null;
                }
                ByteBuffer byteBuffer3 = dVar.a;
                intRef.element = bgVar.c(byteBuffer3, byteBuffer3.remaining());
                z = true;
            }
        }
        int i = intRef.element;
        if (i == -2) {
            throw new y3("ERROR_BAD_VALUE. the parameters don't resolve to valid data and indexes", null, null, 6);
        }
        if (i == -3) {
            StringBuilder sb = new StringBuilder("ERROR_INVALID_OPERATION. the object wasn't properly initialized. firstFrameReached: ");
            sb.append(znVar.l);
            sb.append(", state: ");
            bg bgVar4 = znVar.f;
            if (bgVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
                bgVar4 = null;
            }
            sb.append(bgVar4.d());
            throw new y3(sb.toString(), null, null, 6);
        }
        if (i < 0) {
            throw new y3("unknown exception in AudioRecorder, bytesRead: " + intRef.element, null, null, 6);
        }
        znVar.c.getClass();
        if (!znVar.l && (z || intRef.element > 0)) {
            dg dgVar = znVar.a;
            bg bgVar5 = znVar.f;
            if (bgVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
                bgVar5 = null;
            }
            ym ymVar2 = znVar.g;
            if (ymVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
                ymVar2 = null;
            }
            dgVar.getClass();
            Long lE = dg.e(bgVar5, ymVar2);
            znVar.l = true;
            znVar.d(intRef.element);
            if (lE != null) {
                znVar.a.f.d = lE.longValue();
            }
            m3 m3Var = znVar.d;
            y8 message = new y8(intRef, znVar);
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
        }
        int i2 = intRef.element;
        if (i2 > 0 && znVar.l) {
            ym ymVar3 = znVar.g;
            if (ymVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
            } else {
                ymVar = ymVar3;
            }
            znVar.n.onNext(new f6(dVar, i2, ymVar.a(znVar.j)));
            znVar.j += i2;
            return;
        }
        dVar.a();
        if (znVar.l || intRef.element <= 0) {
            return;
        }
        m3 m3Var2 = znVar.d;
        y9 message2 = new y9(intRef, znVar);
        m3Var2.getClass();
        Intrinsics.checkNotNullParameter(message2, "message");
    }

    public static final Boolean g(zn this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (NoiseSuppressor.isAvailable()) {
            bg bgVar = this$0.f;
            Unit unit = null;
            if (bgVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
                bgVar = null;
            }
            NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(bgVar.g());
            if (noiseSuppressorCreate != null) {
                this$0.h = noiseSuppressorCreate;
                try {
                    boolean z = true;
                    if (!noiseSuppressorCreate.getEnabled() && noiseSuppressorCreate.setEnabled(true) != 0) {
                        z = false;
                    }
                    booleanRef.element = z;
                    this$0.a.getClass();
                    m3 m3Var = this$0.d;
                    l4 message = new l4(booleanRef);
                    m3Var.getClass();
                    Intrinsics.checkNotNullParameter(message, "message");
                } catch (IllegalStateException throwable) {
                    m3 m3Var2 = this$0.d;
                    i5 message2 = i5.l;
                    m3Var2.getClass();
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Intrinsics.checkNotNullParameter(message2, "message");
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                m3 m3Var3 = this$0.d;
                g6 message3 = g6.l;
                m3Var3.getClass();
                Intrinsics.checkNotNullParameter(message3, "message");
            }
        } else {
            m3 m3Var4 = this$0.d;
            d3 message4 = d3.l;
            m3Var4.getClass();
            Intrinsics.checkNotNullParameter(message4, "message");
        }
        return Boolean.valueOf(booleanRef.element);
    }

    public static final boolean h(zn this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.i.get();
    }

    public final int a(long j) {
        ym ymVar = this.g;
        ym ymVar2 = null;
        if (ymVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
            ymVar = null;
        }
        ymVar.getClass();
        ym ymVar3 = this.g;
        if (ymVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
            ymVar3 = null;
        }
        ymVar3.getClass();
        ym ymVar4 = this.g;
        if (ymVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
        } else {
            ymVar2 = ymVar4;
        }
        ymVar2.getClass();
        int i = (int) ((((long) 88200) * j) / ((long) 1000));
        return (i & 1) == 1 ? i + 1 : i;
    }

    public final b6 c() {
        b6 b6VarB = b6.b(new Callable() { // from class: hk0.yn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zn.g(this.a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(b6VarB, "fromCallable {\n         …    isSucceeded\n        }");
        return b6VarB;
    }

    public final void d(int i) {
        yh.a.c("AudioRecorderSource#compensateSilentAudioFrame");
        if (this.m) {
            m3 m3Var = this.d;
            d0 message = d0.l;
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            return;
        }
        this.m = true;
        dg dgVar = this.a;
        this.c.getClass();
        long jB = dgVar.b(xa.STARTED);
        if (jB == -1) {
            m3 m3Var2 = this.d;
            g1 message2 = g1.l;
            m3Var2.getClass();
            Intrinsics.checkNotNullParameter(message2, "message");
            return;
        }
        int iA = a(jB);
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = (iA - i) - this.j;
        cj cjVar = this.a.f;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        ym ymVar = this.g;
        if (ymVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
            ymVar = null;
        }
        cjVar.c = timeUnit.toMillis(ymVar.a(intRef.element));
        m3 m3Var3 = this.d;
        f2 message3 = new f2(jB, iA, i, this, intRef);
        m3Var3.getClass();
        Intrinsics.checkNotNullParameter(message3, "message");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(2048);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(MEDIACODEC_MAX_AUDIO_FRAME_SIZE)");
        Lazy lazyLazyOf = LazyKt.lazyOf(new pp(byteBufferAllocateDirect));
        while (true) {
            int i2 = intRef.element;
            if (i2 <= 0) {
                Unit unit = Unit.INSTANCE;
                return;
            }
            int iMin = Math.min(i2, 2048);
            v vVar = (v) lazyLazyOf.getValue();
            ym ymVar2 = this.g;
            if (ymVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
                ymVar2 = null;
            }
            this.n.onNext(new f6(vVar, iMin, ymVar2.a(this.j)));
            this.j += iMin;
            intRef.element -= iMin;
        }
    }

    public final eo e() {
        m3 m3Var = this.d;
        cg message = cg.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        i2 i2VarB = new d8(new di(this)).e(new ao() { // from class: hk0.xn
            @Override // hk0.ao
            public final boolean a() {
                return zn.h(this.a);
            }
        }).b(new d8(new zj(this)));
        final vp vpVar = this.n;
        ee eeVar = new ee() { // from class: hk0.zk
            @Override // hk0.ee
            public final void accept(Object obj) {
                Throwable p0 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(p0, "p0");
                vpVar.onError(p0);
            }
        };
        s4 s4Var = ec.b;
        eo eoVarK = i2VarB.k(eeVar, s4Var, s4Var, s4Var);
        Intrinsics.checkNotNullExpressionValue(eoVarK, "override fun start(): Co…bservable::onError)\n    }");
        return eoVarK;
    }
}
