package x8;

import androidx.compose.runtime.d0;
import com.baidu.platform.comapi.map.MapBundleKey;
import k1.l3;
import k1.o1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.h0;
import ln0.i;
import ln0.j;
import ln0.k;
import w8.CombinedLoadStates;
import w8.i0;
import w8.j0;
import w8.k0;
import w8.t;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0019\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0012\u0010\u0011R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR7\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R+\u0010*\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020%8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010-\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lx8/b;", "", "T", "Lln0/i;", "Lw8/i0;", "flow", "<init>", "(Lln0/i;)V", "", "m", "()V", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "f", "(I)Ljava/lang/Object;", "j", com.baidu.mapsdkplatform.comapi.d.a, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "a", "Lln0/i;", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/coroutines/CoroutineContext;", "mainDispatcher", "x8/b$c", "c", "Lx8/b$c;", "pagingDataPresenter", "Lw8/t;", "<set-?>", "Lk1/o1;", "h", "()Lw8/t;", "k", "(Lw8/t;)V", "itemSnapshotList", "Lw8/i;", "i", "()Lw8/i;", "l", "(Lw8/i;)V", "loadState", "g", "()I", "itemCount", "paging-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyPagingItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,230:1\n81#2:231\n107#2,2:232\n81#2:234\n107#2,2:235\n*S KotlinDebug\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n*L\n88#1:231\n88#1:232,2\n160#1:234\n160#1:235,2\n*E\n"})
public final class b<T> {
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final i<i0<T>> flow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineContext mainDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final c pagingDataPresenter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final o1 itemSnapshotList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final o1 loadState;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lw8/i;", "it", "", "a", "(Lw8/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    static final class a<T> implements j {
        final /* synthetic */ b<T> a;

        a(b<T> bVar) {
            this.a = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(CombinedLoadStates combinedLoadStates, Continuation<? super Unit> continuation) {
            this.a.l(combinedLoadStates);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: x8.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lw8/i0;", "it", "", "<anonymous>", "(Lw8/i0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.compose.LazyPagingItems$collectPagingData$2", f = "LazyPagingItems.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    static final class C0305b extends SuspendLambda implements Function2<i0<T>, Continuation<? super Unit>, Object> {
        int j;
        /* synthetic */ Object k;
        final /* synthetic */ b<T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0305b(b<T> bVar, Continuation<? super C0305b> continuation) {
            super(2, continuation);
            this.l = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i0<T> i0Var, Continuation<? super Unit> continuation) {
            return create(i0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0305b c0305b = new C0305b(this.l, continuation);
            c0305b.k = obj;
            return c0305b;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i0<T> i0Var = (i0) this.k;
                c cVar = ((b) this.l).pagingDataPresenter;
                this.j = 1;
                if (cVar.n(i0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"x8/b$c", "Lw8/k0;", "Lw8/j0;", "event", "", "r", "(Lw8/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c extends k0<T> {
        final /* synthetic */ b<T> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<T> bVar, CoroutineContext coroutineContext, i0<T> i0Var) {
            super(coroutineContext, i0Var);
            this.m = bVar;
        }

        @Override // w8.k0
        public Object r(j0<T> j0Var, Continuation<? super Unit> continuation) {
            this.m.m();
            return Unit.INSTANCE;
        }
    }

    public b(i<i0<T>> iVar) {
        Intrinsics.checkNotNullParameter(iVar, "flow");
        this.flow = iVar;
        CoroutineContext coroutineContextB = androidx.compose.ui.platform.j0.k.b();
        this.mainDispatcher = coroutineContextB;
        c cVar = new c(this, coroutineContextB, iVar instanceof h0 ? (i0) CollectionsKt.firstOrNull(((h0) iVar).a()) : null);
        this.pagingDataPresenter = cVar;
        this.itemSnapshotList = d0.i(cVar.t(), (l3) null, 2, (Object) null);
        CombinedLoadStates combinedLoadStates = (CombinedLoadStates) cVar.p().getValue();
        this.loadState = d0.i(combinedLoadStates == null ? new CombinedLoadStates(x8.c.b.getRefresh(), x8.c.b.getPrepend(), x8.c.b.getAppend(), x8.c.b, null, 16, null) : combinedLoadStates, (l3) null, 2, (Object) null);
    }

    private final void k(t<T> tVar) {
        this.itemSnapshotList.setValue(tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(CombinedLoadStates combinedLoadStates) {
        this.loadState.setValue(combinedLoadStates);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        k(this.pagingDataPresenter.t());
    }

    public final Object d(Continuation<? super Unit> continuation) {
        Object objCollect = k.A(this.pagingDataPresenter.p()).collect(new a(this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object e(Continuation<? super Unit> continuation) {
        Object objL = k.l(this.flow, new C0305b(this, null), continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
    }

    public final T f(int index) {
        this.pagingDataPresenter.o(index);
        return h().get(index);
    }

    public final int g() {
        return h().size();
    }

    public final t<T> h() {
        return (t) this.itemSnapshotList.getValue();
    }

    public final CombinedLoadStates i() {
        return (CombinedLoadStates) this.loadState.getValue();
    }

    public final T j(int index) {
        return h().get(index);
    }
}
