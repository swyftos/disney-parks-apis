package ep0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00182\n\u0010\u000e\u001a\u00060\fR\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lep0/b;", "Ldp0/c;", "Lcp0/b;", "myConstraints", "Lbp0/g$a;", "Lbp0/g;", "marker", "<init>", "(Lcp0/b;Lbp0/g$a;)V", "", "f", "()Z", "Lbp0/c$a;", "Lbp0/c;", "pos", "d", "(Lbp0/c$a;)Z", "", "g", "(Lbp0/c$a;)I", "Ldp0/b$a;", "j", "()Ldp0/b$a;", "currentConstraints", "Ldp0/b$c;", "h", "(Lbp0/c$a;Lcp0/b;)Ldp0/b$c;", "Lqo0/a;", "k", "()Lqo0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBlockQuoteMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockQuoteMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/BlockQuoteMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,43:1\n106#2,3:44\n110#2:48\n106#3:47\n*S KotlinDebug\n*F\n+ 1 BlockQuoteMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/BlockQuoteMarkerBlock\n*L\n28#1:44,3\n28#1:48\n28#1:47\n*E\n"})
public final class b extends dp0.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull cp0.b bVar, @NotNull bp0.g.a aVar) {
        super(bVar, aVar);
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(aVar, "marker");
    }

    @Override // dp0.b
    public boolean d(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.getLocalPos() == -1;
    }

    @Override // dp0.b
    public boolean f() {
        return true;
    }

    @Override // dp0.c
    protected int g(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Integer numF = pos.f();
        if (numF != null) {
            return numF.intValue();
        }
        return -1;
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.c h(@NotNull bp0.c.a pos, @NotNull cp0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        ap0.a aVar = ap0.a.a;
        if (pos.getLocalPos() == -1) {
            return !cp0.c.e(cp0.c.a(i(), pos), i()) ? dp0.b.c.INSTANCE.b() : dp0.b.c.INSTANCE.c();
        }
        throw new qo0.d("");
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
        return qo0.c.BLOCK_QUOTE;
    }
}
