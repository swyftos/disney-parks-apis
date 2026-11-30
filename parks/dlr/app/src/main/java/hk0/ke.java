package hk0;

import android.media.MediaFormat;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ke extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(o7 o7Var) {
        super(0);
        this.l = o7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        MediaFormat mediaFormat;
        MediaFormat mediaFormatP;
        o7 o7Var = this.l;
        w3 w3Var = o7Var.x;
        Object obj = null;
        if (w3Var != null) {
            ti tiVar = o7Var.K;
            if (!w3Var.c.isEmpty()) {
                ArrayList arrayList = w3Var.c;
                ie ieVar = ((u2) arrayList.get(arrayList.size() - 1)).a;
            }
            tiVar.getClass();
            w3 w3Var2 = o7Var.x;
            if (w3Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muxer");
                w3Var2 = null;
            }
            if (w3Var2.w()) {
                w3 w3Var3 = o7Var.x;
                if (w3Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("muxer");
                    w3Var3 = null;
                }
                synchronized (w3Var3) {
                    w3Var3.w();
                    mediaFormat = w3Var3.j;
                }
            } else {
                nc ncVar = o7Var.n;
                if (ncVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    ncVar = null;
                }
                mediaFormat = ncVar.a.b;
            }
            tiVar.k = mediaFormat;
            w3 w3Var4 = o7Var.x;
            if (w3Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muxer");
                w3Var4 = null;
            }
            if (w3Var4.v()) {
                w3 w3Var5 = o7Var.x;
                if (w3Var5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("muxer");
                    w3Var5 = null;
                }
                mediaFormatP = w3Var5.p();
            } else {
                nc ncVar2 = o7Var.n;
                if (ncVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    ncVar2 = null;
                }
                go goVar = ncVar2.b;
                mediaFormatP = goVar != null ? goVar.b : null;
            }
            tiVar.l = mediaFormatP;
        } else {
            ti tiVar2 = o7Var.K;
            nc ncVar3 = o7Var.n;
            if (ncVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar3 = null;
            }
            tiVar2.k = ncVar3.a.b;
            o7 o7Var2 = this.l;
            ti tiVar3 = o7Var2.K;
            nc ncVar4 = o7Var2.n;
            if (ncVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar4 = null;
            }
            go goVar2 = ncVar4.b;
            tiVar3.l = goVar2 != null ? goVar2.b : null;
        }
        o7 o7Var3 = this.l;
        Pair[] pairArr = {TuplesKt.to("Muxer", new s6(o7Var3)), TuplesKt.to("AsyncVideoComponent", new m8(this.l)), TuplesKt.to("AsyncAudioComponent", new m9(this.l)), TuplesKt.to("VideoEncoder", new ka(this.l)), TuplesKt.to("AudioEncoder", new jb(this.l)), TuplesKt.to("AudioRecorder", new ic(this.l)), TuplesKt.to("NoiseSuppressor", new ld(this.l))};
        o7Var3.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 7; i++) {
            Pair pair = pairArr[i];
            String str = (String) pair.component1();
            Function0 function0 = (Function0) pair.component2();
            yh.a.c("MediaRecorderImpl#release" + str);
            try {
                m3 m3Var = o7Var3.e;
                gf message = new gf(str);
                m3Var.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
                function0.invoke();
            } catch (Exception throwable) {
                m3 m3Var2 = o7Var3.e;
                tg message2 = new tg(str);
                m3Var2.getClass();
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(message2, "message");
                arrayList2.add(throwable);
            }
            Unit unit = Unit.INSTANCE;
        }
        try {
            o7 o7Var4 = this.l;
            ti tiVar4 = o7Var4.K;
            wc wcVar = o7Var4.A;
            if (wcVar != null) {
                tiVar4.i = wcVar.a();
            }
            sj sjVar = o7Var4.C;
            if (sjVar != null) {
                tiVar4.i = sjVar.h();
                tiVar4.h = sjVar.s;
            }
            dg dgVar = o7Var4.v;
            if (dgVar != null) {
                tiVar4.f = dgVar.c(yb.AUDIO_RECORDER_START_DELAY);
                tiVar4.g = dgVar.c(yb.RECORDING_DURATION);
                ti tiVar5 = o7Var4.K;
                cj cjVar = dgVar.f;
                if (cjVar != null) {
                    w3 w3Var6 = o7Var4.x;
                    if (w3Var6 != null) {
                        w3Var6.t();
                        long j = 1000;
                        cjVar.i = w3Var6.s / j;
                        w3 w3Var7 = o7Var4.x;
                        if (w3Var7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("muxer");
                            w3Var7 = null;
                        }
                        w3Var7.t();
                        cjVar.j = w3Var7.r / j;
                    }
                } else {
                    cjVar = null;
                }
                tiVar5.j = cjVar;
            }
            this.l.I.b();
            this.l.w.b();
            s9 s9Var = this.l.j;
            if (s9Var != null) {
                s9Var.d();
            }
            s9 s9Var2 = this.l.k;
            if (s9Var2 != null) {
                s9Var2.d();
            }
            s9 s9Var3 = this.l.m;
            if (s9Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                s9Var3 = null;
            }
            s9Var3.d();
            d4 d4Var = this.l.L;
            if (d4Var != null) {
                d4Var.a();
            }
            o7 o7Var5 = this.l;
            m3 m3Var3 = o7Var5.e;
            u5 message3 = new u5(o7Var5);
            m3Var3.getClass();
            Intrinsics.checkNotNullParameter(message3, "message");
            ma maVar = this.l.p;
            if (maVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
                maVar = null;
            }
            ti recordingMetrics = this.l.K;
            maVar.getClass();
            Intrinsics.checkNotNullParameter(recordingMetrics, "recordingMetrics");
            Objects.toString(recordingMetrics);
            Object[] args = new Object[0];
            Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
            Intrinsics.checkNotNullParameter(args, "args");
            for (Object obj2 : arrayList2) {
                if (((Exception) obj2) instanceof ip) {
                    obj = obj2;
                    break;
                }
            }
            Exception exc = (Exception) obj;
            if (exc == null) {
                return Unit.INSTANCE;
            }
            throw exc;
        } catch (Throwable th) {
            ma maVar2 = this.l.p;
            if (maVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordingCallback");
                maVar2 = null;
            }
            ti recordingMetrics2 = this.l.K;
            maVar2.getClass();
            Intrinsics.checkNotNullParameter(recordingMetrics2, "recordingMetrics");
            Objects.toString(recordingMetrics2);
            Object[] args2 = new Object[0];
            Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
            Intrinsics.checkNotNullParameter(args2, "args");
            for (Object obj3 : arrayList2) {
                if (((Exception) obj3) instanceof ip) {
                    obj = obj3;
                    break;
                }
            }
            Exception exc2 = (Exception) obj;
            if (exc2 != null) {
                throw exc2;
            }
            throw th;
        }
    }
}
