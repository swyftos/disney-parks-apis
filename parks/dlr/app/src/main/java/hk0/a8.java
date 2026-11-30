package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a8 {
    public final e0 a;
    public final hj b;
    public final s9 c;
    public final va d;
    public final ym e;
    public final ei f;
    public final m3 g;
    public final ap h;
    public boolean i;

    public a8(e0 source, hj encoder, s9 scheduler, va vaVar, ym audioConfig, jf mediaTransaction) {
        hh audioSourceAmplitudeTracker = hh.a;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        Intrinsics.checkNotNullParameter(audioConfig, "audioConfig");
        Intrinsics.checkNotNullParameter(audioSourceAmplitudeTracker, "audioSourceAmplitudeTracker");
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        this.a = source;
        this.b = encoder;
        this.c = scheduler;
        this.d = vaVar;
        this.e = audioConfig;
        this.f = audioSourceAmplitudeTracker;
        this.g = new m3("AudioRecordingSourceToEncoderBridge", mediaTransaction);
        this.h = new ap();
        this.i = true;
    }

    public static final void b(a8 this$0) throws InterruptedException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ap apVar = this$0.h;
        apVar.b.acquire();
        bk bkVar = (bk) apVar.a.remove();
        bkVar.a.i(bkVar.b, 0, 0L, 4);
    }

    public final de a() {
        eo eoVarM = ((zn) this.a).n.j(this.c).b(new m4(this)).m(new p5() { // from class: hk0.z7
            @Override // hk0.p5
            public final void run() throws InterruptedException {
                a8.b(this.a);
            }
        });
        vp vpVar = (vp) this.b.h.getValue();
        Intrinsics.checkNotNullExpressionValue(vpVar, "encoder.onInputReadyObservable");
        Intrinsics.checkNotNullParameter(vpVar, "<this>");
        vh vhVarM = vpVar.h().m();
        Intrinsics.checkNotNullExpressionValue(vhVarM, "this\n        .filter { i…     it.element\n        }");
        de deVarF = eoVarM.f(vhVarM.i(new h6(this)));
        Intrinsics.checkNotNullExpressionValue(deVarF, "fun run(): Completable {…    }\n            )\n    }");
        return deVarF;
    }
}
