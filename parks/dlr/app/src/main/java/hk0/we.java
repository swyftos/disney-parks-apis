package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class we extends Lambda implements Function0 {
    public final /* synthetic */ zn l;
    public final /* synthetic */ ym p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(zn znVar, ym ymVar) {
        super(0);
        this.l = znVar;
        this.p = ymVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws to {
        zn znVar = this.l;
        ym ymVar = this.p;
        yh.a.d("AudioRecorderSource#setup");
        m3 m3Var = znVar.d;
        bd message = new bd(ymVar);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        znVar.g = ymVar;
        int iB = zn.b(znVar);
        ymVar.getClass();
        try {
            x2 x2Var = new x2(44100, 16, 2, iB);
            znVar.f = x2Var;
            znVar.a.f.k = iB;
            if (x2Var.d() != 0) {
                return Unit.INSTANCE;
            }
            m3 m3Var2 = znVar.d;
            ae message2 = ae.l;
            m3Var2.getClass();
            Intrinsics.checkNotNullParameter(message2, "message");
            throw new to("AudioRecorder uninitialized, config: " + ymVar, (Throwable) null, rn.AUDIO_RECORDER);
        } catch (Exception e) {
            throw new to("Failed to create AudioRecorder", e, rn.AUDIO_RECORDER);
        }
    }
}
