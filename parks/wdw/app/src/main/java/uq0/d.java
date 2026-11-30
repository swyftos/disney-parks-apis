package uq0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\f2\n\u0010\u0013\u001a\u00060\u0011R\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00162\n\u0010\u0013\u001a\u00060\u0011R\u00020\u0012H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u001d2\n\u0010\u0013\u001a\u00060\u0011R\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0016\u0010*\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010)¨\u0006+"}, d2 = {"Luq0/d;", "Ltq0/c;", "Lsq0/b;", "myConstraints", "Lrq0/g;", "productionHolder", "", "fenceStart", "<init>", "(Lsq0/b;Lrq0/g;Ljava/lang/String;)V", "", "line", "", "m", "(Ljava/lang/CharSequence;)Z", "f", "()Z", "Lrq0/c$a;", "Lrq0/c;", "pos", "b", "(Lrq0/c$a;)Z", "", "g", "(Lrq0/c$a;)I", "Ltq0/b$a;", "j", "()Ltq0/b$a;", "currentConstraints", "Ltq0/b$c;", "h", "(Lrq0/c$a;Lsq0/b;)Ltq0/b$c;", "Lgq0/a;", "k", "()Lgq0/a;", "e", "Lrq0/g;", "Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "endLineRegex", "I", "realInterestingOffset", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodeFenceMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodeFenceMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/CodeFenceMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,80:1\n106#2,3:81\n110#2:85\n106#3:84\n*S KotlinDebug\n*F\n+ 1 CodeFenceMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/CodeFenceMarkerBlock\n*L\n46#1:81,3\n46#1:85\n46#1:84\n*E\n"})
public final class d extends tq0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final rq0.g productionHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final String fenceStart;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Regex endLineRegex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int realInterestingOffset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull sq0.b bVar, @NotNull rq0.g gVar, @NotNull String str) {
        super(bVar, gVar.e());
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        Intrinsics.checkNotNullParameter(str, "fenceStart");
        this.productionHolder = gVar;
        this.fenceStart = str;
        this.endLineRegex = new Regex("^ {0,3}" + str + "+ *$");
        this.realInterestingOffset = -1;
    }

    private final boolean m(CharSequence line) {
        return this.endLineRegex.matches(line);
    }

    @Override // tq0.b
    public boolean b(@NotNull rq0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return true;
    }

    @Override // tq0.b
    public boolean f() {
        return false;
    }

    @Override // tq0.c
    protected int g(@NotNull rq0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.g();
    }

    @Override // tq0.c
    @NotNull
    protected tq0.b.c h(@NotNull rq0.c.a pos, @NotNull sq0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        if (pos.getGlobalPos() >= this.realInterestingOffset && pos.getLocalPos() == -1) {
            qq0.a aVar = qq0.a.a;
            if (!(pos.getLocalPos() == -1)) {
                throw new gq0.d("");
            }
            sq0.b bVarA = sq0.c.a(i(), pos);
            if (!sq0.c.e(bVarA, i())) {
                return tq0.b.c.INSTANCE.b();
            }
            int iG = pos.g();
            this.realInterestingOffset = iG;
            if (m(sq0.c.c(bVarA, pos.getCurrentLine()))) {
                this.productionHolder.b(CollectionsKt.listOf(new wq0.f.Node(new IntRange(pos.getGlobalPos() + 1, pos.g()), gq0.e.H)));
                l(iG, tq0.b.c.INSTANCE.b());
            } else {
                IntRange intRange = new IntRange(Math.min(pos.getGlobalPos() + 1 + sq0.c.f(i(), pos.getCurrentLine()), iG), iG);
                if (intRange.getFirst() < intRange.getLast()) {
                    this.productionHolder.b(CollectionsKt.listOf(new wq0.f.Node(intRange, gq0.e.G)));
                }
            }
            return tq0.b.c.INSTANCE.a();
        }
        return tq0.b.c.INSTANCE.a();
    }

    @Override // tq0.c
    @NotNull
    protected tq0.b.a j() {
        return tq0.b.a.DONE;
    }

    @Override // tq0.c
    @NotNull
    /* JADX INFO: renamed from: k */
    public gq0.a getNodeType() {
        return gq0.c.CODE_FENCE;
    }
}
