package bp0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00182\n\u0010\u000e\u001a\u00060\fR\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lbp0/b;", "Lap0/c;", "Lzo0/b;", "myConstraints", "Lyo0/g$a;", "Lyo0/g;", "marker", "<init>", "(Lzo0/b;Lyo0/g$a;)V", "", "f", "()Z", "Lyo0/c$a;", "Lyo0/c;", "pos", "c", "(Lyo0/c$a;)Z", "", "g", "(Lyo0/c$a;)I", "Lap0/b$a;", "j", "()Lap0/b$a;", "currentConstraints", "Lap0/b$c;", "h", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "Lno0/a;", "k", "()Lno0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBlockQuoteMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockQuoteMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/BlockQuoteMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,43:1\n106#2,3:44\n110#2:48\n106#3:47\n*S KotlinDebug\n*F\n+ 1 BlockQuoteMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/BlockQuoteMarkerBlock\n*L\n28#1:44,3\n28#1:48\n28#1:47\n*E\n"})
public final class b extends ap0.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(zo0.b myConstraints, yo0.g.a marker) {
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
        return true;
    }

    @Override // ap0.c
    protected int g(yo0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Integer numF = pos.f();
        if (numF != null) {
            return numF.intValue();
        }
        return -1;
    }

    @Override // ap0.c
    protected ap0.b.c h(yo0.c.a pos, zo0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        xo0.a aVar = xo0.a.a;
        if (pos.getLocalPos() == -1) {
            return !zo0.c.e(zo0.c.a(i(), pos), i()) ? ap0.b.c.INSTANCE.b() : ap0.b.c.INSTANCE.c();
        }
        throw new no0.d("");
    }

    @Override // ap0.c
    protected ap0.b.a j() {
        return ap0.b.a.DONE;
    }

    @Override // ap0.c
    public no0.a k() {
        return no0.c.BLOCK_QUOTE;
    }
}
