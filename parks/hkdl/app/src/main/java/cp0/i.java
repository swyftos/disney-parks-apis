package cp0;

import bp0.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcp0/i;", "Lap0/d;", "Lyo0/e$a;", "<init>", "()V", "Lyo0/c$a;", "Lyo0/c;", "pos", "Lzo0/b;", "constraints", "", "c", "(Lyo0/c$a;Lzo0/b;)Ljava/lang/CharSequence;", "Lyo0/g;", "productionHolder", "stateInfo", "", "Lap0/b;", "a", "(Lyo0/c$a;Lyo0/g;Lyo0/e$a;)Ljava/util/List;", "", "b", "(Lyo0/c$a;Lzo0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetextHeaderProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetextHeaderProvider.kt\norg/intellij/markdown/parser/markerblocks/providers/SetextHeaderProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class i implements ap0.d<yo0.e.a> {
    private static final Regex c = new Regex("^ {0,3}(-+|=+) *$");

    private final CharSequence c(yo0.c.a pos, zo0.b constraints) {
        String strE = pos.e();
        if (strE == null) {
            return null;
        }
        zo0.b bVarD = constraints.d(pos.l());
        if (zo0.c.e(bVarD, constraints)) {
            return zo0.c.c(bVarD, strE);
        }
        return null;
    }

    @Override // ap0.d
    public List<ap0.b> a(yo0.c.a pos, yo0.g productionHolder, yo0.e.a stateInfo) {
        CharSequence charSequenceC;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        if (stateInfo.d() != null) {
            return CollectionsKt.emptyList();
        }
        zo0.b currentConstraints = stateInfo.getCurrentConstraints();
        if (Intrinsics.areEqual(stateInfo.getNextConstraints(), currentConstraints)) {
            return (ap0.d.INSTANCE.a(pos, currentConstraints) && (charSequenceC = c(pos, currentConstraints)) != null && c.matches(charSequenceC)) ? CollectionsKt.listOf(new k(currentConstraints, productionHolder)) : CollectionsKt.emptyList();
        }
        return CollectionsKt.emptyList();
    }

    @Override // ap0.d
    public boolean b(yo0.c.a pos, zo0.b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return false;
    }
}
