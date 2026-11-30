package hk0;

import android.media.AudioTimestamp;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zj extends Lambda implements Function0 {
    public final /* synthetic */ zn l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj(zn znVar) {
        super(0);
        this.l = znVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        zn znVar = this.l;
        m3 m3Var = znVar.d;
        bj message = new bj(znVar);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        zn znVar2 = this.l;
        if (znVar2.j == 0) {
            znVar2.d(0);
        }
        bg bgVar = this.l.f;
        ym ymVar = null;
        if (bgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
            bgVar = null;
        }
        bgVar.b();
        AudioTimestamp audioTimestamp = new AudioTimestamp();
        bg bgVar2 = this.l.f;
        if (bgVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
            bgVar2 = null;
        }
        if (bgVar2.e(audioTimestamp) == 0) {
            this.l.a.f.f = TimeUnit.NANOSECONDS.toMillis(audioTimestamp.nanoTime);
            zn znVar3 = this.l;
            dg dgVar = znVar3.a;
            ym ymVar2 = znVar3.g;
            if (ymVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioConfig");
            } else {
                ymVar = ymVar2;
            }
            dgVar.getClass();
            this.l.a.f.e = dg.a(audioTimestamp, ymVar);
        }
        dg dgVar2 = this.l.a;
        dgVar2.f(xa.STOPPED, dgVar2.g());
        this.l.n.onComplete();
        return Unit.INSTANCE;
    }
}
