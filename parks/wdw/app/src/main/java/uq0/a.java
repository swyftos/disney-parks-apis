package uq0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00112\n\u0010\u0016\u001a\u00060\u0014R\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\b2\n\u0010\u0016\u001a\u00060\u0014R\u00020\u0015H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\n\u0010\u0016\u001a\u00060\u0014R\u00020\u00152\u0006\u0010 \u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Luq0/a;", "Ltq0/c;", "Lsq0/b;", "myConstraints", "Lrq0/g;", "productionHolder", "Lkotlin/ranges/IntRange;", "headerRange", "", "tailStartPos", "endOfLinePos", "<init>", "(Lsq0/b;Lrq0/g;Lkotlin/ranges/IntRange;II)V", "headerSize", "Lgq0/a;", "m", "(I)Lgq0/a;", "", "f", "()Z", "Lrq0/c$a;", "Lrq0/c;", "pos", "b", "(Lrq0/c$a;)Z", "k", "()Lgq0/a;", "Ltq0/b$a;", "j", "()Ltq0/b$a;", "g", "(Lrq0/c$a;)I", "currentConstraints", "Ltq0/b$c;", "h", "(Lrq0/c$a;Lsq0/b;)Ltq0/b$c;", "e", "Lgq0/a;", "nodeType", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class a extends tq0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final gq0.a nodeType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull sq0.b bVar, @NotNull rq0.g gVar, @NotNull IntRange intRange, int i, int i2) {
        super(bVar, gVar.e());
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        Intrinsics.checkNotNullParameter(intRange, "headerRange");
        int currentPosition = gVar.getCurrentPosition();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        IntRange intRange2 = new IntRange(intRange.getFirst() + currentPosition, intRange.getLast() + currentPosition + 1);
        gq0.a aVar = gq0.e.s;
        listCreateListBuilder.add(new wq0.f.Node(intRange2, aVar));
        if (intRange.getLast() + currentPosition + 1 != i) {
            listCreateListBuilder.add(new wq0.f.Node(new IntRange(currentPosition + intRange.getLast() + 1, i), gq0.e.t));
        }
        if (i != i2) {
            listCreateListBuilder.add(new wq0.f.Node(new IntRange(i, i2), aVar));
        }
        gVar.b(CollectionsKt.build(listCreateListBuilder));
        this.nodeType = m((intRange.getLast() - intRange.getFirst()) + 1);
    }

    private final gq0.a m(int headerSize) {
        switch (headerSize) {
            case 1:
                return gq0.c.ATX_1;
            case 2:
                return gq0.c.ATX_2;
            case 3:
                return gq0.c.ATX_3;
            case 4:
                return gq0.c.ATX_4;
            case 5:
                return gq0.c.ATX_5;
            case 6:
                return gq0.c.ATX_6;
            default:
                return gq0.c.ATX_6;
        }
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
        return pos.getLocalPos() == -1 ? new tq0.b.c(tq0.b.a.DROP, tq0.b.a.DONE, tq0.b.EnumC0106b.PROPAGATE) : tq0.b.c.INSTANCE.a();
    }

    @Override // tq0.c
    @NotNull
    protected tq0.b.a j() {
        return tq0.b.a.DONE;
    }

    @Override // tq0.c
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public gq0.a getNodeType() {
        return this.nodeType;
    }
}
