package z2;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002=AB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0004J\u001d\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001b¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\u00112\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0018\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010\u0013J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020.H\u0096\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b1\u0010,J\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020\u000202H\u0016¢\u0006\u0004\b3\u00104J\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u0002022\u0006\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00105J%\u00108\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\n¢\u0006\u0004\b:\u0010\u0004R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lz2/w;", "", "Landroidx/compose/ui/e$c;", "<init>", "()V", "Lz2/r;", "l", "()J", "", "depth", "", "u", "(I)V", "startDepth", "endDepth", "v", "(II)V", "", "p", "()Z", "d", "", "distanceFromEdge", "isInLayer", "s", "(FZ)Z", "node", "Lkotlin/Function0;", "childHitTest", "q", "(Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function0;)V", "x", "(Landroidx/compose/ui/e$c;FZLkotlin/jvm/functions/Function0;)V", "element", "k", "(Landroidx/compose/ui/e$c;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "index", "m", "(I)Landroidx/compose/ui/e$c;", "r", "(Landroidx/compose/ui/e$c;)I", "isEmpty", "", "iterator", "()Ljava/util/Iterator;", "t", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "clear", "Landroidx/collection/q0;", "", "a", "Landroidx/collection/q0;", "values", "Landroidx/collection/l0;", "b", "Landroidx/collection/l0;", "distanceFromEdgeAndFlags", "c", "I", "hitDepth", "o", "()I", "size", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHitTestResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n100#1:408\n113#1,10:409\n113#1,10:419\n113#1,10:429\n113#1,10:439\n113#1,10:449\n100#1:459\n113#1,10:460\n100#1:470\n113#1,10:471\n1863#2,2:481\n*S KotlinDebug\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n92#1:408\n92#1:409,10\n100#1:419,10\n131#1:429,10\n144#1:439,10\n156#1:449,10\n176#1:459\n176#1:460,10\n194#1:470\n194#1:471,10\n246#1:481,2\n*E\n"})
public final class w implements List<androidx.compose.ui.e.c>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.collection.q0<Object> values = new androidx.collection.q0<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.collection.l0 distanceFromEdgeAndFlags = new androidx.collection.l0(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int hitDepth = -1;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001eJ%\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u0014\u0010*\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010&¨\u0006+"}, d2 = {"Lz2/w$b;", "", "Landroidx/compose/ui/e$c;", "", "minIndex", "maxIndex", "<init>", "(Lz2/w;II)V", "element", "", "d", "(Landroidx/compose/ui/e$c;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "index", "e", "(I)Landroidx/compose/ui/e$c;", "h", "(Landroidx/compose/ui/e$c;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "i", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "a", "I", "getMinIndex", "()I", "b", "getMaxIndex", "g", "size", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHitTestResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1863#2,2:408\n*S KotlinDebug\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult$SubList\n*L\n320#1:408,2\n*E\n"})
    private final class b implements List<androidx.compose.ui.e.c>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int minIndex;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int maxIndex;

        public b(int i6, int i7) {
            this.minIndex = i6;
            this.maxIndex = i7;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i6, androidx.compose.ui.e.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i6, Collection<? extends androidx.compose.ui.e.c> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addFirst(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addLast(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof androidx.compose.ui.e.c) {
                return d((androidx.compose.ui.e.c) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@NotNull Collection<?> elements) {
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                if (!contains((androidx.compose.ui.e.c) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public boolean d(@NotNull androidx.compose.ui.e.c element) {
            return indexOf(element) != -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        @NotNull
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.compose.ui.e.c get(int index) {
            E eD = w.this.values.d(index + this.minIndex);
            Intrinsics.checkNotNull(eD, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (androidx.compose.ui.e.c) eD;
        }

        public int g() {
            return this.maxIndex - this.minIndex;
        }

        public int h(@NotNull androidx.compose.ui.e.c element) {
            int i6 = this.minIndex;
            int i7 = this.maxIndex;
            if (i6 > i7) {
                return -1;
            }
            while (!Intrinsics.areEqual(w.this.values.d(i6), element)) {
                if (i6 == i7) {
                    return -1;
                }
                i6++;
            }
            return i6 - this.minIndex;
        }

        public int i(@NotNull androidx.compose.ui.e.c element) {
            int i6 = this.maxIndex;
            int i7 = this.minIndex;
            if (i7 > i6) {
                return -1;
            }
            while (!Intrinsics.areEqual(w.this.values.d(i6), element)) {
                if (i6 == i7) {
                    return -1;
                }
                i6--;
            }
            return i6 - this.minIndex;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof androidx.compose.ui.e.c) {
                return h((androidx.compose.ui.e.c) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<androidx.compose.ui.e.c> iterator() {
            w wVar = w.this;
            int i6 = this.minIndex;
            return wVar.new a(i6, i6, this.maxIndex);
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof androidx.compose.ui.e.c) {
                return i((androidx.compose.ui.e.c) obj);
            }
            return -1;
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<androidx.compose.ui.e.c> listIterator() {
            w wVar = w.this;
            int i6 = this.minIndex;
            return wVar.new a(i6, i6, this.maxIndex);
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ androidx.compose.ui.e.c remove(int i6) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ Object removeFirst() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ Object removeLast() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<androidx.compose.ui.e.c> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ androidx.compose.ui.e.c set(int i6, androidx.compose.ui.e.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return g();
        }

        @Override // java.util.List
        public void sort(Comparator<? super androidx.compose.ui.e.c> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @NotNull
        public List<androidx.compose.ui.e.c> subList(int fromIndex, int toIndex) {
            w wVar = w.this;
            int i6 = this.minIndex;
            return wVar.new b(fromIndex + i6, i6 + toIndex);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends androidx.compose.ui.e.c> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<androidx.compose.ui.e.c> listIterator(int index) {
            w wVar = w.this;
            int i6 = this.minIndex;
            return wVar.new a(index + i6, i6, this.maxIndex);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.toArray(this, tArr);
        }
    }

    private final long l() {
        long jB = x.b(Float.POSITIVE_INFINITY, false, false, 4, null);
        int i6 = this.hitDepth + 1;
        int lastIndex = CollectionsKt.getLastIndex(this);
        if (i6 <= lastIndex) {
            while (true) {
                long jB2 = r.b(this.distanceFromEdgeAndFlags.a(i6));
                if (r.a(jB2, jB) < 0) {
                    jB = jB2;
                }
                if ((r.c(jB) < 0.0f && r.e(jB)) || i6 == lastIndex) {
                    break;
                }
                i6++;
            }
        }
        return jB;
    }

    private final void u(int depth) {
        this.values.B(depth);
        this.distanceFromEdgeAndFlags.h(depth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(int startDepth, int endDepth) {
        if (startDepth >= endDepth) {
            return;
        }
        this.values.C(startDepth, endDepth);
        this.distanceFromEdgeAndFlags.i(startDepth, endDepth);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i6, androidx.compose.ui.e.c cVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i6, Collection<? extends androidx.compose.ui.e.c> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.hitDepth = -1;
        this.values.u();
        this.distanceFromEdgeAndFlags.f();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof androidx.compose.ui.e.c) {
            return k((androidx.compose.ui.e.c) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@NotNull Collection<?> elements) {
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains((androidx.compose.ui.e.c) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        this.hitDepth = size() - 1;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof androidx.compose.ui.e.c) {
            return r((androidx.compose.ui.e.c) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.values.g();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<androidx.compose.ui.e.c> iterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    public boolean k(@NotNull androidx.compose.ui.e.c element) {
        return indexOf(element) != -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof androidx.compose.ui.e.c) {
            return t((androidx.compose.ui.e.c) obj);
        }
        return -1;
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<androidx.compose.ui.e.c> listIterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public androidx.compose.ui.e.c get(int index) {
        Object objD = this.values.d(index);
        Intrinsics.checkNotNull(objD, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (androidx.compose.ui.e.c) objD;
    }

    public int o() {
        return this.values.get_size();
    }

    public final boolean p() {
        long jL = l();
        return r.c(jL) < 0.0f && r.e(jL) && !r.d(jL);
    }

    public final void q(@NotNull androidx.compose.ui.e.c node, boolean isInLayer, @NotNull Function0<Unit> childHitTest) {
        if (this.hitDepth == CollectionsKt.getLastIndex(this)) {
            int i6 = this.hitDepth;
            v(this.hitDepth + 1, size());
            this.hitDepth++;
            this.values.n(node);
            this.distanceFromEdgeAndFlags.d(x.a(0.0f, isInLayer, true));
            childHitTest.invoke();
            this.hitDepth = i6;
            return;
        }
        long jL = l();
        int i7 = this.hitDepth;
        if (!r.d(jL)) {
            if (r.c(jL) > 0.0f) {
                int i8 = this.hitDepth;
                v(this.hitDepth + 1, size());
                this.hitDepth++;
                this.values.n(node);
                this.distanceFromEdgeAndFlags.d(x.a(0.0f, isInLayer, true));
                childHitTest.invoke();
                this.hitDepth = i8;
                return;
            }
            return;
        }
        this.hitDepth = CollectionsKt.getLastIndex(this);
        int i9 = this.hitDepth;
        v(this.hitDepth + 1, size());
        this.hitDepth++;
        this.values.n(node);
        this.distanceFromEdgeAndFlags.d(x.a(0.0f, isInLayer, true));
        childHitTest.invoke();
        this.hitDepth = i9;
        if (r.c(l()) < 0.0f) {
            v(i7 + 1, this.hitDepth + 1);
        }
        this.hitDepth = i7;
    }

    public int r(@NotNull androidx.compose.ui.e.c element) {
        int lastIndex = CollectionsKt.getLastIndex(this);
        if (lastIndex < 0) {
            return -1;
        }
        int i6 = 0;
        while (!Intrinsics.areEqual(this.values.d(i6), element)) {
            if (i6 == lastIndex) {
                return -1;
            }
            i6++;
        }
        return i6;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.ui.e.c remove(int i6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<androidx.compose.ui.e.c> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean s(float distanceFromEdge, boolean isInLayer) {
        if (this.hitDepth == CollectionsKt.getLastIndex(this)) {
            return true;
        }
        return r.a(l(), x.b(distanceFromEdge, isInLayer, false, 4, null)) > 0;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.ui.e.c set(int i6, androidx.compose.ui.e.c cVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return o();
    }

    @Override // java.util.List
    public void sort(Comparator<? super androidx.compose.ui.e.c> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public List<androidx.compose.ui.e.c> subList(int fromIndex, int toIndex) {
        return new b(fromIndex, toIndex);
    }

    public int t(@NotNull androidx.compose.ui.e.c element) {
        for (int lastIndex = CollectionsKt.getLastIndex(this); -1 < lastIndex; lastIndex--) {
            if (Intrinsics.areEqual(this.values.d(lastIndex), element)) {
                return lastIndex;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    public final void x(@NotNull androidx.compose.ui.e.c node, float distanceFromEdge, boolean isInLayer, @NotNull Function0<Unit> childHitTest) {
        if (this.hitDepth == CollectionsKt.getLastIndex(this)) {
            int i6 = this.hitDepth;
            v(this.hitDepth + 1, size());
            this.hitDepth++;
            this.values.n(node);
            this.distanceFromEdgeAndFlags.d(x.a(distanceFromEdge, isInLayer, false));
            childHitTest.invoke();
            this.hitDepth = i6;
            if (this.hitDepth + 1 == CollectionsKt.getLastIndex(this) || r.d(l())) {
                u(this.hitDepth + 1);
                return;
            }
            return;
        }
        long jL = l();
        int i7 = this.hitDepth;
        this.hitDepth = CollectionsKt.getLastIndex(this);
        int i8 = this.hitDepth;
        v(this.hitDepth + 1, size());
        this.hitDepth++;
        this.values.n(node);
        this.distanceFromEdgeAndFlags.d(x.a(distanceFromEdge, isInLayer, false));
        childHitTest.invoke();
        this.hitDepth = i8;
        long jL2 = l();
        if (this.hitDepth + 1 >= CollectionsKt.getLastIndex(this) || r.a(jL, jL2) <= 0) {
            v(this.hitDepth + 1, size());
        } else {
            v(i7 + 1, r.d(jL2) ? this.hitDepth + 2 : this.hitDepth + 1);
        }
        this.hitDepth = i7;
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends androidx.compose.ui.e.c> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<androidx.compose.ui.e.c> listIterator(int index) {
        return new a(this, index, 0, 0, 6, null);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Lz2/w$a;", "", "Landroidx/compose/ui/e$c;", "", "index", "minIndex", "maxIndex", "<init>", "(Lz2/w;III)V", "", "hasNext", "()Z", "hasPrevious", "b", "()Landroidx/compose/ui/e$c;", "nextIndex", "()I", "c", "previousIndex", "a", "I", "getIndex", "setIndex", "(I)V", "getMinIndex", "getMaxIndex", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements ListIterator<androidx.compose.ui.e.c>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private int index;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int minIndex;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int maxIndex;

        public a(int i6, int i7, int i8) {
            this.index = i6;
            this.minIndex = i7;
            this.maxIndex = i8;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(androidx.compose.ui.e.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.ListIterator, java.util.Iterator
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.compose.ui.e.c next() {
            androidx.collection.q0 q0Var = w.this.values;
            int i6 = this.index;
            this.index = i6 + 1;
            E eD = q0Var.d(i6);
            Intrinsics.checkNotNull(eD, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (androidx.compose.ui.e.c) eD;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.ListIterator
        @NotNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.compose.ui.e.c previous() {
            androidx.collection.q0 q0Var = w.this.values;
            int i6 = this.index - 1;
            this.index = i6;
            E eD = q0Var.d(i6);
            Intrinsics.checkNotNull(eD, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (androidx.compose.ui.e.c) eD;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.index < this.maxIndex;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.index > this.minIndex;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.index - this.minIndex;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.index - this.minIndex) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(androidx.compose.ui.e.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* synthetic */ a(w wVar, int i6, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0 : i6, (i9 & 2) != 0 ? 0 : i7, (i9 & 4) != 0 ? wVar.size() : i8);
        }
    }
}
