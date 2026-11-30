package ro0;

import ap0.d;
import cp0.c;
import cp0.h;
import cp0.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import yo0.e;
import yo0.f;
import yo0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rR\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rR\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\n\u0010\u000f\u001a\u00060\rR\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010 \u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028\u0014@VX\u0094\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lro0/b;", "Lyo0/e;", "Lyo0/e$a;", "Lyo0/g;", "productionHolder", "Lzo0/b;", "constraintsBase", "<init>", "(Lyo0/g;Lzo0/b;)V", "", "Lap0/d;", "g", "()Ljava/util/List;", "Lyo0/c$a;", "Lyo0/c;", "pos", "", "q", "(Lyo0/c$a;)V", "constraints", "m", "(Lyo0/c$a;Lzo0/b;Lyo0/g;)V", "Lap0/b;", "e", "(Lyo0/c$a;Lyo0/g;)Ljava/util/List;", "<set-?>", "h", "Lyo0/e$a;", "k", "()Lyo0/e$a;", "r", "(Lyo0/e$a;)V", "stateInfo", "i", "Ljava/util/List;", "markerBlockProviders", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class b extends e<e.a> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private e.a stateInfo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List<d<e.a>> markerBlockProviders;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lro0/b$a;", "Lyo0/f;", "<init>", "()V", "Lyo0/g;", "productionHolder", "Lyo0/e;", "a", "(Lyo0/g;)Lyo0/e;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a implements f {
        public static final a a = new a();

        private a() {
        }

        @Override // yo0.f
        public e<?> a(g productionHolder) {
            Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
            return new b(productionHolder, zo0.a.INSTANCE.c());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g productionHolder, zo0.b constraintsBase) {
        super(productionHolder, constraintsBase);
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(constraintsBase, "constraintsBase");
        this.stateInfo = new e.a(getStartConstraints(), getStartConstraints(), h());
        this.markerBlockProviders = CollectionsKt.listOf((Object[]) new d[]{new c(), new cp0.e(), new cp0.d(), new i(), new cp0.b(), new h(), new cp0.a(), new cp0.f(), new cp0.g()});
    }

    @Override // yo0.e
    public List<ap0.b> e(yo0.c.a pos, g productionHolder) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        return pos.getLocalPos() == -1 ? i() : super.e(pos, productionHolder);
    }

    @Override // yo0.e
    protected List<d<e.a>> g() {
        return this.markerBlockProviders;
    }

    @Override // yo0.e
    /* JADX INFO: renamed from: k, reason: from getter */
    protected e.a getStateInfo() {
        return this.stateInfo;
    }

    @Override // yo0.e
    protected void m(yo0.c.a pos, zo0.b constraints, g productionHolder) {
        no0.a aVar;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        if (constraints.h() == 0) {
            return;
        }
        int globalPos = pos.getGlobalPos();
        int iMin = Math.min((pos.getGlobalPos() - pos.getLocalPos()) + zo0.c.f(constraints, pos.getCurrentLine()), pos.g());
        Character chLastOrNull = ArraysKt.lastOrNull(constraints.getTypes());
        if (chLastOrNull != null && chLastOrNull.charValue() == '>') {
            aVar = no0.e.d;
        } else {
            aVar = ((chLastOrNull != null && chLastOrNull.charValue() == '.') || (chLastOrNull != null && chLastOrNull.charValue() == ')')) ? no0.e.D : no0.e.A;
        }
        productionHolder.b(CollectionsKt.listOf(new dp0.f.Node(new IntRange(globalPos, iMin), aVar)));
    }

    @Override // yo0.e
    protected void q(yo0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        if (pos.getLocalPos() == -1) {
            r(new e.a(getStartConstraints(), getTopBlockConstraints().d(pos), h()));
            return;
        }
        if (d.INSTANCE.a(pos, getStateInfo().getNextConstraints())) {
            zo0.b nextConstraints = getStateInfo().getNextConstraints();
            zo0.b bVarF = getStateInfo().getNextConstraints().f(pos);
            if (bVarF == null) {
                bVarF = getStateInfo().getNextConstraints();
            }
            r(new e.a(nextConstraints, bVarF, h()));
        }
    }

    public void r(e.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.stateInfo = aVar;
    }
}
