package bp0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\u0010\n\u001a\u00060\bR\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\r2\n\u0010\u0010\u001a\u00060\bR\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00172\n\u0010\u0010\u001a\u00060\bR\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0010\u001a\u00060\bR\u00020\tH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"¨\u0006#"}, d2 = {"Lbp0/f;", "Lap0/c;", "Lzo0/b;", "myConstraints", "Lyo0/g;", "productionHolder", "Lkotlin/text/Regex;", "endCheckingRegex", "Lyo0/c$a;", "Lyo0/c;", "startPosition", "<init>", "(Lzo0/b;Lyo0/g;Lkotlin/text/Regex;Lyo0/c$a;)V", "", "f", "()Z", "pos", "c", "(Lyo0/c$a;)Z", "Lap0/b$a;", "j", "()Lap0/b$a;", "currentConstraints", "Lap0/b$c;", "h", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "", "g", "(Lyo0/c$a;)I", "Lno0/a;", "k", "()Lno0/a;", "e", "Lyo0/g;", "Lkotlin/text/Regex;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class f extends ap0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final yo0.g productionHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Regex endCheckingRegex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(zo0.b myConstraints, yo0.g productionHolder, Regex regex, yo0.c.a startPosition) {
        super(myConstraints, productionHolder.e());
        Intrinsics.checkNotNullParameter(myConstraints, "myConstraints");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(startPosition, "startPosition");
        this.productionHolder = productionHolder;
        this.endCheckingRegex = regex;
        productionHolder.b(CollectionsKt.listOf(new dp0.f.Node(new IntRange(startPosition.getGlobalPos(), startPosition.g()), no0.e.e)));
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
        return pos.g();
    }

    @Override // ap0.c
    protected ap0.b.c h(yo0.c.a pos, zo0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        if (pos.getLocalPos() != -1) {
            return ap0.b.c.INSTANCE.a();
        }
        String strK = pos.k();
        if (strK != null && zo0.c.e(i().d(pos), i())) {
            if (this.endCheckingRegex == null && ap0.a.a.a(pos, i()) >= 2) {
                return ap0.b.c.INSTANCE.b();
            }
            Regex regex = this.endCheckingRegex;
            if (regex != null && Regex.find$default(regex, strK, 0, 2, null) != null) {
                return ap0.b.c.INSTANCE.b();
            }
            if (pos.getCurrentLine().length() > 0) {
                this.productionHolder.b(CollectionsKt.listOf(new dp0.f.Node(new IntRange(pos.getGlobalPos() + 1 + zo0.c.f(i(), pos.getCurrentLine()), pos.g()), no0.e.e)));
            }
            return ap0.b.c.INSTANCE.a();
        }
        return ap0.b.c.INSTANCE.b();
    }

    @Override // ap0.c
    protected ap0.b.a j() {
        return ap0.b.a.DONE;
    }

    @Override // ap0.c
    /* JADX INFO: renamed from: k */
    public no0.a getNodeType() {
        return no0.c.HTML_BLOCK;
    }
}
