package ym0;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.q3;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: ym0.z, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lym0/z;", "", "Lkotlinx/coroutines/q3;", "waiter", "<init>", "(Lkotlinx/coroutines/q3;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlinx/coroutines/q3;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WaiterEB {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final q3 waiter;

    public WaiterEB(@NotNull q3 q3Var) {
        this.waiter = q3Var;
    }

    @NotNull
    public String toString() {
        return "WaiterEB(" + this.waiter + ')';
    }
}
