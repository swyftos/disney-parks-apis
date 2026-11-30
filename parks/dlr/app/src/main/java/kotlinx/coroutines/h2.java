package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.PublishedApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\t¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/h2;", "Lkotlinx/coroutines/l2;", "Lkotlinx/coroutines/a0;", "Lkotlinx/coroutines/f2;", "parent", "<init>", "(Lkotlinx/coroutines/f2;)V", "", "Q0", "()Z", "", "exception", "a", "(Ljava/lang/Throwable;)Z", "c", "Z", "handlesException", "c0", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@PublishedApi
public class h2 extends l2 implements a0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean handlesException;

    public h2(@Nullable f2 f2Var) {
        super(true);
        k0(f2Var);
        this.handlesException = Q0();
    }

    private final boolean Q0() {
        l2 l2VarT;
        u uVarE0 = e0();
        v vVar = uVarE0 instanceof v ? (v) uVarE0 : null;
        if (vVar != null && (l2VarT = vVar.t()) != null) {
            while (!l2VarT.getHandlesException()) {
                u uVarE1 = l2VarT.e0();
                v vVar2 = uVarE1 instanceof v ? (v) uVarE1 : null;
                if (vVar2 == null || (l2VarT = vVar2.t()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.l2
    /* JADX INFO: renamed from: Z, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // kotlinx.coroutines.a0
    public boolean a(@NotNull Throwable exception) {
        return q0(new c0(exception, false, 2, null));
    }

    @Override // kotlinx.coroutines.l2
    public boolean c0() {
        return true;
    }
}
