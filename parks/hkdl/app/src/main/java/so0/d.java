package so0;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import yo0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0013\u001a\u00020\u00122\n\u0010\u000f\u001a\u00060\rR\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lso0/d;", "Lro0/b;", "Lyo0/g;", "productionHolder", "Lzo0/a;", "constraintsBase", "<init>", "(Lyo0/g;Lzo0/a;)V", "", "Lap0/d;", "Lyo0/e$a;", "g", "()Ljava/util/List;", "Lyo0/c$a;", "Lyo0/c;", "pos", "Lzo0/b;", "constraints", "", "m", "(Lyo0/c$a;Lzo0/b;Lyo0/g;)V", "j", "Ljava/util/List;", "markerBlockProviders", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class d extends ro0.b {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List<ap0.d<yo0.e.a>> markerBlockProviders;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lso0/d$a;", "Lyo0/f;", "<init>", "()V", "Lyo0/g;", "productionHolder", "Lyo0/e;", "a", "(Lyo0/g;)Lyo0/e;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a implements yo0.f {
        public static final a a = new a();

        private a() {
        }

        @Override // yo0.f
        public yo0.e<?> a(g productionHolder) {
            Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
            return new d(productionHolder, so0.a.INSTANCE.c());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g productionHolder, zo0.a constraintsBase) {
        super(productionHolder, constraintsBase);
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(constraintsBase, "constraintsBase");
        this.markerBlockProviders = CollectionsKt.plus((Collection) super.g(), (Iterable) CollectionsKt.listOf(new uo0.b()));
    }

    @Override // ro0.b, yo0.e
    protected List<ap0.d<yo0.e.a>> g() {
        return this.markerBlockProviders;
    }

    @Override // ro0.b, yo0.e
    protected void m(yo0.c.a pos, zo0.b constraints, g productionHolder) {
        no0.a aVar;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        if (!(constraints instanceof so0.a) || !((so0.a) constraints).getIsCheckbox()) {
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
            aVar = no0.e.d;
        } else {
            aVar = ((chLastOrNull != null && chLastOrNull.charValue() == '.') || (chLastOrNull != null && chLastOrNull.charValue() == ')')) ? no0.e.D : no0.e.A;
        }
        int globalPos = (pos.getGlobalPos() - pos.getLocalPos()) + localPos;
        productionHolder.b(CollectionsKt.listOf((Object[]) new dp0.f.Node[]{new dp0.f.Node(new IntRange(pos.getGlobalPos(), globalPos), aVar), new dp0.f.Node(new IntRange(globalPos, Math.min((pos.getGlobalPos() - pos.getLocalPos()) + zo0.c.f(constraints, pos.getCurrentLine()), pos.g())), e.CHECK_BOX)}));
    }
}
