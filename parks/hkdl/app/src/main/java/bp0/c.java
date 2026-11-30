package bp0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\b\u001a\u00060\u0006R\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000b2\n\u0010\u000e\u001a\u00060\u0006R\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\u0006R\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00182\n\u0010\u000e\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010 ¨\u0006\""}, d2 = {"Lbp0/c;", "Lap0/c;", "Lzo0/b;", "myConstraints", "Lyo0/g;", "productionHolder", "Lyo0/c$a;", "Lyo0/c;", "startPosition", "<init>", "(Lzo0/b;Lyo0/g;Lyo0/c$a;)V", "", "f", "()Z", "pos", "c", "(Lyo0/c$a;)Z", "", "g", "(Lyo0/c$a;)I", "Lap0/b$a;", "j", "()Lap0/b$a;", "currentConstraints", "Lap0/b$c;", "h", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "Lno0/a;", "k", "()Lno0/a;", "e", "Lyo0/g;", "I", "realInterestingOffset", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodeBlockMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodeBlockMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/CodeBlockMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,81:1\n106#2,3:82\n110#2:86\n106#3:85\n*S KotlinDebug\n*F\n+ 1 CodeBlockMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/CodeBlockMarkerBlock\n*L\n51#1:82,3\n51#1:86\n51#1:85\n*E\n"})
public final class c extends ap0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final yo0.g productionHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int realInterestingOffset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(zo0.b myConstraints, yo0.g productionHolder, yo0.c.a startPosition) {
        super(myConstraints, productionHolder.e());
        Intrinsics.checkNotNullParameter(myConstraints, "myConstraints");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(startPosition, "startPosition");
        this.productionHolder = productionHolder;
        productionHolder.b(CollectionsKt.listOf(new dp0.f.Node(new IntRange(startPosition.getGlobalPos(), startPosition.g()), no0.e.c)));
        this.realInterestingOffset = -1;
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
        if (pos.getGlobalPos() >= this.realInterestingOffset && pos.getLocalPos() == -1) {
            xo0.a aVar = xo0.a.a;
            if (!(pos.getLocalPos() == -1)) {
                throw new no0.d("");
            }
            ap0.a aVar2 = ap0.a.a;
            yo0.c.a aVarB = aVar2.b(i(), pos);
            if (aVarB == null) {
                return ap0.b.c.INSTANCE.b();
            }
            zo0.b bVarA = zo0.c.a(i(), aVarB);
            yo0.c.a aVarM = aVarB.m(zo0.c.f(bVarA, aVarB.getCurrentLine()) + 1);
            if (aVarM != null) {
                Integer numA = aVarM.a();
                yo0.c.a aVarM2 = aVarM.m(numA != null ? numA.intValue() : 0);
                if (aVarM2 != null) {
                    if (!aVar2.d(aVarM2, bVarA)) {
                        return ap0.b.c.INSTANCE.b();
                    }
                    IntRange intRange = new IntRange(pos.getGlobalPos() + 1 + zo0.c.f(zo0.c.a(i(), pos), pos.getCurrentLine()), pos.g());
                    if (intRange.getLast() - intRange.getFirst() > 0) {
                        this.productionHolder.b(CollectionsKt.listOf(new dp0.f.Node(intRange, no0.e.c)));
                    }
                    this.realInterestingOffset = pos.g();
                    return ap0.b.c.INSTANCE.a();
                }
            }
            return ap0.b.c.INSTANCE.b();
        }
        return ap0.b.c.INSTANCE.a();
    }

    @Override // ap0.c
    protected ap0.b.a j() {
        return ap0.b.a.DONE;
    }

    @Override // ap0.c
    /* JADX INFO: renamed from: k */
    public no0.a getNodeType() {
        return no0.c.CODE_BLOCK;
    }
}
