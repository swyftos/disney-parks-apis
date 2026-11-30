package yo0;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001eB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0013J-\u0010!\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$¨\u0006%"}, d2 = {"Lyo0/d;", "", "Lqo0/a;", "flavour", "", "assertionsEnabled", "Lyo0/a;", "cancellationToken", "<init>", "(Lqo0/a;ZLyo0/a;)V", "(Lqo0/a;)V", "(Lqo0/a;Z)V", "Lno0/a;", "root", "", "text", "parseInlines", "Loo0/a;", "b", "(Lno0/a;Ljava/lang/String;Z)Loo0/a;", "", "", "textStart", "textEnd", "c", "(Lno0/a;Ljava/lang/CharSequence;II)Loo0/a;", "g", "(Lno0/a;Ljava/lang/String;)Loo0/a;", "d", "(Lno0/a;II)Loo0/a;", "a", "(Ljava/lang/String;)Loo0/a;", "e", "f", "Lqo0/a;", "Z", "Lyo0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final qo0.a flavour;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean assertionsEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final yo0.a cancellationToken;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lyo0/d$a;", "Loo0/b;", "", "text", "<init>", "(Lyo0/d;Ljava/lang/CharSequence;)V", "Lno0/a;", "type", "", "startOffset", "endOffset", "", "Loo0/a;", "b", "(Lno0/a;II)Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    private final class a extends oo0.b {
        final /* synthetic */ d d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, CharSequence text) {
            super(text);
            Intrinsics.checkNotNullParameter(text, "text");
            this.d = dVar;
        }

        @Override // oo0.b
        public List<oo0.a> b(no0.a type, int startOffset, int endOffset) {
            Intrinsics.checkNotNullParameter(type, "type");
            return Intrinsics.areEqual(type, no0.c.PARAGRAPH) ? true : Intrinsics.areEqual(type, no0.e.t) ? true : Intrinsics.areEqual(type, no0.e.w) ? true : Intrinsics.areEqual(type, so0.e.CELL) ? CollectionsKt.listOf(this.d.f(type, getText(), startOffset, endOffset)) : super.b(type, startOffset, endOffset);
        }
    }

    public d(qo0.a flavour, boolean z, yo0.a cancellationToken) {
        Intrinsics.checkNotNullParameter(flavour, "flavour");
        Intrinsics.checkNotNullParameter(cancellationToken, "cancellationToken");
        this.flavour = flavour;
        this.assertionsEnabled = z;
        this.cancellationToken = cancellationToken;
    }

    private final oo0.a b(no0.a root, String text, boolean parseInlines) {
        g gVar = new g();
        e<?> eVarA = this.flavour.getMarkerProcessorFactory().a(gVar);
        g.a aVarE = gVar.e();
        for (c.a startPosition = new c(text).getStartPosition(); startPosition != null; startPosition = eVarA.o(startPosition)) {
            this.cancellationToken.a();
            gVar.f(startPosition.getGlobalPos());
        }
        gVar.f(text.length());
        eVarA.f();
        aVarE.a(root);
        return new h(parseInlines ? new a(this, text) : new oo0.b(text)).a(gVar.d());
    }

    private final oo0.a c(no0.a root, CharSequence text, int textStart, int textEnd) {
        xo0.c cVarC = this.flavour.c();
        xo0.c.m(cVarC, text, textStart, textEnd, 0, 8, null);
        dp0.c cVar = new dp0.c(cVarC);
        IntRange intRange = new IntRange(0, cVar.b().size());
        return new b(new oo0.b(text, this.cancellationToken), cVar, this.cancellationToken).a(CollectionsKt.plus((Collection) this.flavour.getSequentialParserManager().b(cVar, dp0.h.INSTANCE.a(cVar, intRange), this.cancellationToken), (Iterable) CollectionsKt.listOf(new dp0.f.Node(intRange, root))));
    }

    private final oo0.a d(no0.a root, int textStart, int textEnd) {
        return new oo0.e(root, CollectionsKt.listOf(new oo0.f(no0.e.b, textStart, textEnd)));
    }

    private final oo0.a g(no0.a root, String text) {
        return new oo0.e(root, CollectionsKt.listOf(d(no0.c.PARAGRAPH, 0, text.length())));
    }

    public final oo0.a a(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return e(no0.c.MARKDOWN_FILE, text, true);
    }

    public final oo0.a e(no0.a root, String text, boolean parseInlines) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            return b(root, text, parseInlines);
        } catch (no0.d e) {
            if (this.assertionsEnabled) {
                throw e;
            }
            return g(root, text);
        }
    }

    public final oo0.a f(no0.a root, CharSequence text, int textStart, int textEnd) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            return c(root, text, textStart, textEnd);
        } catch (no0.d e) {
            if (this.assertionsEnabled) {
                throw e;
            }
            return d(root, textStart, textEnd);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(qo0.a flavour) {
        this(flavour, true);
        Intrinsics.checkNotNullParameter(flavour, "flavour");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(qo0.a flavour, boolean z) {
        this(flavour, z, yo0.a.C0179a.a);
        Intrinsics.checkNotNullParameter(flavour, "flavour");
    }
}
