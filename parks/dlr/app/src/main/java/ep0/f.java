package ep0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\u0010\n\u001a\u00060\bR\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\r2\n\u0010\u0010\u001a\u00060\bR\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00172\n\u0010\u0010\u001a\u00060\bR\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0010\u001a\u00060\bR\u00020\tH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"¨\u0006#"}, d2 = {"Lep0/f;", "Ldp0/c;", "Lcp0/b;", "myConstraints", "Lbp0/g;", "productionHolder", "Lkotlin/text/Regex;", "endCheckingRegex", "Lbp0/c$a;", "Lbp0/c;", "startPosition", "<init>", "(Lcp0/b;Lbp0/g;Lkotlin/text/Regex;Lbp0/c$a;)V", "", "f", "()Z", "pos", "d", "(Lbp0/c$a;)Z", "Ldp0/b$a;", "j", "()Ldp0/b$a;", "currentConstraints", "Ldp0/b$c;", "h", "(Lbp0/c$a;Lcp0/b;)Ldp0/b$c;", "", "g", "(Lbp0/c$a;)I", "Lqo0/a;", "k", "()Lqo0/a;", "e", "Lbp0/g;", "Lkotlin/text/Regex;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class f extends dp0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final bp0.g productionHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final Regex endCheckingRegex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull cp0.b bVar, @NotNull bp0.g gVar, @Nullable Regex regex, @NotNull bp0.c.a aVar) {
        super(bVar, gVar.e());
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        Intrinsics.checkNotNullParameter(aVar, "startPosition");
        this.productionHolder = gVar;
        this.endCheckingRegex = regex;
        gVar.b(CollectionsKt.listOf(new gp0.f.Node(new IntRange(aVar.getGlobalPos(), aVar.g()), qo0.e.e)));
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
        String strK = pos.k();
        if (strK != null && cp0.c.e(i().e(pos), i())) {
            if (this.endCheckingRegex == null && dp0.a.a.a(pos, i()) >= 2) {
                return dp0.b.c.INSTANCE.b();
            }
            Regex regex = this.endCheckingRegex;
            if (regex != null && Regex.find$default(regex, strK, 0, 2, (Object) null) != null) {
                return dp0.b.c.INSTANCE.b();
            }
            if (pos.getCurrentLine().length() > 0) {
                this.productionHolder.b(CollectionsKt.listOf(new gp0.f.Node(new IntRange(pos.getGlobalPos() + 1 + cp0.c.f(i(), pos.getCurrentLine()), pos.g()), qo0.e.e)));
            }
            return dp0.b.c.INSTANCE.a();
        }
        return dp0.b.c.INSTANCE.b();
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.a j() {
        return dp0.b.a.DONE;
    }

    @Override // dp0.c
    @NotNull
    /* JADX INFO: renamed from: k */
    public qo0.a getNodeType() {
        return qo0.c.HTML_BLOCK;
    }
}
