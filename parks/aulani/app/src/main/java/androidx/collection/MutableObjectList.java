package androidx.collection;

import androidx.autofill.HintConstants;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ObjectList.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0003;<=B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000b\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014J\u0019\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J#\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018J\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019J\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bJ\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eJ\u0006\u0010\u001f\u001a\u00020\u000fJ\u0011\u0010 \u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0004H\u0086\bJ\u0016\u0010!\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0086\n¢\u0006\u0002\u0010\"J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0086\u0002J\u001c\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0086\u0002¢\u0006\u0002\u0010#J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\u0002J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0086\u0002J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0086\u0002J\u0016\u0010$\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0086\n¢\u0006\u0002\u0010\"J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0086\u0002J\u001c\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0086\u0002¢\u0006\u0002\u0010#J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\u0002J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0086\u0002J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0086\u0002J\u0013\u0010%\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014J\u0019\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0002\u0010\u0016J\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019J\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bJ\u0015\u0010'\u001a\u00028\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0004¢\u0006\u0002\u0010(J/\u0010)\u001a\u00020\u000f2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\f0+H\u0086\bø\u0001\u0000J\u001a\u0010.\u001a\u00020\u000f2\b\b\u0001\u0010/\u001a\u00020\u00042\b\b\u0001\u00100\u001a\u00020\u0004J%\u00101\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00042\u000e\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030\u0015H\u0001¢\u0006\u0002\u00104J\u0014\u00105\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0019\u00105\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0002\u0010\u0016J\u0014\u00105\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018J\u0014\u00105\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019J\u0014\u00105\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bJ \u00106\u001a\u00028\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0010\u00109\u001a\u00020\u000f2\b\b\u0002\u0010:\u001a\u00020\u0004R\u0012\u0010\u0006\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006>"}, d2 = {"Landroidx/collection/MutableObjectList;", "E", "Landroidx/collection/ObjectList;", "initialCapacity", "", "(I)V", "capacity", "getCapacity", "()I", "list", "Landroidx/collection/MutableObjectList$ObjectListMutableList;", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "Landroidx/collection/ScatterSet;", "", "([Ljava/lang/Object;)Z", "(I[Ljava/lang/Object;)Z", "", "", "", "Lkotlin/sequences/Sequence;", "asList", "asMutableList", "", "clear", "ensureCapacity", "minusAssign", "(Ljava/lang/Object;)V", "([Ljava/lang/Object;)V", "plusAssign", "remove", "removeAll", "removeAt", "(I)Ljava/lang/Object;", "removeIf", "predicate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "removeRange", "start", "end", "resizeStorage", "oldContent", "", "(I[Ljava/lang/Object;)V", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "throwIndexOutOfBoundsInclusiveException", "trim", "minCapacity", "MutableObjectListIterator", "ObjectListMutableList", "SubList", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MutableObjectList<E> extends ObjectList<E> {
    private ObjectListMutableList<E> list;

    /* JADX INFO: compiled from: ObjectList.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fJ\t\u0010\r\u001a\u00020\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0010\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\r\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0011J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\nH\u0016J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/collection/MutableObjectList$MutableObjectListIterator;", "T", "", "list", "", "index", "", "(Ljava/util/List;I)V", "prevIndex", "add", "", "element", "(Ljava/lang/Object;)V", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "previous", "previousIndex", "remove", "set", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class MutableObjectListIterator<T> implements ListIterator<T>, KMutableListIterator {
        private final List<T> list;
        private int prevIndex;

        public MutableObjectListIterator(List<T> r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "list");
            this.list = r2;
            this.prevIndex = r3 - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.prevIndex >= (this.list.size() - 1)) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            List<T> r0 = this.list;
            int r1 = this.prevIndex + 1;
            this.prevIndex = r1;
            return r0.get(r1);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.list.remove(this.prevIndex);
            this.prevIndex--;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.prevIndex < 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.prevIndex + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            List<T> r0 = this.list;
            int r1 = this.prevIndex;
            this.prevIndex = r1 - 1;
            return r0.get(r1);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.prevIndex;
        }

        @Override // java.util.ListIterator
        public void add(T r3) {
            List<T> r0 = this.list;
            int r1 = this.prevIndex + 1;
            this.prevIndex = r1;
            r0.add(r1, r3);
        }

        @Override // java.util.ListIterator
        public void set(T r2) {
            this.list.set(this.prevIndex, r2);
        }
    }

    /* JADX INFO: compiled from: ObjectList.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rJ\u001d\u0010\n\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0016\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\rJ\u0016\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0016\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u000bH\u0016J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001dH\u0096\u0002J\u0015\u0010\u001e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rJ\u0016\u0010\"\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0015\u0010#\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\u0018J\u0016\u0010$\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u001e\u0010%\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006*"}, d2 = {"Landroidx/collection/MutableObjectList$ObjectListMutableList;", "T", "", "objectList", "Landroidx/collection/MutableObjectList;", "(Landroidx/collection/MutableObjectList;)V", "size", "", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class ObjectListMutableList<T> implements List<T>, KMutableList {
        private final MutableObjectList<T> objectList;

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] r2) {
            Intrinsics.checkNotNullParameter(r2, "array");
            return (T[]) CollectionToArray.toArray(this, r2);
        }

        public ObjectListMutableList(MutableObjectList<T> r2) {
            Intrinsics.checkNotNullParameter(r2, "objectList");
            this.objectList = r2;
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int r1) {
            return removeAt(r1);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        public int getSize() {
            return this.objectList.getSize();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object r1) {
            return this.objectList.contains(r1);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection<? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "elements");
            return this.objectList.containsAll(r2);
        }

        @Override // java.util.List
        public T get(int r2) {
            ObjectListKt.access$checkIndex(this, r2);
            return this.objectList.get(r2);
        }

        @Override // java.util.List
        public int indexOf(Object r1) {
            return this.objectList.indexOf(r1);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.objectList.isEmpty();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object r1) {
            return this.objectList.lastIndexOf(r1);
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T r1) {
            return this.objectList.add(r1);
        }

        @Override // java.util.List
        public void add(int r1, T r2) {
            this.objectList.add(r1, r2);
        }

        @Override // java.util.List
        public boolean addAll(int r2, Collection<? extends T> r3) {
            Intrinsics.checkNotNullParameter(r3, "elements");
            return this.objectList.addAll(r2, r3);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends T> r2) {
            Intrinsics.checkNotNullParameter(r2, "elements");
            return this.objectList.addAll(r2);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.objectList.clear();
        }

        @Override // java.util.List
        public ListIterator<T> listIterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public ListIterator<T> listIterator(int r2) {
            return new MutableObjectListIterator(this, r2);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object r1) {
            return this.objectList.remove(r1);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "elements");
            return this.objectList.removeAll(r2);
        }

        public T removeAt(int r2) {
            ObjectListKt.access$checkIndex(this, r2);
            return this.objectList.removeAt(r2);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "elements");
            return this.objectList.retainAll(r2);
        }

        @Override // java.util.List
        public T set(int r2, T r3) {
            ObjectListKt.access$checkIndex(this, r2);
            return this.objectList.set(r2, r3);
        }

        @Override // java.util.List
        public List<T> subList(int r2, int r3) {
            ObjectListMutableList<T> r1 = this;
            ObjectListKt.access$checkSubIndex(r1, r2, r3);
            return new SubList(r1, r2, r3);
        }
    }

    /* JADX INFO: compiled from: ObjectList.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0016\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0017\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0016\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\fH\u0016J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001eH\u0096\u0002J\u0015\u0010\u001f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001bJ\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010!H\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010!2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000eJ\u0016\u0010#\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0015\u0010$\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0019J\u0016\u0010%\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u001e\u0010&\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0016R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Landroidx/collection/MutableObjectList$SubList;", "T", "", "list", "start", "", "end", "(Ljava/util/List;II)V", "size", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class SubList<T> implements List<T>, KMutableList {
        private int end;
        private final List<T> list;
        private final int start;

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] r2) {
            Intrinsics.checkNotNullParameter(r2, "array");
            return (T[]) CollectionToArray.toArray(this, r2);
        }

        public SubList(List<T> r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "list");
            this.list = r2;
            this.start = r3;
            this.end = r4;
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int r1) {
            return removeAt(r1);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        public int getSize() {
            return this.end - this.start;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object r4) {
            int r0 = this.start;
            int r1 = this.end;
        L3:
            if (r0 >= r1) goto L9;
            if (Intrinsics.areEqual(this.list.get(r0), r4) == true) goto L6;
            r0 = r0 + 1;
            goto L3
        L6:
            return true;
        L9:
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection<? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "elements");
            Iterator<T> r3 = r2.iterator();
        L4:
            if (r3.hasNext() == false) goto L9;
            if (contains(r3.next()) == true) goto L4;
            return false;
        L9:
            return true;
        }

        @Override // java.util.List
        public T get(int r2) {
            ObjectListKt.access$checkIndex(this, r2);
            return this.list.get(r2 + this.start);
        }

        @Override // java.util.List
        public int indexOf(Object r4) {
            int r0 = this.start;
            int r1 = this.end;
        L3:
            if (r0 >= r1) goto L9;
            if (Intrinsics.areEqual(this.list.get(r0), r4) == true) goto L7;
            r0 = r0 + 1;
            goto L3
        L7:
            return r0 - this.start;
        L9:
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            if (this.end != this.start) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object r4) {
            int r0 = this.end - 1;
            int r1 = this.start;
            if (r1 <= r0) goto L5;
            return -1;
        L5:
            if (Intrinsics.areEqual(this.list.get(r0), r4) == true) goto L7;
            if (r0 == r1) goto L14;
            r0 = r0 - 1;
            goto L5
        L14:
            return -1;
        L7:
            return r0 - this.start;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T r4) {
            List<T> r0 = this.list;
            int r1 = this.end;
            this.end = r1 + 1;
            r0.add(r1, r4);
            return true;
        }

        @Override // java.util.List
        public void add(int r3, T r4) {
            this.list.add(r3 + this.start, r4);
            this.end++;
        }

        @Override // java.util.List
        public boolean addAll(int r3, Collection<? extends T> r4) {
            Intrinsics.checkNotNullParameter(r4, "elements");
            this.list.addAll(r3 + this.start, r4);
            this.end += r4.size();
            if (r4.size() <= 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends T> r3) {
            Intrinsics.checkNotNullParameter(r3, "elements");
            this.list.addAll(this.end, r3);
            this.end += r3.size();
            if (r3.size() <= 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int r0 = this.end - 1;
            int r1 = this.start;
            if (r1 > r0) goto L7;
        L4:
            this.list.remove(r0);
            if (r0 == r1) goto L7;
            r0 = r0 - 1;
        L7:
            this.end = this.start;
        }

        @Override // java.util.List
        public ListIterator<T> listIterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public ListIterator<T> listIterator(int r2) {
            return new MutableObjectListIterator(this, r2);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object r4) {
            int r0 = this.start;
            int r1 = this.end;
        L3:
            if (r0 >= r1) goto L9;
            if (Intrinsics.areEqual(this.list.get(r0), r4) == true) goto L6;
            r0 = r0 + 1;
            goto L3
        L6:
            this.list.remove(r0);
            this.end--;
            return true;
        L9:
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<? extends Object> r3) {
            Intrinsics.checkNotNullParameter(r3, "elements");
            int r0 = this.end;
            Iterator<T> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L7;
            remove(r4.next());
            goto L4
        L7:
            if (r0 == this.end) goto L10;
            return true;
        L10:
            return false;
        }

        public T removeAt(int r3) {
            ObjectListKt.access$checkIndex(this, r3);
            T r4 = this.list.remove(r3 + this.start);
            this.end--;
            return r4;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<? extends Object> r5) {
            Intrinsics.checkNotNullParameter(r5, "elements");
            int r0 = this.end;
            int r1 = r0 - 1;
            int r2 = this.start;
            if (r2 > r1) goto L10;
        L5:
            if (r5.contains(this.list.get(r1)) == true) goto L7;
            this.list.remove(r1);
            this.end--;
        L7:
            if (r1 == r2) goto L10;
            r1 = r1 - 1;
        L10:
            if (r0 == this.end) goto L13;
            return true;
        L13:
            return false;
        }

        @Override // java.util.List
        public T set(int r2, T r3) {
            ObjectListKt.access$checkIndex(this, r2);
            return this.list.set(r2 + this.start, r3);
        }

        @Override // java.util.List
        public List<T> subList(int r2, int r3) {
            SubList<T> r1 = this;
            ObjectListKt.access$checkSubIndex(r1, r2, r3);
            return new SubList(r1, r2, r3);
        }
    }

    public MutableObjectList() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public MutableObjectList(int r2) {
        super(r2, null);
    }

    public /* synthetic */ MutableObjectList(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 16;
    L5:
        this(r1);
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final boolean add(E r5) {
        int r0 = this._size + 1;
        Object[] r2 = this.content;
        if (r2.length >= r0) goto L5;
        resizeStorage(r0, r2);
    L5:
        this.content[this._size] = r5;
        this._size++;
        return true;
    }

    public final void add(int r4, E r5) {
        if (r4 >= 0) goto L4;
    L6:
        throwIndexOutOfBoundsInclusiveException(r4);
    L7:
        int r0 = this._size + 1;
        Object[] r1 = this.content;
        if (r1.length >= r0) goto L10;
        resizeStorage(r0, r1);
    L10:
        Object[] r2 = this.content;
        if (r4 == this._size) goto L13;
        ArraysKt.copyInto(r2, r2, r4 + 1, r4, this._size);
    L13:
        r2[r4] = r5;
        this._size++;
        return;
    L4:
        if (r4 > this._size) goto L6;
        goto L6
    }

    public final boolean addAll(int r11, E[] r12) {
        Intrinsics.checkNotNullParameter(r12, "elements");
        if (r11 >= 0) goto L5;
    L7:
        throwIndexOutOfBoundsInclusiveException(r11);
    L9:
        if (r12.length != 0) goto L12;
        return false;
    L12:
        int r0 = this._size + r12.length;
        Object[] r1 = this.content;
        if (r1.length >= r0) goto L15;
        resizeStorage(r0, r1);
    L15:
        Object[] r4 = this.content;
        if (r11 == this._size) goto L18;
        ArraysKt.copyInto(r4, r4, r12.length + r11, r11, this._size);
    L18:
        ArraysKt.copyInto$default(r12, r4, r11, 0, 0, 12, null);
        this._size += r12.length;
        return true;
    L5:
        if (r11 > this._size) goto L7;
        goto L7
    }

    public final boolean addAll(int r6, Collection<? extends E> r7) {
        Intrinsics.checkNotNullParameter(r7, "elements");
        if (r6 >= 0) goto L5;
    L7:
        throwIndexOutOfBoundsInclusiveException(r6);
    L8:
        int r1 = 0;
        if (r7.isEmpty() == false) goto L11;
        return false;
    L11:
        int r0 = this._size + r7.size();
        Object[] r2 = this.content;
        if (r2.length >= r0) goto L14;
        resizeStorage(r0, r2);
    L14:
        Object[] r3 = this.content;
        if (r6 == this._size) goto L17;
        ArraysKt.copyInto(r3, r3, r7.size() + r6, r6, this._size);
    L17:
        Iterator<T> r4 = r7.iterator();
    L19:
        if (r4.hasNext() == false) goto L24;
        Object r5 = r4.next();
        int r8 = r1 + 1;
        if (r1 >= 0) goto L23;
        CollectionsKt.throwIndexOverflow();
    L23:
        r3[r1 + r6] = r5;
        r1 = r8;
        goto L19
    L24:
        this._size += r7.size();
        return true;
    L5:
        if (r6 > this._size) goto L7;
        goto L7
    }

    public final boolean addAll(int r5, ObjectList<E> r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        if (r5 >= 0) goto L5;
    L7:
        throwIndexOutOfBoundsInclusiveException(r5);
    L9:
        if (r6.isEmpty() == false) goto L11;
        return false;
    L11:
        int r0 = this._size + r6._size;
        Object[] r2 = this.content;
        if (r2.length >= r0) goto L14;
        resizeStorage(r0, r2);
    L14:
        Object[] r1 = this.content;
        if (r5 == this._size) goto L17;
        ArraysKt.copyInto(r1, r1, r6._size + r5, r5, this._size);
    L17:
        ArraysKt.copyInto(r6.content, r1, r5, 0, r6._size);
        this._size += r6._size;
        return true;
    L5:
        if (r5 > this._size) goto L7;
        goto L7
    }

    private final void throwIndexOutOfBoundsInclusiveException(int r3) {
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Index " + r3 + " must be in 0.." + this._size);
    }

    public final boolean addAll(ObjectList<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        plusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(ScatterSet<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        plusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(E[] r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        plusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(List<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        plusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        plusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(Sequence<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        plusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final void plusAssign(ObjectList<E> r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        if (r6.isEmpty() == false) goto L5;
        return;
    L5:
        int r0 = this._size + r6._size;
        Object[] r1 = this.content;
        if (r1.length >= r0) goto L8;
        resizeStorage(r0, r1);
    L8:
        ArraysKt.copyInto(r6.content, this.content, this._size, 0, r6._size);
        this._size += r6._size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void plusAssign(ScatterSet<E> r14) {
        Intrinsics.checkNotNullParameter(r14, "elements");
        if (r14.isEmpty() == true) goto L28;
        int r0 = this._size + r14.getSize();
        Object[] r1 = this.content;
        if (r1.length >= r0) goto L8;
        resizeStorage(r0, r1);
    L8:
        Object[] r2 = r14.elements;
        long[] r15 = r14.metadata;
        int r3 = r15.length - 2;
        if (r3 < 0) goto L22;
        int r4 = 0;
    L11:
        long r5 = r15[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L20;
        int r6 = 8 - ((~(r4 - r3)) >>> 31);
        int r8 = 0;
    L14:
        if (r8 >= r6) goto L19;
        if ((255 & r5) >= 128) goto L18;
        add(r2[(r4 << 3) + r8]);
    L18:
        r5 = r5 >> 8;
        r8 = r8 + 1;
        goto L14
    L19:
        if (r6 == 8) goto L20;
        return;
    L20:
        if (r4 == r3) goto L30;
        r4 = r4 + 1;
        goto L11
    L30:
        return;
    L22:
        return;
    }

    public final void plusAssign(E[] r11) {
        Intrinsics.checkNotNullParameter(r11, "elements");
        if (r11.length != 0) goto L5;
        return;
    L5:
        int r0 = this._size + r11.length;
        Object[] r1 = this.content;
        if (r1.length >= r0) goto L8;
        resizeStorage(r0, r1);
    L8:
        ArraysKt.copyInto$default(r11, this.content, this._size, 0, 0, 12, null);
        this._size += r11.length;
    }

    public final void plusAssign(List<? extends E> r7) {
        Intrinsics.checkNotNullParameter(r7, "elements");
        if (r7.isEmpty() == false) goto L5;
        return;
    L5:
        int r0 = this._size;
        int r1 = r7.size() + r0;
        Object[] r2 = this.content;
        if (r2.length >= r1) goto L8;
        resizeStorage(r1, r2);
    L8:
        Object[] r3 = this.content;
        int r4 = r7.size();
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L11;
        r3[r5 + r0] = r7.get(r5);
        r5 = r5 + 1;
        goto L9
    L11:
        this._size += r7.size();
    }

    public final void clear() {
        ArraysKt.fill(this.content, null, 0, this._size);
        this._size = 0;
    }

    public static /* synthetic */ void trim$default(MutableObjectList r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = r0._size;
    L5:
        r0.trim(r1);
    }

    public final void trim(int r2) {
        int r3 = Math.max(r2, this._size);
        if (this.content.length <= r3) goto L6;
        Object[] r4 = Arrays.copyOf(this.content, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(...)");
        this.content = r4;
        return;
    }

    public final void ensureCapacity(int r3) {
        Object[] r0 = this.content;
        if (r0.length >= r3) goto L6;
        resizeStorage(r3, r0);
        return;
    }

    public final void resizeStorage(int r3, Object[] r4) {
        Intrinsics.checkNotNullParameter(r4, "oldContent");
        int r0 = r4.length;
        this.content = ArraysKt.copyInto(r4, new Object[Math.max(r3, (r0 * 3) / 2)], 0, 0, r0);
    }

    public final void plusAssign(E r1) {
        add(r1);
    }

    public final void minusAssign(E r1) {
        remove(r1);
    }

    public final boolean remove(E r1) {
        int r2 = indexOf(r1);
        if (r2 < 0) goto L6;
        removeAt(r2);
        return true;
    L6:
        return false;
    }

    public final void removeIf(Function1<? super E, Boolean> r8) {
        Intrinsics.checkNotNullParameter(r8, "predicate");
        int r0 = this._size;
        Object[] r1 = this.content;
        int r3 = 0;
        IntRange r2 = RangesKt.until(0, this._size);
        int r4 = r2.getFirst();
        int r5 = r2.getLast();
        if (r4 > r5) goto L9;
    L4:
        r1[r4 - r3] = r1[r4];
        if (((Boolean) r8.invoke(r1[r4])).booleanValue() == false) goto L7;
        r3 = r3 + 1;
    L7:
        if (r4 == r5) goto L9;
        r4 = r4 + 1;
    L9:
        ArraysKt.fill(r1, null, r0 - r3, r0);
        this._size -= r3;
    }

    public final boolean removeAll(E[] r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        int r0 = this._size;
        int r1 = r6.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L6;
        remove(r6[r3]);
        r3 = r3 + 1;
        goto L3
    L6:
        if (r0 == this._size) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean removeAll(ObjectList<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        minusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(ScatterSet<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        minusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(List<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        minusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        minusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(Sequence<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        minusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final void minusAssign(List<? extends E> r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        int r0 = r4.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        remove(r4.get(r1));
        r1 = r1 + 1;
        goto L3
    }

    public final E removeAt(int r5) {
        if (r5 >= 0) goto L4;
    L6:
        throwIndexOutOfBoundsExclusiveException$collection(r5);
    L7:
        Object[] r0 = this.content;
        E r1 = (E) r0[r5];
        if (r5 == (this._size - 1)) goto L10;
        ArraysKt.copyInto(r0, r0, r5, r5 + 1, this._size);
    L10:
        this._size--;
        r0[this._size] = null;
        return r1;
    L4:
        if (r5 >= this._size) goto L6;
        goto L6
    }

    public final void removeRange(int r4, int r5) {
        if (r4 >= 0) goto L5;
    L10:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Start (" + r4 + ") and end (" + r5 + ") must be in 0.." + this._size);
    L11:
        if (r5 >= r4) goto L13;
        RuntimeHelpersKt.throwIllegalArgumentException("Start (" + r4 + ") is more than end (" + r5 + ')');
    L13:
        if (r5 != r4) goto L15;
        return;
    L15:
        if (r5 >= this._size) goto L17;
        ArraysKt.copyInto(this.content, this.content, r4, r5, this._size);
    L17:
        int r0 = this._size - (r5 - r4);
        ArraysKt.fill(this.content, null, r0, this._size);
        this._size = r0;
        return;
    L5:
        if (r4 > this._size) goto L10;
        if (r5 < 0) goto L10;
        if (r5 > this._size) goto L10;
        goto L10
    }

    public final boolean retainAll(E[] r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        int r0 = this._size;
        Object[] r1 = this.content;
        int r2 = this._size - 1;
    L4:
        if ((-1) >= r2) goto L10;
        if (ArraysKt.indexOf(r6, r1[r2]) >= 0) goto L8;
        removeAt(r2);
    L8:
        r2 = r2 - 1;
        goto L4
    L10:
        if (r0 == this._size) goto L12;
        return true;
    L12:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean retainAll(ObjectList<E> r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        int r0 = this._size;
        Object[] r1 = this.content;
        int r2 = this._size - 1;
    L4:
        if ((-1) >= r2) goto L10;
        if (r6.contains(r1[r2]) == true) goto L8;
        removeAt(r2);
    L8:
        r2 = r2 - 1;
        goto L4
    L10:
        if (r0 == this._size) goto L12;
        return true;
    L12:
        return false;
    }

    public final boolean retainAll(Collection<? extends E> r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        int r0 = this._size;
        Object[] r1 = this.content;
        int r2 = this._size - 1;
    L4:
        if ((-1) >= r2) goto L10;
        if (r6.contains(r1[r2]) == true) goto L8;
        removeAt(r2);
    L8:
        r2 = r2 - 1;
        goto L4
    L10:
        if (r0 == this._size) goto L12;
        return true;
    L12:
        return false;
    }

    public final boolean retainAll(Iterable<? extends E> r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        int r0 = this._size;
        Object[] r1 = this.content;
        int r2 = this._size - 1;
    L4:
        if ((-1) >= r2) goto L10;
        if (CollectionsKt.contains(r6, r1[r2]) == true) goto L8;
        removeAt(r2);
    L8:
        r2 = r2 - 1;
        goto L4
    L10:
        if (r0 == this._size) goto L12;
        return true;
    L12:
        return false;
    }

    public final boolean retainAll(Sequence<? extends E> r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        int r0 = this._size;
        Object[] r1 = this.content;
        int r2 = this._size - 1;
    L4:
        if ((-1) >= r2) goto L10;
        if (SequencesKt.contains(r6, r1[r2]) == true) goto L8;
        removeAt(r2);
    L8:
        r2 = r2 - 1;
        goto L4
    L10:
        if (r0 == this._size) goto L12;
        return true;
    L12:
        return false;
    }

    public final E set(int r2, E r3) {
        if (r2 >= 0) goto L4;
    L6:
        throwIndexOutOfBoundsExclusiveException$collection(r2);
    L7:
        Object[] r1 = this.content;
        E r0 = (E) r1[r2];
        r1[r2] = r3;
        return r0;
    L4:
        if (r2 >= this._size) goto L6;
        goto L6
    }

    @Override // androidx.collection.ObjectList
    public List<E> asList() {
        return asMutableList();
    }

    public final List<E> asMutableList() {
        ObjectListMutableList<E> r0 = this.list;
        if (r0 != null) goto L5;
        ObjectListMutableList<E> r1 = new ObjectListMutableList(this);
        this.list = r1;
        return r1;
    L5:
        return r0;
    }

    public final void plusAssign(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        add(r3.next());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void plusAssign(Sequence<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        add(r3.next());
        goto L4
    }

    public final void minusAssign(E[] r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        remove(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(ObjectList<E> r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        Object[] r0 = r4.content;
        int r5 = r4._size;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        remove(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(ScatterSet<E> r14) {
        Intrinsics.checkNotNullParameter(r14, "elements");
        Object[] r0 = r14.elements;
        long[] r15 = r14.metadata;
        int r1 = r15.length - 2;
        if (r1 < 0) goto L16;
        int r3 = 0;
    L5:
        long r4 = r15[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r4) >= 128) goto L12;
        remove(r0[(r3 << 3) + r8]);
    L12:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L13:
        if (r6 == 8) goto L14;
        return;
    L14:
        if (r3 == r1) goto L23;
        r3 = r3 + 1;
        goto L5
    L23:
        return;
    }

    public final void minusAssign(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        remove(r3.next());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(Sequence<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        remove(r3.next());
        goto L4
    }
}
