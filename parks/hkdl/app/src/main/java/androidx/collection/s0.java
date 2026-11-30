package androidx.collection;

import com.baidu.location.LocationClient;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u001d\u0010\u0017\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u001d\u0010\u0018\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/collection/s0;", "E", "Landroidx/collection/e1;", "", "Landroidx/collection/r0;", "parent", "<init>", "(Landroidx/collection/r0;)V", "element", "", "add", "(Ljava/lang/Object;)Z", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", "remove", "retainAll", "removeAll", "b", "Landroidx/collection/r0;", "collection"}, k = 1, mv = {1, LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN, 0}, xi = 48)
final class s0<E> extends e1<E> implements Set<E>, KMutableSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final r0<E> parent;

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010)\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/collection/s0$a", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", "", "a", "I", "getCurrent", "()I", "b", "(I)V", "current", "", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", "collection"}, k = 1, mv = {1, LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN, 0}, xi = 48)
    public static final class a implements Iterator<E>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private int current = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Iterator<E> iterator;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s0<E> f2498c;

        /* JADX INFO: renamed from: androidx.collection.s0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {1, LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN, 0}, xi = 48)
        @DebugMetadata(c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1", f = "OrderedScatterSet.kt", i = {0, 0, 0}, l = {1489}, m = "invokeSuspend", n = {"$this$iterator", "nodes$iv", "previousNode$iv"}, s = {"L$0", "L$3", "I$0"})
        @SourceDebugExtension({"SMAP\nOrderedScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedSetWrapper$iterator$1$iterator$1\n+ 2 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 3 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1511:1\n255#2,6:1512\n261#2,4:1519\n1123#3:1518\n*S KotlinDebug\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedSetWrapper$iterator$1$iterator$1\n*L\n1487#1:1512,6\n1487#1:1519,4\n1487#1:1518\n*E\n"})
        static final class C0021a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f2499j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f2500k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f2501l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f2502m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            int f2503n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private /* synthetic */ Object f2504o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ s0<E> f2505p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ a f2506q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0021a(s0<E> s0Var, a aVar, Continuation<? super C0021a> continuation) {
                super(2, continuation);
                this.f2505p = s0Var;
                this.f2506q = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0021a c0021a = new C0021a(this.f2505p, this.f2506q, continuation);
                c0021a.f2504o = obj;
                return c0021a;
            }

            public final Object invokeSuspend(Object obj) {
                s0<E> s0Var;
                int i6;
                a aVar;
                long[] jArr;
                SequenceScope sequenceScope;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i7 = this.f2503n;
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SequenceScope sequenceScope2 = (SequenceScope) this.f2504o;
                    r0 r0Var = ((s0) this.f2505p).parent;
                    a aVar2 = this.f2506q;
                    s0Var = this.f2505p;
                    long[] jArr2 = r0Var.nodes;
                    i6 = r0Var.tail;
                    aVar = aVar2;
                    jArr = jArr2;
                    sequenceScope = sequenceScope2;
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i6 = this.f2502m;
                    jArr = (long[]) this.f2501l;
                    s0Var = (s0) this.f2500k;
                    aVar = (a) this.f2499j;
                    sequenceScope = (SequenceScope) this.f2504o;
                    ResultKt.throwOnFailure(obj);
                }
                while (i6 != Integer.MAX_VALUE) {
                    int i8 = (int) ((jArr[i6] >> 31) & 2147483647L);
                    aVar.b(i6);
                    Object obj2 = ((s0) s0Var).parent.elements[i6];
                    this.f2504o = sequenceScope;
                    this.f2499j = aVar;
                    this.f2500k = s0Var;
                    this.f2501l = jArr;
                    this.f2502m = i8;
                    this.f2503n = 1;
                    if (sequenceScope.yield(obj2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i6 = i8;
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(SequenceScope<? super E> sequenceScope, Continuation<? super Unit> continuation) {
                return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a(s0<E> s0Var) {
            this.f2498c = s0Var;
            this.iterator = SequencesKt.iterator(new C0021a(s0Var, this, null));
        }

        public final void b(int i6) {
            this.current = i6;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.iterator.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.current != -1) {
                ((s0) this.f2498c).parent.z(this.current);
                this.current = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(r0<E> r0Var) {
        super(r0Var);
        Intrinsics.checkNotNullParameter(r0Var, "parent");
        this.parent = r0Var;
    }

    @Override // androidx.collection.e1, java.util.Set, java.util.Collection
    public boolean add(E element) {
        return this.parent.g(element);
    }

    @Override // androidx.collection.e1, java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.parent.h(elements);
    }

    @Override // androidx.collection.e1, java.util.Set, java.util.Collection
    public void clear() {
        this.parent.k();
    }

    @Override // androidx.collection.e1, java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a(this);
    }

    @Override // androidx.collection.e1, java.util.Set, java.util.Collection
    public boolean remove(Object element) {
        return this.parent.x(element);
    }

    @Override // androidx.collection.e1, java.util.Set, java.util.Collection
    public boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.parent.y(elements);
    }

    @Override // androidx.collection.e1, java.util.Set, java.util.Collection
    public boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.parent.B(elements);
    }
}
