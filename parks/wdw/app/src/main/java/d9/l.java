package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005H\u0086@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001a"}, d2 = {"Ld9/l;", ResidentOffersDataFactory.EMPTY_STRING, "T", "<init>", "()V", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", "event", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/a0$b;", "a", "()Ld9/a0$b;", "Ld9/m;", "Ld9/m;", "list", "Lwo0/a;", "Lwo0/a;", "lock", ResidentOffersDataFactory.EMPTY_STRING, "I", "maxEventIndex", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageController\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n120#2,10:282\n120#2,8:292\n129#2:305\n1559#3:300\n1590#3,4:301\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageController\n*L\n127#1:282,10\n137#1:292,8\n137#1:305\n141#1:300\n141#1:301,4\n*E\n"})
final class l<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final m<T> list = new m<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final wo0.a lock = wo0.g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int maxEventIndex = -1;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", i = {0, 0}, l = {287}, m = "getStateAsEvents", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        final /* synthetic */ l<T> r;
        int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l<T> lVar, Continuation<? super a> continuation) {
            super(continuation);
            this.r = lVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return this.r.b(this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", i = {0, 0, 0}, l = {287}, m = "record", n = {"this", "event", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class b extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        /* synthetic */ Object r;
        final /* synthetic */ l<T> s;
        int t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l<T> lVar, Continuation<? super b> continuation) {
            super(continuation);
            this.s = lVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return this.s.c(null, this);
        }
    }

    @Nullable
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
    @Nullable
    public final Object b(@NotNull Continuation<? super List<? extends IndexedValue<? extends a0<T>>>> continuation) {
        a aVar;
        wo0.a aVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.s = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar2 = this.lock;
            aVar.o = this;
            aVar.p = aVar2;
            aVar.s = 1;
            if (aVar2.q((Object) null, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wo0.a aVar3 = (wo0.a) aVar.p;
            l<T> lVar = (l) aVar.o;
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
            aVar2.E((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(@NotNull IndexedValue<? extends a0<T>> indexedValue, @NotNull Continuation<? super Unit> continuation) {
        b bVar;
        wo0.a aVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.t = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        } else {
            bVar = new b(this, continuation);
        }
        Object obj = bVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.t;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.lock;
            bVar.o = this;
            bVar.p = indexedValue;
            bVar.q = aVar;
            bVar.t = 1;
            if (aVar.q((Object) null, bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wo0.a aVar2 = (wo0.a) bVar.q;
            indexedValue = (IndexedValue) bVar.p;
            l<T> lVar = (l) bVar.o;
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
            aVar.E((Object) null);
        }
    }
}
