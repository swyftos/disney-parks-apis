package ep0;

import dp0.LocalParsingResult;
import dp0.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lep0/d;", "Ldp0/f;", "<init>", "()V", "Ldp0/i;", "tokens", "", "Lkotlin/ranges/IntRange;", "rangesToGlue", "Ldp0/f$b;", "a", "(Ldp0/i;Ljava/util/List;)Ldp0/f$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class d implements dp0.f {
    @Override // dp0.f
    public dp0.f.b a(i tokens, List<IntRange> rangesToGlue) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rangesToGlue, "rangesToGlue");
        dp0.f.c cVar = new dp0.f.c();
        dp0.e eVar = new dp0.e();
        i.a bVar = new i.b(tokens, rangesToGlue);
        while (bVar.h() != null) {
            if (Intrinsics.areEqual(bVar.h(), no0.e.o) && Intrinsics.areEqual(bVar.j(1), no0.e.j)) {
                LocalParsingResult localParsingResultA = e.INSTANCE.a(bVar.a());
                if (localParsingResultA == null) {
                    localParsingResultA = h.INSTANCE.b(bVar.a());
                }
                if (localParsingResultA != null) {
                    cVar = cVar.d(new dp0.f.Node(new IntRange(bVar.getIndex(), localParsingResultA.getIteratorPosition().getIndex() + 1), no0.c.IMAGE)).e(localParsingResultA);
                    bVar = localParsingResultA.getIteratorPosition().a();
                }
            }
            eVar.b(bVar.getIndex());
            bVar = bVar.a();
        }
        return cVar.c(eVar.a());
    }
}
