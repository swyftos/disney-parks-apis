package hk0;

import android.media.MediaFormat;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x8 extends en implements zd {
    public final m3 t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(jf mediaTransaction, go encoderConfiguration) {
        super(mediaTransaction.a("Audio"), encoderConfiguration, true, false);
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        Intrinsics.checkNotNullParameter(encoderConfiguration, "encoderConfiguration");
        this.u = -1;
        this.t = new m3("AudioEncoder", mediaTransaction);
    }

    @Override // hk0.uk
    public final String a() {
        return "AudioEncoder";
    }

    @Override // hk0.en
    public final q6 e(MediaFormat format) throws y3 {
        MediaFormat mediaFormat;
        Intrinsics.checkNotNullParameter(format, "format");
        if (!((w3) this.e).v()) {
            return ((w3) this.e).f(format);
        }
        w3 w3Var = (w3) this.e;
        synchronized (w3Var) {
            w3Var.v();
            mediaFormat = w3Var.i;
        }
        String[] strArr = q1.a;
        Intrinsics.checkNotNullParameter(format, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat, "mediaFormat");
        if (!q1.c(format, mediaFormat, q1.a, p2.STRING) ? false : q1.c(format, mediaFormat, q1.c, p2.INTEGER)) {
            return q6.AUDIO;
        }
        String str = "addOrRetrieveMuxerTrack with different formats: " + format + ", " + ((w3) this.e).p();
        m3 m3Var = this.t;
        x7 message = new x7(str);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        throw new y3("AudioEncoder " + str, null, null, 6);
    }

    public final int i(byte[] data, int i, int i2, long j, int i3) throws in {
        Intrinsics.checkNotNullParameter(data, "data");
        com.google.common.base.s.y(this.u >= 0);
        kg kgVar = this.f;
        int i4 = this.u;
        kgVar.getClass();
        try {
            int iC = kgVar.c(i4);
            ByteBuffer byteBufferC = iC < 0 ? null : kgVar.c.c(iC);
            if (byteBufferC != null) {
                i2 = Math.min(i2, byteBufferC.capacity());
                byteBufferC.position(0);
                byteBufferC.put(data, i, i2);
                this.f.i(this.u, i2, j, i3);
            }
            this.u = -1;
            return i2;
        } catch (Exception e) {
            throw kgVar.e(il.CODEC_GET_INPUT_BUFFER, e.getMessage(), e);
        }
    }

    public final boolean j() {
        int i;
        if (((ye) this.f.r.get()) != ye.STARTED) {
            return false;
        }
        if (this.u < 0) {
            kg kgVar = this.f;
            m3 m3Var = kgVar.a;
            int i2 = kgVar.h;
            kgVar.h = i2 + 1;
            Object[] args = {Integer.valueOf(i2)};
            m3Var.getClass();
            Intrinsics.checkNotNullParameter("calling dequeueInputBuffer for the: %d time", "message");
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                if (kgVar.l(true)) {
                    i = -1;
                } else {
                    try {
                        li liVar = kgVar.e;
                        if (liVar.a) {
                            liVar.d.set(Long.valueOf(SystemClock.uptimeMillis()));
                        }
                        kgVar.k = kgVar.c.a(kgVar.p);
                        kgVar.e.a();
                        m3 m3Var2 = kgVar.a;
                        Object[] args2 = {Integer.valueOf(kgVar.k)};
                        m3Var2.getClass();
                        Intrinsics.checkNotNullParameter("Done calling dequeueInputBuffer with ret of %d", "message");
                        Intrinsics.checkNotNullParameter(args2, "args");
                        i = kgVar.k;
                    } catch (Exception e) {
                        throw kgVar.e(il.CODEC_DEQUEUE_INPUT_ERROR, e.getMessage(), e);
                    }
                }
                this.u = i;
                if (i < 0) {
                    return false;
                }
            } catch (Throwable th) {
                kgVar.e.a();
                throw th;
            }
        }
        return true;
    }

    public final void k() {
        yh.a.d("AudioEncoder#config");
        this.d.getClass();
        m3.b("config encoder", new Object[0]);
        this.f.h();
        Unit unit = Unit.INSTANCE;
    }

    public final void l() {
        yh.a.d("AudioEncoder#start");
        this.d.getClass();
        m3.b("start encoder", new Object[0]);
        this.f.u();
        Unit unit = Unit.INSTANCE;
    }
}
