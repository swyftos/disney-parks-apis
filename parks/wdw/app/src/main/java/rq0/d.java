package rq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001eB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0013J-\u0010!\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$¨\u0006%"}, d2 = {"Lrq0/d;", "", "Ljq0/a;", "flavour", "", "assertionsEnabled", "Lrq0/a;", "cancellationToken", "<init>", "(Ljq0/a;ZLrq0/a;)V", "(Ljq0/a;)V", "(Ljq0/a;Z)V", "Lgq0/a;", "root", "", "text", "parseInlines", "Lhq0/a;", "b", "(Lgq0/a;Ljava/lang/String;Z)Lhq0/a;", "", "", "textStart", "textEnd", "c", "(Lgq0/a;Ljava/lang/CharSequence;II)Lhq0/a;", "g", "(Lgq0/a;Ljava/lang/String;)Lhq0/a;", "d", "(Lgq0/a;II)Lhq0/a;", "a", "(Ljava/lang/String;)Lhq0/a;", "e", "f", "Ljq0/a;", "Z", "Lrq0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final jq0.a flavour;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean assertionsEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final rq0.a cancellationToken;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lrq0/d$a;", "Lhq0/b;", "", "text", "<init>", "(Lrq0/d;Ljava/lang/CharSequence;)V", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "startOffset", "endOffset", "", "Lhq0/a;", "b", "(Lgq0/a;II)Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    private final class a extends hq0.b {
        final /* synthetic */ d d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull d dVar, CharSequence charSequence) {
            super(charSequence);
            Intrinsics.checkNotNullParameter(charSequence, "text");
            this.d = dVar;
        }

        @Override // hq0.b
        @NotNull
        public List<hq0.a> b(@NotNull gq0.a type, int startOffset, int endOffset) {
            Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
            return Intrinsics.areEqual(type, gq0.c.PARAGRAPH) ? true : Intrinsics.areEqual(type, gq0.e.t) ? true : Intrinsics.areEqual(type, gq0.e.w) ? true : Intrinsics.areEqual(type, lq0.e.CELL) ? CollectionsKt.listOf(this.d.f(type, getText(), startOffset, endOffset)) : super.b(type, startOffset, endOffset);
        }
    }

    public d(@NotNull jq0.a aVar, boolean z, @NotNull rq0.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "flavour");
        Intrinsics.checkNotNullParameter(aVar2, "cancellationToken");
        this.flavour = aVar;
        this.assertionsEnabled = z;
        this.cancellationToken = aVar2;
    }

    private final hq0.a b(gq0.a root, String text, boolean parseInlines) {
        g gVar = new g();
        e<?> eVarA = this.flavour.b().a(gVar);
        g.a aVarE = gVar.e();
        for (c.a startPosition = new c(text).getStartPosition(); startPosition != null; startPosition = eVarA.o(startPosition)) {
            this.cancellationToken.a();
            gVar.f(startPosition.getGlobalPos());
        }
        gVar.f(text.length());
        eVarA.f();
        aVarE.a(root);
        return new h(parseInlines ? new a(this, text) : new hq0.b(text)).a(gVar.d());
    }

    private final hq0.a c(gq0.a root, CharSequence text, int textStart, int textEnd) {
        qq0.c cVarC = this.flavour.c();
        qq0.c.m(cVarC, text, textStart, textEnd, 0, 8, null);
        wq0.c cVar = new wq0.c(cVarC);
        IntRange intRange = new IntRange(0, cVar.b().size());
        return new b(new hq0.b(text, this.cancellationToken), cVar, this.cancellationToken).a(CollectionsKt.plus(this.flavour.a().b(cVar, wq0.h.INSTANCE.a(cVar, intRange), this.cancellationToken), CollectionsKt.listOf(new wq0.f.Node(intRange, root))));
    }

    private final hq0.a d(gq0.a root, int textStart, int textEnd) {
        return new hq0.e(root, CollectionsKt.listOf(new hq0.f(gq0.e.b, textStart, textEnd)));
    }

    private final hq0.a g(gq0.a root, String text) {
        return new hq0.e(root, CollectionsKt.listOf(d(gq0.c.PARAGRAPH, 0, text.length())));
    }

    @NotNull
    public final hq0.a a(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return e(gq0.c.MARKDOWN_FILE, text, true);
    }

    @NotNull
    public final hq0.a e(@NotNull gq0.a root, @NotNull String text, boolean parseInlines) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            return b(root, text, parseInlines);
        } catch (gq0.d e) {
            if (this.assertionsEnabled) {
                throw e;
            }
            return g(root, text);
        }
    }

    @NotNull
    public final hq0.a f(@NotNull gq0.a root, @NotNull CharSequence text, int textStart, int textEnd) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            return c(root, text, textStart, textEnd);
        } catch (gq0.d e) {
            if (this.assertionsEnabled) {
                throw e;
            }
            return d(root, textStart, textEnd);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull jq0.a aVar) {
        this(aVar, true);
        Intrinsics.checkNotNullParameter(aVar, "flavour");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull jq0.a aVar, boolean z) {
        this(aVar, z, rq0.a.C0034a.a);
        Intrinsics.checkNotNullParameter(aVar, "flavour");
    }
}
