package p001fp0;

import bp0.c;
import bp0.e;
import bp0.g;
import dp0.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lfp0/b;", "Ldp0/d;", "Lbp0/e$a;", "<init>", "()V", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class b implements d<e.a> {
    @Override // dp0.d
    public boolean a(@NotNull c.a pos, @NotNull cp0.b constraints) {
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
        cp0.b currentConstraints = stateInfo.getCurrentConstraints();
        cp0.b nextConstraints = stateInfo.getNextConstraints();
        if (pos.getLocalPos() != cp0.c.f(currentConstraints, pos.getCurrentLine())) {
            return CollectionsKt.emptyList();
        }
        return (Intrinsics.areEqual(nextConstraints, currentConstraints) || (chLastOrNull = ArraysKt.lastOrNull(nextConstraints.getTypes())) == null || chLastOrNull.charValue() != '>') ? CollectionsKt.emptyList() : CollectionsKt.listOf(new ep0.b(nextConstraints, productionHolder.e()));
    }
}
