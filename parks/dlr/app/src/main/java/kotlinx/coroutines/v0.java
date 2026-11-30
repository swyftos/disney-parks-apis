package kotlinx.coroutines;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\" \u0010\n\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0007\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0004\u0010\u0002¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/y0;", "b", "()Lkotlinx/coroutines/y0;", "", "a", "Z", "defaultMainDelayOptIn", "Lkotlinx/coroutines/y0;", "getDefaultDelay$annotations", "()V", "DefaultDelay", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class v0 {
    private static final boolean a = bn0.f0.f("kotlinx.coroutines.main.delay", false);

    @NotNull
    private static final y0 b = b();

    @NotNull
    public static final y0 a() {
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final y0 b() {
        if (!a) {
            return u0.l;
        }
        p2 p2VarC = g1.c();
        return (bn0.u.c(p2VarC) || !(p2VarC instanceof y0)) ? u0.l : (y0) p2VarC;
    }
}
