package hk0;

import android.media.MediaCodec;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l2 extends Lambda implements Function0 {
    public final /* synthetic */ ag l;
    public final /* synthetic */ g9 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(ag agVar, g9 g9Var) {
        super(0);
        this.l = agVar;
        this.p = g9Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:50:0x011f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws in, yf {
        g9 g9Var;
        ag agVar = this.l;
        if (agVar instanceof yd) {
            el elVar = (el) ((yd) agVar).a;
            kg kgVar = elVar.a;
            int i = elVar.b;
            MediaCodec.BufferInfo bufferInfo = elVar.c;
            kgVar.getClass();
            try {
                int iC = kgVar.c(i);
                ByteBuffer buffer = iC < 0 ? null : kgVar.c.a(iC);
                if (buffer != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (bufferInfo.size != 0) {
                        k8 k8Var = (k8) this.p.f.getValue();
                        q6 track = this.p.c;
                        MediaCodec.BufferInfo info = elVar.c;
                        Intrinsics.checkNotNullParameter(track, "track");
                        Intrinsics.checkNotNullParameter(buffer, "buffer");
                        Intrinsics.checkNotNullParameter(info, "info");
                        w3 w3Var = (w3) k8Var;
                        w3Var.getClass();
                        if (!w3Var.m.block(10000L)) {
                            throw new yf("The write condition is not opened while trying to write sample data to track: " + track + ", details: " + w3Var.s());
                        }
                        synchronized (w3Var) {
                            try {
                                s5 s5Var = w3Var.g;
                                if (s5Var != s5.STARTED) {
                                    w3Var.a.getClass();
                                    m3.b("Muxer not in started state during writing %s", s5Var);
                                } else if ((info.flags & 2) != 0) {
                                    w3Var.l(track, buffer, info);
                                } else {
                                    w3Var.k(track, info);
                                    w3Var.o(track, buffer, info);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    g9 g9Var2 = this.p;
                    if (g9Var2.e) {
                        ((df) g9Var2.n.getValue()).a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }
                    kgVar.p(i);
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                throw kgVar.e(il.CODEC_GET_OUTPUT_BUFFER, e.getMessage(), e);
            }
        }
        if (agVar instanceof ue) {
            g9 g9Var3 = this.p;
            q6 q6Var = g9Var3.c;
            q6 q6Var2 = q6.VIDEO;
            if (q6Var != q6Var2 || ((w3) ((k8) g9Var3.b.get())).w()) {
                g9 g9Var4 = this.p;
                if (g9Var4.c == q6.AUDIO && !((w3) ((k8) g9Var4.b.get())).v()) {
                    ((w3) ((k8) this.p.f.getValue())).f(((ue) this.l).a);
                    g9Var = this.p;
                    if (g9Var.c == q6Var2) {
                        g9Var.g = true;
                    } else {
                        g9Var.h = true;
                    }
                }
            } else {
                ((w3) ((k8) this.p.f.getValue())).f(((ue) this.l).a);
                g9Var = this.p;
                if (g9Var.c == q6Var2) {
                    g9Var.g = true;
                } else {
                    g9Var.h = true;
                }
            }
        }
        g9 g9Var5 = this.p;
        g9Var5.j++;
        g9Var5.l.e(this.l);
        return Unit.INSTANCE;
    }
}
