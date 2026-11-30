package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class eg extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ ab a;
    public final /* synthetic */ com.contentsquare.android.internal.features.sessionreplay.a.b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(ab abVar, com.contentsquare.android.internal.features.sessionreplay.a.b bVar) {
        super(1);
        this.a = abVar;
        this.b = bVar;
    }

    public final Object invoke(Object obj) {
        o4 o4Var = null;
        if (((Boolean) obj).booleanValue()) {
            o4 o4Var2 = this.a.a;
            if (o4Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                o4Var = o4Var2;
            }
            com.contentsquare.android.internal.features.sessionreplay.a aVar = o4Var.h;
            com.contentsquare.android.internal.features.sessionreplay.a.b bVar = this.b;
            synchronized (aVar) {
                aVar.d.add(bVar);
            }
        } else {
            o4 o4Var3 = this.a.a;
            if (o4Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                o4Var = o4Var3;
            }
            o4Var.h.a(this.b);
        }
        return Unit.INSTANCE;
    }
}
