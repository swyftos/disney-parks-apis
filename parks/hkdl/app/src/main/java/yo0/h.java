package yo0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lyo0/h;", "Lyo0/i;", "Loo0/b;", "nodeBuilder", "<init>", "(Loo0/b;)V", "", "Loo0/a;", "childrenWithWhitespaces", "", "from", "to", "", "f", "(Ljava/util/List;II)V", "Lyo0/i$b;", "event", "Lyo0/i$a;", "currentNodeChildren", "d", "(Lyo0/i$b;Ljava/util/List;)V", "", "", "isTopmostNode", "c", "(Lyo0/i$b;Ljava/util/List;Z)Lyo0/i$a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class h extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(oo0.b nodeBuilder) {
        super(nodeBuilder);
        Intrinsics.checkNotNullParameter(nodeBuilder, "nodeBuilder");
    }

    private final void f(List<oo0.a> childrenWithWhitespaces, int from, int to) {
        if (from != to) {
            childrenWithWhitespaces.addAll(getNodeBuilder().b(no0.e.N, from, to));
        }
    }

    @Override // yo0.i
    protected i.a c(i.b event, List<i.a> currentNodeChildren, boolean isTopmostNode) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(currentNodeChildren, "currentNodeChildren");
        no0.a type = event.getInfo().getType();
        int first = event.getInfo().getRange().getFirst();
        int last = event.getInfo().getRange().getLast();
        if ((type instanceof no0.b) && ((no0.b) type).getIsToken()) {
            return new i.a((oo0.a) CollectionsKt.first((List) getNodeBuilder().b(type, first, last)), first, last);
        }
        ArrayList arrayList = new ArrayList(currentNodeChildren.size());
        i.a aVar = (i.a) CollectionsKt.firstOrNull((List) currentNodeChildren);
        f(arrayList, first, aVar != null ? aVar.getStartTokenIndex() : last);
        int size = currentNodeChildren.size();
        for (int i = 1; i < size; i++) {
            i.a aVar2 = currentNodeChildren.get(i - 1);
            i.a aVar3 = currentNodeChildren.get(i);
            arrayList.add(aVar2.getAstNode());
            f(arrayList, aVar2.getEndTokenIndex(), aVar3.getStartTokenIndex());
        }
        if (!currentNodeChildren.isEmpty()) {
            arrayList.add(((i.a) CollectionsKt.last((List) currentNodeChildren)).getAstNode());
            f(arrayList, ((i.a) CollectionsKt.last((List) currentNodeChildren)).getEndTokenIndex(), last);
        }
        return new i.a(getNodeBuilder().a(type, arrayList), first, last);
    }

    @Override // yo0.i
    protected void d(i.b event, List<i.a> currentNodeChildren) {
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
