package w8;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005H\u0086@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001a"}, d2 = {"Lw8/l;", "", "T", "<init>", "()V", "Lkotlin/collections/IndexedValue;", "Lw8/a0;", "event", "", "c", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw8/a0$b;", "a", "()Lw8/a0$b;", "Lw8/m;", "Lw8/m;", "list", "Lrn0/a;", "Lrn0/a;", "lock", "", "I", "maxEventIndex", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageController\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n120#2,10:282\n120#2,8:292\n129#2:305\n1559#3:300\n1590#3,4:301\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageController\n*L\n127#1:282,10\n137#1:292,8\n137#1:305\n141#1:300\n141#1:301,4\n*E\n"})
final class l<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final m<T> list = new m<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final rn0.a lock = rn0.g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int maxEventIndex = -1;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", i = {0, 0}, l = {287}, m = "getStateAsEvents", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        final /* synthetic */ l<T> m;
        int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l<T> lVar, Continuation<? super a> continuation) {
            super(continuation);
            this.m = lVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= LinearLayoutManager.INVALID_OFFSET;
            return this.m.b(this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", i = {0, 0, 0}, l = {287}, m = "record", n = {"this", "event", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class b extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        /* synthetic */ Object m;
        final /* synthetic */ l<T> n;
        int o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l<T> lVar, Continuation<? super b> continuation) {
            super(continuation);
            this.n = lVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= LinearLayoutManager.INVALID_OFFSET;
            return this.n.c(null, this);
        }
    }

    public final a0.b<T> a() {
        a0 a0Var = (a0) CollectionsKt.firstOrNull(this.list.b());
        if (a0Var != null && (a0Var instanceof a0.b)) {
            a0.b<T> bVar = (a0.b) a0Var;
            if (bVar.getLoadType() == w.REFRESH) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Continuation<? super List<? extends IndexedValue<? extends a0<T>>>> continuation) {
        a aVar;
        rn0.a aVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.n;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                aVar.n = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar2 = this.lock;
            aVar.j = this;
            aVar.k = aVar2;
            aVar.n = 1;
            if (aVar2.i((Object) null, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rn0.a aVar3 = (rn0.a) aVar.k;
            l<T> lVar = (l) aVar.j;
            ResultKt.throwOnFailure(obj);
            aVar2 = aVar3;
            this = lVar;
        }
        try {
            List<a0<T>> listB = this.list.b();
            int size = (this.maxEventIndex - listB.size()) + 1;
            List<a0<T>> list = listB;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i3 = 0;
            for (T t : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new IndexedValue(i3 + size, (a0) t));
                i3 = i4;
            }
            return arrayList;
        } finally {
            aVar2.k((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(IndexedValue<? extends a0<T>> indexedValue, Continuation<? super Unit> continuation) {
        b bVar;
        rn0.a aVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.o;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                bVar.o = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                bVar = new b(this, continuation);
            }
        } else {
            bVar = new b(this, continuation);
        }
        Object obj = bVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.o;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.lock;
            bVar.j = this;
            bVar.k = indexedValue;
            bVar.l = aVar;
            bVar.o = 1;
            if (aVar.i((Object) null, bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rn0.a aVar2 = (rn0.a) bVar.l;
            indexedValue = (IndexedValue) bVar.k;
            l<T> lVar = (l) bVar.j;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            this = lVar;
        }
        try {
            this.maxEventIndex = indexedValue.getIndex();
            this.list.a((a0) indexedValue.getValue());
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.k((Object) null);
        }
    }
}
