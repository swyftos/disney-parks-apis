package bp0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005\u0012\u001c\u0010\u000b\u001a\u0018\u0012\b\u0012\u00060\bR\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\n2\n\u0010\u0010\u001a\u00060\bR\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00162\n\u0010\u0010\u001a\u00060\bR\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0010\u001a\u00060\bR\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR-\u0010\u000b\u001a\u0018\u0012\b\u0012\u00060\bR\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lbp0/j;", "Lap0/c;", "Lzo0/b;", "constraints", "Lyo0/g$a;", "Lyo0/g;", "marker", "Lkotlin/Function2;", "Lyo0/c$a;", "Lyo0/c;", "", "interruptsParagraph", "<init>", "(Lzo0/b;Lyo0/g$a;Lkotlin/jvm/functions/Function2;)V", "f", "()Z", "pos", "c", "(Lyo0/c$a;)Z", "Lap0/b$a;", "j", "()Lap0/b$a;", "", "g", "(Lyo0/c$a;)I", "currentConstraints", "Lap0/b$c;", "h", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "Lno0/a;", "k", "()Lno0/a;", "e", "Lkotlin/jvm/functions/Function2;", "getInterruptsParagraph", "()Lkotlin/jvm/functions/Function2;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParagraphMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/ParagraphMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,63:1\n106#2,3:64\n110#2:68\n106#3:67\n*S KotlinDebug\n*F\n+ 1 ParagraphMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/ParagraphMarkerBlock\n*L\n39#1:64,3\n39#1:68\n39#1:67\n*E\n"})
public final class j extends ap0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function2<yo0.c.a, zo0.b, Boolean> interruptsParagraph;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(zo0.b constraints, yo0.g.a marker, Function2<? super yo0.c.a, ? super zo0.b, Boolean> interruptsParagraph) {
        super(constraints, marker);
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(interruptsParagraph, "interruptsParagraph");
        this.interruptsParagraph = interruptsParagraph;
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
        xo0.a aVar = xo0.a.a;
        if (!(pos.getLocalPos() == -1)) {
            throw new no0.d("");
        }
        if (ap0.a.a.a(pos, i()) >= 2) {
            return ap0.b.c.INSTANCE.b();
        }
        zo0.b bVarA = zo0.c.a(i(), pos);
        if (!zo0.c.g(bVarA, i())) {
            return ap0.b.c.INSTANCE.b();
        }
        yo0.c.a aVarM = pos.m(zo0.c.f(bVarA, pos.getCurrentLine()) + 1);
        return (aVarM == null || this.interruptsParagraph.invoke(aVarM, bVarA).booleanValue()) ? ap0.b.c.INSTANCE.b() : ap0.b.c.INSTANCE.a();
    }

    @Override // ap0.c
    protected ap0.b.a j() {
        return ap0.b.a.DONE;
    }

    @Override // ap0.c
    public no0.a k() {
        return no0.c.PARAGRAPH;
    }
}
