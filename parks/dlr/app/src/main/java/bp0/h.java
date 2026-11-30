package bp0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lbp0/h;", "Lbp0/i;", "Lro0/b;", "nodeBuilder", "<init>", "(Lro0/b;)V", "", "Lro0/a;", "childrenWithWhitespaces", "", "from", "to", "", "f", "(Ljava/util/List;II)V", "Lbp0/i$b;", "event", "Lbp0/i$a;", "currentNodeChildren", "d", "(Lbp0/i$b;Ljava/util/List;)V", "", "", "isTopmostNode", "c", "(Lbp0/i$b;Ljava/util/List;Z)Lbp0/i$a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class h extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull ro0.b bVar) {
        super(bVar);
        Intrinsics.checkNotNullParameter(bVar, "nodeBuilder");
    }

    private final void f(List<ro0.a> childrenWithWhitespaces, int from, int to) {
        if (from != to) {
            childrenWithWhitespaces.addAll(getNodeBuilder().b(qo0.e.N, from, to));
        }
    }

    @Override // bp0.i
    @NotNull
    protected i.a c(@NotNull i.b event, @NotNull List<i.a> currentNodeChildren, boolean isTopmostNode) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(currentNodeChildren, "currentNodeChildren");
        qo0.a type = event.getInfo().getType();
        int first = event.getInfo().getRange().getFirst();
        int last = event.getInfo().getRange().getLast();
        if ((type instanceof qo0.b) && ((qo0.b) type).getIsToken()) {
            return new i.a((ro0.a) CollectionsKt.first(getNodeBuilder().b(type, first, last)), first, last);
        }
        ArrayList arrayList = new ArrayList(currentNodeChildren.size());
        i.a aVar = (i.a) CollectionsKt.firstOrNull(currentNodeChildren);
        f(arrayList, first, aVar != null ? aVar.getStartTokenIndex() : last);
        int size = currentNodeChildren.size();
        for (int i = 1; i < size; i++) {
            i.a aVar2 = currentNodeChildren.get(i - 1);
            i.a aVar3 = currentNodeChildren.get(i);
            arrayList.add(aVar2.getAstNode());
            f(arrayList, aVar2.getEndTokenIndex(), aVar3.getStartTokenIndex());
        }
        if (!currentNodeChildren.isEmpty()) {
            arrayList.add(((i.a) CollectionsKt.last(currentNodeChildren)).getAstNode());
            f(arrayList, ((i.a) CollectionsKt.last(currentNodeChildren)).getEndTokenIndex(), last);
        }
        return new i.a(getNodeBuilder().a(type, arrayList), first, last);
    }

    @Override // bp0.i
    protected void d(@NotNull i.b event, @Nullable List<i.a> currentNodeChildren) {
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
