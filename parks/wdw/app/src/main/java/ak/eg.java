package ak;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class eg extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ ab l;
    public final /* synthetic */ com.contentsquare.android.internal.features.sessionreplay.a.b p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(ab abVar, com.contentsquare.android.internal.features.sessionreplay.a.b bVar) {
        super(1);
        this.l = abVar;
        this.p = bVar;
    }

    public final Object invoke(Object obj) {
        o4 o4Var = null;
        if (((Boolean) obj).booleanValue()) {
            o4 o4Var2 = this.l.a;
            if (o4Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                o4Var = o4Var2;
            }
            com.contentsquare.android.internal.features.sessionreplay.a aVar = o4Var.h;
            com.contentsquare.android.internal.features.sessionreplay.a.b bVar = this.p;
            synchronized (aVar) {
                aVar.d.add(bVar);
            }
        } else {
            o4 o4Var3 = this.l.a;
            if (o4Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                o4Var = o4Var3;
            }
            o4Var.h.a(this.p);
        }
        return Unit.INSTANCE;
    }
}
