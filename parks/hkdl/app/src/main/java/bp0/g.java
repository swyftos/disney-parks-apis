package bp0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0016\u001a\u00020\u00152\n\u0010\u0013\u001a\u00060\u0011R\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\u00072\n\u0010\u0013\u001a\u00060\u0011R\u00020\u0012H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u000b2\n\u0010\u0013\u001a\u00060\u0011R\u00020\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lbp0/g;", "Lap0/c;", "Lzo0/b;", "myConstraints", "Lyo0/g$a;", "Lyo0/g;", "marker", "", "endPosition", "<init>", "(Lzo0/b;Lyo0/g$a;I)V", "", "f", "()Z", "Lap0/b$a;", "j", "()Lap0/b$a;", "Lyo0/c$a;", "Lyo0/c;", "pos", "currentConstraints", "Lap0/b$c;", "h", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "g", "(Lyo0/c$a;)I", "Lno0/a;", "k", "()Lno0/a;", "c", "(Lyo0/c$a;)Z", "e", "I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class g extends ap0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int endPosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(zo0.b myConstraints, yo0.g.a marker, int i) {
        super(myConstraints, marker);
        Intrinsics.checkNotNullParameter(myConstraints, "myConstraints");
        Intrinsics.checkNotNullParameter(marker, "marker");
        this.endPosition = i;
    }

    @Override // ap0.b
    public boolean c(yo0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return true;
    }

    @Override // ap0.b
    public boolean f() {
        return false;
    }

    @Override // ap0.c
    protected int g(yo0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return this.endPosition;
    }

    @Override // ap0.c
    protected ap0.b.c h(yo0.c.a pos, zo0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        return pos.getGlobalPos() < this.endPosition ? ap0.b.c.INSTANCE.a() : ap0.b.c.INSTANCE.b();
    }

    @Override // ap0.c
    protected ap0.b.a j() {
        return ap0.b.a.DONE;
    }

    @Override // ap0.c
    public no0.a k() {
        return no0.c.LINK_DEFINITION;
    }
}
