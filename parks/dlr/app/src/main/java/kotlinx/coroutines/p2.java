package kotlinx.coroutines;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/p2;", "Lkotlinx/coroutines/l0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "limitedParallelism", "(ILjava/lang/String;)Lkotlinx/coroutines/l0;", "toStringInternalImpl", "getImmediate", "()Lkotlinx/coroutines/p2;", "immediate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class p2 extends l0 {
    @NotNull
    public abstract p2 getImmediate();

    @Override // kotlinx.coroutines.l0
    @NotNull
    public l0 limitedParallelism(int parallelism, @Nullable String name) {
        bn0.m.a(parallelism);
        return bn0.m.b(this, name);
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    public String toString() {
        String stringInternalImpl = toStringInternalImpl();
        if (stringInternalImpl != null) {
            return stringInternalImpl;
        }
        return Continuation.a(this) + '@' + Continuation.b(this);
    }

    @Nullable
    protected final String toStringInternalImpl() {
        p2 immediate;
        p2 p2VarC = g1.c();
        if (this == p2VarC) {
            return "Dispatchers.Main";
        }
        try {
            immediate = p2VarC.getImmediate();
        } catch (UnsupportedOperationException unused) {
            immediate = null;
        }
        if (this == immediate) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
