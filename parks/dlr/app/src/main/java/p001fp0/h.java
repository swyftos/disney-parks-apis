package p001fp0;

import bp0.c;
import bp0.e;
import bp0.g;
import cp0.b;
import dp0.d;
import ep0.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00062\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lfp0/h;", "Ldp0/d;", "Lbp0/e$a;", "<init>", "()V", "Lcp0/b;", "", "c", "(Lcp0/b;)Ljava/lang/Boolean;", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", CryptoServicesPermission.CONSTRAINTS, "a", "(Lbp0/c$a;Lcp0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class h implements d<e.a> {
    private final Boolean c(b bVar) {
        return ArraysKt.lastOrNull(bVar.getIsExplicit());
    }

    @Override // dp0.d
    public boolean a(@NotNull c.a pos, @NotNull b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        return false;
    }

    @Override // dp0.d
    @NotNull
    public List<dp0.b> b(@NotNull c.a pos, @NotNull g productionHolder, @NotNull e.a stateInfo) {
        Character chLastOrNull;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        b currentConstraints = stateInfo.getCurrentConstraints();
        b nextConstraints = stateInfo.getNextConstraints();
        if (!d.INSTANCE.a(pos, currentConstraints)) {
            return CollectionsKt.emptyList();
        }
        if (Intrinsics.areEqual(nextConstraints, currentConstraints) || (((chLastOrNull = ArraysKt.lastOrNull(nextConstraints.getTypes())) != null && chLastOrNull.charValue() == '>') || !Intrinsics.areEqual(c(nextConstraints), Boolean.TRUE))) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (!(stateInfo.b() instanceof i)) {
            g.a aVarE = productionHolder.e();
            Character chLastOrNull2 = ArraysKt.lastOrNull(nextConstraints.getTypes());
            Intrinsics.checkNotNull(chLastOrNull2);
            arrayList.add(new i(nextConstraints, aVarE, chLastOrNull2.charValue()));
        }
        arrayList.add(new ep0.h(nextConstraints, productionHolder.e()));
        return arrayList;
    }
}
