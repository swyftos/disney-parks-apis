package kq0;

import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.h;
import kotlin.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import rq0.e;
import rq0.f;
import rq0.g;
import tq0.d;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rR\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rR\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\n\u0010\u000f\u001a\u00060\rR\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010 \u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028\u0014@VX\u0094\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lkq0/b;", "Lrq0/e;", "Lrq0/e$a;", "Lrq0/g;", "productionHolder", "Lsq0/b;", "constraintsBase", "<init>", "(Lrq0/g;Lsq0/b;)V", "", "Ltq0/d;", "g", "()Ljava/util/List;", "Lrq0/c$a;", "Lrq0/c;", "pos", "", "q", "(Lrq0/c$a;)V", "constraints", "m", "(Lrq0/c$a;Lsq0/b;Lrq0/g;)V", "Ltq0/b;", "e", "(Lrq0/c$a;Lrq0/g;)Ljava/util/List;", "<set-?>", "h", "Lrq0/e$a;", "k", "()Lrq0/e$a;", "r", "(Lrq0/e$a;)V", "stateInfo", "i", "Ljava/util/List;", "markerBlockProviders", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class b extends e<e.a> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private e.a stateInfo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final List<d<e.a>> markerBlockProviders;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkq0/b$a;", "Lrq0/f;", "<init>", "()V", "Lrq0/g;", "productionHolder", "Lrq0/e;", "a", "(Lrq0/g;)Lrq0/e;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a implements f {

        @NotNull
        public static final a a = new a();

        private a() {
        }

        @Override // rq0.f
        @NotNull
        public e<?> a(@NotNull g productionHolder) {
            Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
            return new b(productionHolder, sq0.a.INSTANCE.c());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull g gVar, @NotNull sq0.b bVar) {
        super(gVar, bVar);
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        Intrinsics.checkNotNullParameter(bVar, "constraintsBase");
        this.stateInfo = new e.a(getStartConstraints(), getStartConstraints(), h());
        this.markerBlockProviders = CollectionsKt.listOf(new d[]{new c(), new kotlin.e(), new kotlin.d(), new i(), new kotlin.b(), new h(), new kotlin.a(), new kotlin.f(), new kotlin.g()});
    }

    @Override // rq0.e
    @NotNull
    public List<tq0.b> e(@NotNull rq0.c.a pos, @NotNull g productionHolder) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        return pos.getLocalPos() == -1 ? i() : super.e(pos, productionHolder);
    }

    @Override // rq0.e
    @NotNull
    protected List<d<e.a>> g() {
        return this.markerBlockProviders;
    }

    @Override // rq0.e
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    protected e.a getStateInfo() {
        return this.stateInfo;
    }

    @Override // rq0.e
    protected void m(@NotNull rq0.c.a pos, @NotNull sq0.b constraints, @NotNull g productionHolder) {
        gq0.a aVar;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        if (constraints.h() == 0) {
            return;
        }
        int globalPos = pos.getGlobalPos();
        int iMin = Math.min((pos.getGlobalPos() - pos.getLocalPos()) + sq0.c.f(constraints, pos.getCurrentLine()), pos.g());
        Character chLastOrNull = ArraysKt.lastOrNull(constraints.getTypes());
        if (chLastOrNull != null && chLastOrNull.charValue() == '>') {
            aVar = gq0.e.d;
        } else {
            aVar = ((chLastOrNull != null && chLastOrNull.charValue() == '.') || (chLastOrNull != null && chLastOrNull.charValue() == ')')) ? gq0.e.D : gq0.e.A;
        }
        productionHolder.b(CollectionsKt.listOf(new wq0.f.Node(new IntRange(globalPos, iMin), aVar)));
    }

    @Override // rq0.e
    protected void q(@NotNull rq0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        if (pos.getLocalPos() == -1) {
            r(new e.a(getStartConstraints(), getTopBlockConstraints().b(pos), h()));
            return;
        }
        if (d.INSTANCE.a(pos, getStateInfo().getNextConstraints())) {
            sq0.b nextConstraints = getStateInfo().getNextConstraints();
            sq0.b bVarD = getStateInfo().getNextConstraints().d(pos);
            if (bVarD == null) {
                bVarD = getStateInfo().getNextConstraints();
            }
            r(new e.a(nextConstraints, bVarD, h()));
        }
    }

    public void r(@NotNull e.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.stateInfo = aVar;
    }
}
