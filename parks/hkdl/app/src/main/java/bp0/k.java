package bp0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\b2\n\u0010\r\u001a\u00060\u000bR\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\r\u001a\u00060\u000bR\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u001a2\n\u0010\r\u001a\u00060\u000bR\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u00060\u001fR\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0016\u0010#\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\"¨\u0006$"}, d2 = {"Lbp0/k;", "Lap0/c;", "Lzo0/b;", "myConstraints", "Lyo0/g;", "productionHolder", "<init>", "(Lzo0/b;Lyo0/g;)V", "", "f", "()Z", "Lyo0/c$a;", "Lyo0/c;", "pos", "c", "(Lyo0/c$a;)Z", "", "g", "(Lyo0/c$a;)I", "Lno0/a;", "k", "()Lno0/a;", "Lap0/b$a;", "j", "()Lap0/b$a;", "currentConstraints", "Lap0/b$c;", "h", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "e", "Lyo0/g;", "Lyo0/g$a;", "Lyo0/g$a;", "contentMarker", "Lno0/a;", "nodeType", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class k extends ap0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final yo0.g productionHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final yo0.g.a contentMarker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private no0.a nodeType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(zo0.b myConstraints, yo0.g productionHolder) {
        super(myConstraints, productionHolder.e());
        Intrinsics.checkNotNullParameter(myConstraints, "myConstraints");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        this.productionHolder = productionHolder;
        this.contentMarker = productionHolder.e();
        this.nodeType = no0.c.SETEXT_1;
    }

    @Override // ap0.b
    public boolean c(yo0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.getLocalPos() == -1;
    }

    @Override // ap0.b
    public boolean f() {
        return false;
    }

    @Override // ap0.c
    protected int g(yo0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.g();
    }

    @Override // ap0.c
    protected ap0.b.c h(yo0.c.a pos, zo0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        if (pos.getLocalPos() != -1) {
            return ap0.b.c.INSTANCE.a();
        }
        Integer numA = pos.a();
        if (numA == null) {
            ap0.b.a aVar = ap0.b.a.DROP;
            return new ap0.b.c(aVar, aVar, ap0.b.EnumC0007b.PROPAGATE);
        }
        yo0.c.a aVarM = pos.m(numA.intValue());
        if (aVarM != null && aVarM.b() == '-') {
            this.nodeType = no0.c.SETEXT_2;
        }
        int globalPos = aVarM != null ? aVarM.getGlobalPos() : pos.getGlobalPos();
        no0.a aVar2 = Intrinsics.areEqual(this.nodeType, no0.c.SETEXT_2) ? no0.e.v : no0.e.u;
        this.contentMarker.a(no0.e.w);
        this.productionHolder.b(CollectionsKt.listOf(new dp0.f.Node(new IntRange(globalPos, pos.g()), aVar2)));
        int iG = pos.g();
        ap0.b.c.Companion companion = ap0.b.c.INSTANCE;
        l(iG, companion.b());
        return companion.a();
    }

    @Override // ap0.c
    protected ap0.b.a j() {
        return ap0.b.a.DONE;
    }

    @Override // ap0.c
    /* JADX INFO: renamed from: k, reason: from getter */
    public no0.a getNodeType() {
        return this.nodeType;
    }
}
