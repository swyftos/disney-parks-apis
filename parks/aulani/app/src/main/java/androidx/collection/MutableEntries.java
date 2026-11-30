package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ScatterMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010)\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00040\u0003B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001c\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016J\"\u0010\u000f\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001d\u0010\u0014\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002J\"\u0010\u0015\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0011H\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J\u001b\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0018H\u0096\u0002J\u001c\u0010\u0019\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016J\"\u0010\u001a\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0011H\u0016J\"\u0010\u001b\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0011H\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/collection/MutableEntries;", "K", "V", "", "", "parent", "Landroidx/collection/MutableScatterMap;", "(Landroidx/collection/MutableScatterMap;)V", "size", "", "getSize", "()I", "add", "", "element", "addAll", "elements", "", "clear", "", "contains", "containsAll", "isEmpty", "iterator", "", "remove", "removeAll", "retainAll", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class MutableEntries<K, V> implements Set<Map.Entry<K, V>>, KMutableSet {
    private final MutableScatterMap<K, V> parent;

    /* JADX INFO: renamed from: androidx.collection.MutableEntries$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScatterMap.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010)\n\u0002\u0010'\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u0096\u0002J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR,\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"androidx/collection/MutableEntries$iterator$1", "", "", "current", "", "getCurrent", "()I", "setCurrent", "(I)V", "iterator", "", "getIterator", "()Ljava/util/Iterator;", "setIterator", "(Ljava/util/Iterator;)V", "hasNext", "", "next", "remove", "", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<Map.Entry<K, V>>, KMutableIterator {
        private int current;
        private Iterator<? extends Map.Entry<K, V>> iterator;
        final /* synthetic */ MutableEntries<K, V> this$0;

        /* JADX INFO: renamed from: androidx.collection.MutableEntries$iterator$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScatterMap.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "K", "V", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "androidx.collection.MutableEntries$iterator$1$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1538}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
        static final class C00011 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Map.Entry<K, V>>, Continuation<? super Unit>, Object> {
            int I$0;
            int I$1;
            int I$2;
            int I$3;
            long J$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ MutableEntries<K, V> this$0;
            final /* synthetic */ AnonymousClass1 this$1;

            C00011(MutableEntries<K, V> r1, AnonymousClass1 r2, Continuation<? super C00011> r3) {
                this.this$0 = r1;
                this.this$1 = r2;
                super(2, r3);
            }

            public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
                Continuation<Unit> r0 = new C00011(this.this$0, this.this$1, r4);
                r0.L$0 = r3;
                return r0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((SequenceScope) r1, (Continuation) r2);
            }

            public final Object invoke(SequenceScope<? super Map.Entry<K, V>> r1, Continuation<? super Unit> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0062 -> B:14:0x0076). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007f -> B:20:0x00ba). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00b7 -> B:21:0x00bd). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00cf -> B:26:0x00d0). Please report as a decompilation issue!!! */
            public final Object invokeSuspend(Object r22) {
                Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int r2 = this.label;
                int r4 = 8;
                int r5 = 1;
                if (r2 == 0) goto L8;
                if (r2 != 1) goto L7;
                int r3 = this.I$3;
                int r6 = this.I$2;
                long r7 = this.J$0;
                int r9 = this.I$1;
                int r10 = this.I$0;
                long[] r11 = (long[]) this.L$3;
                MutableEntries<K, V> r12 = (MutableEntries) this.L$2;
                AnonymousClass1 r13 = (AnonymousClass1) this.L$1;
                SequenceScope r14 = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure(r22);
            L20:
                int r17 = r4;
                int r8 = r5;
            L21:
                r7 = r7 >> r17;
                r3 = r3 + r8;
                r5 = r8;
                r4 = r17;
            L14:
                if (r3 < r6) goto L16;
                int r15 = r5;
                if (r6 != r4) goto L29;
                int r16 = r10;
                int r18 = r9;
                int r19 = r16;
                long[] r20 = r11;
                MutableEntries<K, V> r21 = r12;
                AnonymousClass1 r23 = r13;
                SequenceScope r24 = r14;
            L26:
                if (r18 == r19) goto L29;
                r18 = r18 + 1;
                r5 = r15;
            L11:
                long r110 = r20[r18];
                if (((((~r110) << 7) & r110) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L25;
                int r111 = 8 - ((~(r18 - r19)) >>> 31);
                int r112 = r18;
                r10 = r19;
                r9 = r112;
                r14 = r24;
                r3 = 0;
                r11 = r20;
                r12 = r21;
                r6 = r111;
                r13 = r23;
                r7 = r110;
                goto L14
            L25:
                r15 = r5;
            L29:
                return Unit.INSTANCE;
            L16:
                if ((255 & r7) >= 128) goto L20;
                r13.setCurrent((r9 << 3) + r3);
                r17 = r4;
                MutableMapEntry r113 = new MutableMapEntry(MutableEntries.access$getParent$p(r12).keys, MutableEntries.access$getParent$p(r12).values, r13.getCurrent());
                this.L$0 = r14;
                this.L$1 = r13;
                this.L$2 = r12;
                this.L$3 = r11;
                this.I$0 = r10;
                this.I$1 = r9;
                this.J$0 = r7;
                this.I$2 = r6;
                this.I$3 = r3;
                r8 = 1;
                this.label = 1;
                if (r14.yield(r113, this) != r1) goto L21;
                return r1;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                ResultKt.throwOnFailure(r22);
                r24 = (SequenceScope) this.L$0;
                MutableScatterMap r25 = MutableEntries.access$getParent$p(this.this$0);
                r23 = this.this$1;
                r21 = this.this$0;
                r20 = r25.metadata;
                r19 = r20.length - 2;
                if (r19 < 0) goto L29;
                r18 = 0;
                goto L11
            }
        }

        AnonymousClass1(MutableEntries<K, V> r3) {
            this.this$0 = r3;
            this.current = -1;
            this.iterator = SequencesKt.iterator(new C00011(r3, this, null));
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        public final Iterator<Map.Entry<K, V>> getIterator() {
            return this.iterator;
        }

        public final void setIterator(Iterator<? extends Map.Entry<K, V>> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.iterator = r2;
        }

        public final int getCurrent() {
            return this.current;
        }

        public final void setCurrent(int r1) {
            this.current = r1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            return this.iterator.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.current == (-1)) goto L6;
            MutableEntries.access$getParent$p(this.this$0).removeValueAt(this.current);
            this.current = -1;
            return;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        return (T[]) CollectionToArray.toArray(this, r2);
    }

    public MutableEntries(MutableScatterMap<K, V> r2) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        this.parent = r2;
    }

    public static final /* synthetic */ MutableScatterMap access$getParent$p(MutableEntries r0) {
        return r0.parent;
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object r1) {
        return add((Map.Entry) r1);
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object r2) {
        if (TypeIntrinsics.isMutableMapEntry(r2) == true) goto L7;
        return false;
    L7:
        return contains((Map.Entry) r2);
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(Object r2) {
        if (TypeIntrinsics.isMutableMapEntry(r2) == true) goto L7;
        return false;
    L7:
        return remove((Map.Entry) r2);
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public int getSize() {
        return this.parent._size;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.parent.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new AnonymousClass1(this);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.parent.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<? extends Object> r5) {
        Intrinsics.checkNotNullParameter(r5, "elements");
        Collection<? extends Object> r6 = r5;
        if (r6.isEmpty() == false) goto L5;
        return true;
    L5:
        Iterator<T> r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L12;
        Map.Entry r0 = (Map.Entry) r7.next();
        if (Intrinsics.areEqual(this.parent.get((K) r0.getKey()), r0.getValue()) == true) goto L7;
        return false;
    L12:
        return true;
    }

    public boolean contains(Map.Entry<K, V> r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return Intrinsics.areEqual(this.parent.get(r2.getKey()), r2.getValue());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends Map.Entry<K, V>> r1) {
        Intrinsics.checkNotNullParameter(r1, "elements");
        throw new UnsupportedOperationException();
    }

    public boolean add(Map.Entry<K, V> r1) {
        Intrinsics.checkNotNullParameter(r1, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<? extends Object> r18) {
        Intrinsics.checkNotNullParameter(r18, "elements");
        long[] r1 = this.parent.metadata;
        int r3 = r1.length - 2;
        if (r3 < 0) goto L30;
        int r5 = 0;
        boolean r6 = false;
    L5:
        long r7 = r1[r5];
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L27;
        int r9 = 8 - ((~(r5 - r3)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L23;
        if ((255 & r7) >= 128) goto L21;
        int r12 = (r5 << 3) + r11;
        Iterator<? extends Object> r13 = r18.iterator();
    L13:
        if (r13.hasNext() == false) goto L19;
        Map.Entry r14 = (Map.Entry) r13.next();
        if (Intrinsics.areEqual(r14.getKey(), this.parent.keys[r12]) == false) goto L13;
        if (Intrinsics.areEqual(r14.getValue(), this.parent.values[r12]) == false) goto L13;
    L19:
        this.parent.removeValueAt(r12);
        r6 = true;
    L21:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L23:
        if (r9 == 8) goto L27;
        return r6;
    L27:
        if (r5 == r3) goto L29;
        r5 = r5 + 1;
        goto L5
    L29:
        return r6;
    L30:
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<? extends Object> r18) {
        Intrinsics.checkNotNullParameter(r18, "elements");
        long[] r1 = this.parent.metadata;
        int r3 = r1.length - 2;
        if (r3 < 0) goto L29;
        int r5 = 0;
        boolean r6 = false;
    L5:
        long r7 = r1[r5];
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r9 = 8 - ((~(r5 - r3)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L22;
        if ((255 & r7) >= 128) goto L20;
        int r12 = (r5 << 3) + r11;
        Iterator<? extends Object> r13 = r18.iterator();
    L13:
        if (r13.hasNext() == false) goto L20;
        Map.Entry r14 = (Map.Entry) r13.next();
        if (Intrinsics.areEqual(r14.getKey(), this.parent.keys[r12]) == false) goto L13;
        if (Intrinsics.areEqual(r14.getValue(), this.parent.values[r12]) == false) goto L13;
        this.parent.removeValueAt(r12);
        r6 = true;
    L20:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L22:
        if (r9 == 8) goto L26;
        return r6;
    L26:
        if (r5 == r3) goto L28;
        r5 = r5 + 1;
        goto L5
    L28:
        return r6;
    L29:
        return false;
    }

    public boolean remove(Map.Entry<K, V> r22) {
        Intrinsics.checkNotNullParameter(r22, "element");
        MutableScatterMap<K, V> r1 = this.parent;
        K r3 = r22.getKey();
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * ScatterMapKt.MurmurHashC1;
        int r7 = r6 ^ (r6 << 16);
        int r8 = r7 & 127;
        int r9 = r1._capacity;
        int r10 = (r7 >>> 7) & r9;
        int r11 = 0;
    L7:
        long[] r12 = r1.metadata;
        int r13 = r10 >> 3;
        int r14 = (r10 & 7) << 3;
        int r16 = r10;
        long r4 = (((-r14) >> 63) & (r12[r13 + 1] << (64 - r14))) | (r12[r13] >>> r14);
        long r15 = (((long) r8) * ScatterMapKt.BitmaskLsb) ^ r4;
        long r17 = (~r15) & (r15 - ScatterMapKt.BitmaskLsb);
        long r18 = -9187201950435737472L;
        long r19 = r17 & (-9187201950435737472L);
    L9:
        if (r19 == 0) goto L15;
        int r110 = (r16 + (Long.numberOfTrailingZeros(r19) >> 3)) & r9;
        long r111 = r18;
        if (Intrinsics.areEqual(r1.keys[r110], r3) == true) goto L17;
        r19 = r19 & (r19 - 1);
        r18 = r111;
    L17:
        if (r110 >= 0) goto L19;
    L22:
        return false;
    L19:
        if (Intrinsics.areEqual(this.parent.values[r110], r22.getValue()) == false) goto L22;
        this.parent.removeValueAt(r110);
        return true;
    L15:
        if (((r4 & ((~r4) << 6)) & r18) != 0) goto L16;
        r11 = r11 + 8;
        r10 = (r16 + r11) & r9;
        goto L7
    L16:
        r110 = -1;
        goto L17
    L5:
        r5 = 0;
        goto L6
    }
}
