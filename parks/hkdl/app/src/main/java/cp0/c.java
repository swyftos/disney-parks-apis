package cp0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcp0/c;", "Lap0/d;", "Lyo0/e$a;", "<init>", "()V", "Lyo0/c$a;", "Lyo0/c;", "pos", "Lyo0/g;", "productionHolder", "stateInfo", "", "Lap0/b;", "a", "(Lyo0/c$a;Lyo0/g;Lyo0/e$a;)Ljava/util/List;", "Lzo0/b;", "constraints", "", "b", "(Lyo0/c$a;Lzo0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class c implements ap0.d<yo0.e.a> {
    @Override // ap0.d
    public List<ap0.b> a(yo0.c.a pos, yo0.g productionHolder, yo0.e.a stateInfo) {
        Integer numA;
        yo0.c.a aVarM;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        if (zo0.c.f(stateInfo.getNextConstraints(), pos.getCurrentLine()) <= pos.getLocalPos() && (numA = pos.a()) != null && (aVarM = pos.m(numA.intValue())) != null && ap0.a.a.d(aVarM, stateInfo.getCurrentConstraints())) {
            return CollectionsKt.listOf(new bp0.c(stateInfo.getCurrentConstraints(), productionHolder, pos));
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
