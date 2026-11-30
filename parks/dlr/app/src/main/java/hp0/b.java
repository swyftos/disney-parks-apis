package hp0;

import gp0.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\b\u0018\u00010\u0004R\u00020\u00052\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\u00072\n\u0010\u000b\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lhp0/b;", "Lgp0/f;", "<init>", "()V", "Lgp0/i$a;", "Lgp0/i;", "it", "", "length", "b", "(Lgp0/i$a;I)Lgp0/i$a;", "info", "", "canEscape", "c", "(Lgp0/i$a;Z)I", "tokens", "", "Lkotlin/ranges/IntRange;", "rangesToGlue", "Lgp0/f$b;", "a", "(Lgp0/i;Ljava/util/List;)Lgp0/f$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class b implements gp0.f {
    private final i.a b(i.a it, int length) {
        while (it.h() != null) {
            if ((Intrinsics.areEqual(it.h(), qo0.e.y) || Intrinsics.areEqual(it.h(), qo0.e.z)) && c(it, false) == length) {
                return it;
            }
            it = it.a();
        }
        return null;
    }

    private final int c(i.a info, boolean canEscape) {
        int i;
        if (Intrinsics.areEqual(info.h(), qo0.e.z)) {
            i = canEscape ? 2 : 1;
        } else {
            i = 0;
        }
        return info.f() - i;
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
            if ((Intrinsics.areEqual(bVar.h(), qo0.e.y) || Intrinsics.areEqual(bVar.h(), qo0.e.z)) && (aVarB = b(bVar.a(), c(bVar, true))) != null) {
                cVar.d(new gp0.f.Node(new IntRange(bVar.getIndex(), aVarB.getIndex() + 1), qo0.c.CODE_SPAN));
                bVar = aVarB.a();
            } else {
                eVar.b(bVar.getIndex());
                bVar = bVar.a();
            }
        }
        return cVar.c(eVar.a());
    }
}
