package cp0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00062\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcp0/h;", "Lap0/d;", "Lyo0/e$a;", "<init>", "()V", "Lzo0/b;", "", "c", "(Lzo0/b;)Ljava/lang/Boolean;", "Lyo0/c$a;", "Lyo0/c;", "pos", "Lyo0/g;", "productionHolder", "stateInfo", "", "Lap0/b;", "a", "(Lyo0/c$a;Lyo0/g;Lyo0/e$a;)Ljava/util/List;", "constraints", "b", "(Lyo0/c$a;Lzo0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class h implements ap0.d<yo0.e.a> {
    private final Boolean c(zo0.b bVar) {
        return ArraysKt.lastOrNull(bVar.getIsExplicit());
    }

    @Override // ap0.d
    public List<ap0.b> a(yo0.c.a pos, yo0.g productionHolder, yo0.e.a stateInfo) {
        Character chLastOrNull;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        zo0.b currentConstraints = stateInfo.getCurrentConstraints();
        zo0.b nextConstraints = stateInfo.getNextConstraints();
        if (!ap0.d.INSTANCE.a(pos, currentConstraints)) {
            return CollectionsKt.emptyList();
        }
        if (Intrinsics.areEqual(nextConstraints, currentConstraints) || (((chLastOrNull = ArraysKt.lastOrNull(nextConstraints.getTypes())) != null && chLastOrNull.charValue() == '>') || !Intrinsics.areEqual(c(nextConstraints), Boolean.TRUE))) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (!(stateInfo.b() instanceof bp0.i)) {
            yo0.g.a aVarE = productionHolder.e();
            Character chLastOrNull2 = ArraysKt.lastOrNull(nextConstraints.getTypes());
            Intrinsics.checkNotNull(chLastOrNull2);
            arrayList.add(new bp0.i(nextConstraints, aVarE, chLastOrNull2.charValue()));
        }
        arrayList.add(new bp0.h(nextConstraints, productionHolder.e()));
        return arrayList;
    }

    @Override // ap0.d
    public boolean b(yo0.c.a pos, zo0.b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return false;
    }
}
