package hk0;

import android.media.audiofx.NoiseSuppressor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xb extends Lambda implements Function0 {
    public final /* synthetic */ zn l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(zn znVar) {
        super(0);
        this.l = znVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        m3 m3Var = this.l.d;
        wa message = wa.l;
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        bg bgVar = this.l.f;
        if (bgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
            bgVar = null;
        }
        bgVar.a();
        NoiseSuppressor noiseSuppressor = this.l.h;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
        }
        return Unit.INSTANCE;
    }
}
