package hk0;

import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class di extends Lambda implements Function0 {
    public final /* synthetic */ zn l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di(zn znVar) {
        super(0);
        this.l = znVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws y3 {
        zn znVar = this.l;
        if (!znVar.k) {
            m3 m3Var = znVar.d;
            gh message = gh.l;
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            zn znVar2 = this.l;
            znVar2.k = true;
            dg dgVar = znVar2.a;
            dgVar.f(xa.SIGNAL_TO_START, dgVar.g());
            zn znVar3 = this.l;
            cj cjVar = znVar3.a.f;
            ((ob) znVar3.b).getClass();
            cjVar.b = SystemClock.elapsedRealtime();
            bg bgVar = this.l.f;
            if (bgVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioRecorder");
                bgVar = null;
            }
            bgVar.e();
            dg dgVar2 = this.l.a;
            dgVar2.f(xa.STARTED, dgVar2.g());
        }
        zn.f(this.l);
        return Unit.INSTANCE;
    }
}
