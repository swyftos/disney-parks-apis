package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kg {
    public final m3 a;
    public final dd b;
    public final uh c;
    public final kk d;
    public MediaCodec.BufferInfo f = null;
    public ce g = ce.SYNC;
    public int h = 0;
    public int i = 0;
    public final AtomicInteger j = new AtomicInteger(0);
    public int k = -1;
    public long m = 0;
    public int n = 0;
    public final AtomicBoolean o = new AtomicBoolean(false);
    public zb q = zb.CLEARED;
    public final AtomicReference r = new AtomicReference(ye.IDLE);
    public final ya s = new ya(this, 0);
    public final ConditionVariable t = new ConditionVariable(true);
    public final boolean u = true;
    public final li e = new li();
    public final long p = 10000;
    public final long l = 0;

    public kg(jf jfVar, uh uhVar, dd ddVar, kk kkVar, int i) {
        this.a = new m3("Codec", jfVar.a(uhVar.getName()));
        this.c = uhVar;
        this.b = (dd) com.google.common.base.s.s(ddVar);
        this.d = (kk) com.google.common.base.s.s(kkVar);
        if (cf.b) {
            q1.f(o());
            q1.d(o());
            q1.e(o());
        }
    }

    public static /* synthetic */ String g(Exception exc) {
        return "dequeueOutputBuffer Exception: " + exc;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    public static void k(kg kgVar) {
        if (kgVar.r.get() != ye.FLUSHING || kgVar.s.b.get() > 0 || kgVar.s.a.get() > 0 || kgVar.s.c.get() > 0) {
            return;
        }
        kgVar.a.getClass();
        m3.b("Opened flush condition!", new Object[0]);
        kgVar.t.open();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String m(int i) {
        return String.format(Locale.ENGLISH, "Invalid buffer index! index=%d, base=%d", Integer.valueOf(i), Integer.valueOf(this.j.get()));
    }

    public static /* synthetic */ String q() {
        return "Returned true since flush failed when draining!";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String r() {
        return this.c.getName();
    }

    public static /* synthetic */ String s() {
        return "Codec in released state, ignored setParameters operation!";
    }

    public final int c(final int i) {
        if (i >= this.j.get()) {
            return i % 100;
        }
        m3 m3Var = this.a;
        Function0 message = new Function0() { // from class: hk0.jg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.a.m(i);
            }
        };
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        return -1;
    }

    public final int d(long j) throws in {
        StringBuilder sb;
        kg kgVar;
        m3 m3Var = this.a;
        int i = this.i;
        this.i = i + 1;
        Object[] args = {Integer.valueOf(i)};
        m3Var.getClass();
        Intrinsics.checkNotNullParameter("calling dequeueOutputBuffer: %d", "message");
        Intrinsics.checkNotNullParameter(args, "args");
        if (l(false)) {
            return -1;
        }
        try {
            if (this.u && this.b == dd.DECODER && this.s.b.get() <= 0) {
                Object[] args2 = new Object[0];
                this.a.getClass();
                Intrinsics.checkNotNullParameter("no buffers pending", "message");
                Intrinsics.checkNotNullParameter(args2, "args");
                return -1;
            }
            Object[] args3 = new Object[0];
            this.a.getClass();
            Intrinsics.checkNotNullParameter("calling dequeueOutputBuffer", "message");
            Intrinsics.checkNotNullParameter(args3, "args");
            this.n++;
            try {
                try {
                    li liVar = this.e;
                    if (liVar.a) {
                        liVar.d.set(Long.valueOf(SystemClock.uptimeMillis()));
                    }
                    int iD = this.c.d(this.f, j);
                    this.e.a();
                    if (iD >= 0) {
                        this.s.a.incrementAndGet();
                        this.s.d.remove(Long.valueOf(this.f.presentationTimeUs));
                        if (this.q == zb.INPUT_EOS_MARKED) {
                            MediaCodec.BufferInfo bufferInfo = this.f;
                            int i2 = bufferInfo.flags;
                            if ((i2 & 4) != 0) {
                                bufferInfo.flags = i2 & (-5);
                                this.q = zb.OUTPUT_EOS_RECEIVED;
                                this.a.getClass();
                                m3.b("draining: receive output buffer EOS", new Object[0]);
                            }
                        }
                    }
                    m3 m3Var2 = this.a;
                    Object[] args4 = {Integer.valueOf(iD), Integer.valueOf(this.f.size), Integer.valueOf(this.f.flags)};
                    m3Var2.getClass();
                    Intrinsics.checkNotNullParameter("Done calling dequeueOutputBuffer: %d size: %d Buffer flag is: %d", "message");
                    Intrinsics.checkNotNullParameter(args4, "args");
                    if (this.s.b.get() > 0) {
                        if (iD >= 0) {
                            ya yaVar = this.s;
                            yaVar.b.decrementAndGet();
                            k(yaVar.e);
                            this.n = 0;
                        } else if (this.l == -1) {
                            if (this.n >= 5) {
                                this.a.getClass();
                                m3.b("dequeueOutputBuffer exceed max attempts", new Object[0]);
                                this.n = 0;
                                ya yaVar2 = this.s;
                                yaVar2.b.decrementAndGet();
                                kgVar = yaVar2.e;
                                k(kgVar);
                            }
                        } else if (this.m != 0 && SystemClock.uptimeMillis() - this.m > this.l) {
                            this.a.getClass();
                            m3.b("dequeueOutputBuffer timeout", new Object[0]);
                            ya yaVar3 = this.s;
                            yaVar3.b.decrementAndGet();
                            kgVar = yaVar3.e;
                            k(kgVar);
                        }
                    }
                    if ((this.f.flags & 4) != 0) {
                        m3 m3Var3 = this.a;
                        Object[] objArr = {Integer.valueOf(this.s.b.get()), Integer.valueOf(this.s.d.size())};
                        m3Var3.getClass();
                        m3.b("end of stream, pending: %d, frames: %d", objArr);
                        this.n = 0;
                        ya yaVar4 = this.s;
                        yaVar4.b.set(0);
                        yaVar4.d.clear();
                        k(yaVar4.e);
                    }
                    return iD;
                } catch (Exception e) {
                    m3 m3Var4 = this.a;
                    Function0 message = new Function0() { // from class: hk0.hg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return kg.g(e);
                        }
                    };
                    m3Var4.getClass();
                    Intrinsics.checkNotNullParameter(message, "message");
                    throw e;
                }
            } catch (Throwable th) {
                this.e.a();
                throw th;
            }
        } catch (Exception e2) {
            String str = "Failed to dequeue output buffer: " + e2.getMessage();
            if (this.f != null) {
                String str2 = ((((((str + ", outputBufferInfo:[") + "offset:" + this.f.offset) + ", size:" + this.f.size) + ", presentationTimeUs:" + this.f.presentationTimeUs) + ", flags:" + this.f.flags) + "]") + ", pendingBuffer:" + this.s.b.get();
                sb = new StringBuilder();
                sb.append(str2);
                sb.append(", pendingFrames:");
                sb.append(this.s.d.size());
            } else {
                sb = new StringBuilder();
                sb.append(str);
                sb.append(", outputBufferInfo:null");
            }
            throw e(il.CODEC_DEQUEUE_OUTPUT_ERROR, sb.toString(), e2);
        }
    }

    public final in e(il ilVar, String str, Exception exc) {
        Object objInvoke;
        String str2;
        if (exc instanceof in) {
            return (in) exc;
        }
        dd ddVar = this.b;
        if (exc == null) {
            str2 = null;
        } else {
            Function0 callable = new Function0() { // from class: hk0.gg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.a.r();
                }
            };
            Intrinsics.checkNotNullParameter(callable, "callable");
            try {
                objInvoke = callable.invoke();
            } catch (Exception unused) {
                Object[] args = new Object[0];
                Intrinsics.checkNotNullParameter(args, "args");
                objInvoke = null;
            }
            str2 = (String) objInvoke;
        }
        return new in(ddVar, str, exc, str2, exc != null ? String.format(Locale.ENGLISH, "codecState=%s, outputMediaFormat=%s", this.r.get(), this.d.a) : null, ilVar);
    }

    public final void h() throws in {
        Object obj = this.r.get();
        ye yeVar = ye.CONFIGURED;
        if (obj == yeVar) {
            this.a.getClass();
            m3.b("The codec is already configured", new Object[0]);
            return;
        }
        try {
            this.a.getClass();
            m3.b("config codec", new Object[0]);
            this.d.c(this.c);
            this.r.set(yeVar);
        } catch (Exception e) {
            in inVarE = e(il.CODEC_CONFIG, e.getMessage(), e);
            this.r.set(ye.ERROR);
            throw inVarE;
        }
    }

    public final void i(int i, int i2, long j, int i3) {
        int iC = c(i);
        if (iC < 0) {
            return;
        }
        this.k = -1;
        this.s.b.incrementAndGet();
        ya yaVar = this.s;
        if (j > 0) {
            yaVar.d.add(Long.valueOf(j));
        } else {
            yaVar.getClass();
        }
        try {
            try {
                li liVar = this.e;
                if (liVar.a) {
                    liVar.d.set(Long.valueOf(SystemClock.uptimeMillis()));
                }
                this.c.e(iC, i2, j, i3);
                this.e.a();
                this.m = SystemClock.uptimeMillis();
                this.o.set(true);
            } catch (Exception e) {
                throw e(il.CODEC_QUEUE_INPUT_BUFFER, e.getMessage(), e);
            }
        } catch (Throwable th) {
            this.e.a();
            throw th;
        }
    }

    public final void j(Bundle bundle) {
        if (this.r.get() == ye.RELEASED) {
            m3 m3Var = this.a;
            Function0 message = new Function0() { // from class: hk0.fg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return kg.s();
                }
            };
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            return;
        }
        try {
            this.a.getClass();
            m3.b("touching codec at setParameters", new Object[0]);
            this.c.a(bundle);
        } catch (Exception e) {
            throw e(il.CODEC_OTHER_OPERATIONS, e.getMessage(), e);
        }
    }

    public final boolean l(boolean z) {
        if (z) {
            return this.q != zb.CLEARED;
        }
        if (this.q != zb.OUTPUT_EOS_RECEIVED) {
            return false;
        }
        if (this.s.a.get() > 0) {
            m3 m3Var = this.a;
            Object[] objArr = {Integer.valueOf(this.s.a.get())};
            m3Var.getClass();
            m3.b("draining: pending output frames %d", objArr);
            return true;
        }
        try {
            n();
            this.q = zb.CLEARED;
            this.a.getClass();
            m3.b("draining: codec flushed, transition completed", new Object[0]);
            return false;
        } catch (in unused) {
            m3 m3Var2 = this.a;
            Function0 message = new Function0() { // from class: hk0.ig
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return kg.q();
                }
            };
            m3Var2.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            return true;
        }
    }

    public final void n() throws in {
        AtomicReference atomicReference;
        ye yeVar;
        this.a.getClass();
        m3.b("flush", new Object[0]);
        if (!this.o.getAndSet(false)) {
            this.r.set(ye.STARTED);
            return;
        }
        this.a.getClass();
        m3.b("touching codec at flush", new Object[0]);
        try {
            this.c.g();
            ya yaVar = this.s;
            yaVar.b.set(0);
            yaVar.a.set(0);
            yaVar.d.clear();
            this.t.open();
            this.f = new MediaCodec.BufferInfo();
            this.n = 0;
            this.m = 0L;
            this.k = -1;
            this.q = zb.CLEARED;
            ce ceVar = this.g;
            ce ceVar2 = ce.ASYNC;
            if (ceVar == ceVar2) {
                this.j.addAndGet(100);
            }
            if (this.g == ceVar2) {
                atomicReference = this.r;
                yeVar = ye.IDLE;
            } else {
                atomicReference = this.r;
                yeVar = ye.STARTED;
            }
            atomicReference.set(yeVar);
            this.a.getClass();
            m3.b("flush done", new Object[0]);
        } catch (Exception e) {
            in inVarE = e(il.CODEC_FLUSH, e.getMessage(), e);
            this.r.set(ye.ERROR);
            throw inVarE;
        }
    }

    public final MediaFormat o() {
        return this.d.a;
    }

    public final void p(int i) {
        final int iC = c(i);
        if (iC < 0) {
            return;
        }
        final boolean z = false;
        try {
            try {
                li liVar = this.e;
                if (liVar.a) {
                    liVar.d.set(Long.valueOf(SystemClock.uptimeMillis()));
                }
                this.c.b(iC);
            } catch (Exception e) {
                m3 m3Var = this.a;
                Function0 message = new Function0() { // from class: hk0.eg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return String.format(Locale.ENGLISH, "Error releasing output buffer, index=%d, render=%b, message=%s", Integer.valueOf(iC), Boolean.valueOf(z), e.toString());
                    }
                };
                m3Var.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
            }
            this.e.a();
            this.s.a();
            l(false);
        } catch (Throwable th) {
            this.e.a();
            this.s.a();
            throw th;
        }
    }

    public final void t() {
        try {
            this.a.getClass();
            m3.b("releasing codec", new Object[0]);
            this.c.a();
            ya yaVar = this.s;
            yaVar.b.set(0);
            yaVar.a.set(0);
            yaVar.d.clear();
            this.t.open();
            this.n = 0;
            this.m = 0L;
            this.k = -1;
            if (this.g == ce.ASYNC) {
                this.j.addAndGet(100);
            }
            this.r.set(ye.RELEASED);
        } catch (Exception unused) {
            this.a.getClass();
            m3.c("error while releasing codec", new Object[0]);
            this.r.set(ye.ERROR);
        }
    }

    public final void u() throws in {
        Object obj = this.r.get();
        ye yeVar = ye.STARTED;
        if (obj == yeVar) {
            this.a.getClass();
            m3.b("The codec is already started", new Object[0]);
            return;
        }
        try {
            this.a.getClass();
            m3.b("start codec", new Object[0]);
            v();
            this.f = new MediaCodec.BufferInfo();
            this.q = zb.CLEARED;
            this.a.getClass();
            m3.b("start codec done", new Object[0]);
            this.r.set(yeVar);
        } catch (Exception e) {
            in inVarE = e(il.CODEC_START, e.getMessage(), e);
            this.r.set(ye.ERROR);
            throw inVarE;
        }
    }

    public final void v() {
        try {
            this.c.c();
        } catch (IllegalStateException e) {
            if (!(e instanceof MediaCodec.CodecException)) {
                throw new IllegalStateException("Catch IllegalStateException above Lollipop", e);
            }
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) e;
            m3 m3Var = this.a;
            Object[] objArr = {codecException.getDiagnosticInfo()};
            m3Var.getClass();
            m3.b("Catch codec exception on starting codec: %s", objArr);
            if (codecException.isRecoverable()) {
                this.a.getClass();
                m3.b("Recoverable codec exception, retry to start", new Object[0]);
                this.c.b();
                this.d.c(this.c);
                this.c.c();
                return;
            }
            if (codecException.isTransient()) {
                throw new IllegalStateException("Transient codec exception, diagnostic info: " + codecException.getDiagnosticInfo(), e);
            }
            throw new IllegalStateException("Unexpected codec exception, diagnostic info: " + codecException.getDiagnosticInfo(), e);
        }
    }

    public final void w() throws in {
        Object obj = this.r.get();
        ye yeVar = ye.STOPPED;
        if (obj == yeVar) {
            this.a.getClass();
            m3.b("The codec is already stopped", new Object[0]);
            return;
        }
        try {
            this.a.getClass();
            m3.b("Stopping codec", new Object[0]);
            this.c.b();
            this.r.set(yeVar);
            if (this.g == ce.ASYNC) {
                this.j.addAndGet(100);
            }
            this.a.getClass();
            m3.b("Stopping codec done", new Object[0]);
        } catch (Exception e) {
            this.a.getClass();
            m3.b("error while stopping codec", new Object[0]);
            in inVarE = e(il.CODEC_STOP_ERROR, e.getMessage(), e);
            this.r.set(ye.ERROR);
            throw inVarE;
        }
    }
}
