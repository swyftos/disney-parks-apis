package hp0;

import gp0.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\b\u0018\u00010\u0004R\u00020\u00052\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhp0/g;", "Lgp0/f;", "<init>", "()V", "Lgp0/i$a;", "Lgp0/i;", "it", "", "length", "b", "(Lgp0/i$a;I)Lgp0/i$a;", "tokens", "", "Lkotlin/ranges/IntRange;", "rangesToGlue", "Lgp0/f$b;", "a", "(Lgp0/i;Ljava/util/List;)Lgp0/f$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class g implements gp0.f {
    private final i.a b(i.a it, int length) {
        while (it.h() != null) {
            if (Intrinsics.areEqual(it.h(), vo0.e.DOLLAR) && it.f() == length) {
                return it;
            }
            it = it.a();
        }
        return null;
    }

    @Override // gp0.f
    @NotNull
    public gp0.f.b a(@NotNull i tokens, @NotNull List<IntRange> rangesToGlue) {
        i.a aVarB;
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rangesToGlue, "rangesToGlue");
        gp0.f.c cVar = new gp0.f.c();
        gp0.e eVar = new gp0.e();
        i.a bVar = new i.b(tokens, rangesToGlue);
        while (bVar.h() != null) {
            if (!Intrinsics.areEqual(bVar.h(), vo0.e.DOLLAR) || (aVarB = b(bVar.a(), bVar.f())) == null) {
                eVar.b(bVar.getIndex());
                bVar = bVar.a();
            } else {
                if (bVar.f() == 1) {
                    cVar.d(new gp0.f.Node(new IntRange(bVar.getIndex(), aVarB.getIndex() + 1), vo0.b.INLINE_MATH));
                } else {
                    cVar.d(new gp0.f.Node(new IntRange(bVar.getIndex(), aVarB.getIndex() + 1), vo0.b.BLOCK_MATH));
                }
                bVar = aVarB.a();
            }
        }
        return cVar.c(eVar.a());
    }
}
