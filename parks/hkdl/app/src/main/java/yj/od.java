package yj;

import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class od extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ ab a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(ab abVar) {
        super(1);
        this.a = abVar;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.a.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.h(bj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, zBooleanValue);
        if (!zBooleanValue) {
            o4 o4Var2 = this.a.a;
            if (o4Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var2 = null;
            }
            in inVar = o4Var2.g;
            inVar.d = null;
            inVar.c = null;
            inVar.e = 0;
            if (inVar.f.exists()) {
                FilesKt.deleteRecursively(inVar.f);
            }
        }
        return Unit.INSTANCE;
    }
}
