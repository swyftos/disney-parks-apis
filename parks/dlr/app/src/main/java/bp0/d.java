package bp0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001eB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0013J-\u0010!\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$¨\u0006%"}, d2 = {"Lbp0/d;", "", "Lto0/a;", "flavour", "", "assertionsEnabled", "Lbp0/a;", "cancellationToken", "<init>", "(Lto0/a;ZLbp0/a;)V", "(Lto0/a;)V", "(Lto0/a;Z)V", "Lqo0/a;", "root", "", TextBundle.TEXT_ENTRY, "parseInlines", "Lro0/a;", "b", "(Lqo0/a;Ljava/lang/String;Z)Lro0/a;", "", "", "textStart", "textEnd", "c", "(Lqo0/a;Ljava/lang/CharSequence;II)Lro0/a;", "g", "(Lqo0/a;Ljava/lang/String;)Lro0/a;", "d", "(Lqo0/a;II)Lro0/a;", "a", "(Ljava/lang/String;)Lro0/a;", "e", "f", "Lto0/a;", "Z", "Lbp0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final to0.a flavour;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean assertionsEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final bp0.a cancellationToken;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lbp0/d$a;", "Lro0/b;", "", TextBundle.TEXT_ENTRY, "<init>", "(Lbp0/d;Ljava/lang/CharSequence;)V", "Lqo0/a;", "type", "", "startOffset", "endOffset", "", "Lro0/a;", "b", "(Lqo0/a;II)Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    private final class a extends ro0.b {
        final /* synthetic */ d d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull d dVar, CharSequence charSequence) {
            super(charSequence);
            Intrinsics.checkNotNullParameter(charSequence, TextBundle.TEXT_ENTRY);
            this.d = dVar;
        }

        @Override // ro0.b
        @NotNull
        public List<ro0.a> b(@NotNull qo0.a type, int startOffset, int endOffset) {
            Intrinsics.checkNotNullParameter(type, "type");
            return Intrinsics.areEqual(type, qo0.c.PARAGRAPH) ? true : Intrinsics.areEqual(type, qo0.e.t) ? true : Intrinsics.areEqual(type, qo0.e.w) ? true : Intrinsics.areEqual(type, vo0.e.CELL) ? CollectionsKt.listOf(this.d.f(type, getOrg.bouncycastle.i18n.TextBundle.TEXT_ENTRY java.lang.String(), startOffset, endOffset)) : super.b(type, startOffset, endOffset);
        }
    }

    public d(@NotNull to0.a aVar, boolean z, @NotNull bp0.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "flavour");
        Intrinsics.checkNotNullParameter(aVar2, "cancellationToken");
        this.flavour = aVar;
        this.assertionsEnabled = z;
        this.cancellationToken = aVar2;
    }

    private final ro0.a b(qo0.a root, String text, boolean parseInlines) {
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
        return new h(parseInlines ? new a(this, text) : new ro0.b(text)).a(gVar.d());
    }

    private final ro0.a c(qo0.a root, CharSequence text, int textStart, int textEnd) {
        ap0.c cVarC = this.flavour.c();
        ap0.c.m(cVarC, text, textStart, textEnd, 0, 8, null);
        gp0.c cVar = new gp0.c(cVarC);
        IntRange intRange = new IntRange(0, cVar.b().size());
        return new b(new ro0.b(text, this.cancellationToken), cVar, this.cancellationToken).a(CollectionsKt.plus(this.flavour.getSequentialParserManager().b(cVar, gp0.h.INSTANCE.a(cVar, intRange), this.cancellationToken), CollectionsKt.listOf(new gp0.f.Node(intRange, root))));
    }

    private final ro0.a d(qo0.a root, int textStart, int textEnd) {
        return new ro0.e(root, CollectionsKt.listOf(new ro0.f(qo0.e.b, textStart, textEnd)));
    }

    private final ro0.a g(qo0.a root, String text) {
        return new ro0.e(root, CollectionsKt.listOf(d(qo0.c.PARAGRAPH, 0, text.length())));
    }

    @NotNull
    public final ro0.a a(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
        return e(qo0.c.MARKDOWN_FILE, text, true);
    }

    @NotNull
    public final ro0.a e(@NotNull qo0.a root, @NotNull String text, boolean parseInlines) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
        try {
            return b(root, text, parseInlines);
        } catch (qo0.d e) {
            if (this.assertionsEnabled) {
                throw e;
            }
            return g(root, text);
        }
    }

    @NotNull
    public final ro0.a f(@NotNull qo0.a root, @NotNull CharSequence text, int textStart, int textEnd) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
        try {
            return c(root, text, textStart, textEnd);
        } catch (qo0.d e) {
            if (this.assertionsEnabled) {
                throw e;
            }
            return d(root, textStart, textEnd);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull to0.a aVar) {
        this(aVar, true);
        Intrinsics.checkNotNullParameter(aVar, "flavour");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull to0.a aVar, boolean z) {
        this(aVar, z, bp0.a.C0002a.a);
        Intrinsics.checkNotNullParameter(aVar, "flavour");
    }
}
