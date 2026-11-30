package bp0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00112\n\u0010\u0016\u001a\u00060\u0014R\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\b2\n\u0010\u0016\u001a\u00060\u0014R\u00020\u0015H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\n\u0010\u0016\u001a\u00060\u0014R\u00020\u00152\u0006\u0010 \u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lbp0/a;", "Lap0/c;", "Lzo0/b;", "myConstraints", "Lyo0/g;", "productionHolder", "Lkotlin/ranges/IntRange;", "headerRange", "", "tailStartPos", "endOfLinePos", "<init>", "(Lzo0/b;Lyo0/g;Lkotlin/ranges/IntRange;II)V", "headerSize", "Lno0/a;", "m", "(I)Lno0/a;", "", "f", "()Z", "Lyo0/c$a;", "Lyo0/c;", "pos", "c", "(Lyo0/c$a;)Z", "k", "()Lno0/a;", "Lap0/b$a;", "j", "()Lap0/b$a;", "g", "(Lyo0/c$a;)I", "currentConstraints", "Lap0/b$c;", "h", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "e", "Lno0/a;", "nodeType", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class a extends ap0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final no0.a nodeType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(zo0.b myConstraints, yo0.g productionHolder, IntRange headerRange, int i, int i2) {
        super(myConstraints, productionHolder.e());
        Intrinsics.checkNotNullParameter(myConstraints, "myConstraints");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(headerRange, "headerRange");
        int currentPosition = productionHolder.getCurrentPosition();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        IntRange intRange = new IntRange(headerRange.getFirst() + currentPosition, headerRange.getLast() + currentPosition + 1);
        no0.a aVar = no0.e.s;
        listCreateListBuilder.add(new dp0.f.Node(intRange, aVar));
        if (headerRange.getLast() + currentPosition + 1 != i) {
            listCreateListBuilder.add(new dp0.f.Node(new IntRange(currentPosition + headerRange.getLast() + 1, i), no0.e.t));
        }
        if (i != i2) {
            listCreateListBuilder.add(new dp0.f.Node(new IntRange(i, i2), aVar));
        }
        productionHolder.b(CollectionsKt.build(listCreateListBuilder));
        this.nodeType = m((headerRange.getLast() - headerRange.getFirst()) + 1);
    }

    private final no0.a m(int headerSize) {
        switch (headerSize) {
            case 1:
                return no0.c.ATX_1;
            case 2:
                return no0.c.ATX_2;
            case 3:
                return no0.c.ATX_3;
            case 4:
                return no0.c.ATX_4;
            case 5:
                return no0.c.ATX_5;
            case 6:
                return no0.c.ATX_6;
            default:
                return no0.c.ATX_6;
        }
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
        return pos.getLocalPos() == -1 ? new ap0.b.c(ap0.b.a.DROP, ap0.b.a.DONE, ap0.b.EnumC0007b.PROPAGATE) : ap0.b.c.INSTANCE.a();
    }

    @Override // ap0.c
    protected ap0.b.a j() {
        return ap0.b.a.DONE;
    }

    @Override // ap0.c
    /* JADX INFO: renamed from: k, reason: from getter */
    public no0.a getNodeType() {
        return this.nodeType;
    }
}
