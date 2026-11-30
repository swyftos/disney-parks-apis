package rq0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001:\u0002\u0010\rB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010\u0016\u001a\u00020\u0015H$¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0019H$¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lrq0/i;", "", "Lhq0/b;", "nodeBuilder", "Lrq0/a;", "cancellationToken", "<init>", "(Lhq0/b;Lrq0/a;)V", "(Lhq0/b;)V", "", "Lwq0/f$a;", "production", "Lrq0/i$b;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lhq0/a;", "a", "(Ljava/util/List;)Lhq0/a;", "event", "Lrq0/i$a;", "currentNodeChildren", "", "isTopmostNode", "c", "(Lrq0/i$b;Ljava/util/List;Z)Lrq0/i$a;", "", "", "d", "(Lrq0/i$b;Ljava/util/List;)V", "Lhq0/b;", "e", "()Lhq0/b;", "Lrq0/a;", "getCancellationToken", "()Lrq0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTreeBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeBuilder.kt\norg/intellij/markdown/parser/TreeBuilder\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,127:1\n107#2,4:128\n107#2,4:132\n107#2,4:136\n106#2,3:140\n110#2:144\n106#3:143\n*S KotlinDebug\n*F\n+ 1 TreeBuilder.kt\norg/intellij/markdown/parser/TreeBuilder\n*L\n22#1:128,4\n23#1:132,4\n41#1:136,4\n51#1:140,3\n51#1:144\n51#1:143\n*E\n"})
public abstract class i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final hq0.b nodeBuilder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final rq0.a cancellationToken;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Lrq0/i$a;", "", "Lhq0/a;", "astNode", "", "startTokenIndex", "endTokenIndex", "<init>", "(Lhq0/a;II)V", "a", "Lhq0/a;", "()Lhq0/a;", "b", "I", "c", "()I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    protected static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final hq0.a astNode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int startTokenIndex;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int endTokenIndex;

        public a(@NotNull hq0.a aVar, int i, int i2) {
            Intrinsics.checkNotNullParameter(aVar, "astNode");
            this.astNode = aVar;
            this.startTokenIndex = i;
            this.endTokenIndex = i2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final hq0.a getAstNode() {
            return this.astNode;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getEndTokenIndex() {
            return this.endTokenIndex;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getStartTokenIndex() {
            return this.startTokenIndex;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"Lrq0/i$b;", "", "", "position", "timeClosed", "Lwq0/f$a;", "info", "<init>", "(IILwq0/f$a;)V", "", "f", "()Z", "e", "other", "a", "(Lrq0/i$b;)I", "", "toString", "()Ljava/lang/String;", "I", "d", "()I", "b", "getTimeClosed", "c", "Lwq0/f$a;", "()Lwq0/f$a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    protected static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int position;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int timeClosed;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final wq0.f.Node info;

        public b(int i, int i2, @NotNull wq0.f.Node node) {
            Intrinsics.checkNotNullParameter(node, "info");
            this.position = i;
            this.timeClosed = i2;
            this.info = node;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NotNull b other) {
            Intrinsics.checkNotNullParameter(other, "other");
            int i = this.position;
            int i2 = other.position;
            if (i != i2) {
                return i - i2;
            }
            if (f() != other.f()) {
                return f() ? 1 : -1;
            }
            int first = (this.info.getRange().getFirst() + this.info.getRange().getLast()) - (other.info.getRange().getFirst() + other.info.getRange().getLast());
            if (first != 0) {
                return (e() || other.e()) ? first : -first;
            }
            int i3 = this.timeClosed - other.timeClosed;
            return f() ? -i3 : i3;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final wq0.f.Node getInfo() {
            return this.info;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public final boolean e() {
            return this.info.getRange().getFirst() == this.info.getRange().getLast();
        }

        public final boolean f() {
            return this.info.getRange().getLast() != this.position;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(f() ? "Open" : "Close");
            sb.append(": ");
            sb.append(this.position);
            sb.append(" (");
            sb.append(this.info);
            sb.append(')');
            return sb.toString();
        }
    }

    public i(@NotNull hq0.b bVar, @NotNull rq0.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "nodeBuilder");
        Intrinsics.checkNotNullParameter(aVar, "cancellationToken");
        this.nodeBuilder = bVar;
        this.cancellationToken = aVar;
    }

    private final List<b> b(List<wq0.f.Node> production) {
        ArrayList arrayList = new ArrayList();
        int size = production.size();
        for (int i = 0; i < size; i++) {
            this.cancellationToken.a();
            wq0.f.Node node = production.get(i);
            int first = node.getRange().getFirst();
            int last = node.getRange().getLast();
            arrayList.add(new b(first, i, node));
            if (last != first) {
                arrayList.add(new b(last, i, node));
            }
        }
        CollectionsKt.sort(arrayList);
        return arrayList;
    }

    @NotNull
    public final hq0.a a(@NotNull List<wq0.f.Node> production) {
        List<a> arrayList;
        Intrinsics.checkNotNullParameter(production, "production");
        List<b> listB = b(production);
        qq0.d dVar = new qq0.d();
        qq0.a aVar = qq0.a.a;
        List<b> list = listB;
        if (list.isEmpty()) {
            throw new gq0.d("nonsense");
        }
        if (!Intrinsics.areEqual(((b) CollectionsKt.first(listB)).getInfo(), ((b) CollectionsKt.last(listB)).getInfo())) {
            throw new gq0.d("more than one root?\nfirst: " + ((b) CollectionsKt.first(listB)).getInfo() + "\nlast: " + ((b) CollectionsKt.last(listB)).getInfo());
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            this.cancellationToken.a();
            b bVar = listB.get(i);
            d(bVar, dVar.isEmpty() ? null : (List) ((Pair) dVar.peek()).getSecond());
            if (bVar.f()) {
                dVar.push(new Pair(bVar, new ArrayList()));
            } else {
                if (bVar.e()) {
                    arrayList = new ArrayList<>();
                } else {
                    Pair pair = (Pair) dVar.pop();
                    qq0.a aVar2 = qq0.a.a;
                    if (!Intrinsics.areEqual(((b) pair.getFirst()).getInfo(), bVar.getInfo())) {
                        throw new gq0.d("Intersecting parsed nodes detected: " + ((b) pair.getFirst()).getInfo() + " vs " + bVar.getInfo());
                    }
                    arrayList = (List) pair.getSecond();
                }
                boolean zIsEmpty = dVar.isEmpty();
                a aVarC = c(bVar, arrayList, zIsEmpty);
                if (zIsEmpty) {
                    qq0.a aVar3 = qq0.a.a;
                    if (i + 1 == listB.size()) {
                        return aVarC.getAstNode();
                    }
                    throw new gq0.d("");
                }
                ((List) ((Pair) dVar.peek()).getSecond()).add(aVarC);
            }
        }
        throw new AssertionError("markers stack should close some time thus would not be here!");
    }

    @NotNull
    protected abstract a c(@NotNull b event, @NotNull List<a> currentNodeChildren, boolean isTopmostNode);

    protected abstract void d(@NotNull b event, @Nullable List<a> currentNodeChildren);

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    protected final hq0.b getNodeBuilder() {
        return this.nodeBuilder;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@NotNull hq0.b bVar) {
        this(bVar, rq0.a.C0034a.a);
        Intrinsics.checkNotNullParameter(bVar, "nodeBuilder");
    }
}
