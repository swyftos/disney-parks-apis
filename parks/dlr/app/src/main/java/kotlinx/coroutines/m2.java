package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0012¨\u0006\u0015"}, d2 = {"", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "Lbn0/e0;", "a", "Lbn0/e0;", "COMPLETING_ALREADY", "b", "COMPLETING_WAITING_CHILDREN", "c", "COMPLETING_RETRY", "d", "TOO_LATE_TO_CANCEL", "e", "SEALED", "Lkotlinx/coroutines/l1;", "f", "Lkotlinx/coroutines/l1;", "EMPTY_NEW", "EMPTY_ACTIVE", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class m2 {

    @NotNull
    private static final bn0.e0 a = new bn0.e0("COMPLETING_ALREADY");

    @JvmField
    @NotNull
    public static final bn0.e0 b = new bn0.e0("COMPLETING_WAITING_CHILDREN");

    @NotNull
    private static final bn0.e0 c = new bn0.e0("COMPLETING_RETRY");

    @NotNull
    private static final bn0.e0 d = new bn0.e0("TOO_LATE_TO_CANCEL");

    @NotNull
    private static final bn0.e0 e = new bn0.e0("SEALED");

    @NotNull
    private static final l1 f = new l1(false);

    @NotNull
    private static final l1 g = new l1(true);

    @Nullable
    public static final Object g(@Nullable Object obj) {
        return obj instanceof z1 ? new a2((z1) obj) : obj;
    }

    @Nullable
    public static final Object h(@Nullable Object obj) {
        z1 z1Var;
        a2 a2Var = obj instanceof a2 ? (a2) obj : null;
        return (a2Var == null || (z1Var = a2Var.state) == null) ? obj : z1Var;
    }
}
