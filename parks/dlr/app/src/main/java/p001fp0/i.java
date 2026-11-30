package p001fp0;

import bp0.c;
import bp0.e;
import bp0.g;
import cp0.b;
import dp0.d;
import ep0.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lfp0/i;", "Ldp0/d;", "Lbp0/e$a;", "<init>", "()V", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "c", "(Lbp0/c$a;Lcp0/b;)Ljava/lang/CharSequence;", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetextHeaderProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetextHeaderProvider.kt\norg/intellij/markdown/parser/markerblocks/providers/SetextHeaderProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class i implements d<e.a> {

    @NotNull
    private static final Regex c = new Regex("^ {0,3}(-+|=+) *$");

    private final CharSequence c(c.a pos, b constraints) {
        String strE = pos.e();
        if (strE == null) {
            return null;
        }
        b bVarE = constraints.e(pos.l());
        if (cp0.c.e(bVarE, constraints)) {
            return cp0.c.c(bVarE, strE);
        }
        return null;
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
        CharSequence charSequenceC;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        if (stateInfo.d() != null) {
            return CollectionsKt.emptyList();
        }
        b currentConstraints = stateInfo.getCurrentConstraints();
        if (Intrinsics.areEqual(stateInfo.getNextConstraints(), currentConstraints)) {
            return (d.INSTANCE.a(pos, currentConstraints) && (charSequenceC = c(pos, currentConstraints)) != null && c.matches(charSequenceC)) ? CollectionsKt.listOf(new k(currentConstraints, productionHolder)) : CollectionsKt.emptyList();
        }
        return CollectionsKt.emptyList();
    }
}
