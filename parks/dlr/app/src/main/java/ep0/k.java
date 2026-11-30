package ep0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\b2\n\u0010\r\u001a\u00060\u000bR\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\r\u001a\u00060\u000bR\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u001a2\n\u0010\r\u001a\u00060\u000bR\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u00060\u001fR\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0016\u0010#\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\"¨\u0006$"}, d2 = {"Lep0/k;", "Ldp0/c;", "Lcp0/b;", "myConstraints", "Lbp0/g;", "productionHolder", "<init>", "(Lcp0/b;Lbp0/g;)V", "", "f", "()Z", "Lbp0/c$a;", "Lbp0/c;", "pos", "d", "(Lbp0/c$a;)Z", "", "g", "(Lbp0/c$a;)I", "Lqo0/a;", "k", "()Lqo0/a;", "Ldp0/b$a;", "j", "()Ldp0/b$a;", "currentConstraints", "Ldp0/b$c;", "h", "(Lbp0/c$a;Lcp0/b;)Ldp0/b$c;", "e", "Lbp0/g;", "Lbp0/g$a;", "Lbp0/g$a;", "contentMarker", "Lqo0/a;", "nodeType", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class k extends dp0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final bp0.g productionHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final bp0.g.a contentMarker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private qo0.a nodeType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull cp0.b bVar, @NotNull bp0.g gVar) {
        super(bVar, gVar.e());
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        this.productionHolder = gVar;
        this.contentMarker = gVar.e();
        this.nodeType = qo0.c.SETEXT_1;
    }

    @Override // dp0.b
    public boolean d(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.getLocalPos() == -1;
    }

    @Override // dp0.b
    public boolean f() {
        return false;
    }

    @Override // dp0.c
    protected int g(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.g();
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.c h(@NotNull bp0.c.a pos, @NotNull cp0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        if (pos.getLocalPos() != -1) {
            return dp0.b.c.INSTANCE.a();
        }
        Integer numA = pos.a();
        if (numA == null) {
            dp0.b.a aVar = dp0.b.a.DROP;
            return new dp0.b.c(aVar, aVar, dp0.b.EnumC0041b.PROPAGATE);
        }
        bp0.c.a aVarM = pos.m(numA.intValue());
        if (aVarM != null && aVarM.b() == '-') {
            this.nodeType = qo0.c.SETEXT_2;
        }
        int globalPos = aVarM != null ? aVarM.getGlobalPos() : pos.getGlobalPos();
        qo0.a aVar2 = Intrinsics.areEqual(this.nodeType, qo0.c.SETEXT_2) ? qo0.e.v : qo0.e.u;
        this.contentMarker.a(qo0.e.w);
        this.productionHolder.b(CollectionsKt.listOf(new gp0.f.Node(new IntRange(globalPos, pos.g()), aVar2)));
        int iG = pos.g();
        dp0.b.c.Companion companion = dp0.b.c.INSTANCE;
        l(iG, companion.b());
        return companion.a();
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.a j() {
        return dp0.b.a.DONE;
    }

    @Override // dp0.c
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public qo0.a getNodeType() {
        return this.nodeType;
    }
}
