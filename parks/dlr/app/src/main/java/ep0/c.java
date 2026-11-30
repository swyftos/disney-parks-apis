package ep0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\b\u001a\u00060\u0006R\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000b2\n\u0010\u000e\u001a\u00060\u0006R\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\u0006R\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00182\n\u0010\u000e\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010 ¨\u0006\""}, d2 = {"Lep0/c;", "Ldp0/c;", "Lcp0/b;", "myConstraints", "Lbp0/g;", "productionHolder", "Lbp0/c$a;", "Lbp0/c;", "startPosition", "<init>", "(Lcp0/b;Lbp0/g;Lbp0/c$a;)V", "", "f", "()Z", "pos", "d", "(Lbp0/c$a;)Z", "", "g", "(Lbp0/c$a;)I", "Ldp0/b$a;", "j", "()Ldp0/b$a;", "currentConstraints", "Ldp0/b$c;", "h", "(Lbp0/c$a;Lcp0/b;)Ldp0/b$c;", "Lqo0/a;", "k", "()Lqo0/a;", "e", "Lbp0/g;", "I", "realInterestingOffset", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodeBlockMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodeBlockMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/CodeBlockMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,81:1\n106#2,3:82\n110#2:86\n106#3:85\n*S KotlinDebug\n*F\n+ 1 CodeBlockMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/CodeBlockMarkerBlock\n*L\n51#1:82,3\n51#1:86\n51#1:85\n*E\n"})
public final class c extends dp0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final bp0.g productionHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int realInterestingOffset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull cp0.b bVar, @NotNull bp0.g gVar, @NotNull bp0.c.a aVar) {
        super(bVar, gVar.e());
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        Intrinsics.checkNotNullParameter(aVar, "startPosition");
        this.productionHolder = gVar;
        gVar.b(CollectionsKt.listOf(new gp0.f.Node(new IntRange(aVar.getGlobalPos(), aVar.g()), qo0.e.c)));
        this.realInterestingOffset = -1;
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
        if (pos.getGlobalPos() >= this.realInterestingOffset && pos.getLocalPos() == -1) {
            ap0.a aVar = ap0.a.a;
            if (!(pos.getLocalPos() == -1)) {
                throw new qo0.d("");
            }
            dp0.a aVar2 = dp0.a.a;
            bp0.c.a aVarB = aVar2.b(i(), pos);
            if (aVarB == null) {
                return dp0.b.c.INSTANCE.b();
            }
            cp0.b bVarA = cp0.c.a(i(), aVarB);
            bp0.c.a aVarM = aVarB.m(cp0.c.f(bVarA, aVarB.getCurrentLine()) + 1);
            if (aVarM != null) {
                Integer numA = aVarM.a();
                bp0.c.a aVarM2 = aVarM.m(numA != null ? numA.intValue() : 0);
                if (aVarM2 != null) {
                    if (!aVar2.d(aVarM2, bVarA)) {
                        return dp0.b.c.INSTANCE.b();
                    }
                    IntRange intRange = new IntRange(pos.getGlobalPos() + 1 + cp0.c.f(cp0.c.a(i(), pos), pos.getCurrentLine()), pos.g());
                    if (intRange.getLast() - intRange.getFirst() > 0) {
                        this.productionHolder.b(CollectionsKt.listOf(new gp0.f.Node(intRange, qo0.e.c)));
                    }
                    this.realInterestingOffset = pos.g();
                    return dp0.b.c.INSTANCE.a();
                }
            }
            return dp0.b.c.INSTANCE.b();
        }
        return dp0.b.c.INSTANCE.a();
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
        return qo0.c.CODE_BLOCK;
    }
}
