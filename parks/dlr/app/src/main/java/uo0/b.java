package uo0;

import bp0.e;
import bp0.f;
import bp0.g;
import dp0.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;
import p001fp0.c;
import p001fp0.h;
import p001fp0.i;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rR\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rR\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\n\u0010\u000f\u001a\u00060\rR\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010 \u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028\u0014@VX\u0094\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Luo0/b;", "Lbp0/e;", "Lbp0/e$a;", "Lbp0/g;", "productionHolder", "Lcp0/b;", "constraintsBase", "<init>", "(Lbp0/g;Lcp0/b;)V", "", "Ldp0/d;", "g", "()Ljava/util/List;", "Lbp0/c$a;", "Lbp0/c;", "pos", "", "q", "(Lbp0/c$a;)V", CryptoServicesPermission.CONSTRAINTS, "m", "(Lbp0/c$a;Lcp0/b;Lbp0/g;)V", "Ldp0/b;", "e", "(Lbp0/c$a;Lbp0/g;)Ljava/util/List;", "<set-?>", "h", "Lbp0/e$a;", "k", "()Lbp0/e$a;", "r", "(Lbp0/e$a;)V", "stateInfo", "i", "Ljava/util/List;", "markerBlockProviders", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class b extends e<e.a> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private e.a stateInfo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final List<d<e.a>> markerBlockProviders;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Luo0/b$a;", "Lbp0/f;", "<init>", "()V", "Lbp0/g;", "productionHolder", "Lbp0/e;", "a", "(Lbp0/g;)Lbp0/e;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a implements f {

        @NotNull
        public static final a a = new a();

        private a() {
        }

        @Override // bp0.f
        @NotNull
        public e<?> a(@NotNull g productionHolder) {
            Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
            return new b(productionHolder, cp0.a.INSTANCE.c());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull g gVar, @NotNull cp0.b bVar) {
        super(gVar, bVar);
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        Intrinsics.checkNotNullParameter(bVar, "constraintsBase");
        this.stateInfo = new e.a(getStartConstraints(), getStartConstraints(), h());
        this.markerBlockProviders = CollectionsKt.listOf(new d[]{new c(), new p001fp0.e(), new p001fp0.d(), new i(), new p001fp0.b(), new h(), new p001fp0.a(), new p001fp0.f(), new p001fp0.g()});
    }

    @Override // bp0.e
    @NotNull
    public List<dp0.b> e(@NotNull bp0.c.a pos, @NotNull g productionHolder) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        return pos.getLocalPos() == -1 ? i() : super.e(pos, productionHolder);
    }

    @Override // bp0.e
    @NotNull
    protected List<d<e.a>> g() {
        return this.markerBlockProviders;
    }

    @Override // bp0.e
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    protected e.a getStateInfo() {
        return this.stateInfo;
    }

    @Override // bp0.e
    protected void m(@NotNull bp0.c.a pos, @NotNull cp0.b constraints, @NotNull g productionHolder) {
        qo0.a aVar;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        if (constraints.g() == 0) {
            return;
        }
        int globalPos = pos.getGlobalPos();
        int iMin = Math.min((pos.getGlobalPos() - pos.getLocalPos()) + cp0.c.f(constraints, pos.getCurrentLine()), pos.g());
        Character chLastOrNull = ArraysKt.lastOrNull(constraints.getTypes());
        if (chLastOrNull != null && chLastOrNull.charValue() == '>') {
            aVar = qo0.e.d;
        } else {
            aVar = ((chLastOrNull != null && chLastOrNull.charValue() == '.') || (chLastOrNull != null && chLastOrNull.charValue() == ')')) ? qo0.e.D : qo0.e.A;
        }
        productionHolder.b(CollectionsKt.listOf(new gp0.f.Node(new IntRange(globalPos, iMin), aVar)));
    }

    @Override // bp0.e
    protected void q(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        if (pos.getLocalPos() == -1) {
            r(new e.a(getStartConstraints(), getTopBlockConstraints().e(pos), h()));
            return;
        }
        if (d.INSTANCE.a(pos, getStateInfo().getNextConstraints())) {
            cp0.b nextConstraints = getStateInfo().getNextConstraints();
            cp0.b bVarH = getStateInfo().getNextConstraints().h(pos);
            if (bVarH == null) {
                bVarH = getStateInfo().getNextConstraints();
            }
            r(new e.a(nextConstraints, bVarH, h()));
        }
    }

    public void r(@NotNull e.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.stateInfo = aVar;
    }
}
