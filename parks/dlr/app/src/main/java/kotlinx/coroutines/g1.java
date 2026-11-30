package kotlinx.coroutines;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR\u001a\u0010\u0012\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000b\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0005\u0010\b¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/g1;", "", "<init>", "()V", "Lkotlinx/coroutines/l0;", "b", "Lkotlinx/coroutines/l0;", "a", "()Lkotlinx/coroutines/l0;", "getDefault$annotations", "Default", "c", "d", "getUnconfined$annotations", "Unconfined", "Lkotlinx/coroutines/p2;", "()Lkotlinx/coroutines/p2;", "getMain$annotations", "Main", "getIO$annotations", "IO", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g1 {

    @NotNull
    public static final g1 a = new g1();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final l0 Default = en0.c.l;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final l0 Unconfined = n3.f;

    private g1() {
    }

    @NotNull
    public static final l0 a() {
        return Default;
    }

    @NotNull
    public static final l0 b() {
        return en0.b.g;
    }

    @NotNull
    public static final p2 c() {
        return bn0.t.dispatcher;
    }

    @NotNull
    public static final l0 d() {
        return Unconfined;
    }
}
