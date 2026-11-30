package yo0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lyo0/g;", "other", "Lyo0/d$c;", "unit", "", "a", "(Lyo0/g;Lyo0/g;Lyo0/d$c;)J", "kotlinx-datetime"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class i {
    public static final long a(@NotNull g gVar, @NotNull g gVar2, @NotNull d.c cVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(gVar2, "other");
        Intrinsics.checkNotNullParameter(cVar, "unit");
        try {
            return m.a(gVar2.c() - gVar.c(), 1000000000L, gVar2.d() - gVar.d(), cVar.getNanoseconds());
        } catch (ArithmeticException unused) {
            return gVar.compareTo(gVar2) < 0 ? Long.MAX_VALUE : Long.MIN_VALUE;
        }
    }
}
