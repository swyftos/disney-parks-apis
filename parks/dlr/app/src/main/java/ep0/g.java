package ep0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0016\u001a\u00020\u00152\n\u0010\u0013\u001a\u00060\u0011R\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\u00072\n\u0010\u0013\u001a\u00060\u0011R\u00020\u0012H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u000b2\n\u0010\u0013\u001a\u00060\u0011R\u00020\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lep0/g;", "Ldp0/c;", "Lcp0/b;", "myConstraints", "Lbp0/g$a;", "Lbp0/g;", "marker", "", "endPosition", "<init>", "(Lcp0/b;Lbp0/g$a;I)V", "", "f", "()Z", "Ldp0/b$a;", "j", "()Ldp0/b$a;", "Lbp0/c$a;", "Lbp0/c;", "pos", "currentConstraints", "Ldp0/b$c;", "h", "(Lbp0/c$a;Lcp0/b;)Ldp0/b$c;", "g", "(Lbp0/c$a;)I", "Lqo0/a;", "k", "()Lqo0/a;", "d", "(Lbp0/c$a;)Z", "e", "I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class g extends dp0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int endPosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull cp0.b bVar, @NotNull bp0.g.a aVar, int i) {
        super(bVar, aVar);
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(aVar, "marker");
        this.endPosition = i;
    }

    @Override // dp0.b
    public boolean d(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return true;
    }

    @Override // dp0.b
    public boolean f() {
        return false;
    }

    @Override // dp0.c
    protected int g(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return this.endPosition;
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.c h(@NotNull bp0.c.a pos, @NotNull cp0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        return pos.getGlobalPos() < this.endPosition ? dp0.b.c.INSTANCE.a() : dp0.b.c.INSTANCE.b();
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.a j() {
        return dp0.b.a.DONE;
    }

    @Override // dp0.c
    @NotNull
    public qo0.a k() {
        return qo0.c.LINK_DEFINITION;
    }
}
