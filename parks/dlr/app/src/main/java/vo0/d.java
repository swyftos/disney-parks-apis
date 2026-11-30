package vo0;

import bp0.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0013\u001a\u00020\u00122\n\u0010\u000f\u001a\u00060\rR\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lvo0/d;", "Luo0/b;", "Lbp0/g;", "productionHolder", "Lcp0/a;", "constraintsBase", "<init>", "(Lbp0/g;Lcp0/a;)V", "", "Ldp0/d;", "Lbp0/e$a;", "g", "()Ljava/util/List;", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "m", "(Lbp0/c$a;Lcp0/b;Lbp0/g;)V", "j", "Ljava/util/List;", "markerBlockProviders", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class d extends uo0.b {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final List<dp0.d<bp0.e.a>> markerBlockProviders;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lvo0/d$a;", "Lbp0/f;", "<init>", "()V", "Lbp0/g;", "productionHolder", "Lbp0/e;", "a", "(Lbp0/g;)Lbp0/e;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a implements bp0.f {

        @NotNull
        public static final a a = new a();

        private a() {
        }

        @Override // bp0.f
        @NotNull
        public bp0.e<?> a(@NotNull g productionHolder) {
            Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
            return new d(productionHolder, vo0.a.INSTANCE.c());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull g gVar, @NotNull cp0.a aVar) {
        super(gVar, aVar);
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        Intrinsics.checkNotNullParameter(aVar, "constraintsBase");
        this.markerBlockProviders = CollectionsKt.plus(super.g(), CollectionsKt.listOf(new xo0.b()));
    }

    @Override // uo0.b, bp0.e
    @NotNull
    protected List<dp0.d<bp0.e.a>> g() {
        return this.markerBlockProviders;
    }

    @Override // uo0.b, bp0.e
    protected void m(@NotNull bp0.c.a pos, @NotNull cp0.b constraints, @NotNull g productionHolder) {
        qo0.a aVar;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        if (!(constraints instanceof vo0.a) || !((vo0.a) constraints).getIsCheckbox()) {
            super.m(pos, constraints, productionHolder);
            return;
        }
        String currentLine = pos.getCurrentLine();
        int localPos = pos.getLocalPos();
        while (localPos < currentLine.length() && currentLine.charAt(localPos) != '[') {
            localPos++;
        }
        if (localPos == currentLine.length()) {
            super.m(pos, constraints, productionHolder);
            return;
        }
        Character chLastOrNull = ArraysKt.lastOrNull(constraints.getTypes());
        if (chLastOrNull != null && chLastOrNull.charValue() == '>') {
            aVar = qo0.e.d;
        } else {
            aVar = ((chLastOrNull != null && chLastOrNull.charValue() == '.') || (chLastOrNull != null && chLastOrNull.charValue() == ')')) ? qo0.e.D : qo0.e.A;
        }
        int globalPos = (pos.getGlobalPos() - pos.getLocalPos()) + localPos;
        productionHolder.b(CollectionsKt.listOf(new gp0.f.Node[]{new gp0.f.Node(new IntRange(pos.getGlobalPos(), globalPos), aVar), new gp0.f.Node(new IntRange(globalPos, Math.min((pos.getGlobalPos() - pos.getLocalPos()) + cp0.c.f(constraints, pos.getCurrentLine()), pos.g())), e.CHECK_BOX)}));
    }
}
