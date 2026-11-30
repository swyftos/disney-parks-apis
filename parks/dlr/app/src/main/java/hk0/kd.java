package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kd extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(o7 o7Var) {
        super(0);
        this.l = o7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb = new StringBuilder("createAsyncVideoEncoder. isEarlyInit:");
        nc ncVar = this.l.n;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        sb.append(ncVar.j);
        sb.append(" inputPersistentSurface:null");
        return sb.toString();
    }
}
