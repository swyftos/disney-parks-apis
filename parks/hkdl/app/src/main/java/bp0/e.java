package bp0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u00152\n\u0010\u000e\u001a\u00060\fR\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00182\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lbp0/e;", "Lap0/c;", "Lzo0/b;", "myConstraints", "Lyo0/g$a;", "Lyo0/g;", "marker", "<init>", "(Lzo0/b;Lyo0/g$a;)V", "", "f", "()Z", "Lyo0/c$a;", "Lyo0/c;", "pos", "c", "(Lyo0/c$a;)Z", "Lap0/b$a;", "j", "()Lap0/b$a;", "currentConstraints", "Lap0/b$c;", "h", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "", "g", "(Lyo0/c$a;)I", "Lno0/a;", "k", "()Lno0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class e extends ap0.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(zo0.b myConstraints, yo0.g.a marker) {
        super(myConstraints, marker);
        Intrinsics.checkNotNullParameter(myConstraints, "myConstraints");
        Intrinsics.checkNotNullParameter(marker, "marker");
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
        return pos.getLocalPos() != -1 ? ap0.b.c.INSTANCE.a() : ap0.b.c.INSTANCE.b();
    }

    @Override // ap0.c
    protected ap0.b.a j() {
        return ap0.b.a.DONE;
    }

    @Override // ap0.c
    public no0.a k() {
        return no0.e.C;
    }
}
