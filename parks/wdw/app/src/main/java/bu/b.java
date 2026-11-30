package bu;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lbu/i;", "connectionState", "Lbu/a;", "a", "(Lbu/i;)Lbu/a;", "Lbu/j;", "reason", "Lbu/a$b$a;", "b", "(Lbu/j;)Lbu/a$b$a;", "hawkeye-headless-ble_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final a a(@NotNull i iVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(iVar, "connectionState");
        if (iVar instanceof i.Connected) {
            return a.C0002a.INSTANCE;
        }
        if (iVar instanceof i.Disconnected) {
            return new a.Disconnected(b(((i.Disconnected) iVar).getReason()));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final a.Disconnected.AbstractC0003a b(j jVar) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(jVar, j.b.INSTANCE)) {
            return a.Disconnected.AbstractC0003a.C0004a.INSTANCE;
        }
        if (Intrinsics.areEqual(jVar, j.c.INSTANCE)) {
            return a.Disconnected.AbstractC0003a.C0005b.INSTANCE;
        }
        if (Intrinsics.areEqual(jVar, j.d.INSTANCE)) {
            return a.Disconnected.AbstractC0003a.c.INSTANCE;
        }
        if (Intrinsics.areEqual(jVar, j.e.INSTANCE)) {
            return a.Disconnected.AbstractC0003a.d.INSTANCE;
        }
        if (Intrinsics.areEqual(jVar, j.a.INSTANCE)) {
            return new a.Disconnected.AbstractC0003a.Unknown(15);
        }
        if (jVar instanceof j.Unknown) {
            return new a.Disconnected.AbstractC0003a.Unknown(((j.Unknown) jVar).getStatus());
        }
        if (jVar == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
