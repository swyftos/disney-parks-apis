package e9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import d9.CombinedLoadStates;
import d9.i0;
import d9.j0;
import d9.k0;
import d9.t;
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
import n1.b2;
import n1.i4;
import n1.j4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;
import po0.i;
import po0.j;
import po0.k;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0019\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0012\u0010\u0011R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR7\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R+\u0010*\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020%8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010-\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Le9/b;", ResidentOffersDataFactory.EMPTY_STRING, "T", "Lpo0/i;", "Ld9/i0;", "flow", "<init>", "(Lpo0/i;)V", ResidentOffersDataFactory.EMPTY_STRING, "m", "()V", ResidentOffersDataFactory.EMPTY_STRING, "index", "f", "(I)Ljava/lang/Object;", "j", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "a", "Lpo0/i;", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/coroutines/CoroutineContext;", "mainDispatcher", "e9/b$c", "c", "Le9/b$c;", "pagingDataPresenter", "Ld9/t;", "<set-?>", "Ln1/b2;", "h", "()Ld9/t;", "k", "(Ld9/t;)V", "itemSnapshotList", "Ld9/i;", "i", "()Ld9/i;", "l", "(Ld9/i;)V", "loadState", "g", "()I", "itemCount", "paging-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyPagingItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,230:1\n81#2:231\n107#2,2:232\n81#2:234\n107#2,2:235\n*S KotlinDebug\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n*L\n88#1:231\n88#1:232,2\n160#1:234\n160#1:235,2\n*E\n"})
public final class b<T> {
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final i<i0<T>> flow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final CoroutineContext mainDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final c pagingDataPresenter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b2 itemSnapshotList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final b2 loadState;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Ld9/i;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    static final class a<T> implements j {
        final /* synthetic */ b<T> a;

        a(b<T> bVar) {
            this.a = bVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(@NotNull CombinedLoadStates combinedLoadStates, @NotNull Continuation<? super Unit> continuation) {
            this.a.l(combinedLoadStates);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: e9.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Ld9/i0;", "it", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ld9/i0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.compose.LazyPagingItems$collectPagingData$2", f = "LazyPagingItems.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    static final class C0191b extends SuspendLambda implements Function2<i0<T>, Continuation<? super Unit>, Object> {
        int o;
        /* synthetic */ Object p;
        final /* synthetic */ b<T> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0191b(b<T> bVar, Continuation<? super C0191b> continuation) {
            super(2, continuation);
            this.q = bVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull i0<T> i0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(i0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C0191b c0191b = new C0191b(this.q, continuation);
            c0191b.p = obj;
            return c0191b;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i0<T> i0Var = (i0) this.p;
                c cVar = ((b) this.q).pagingDataPresenter;
                this.o = 1;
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"e9/b$c", "Ld9/k0;", "Ld9/j0;", "event", ResidentOffersDataFactory.EMPTY_STRING, "r", "(Ld9/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c extends k0<T> {
        final /* synthetic */ b<T> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<T> bVar, CoroutineContext coroutineContext, i0<T> i0Var) {
            super(coroutineContext, i0Var);
            this.m = bVar;
        }

        @Override // d9.k0
        @Nullable
        public Object r(@NotNull j0<T> j0Var, @NotNull Continuation<? super Unit> continuation) {
            this.m.m();
            return Unit.INSTANCE;
        }
    }

    public b(@NotNull i<i0<T>> iVar) {
        Intrinsics.checkNotNullParameter(iVar, "flow");
        this.flow = iVar;
        CoroutineContext coroutineContextB = androidx.compose.ui.platform.j0.p.b();
        this.mainDispatcher = coroutineContextB;
        c cVar = new c(this, coroutineContextB, iVar instanceof h0 ? (i0) CollectionsKt.firstOrNull(((h0) iVar).b()) : null);
        this.pagingDataPresenter = cVar;
        this.itemSnapshotList = j4.i(cVar.t(), (i4) null, 2, (Object) null);
        CombinedLoadStates combinedLoadStates = (CombinedLoadStates) cVar.p().getValue();
        this.loadState = j4.i(combinedLoadStates == null ? new CombinedLoadStates(e9.c.b.getRefresh(), e9.c.b.getPrepend(), e9.c.b.getAppend(), e9.c.b, null, 16, null) : combinedLoadStates, (i4) null, 2, (Object) null);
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

    @Nullable
    public final Object d(@NotNull Continuation<? super Unit> continuation) {
        Object objCollect = k.A(this.pagingDataPresenter.p()).collect(new a(this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Nullable
    public final Object e(@NotNull Continuation<? super Unit> continuation) {
        Object objL = k.l(this.flow, new C0191b(this, null), continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
    }

    @Nullable
    public final T f(int index) {
        this.pagingDataPresenter.o(index);
        return h().get(index);
    }

    public final int g() {
        return h().size();
    }

    @NotNull
    public final t<T> h() {
        return (t) this.itemSnapshotList.getValue();
    }

    @NotNull
    public final CombinedLoadStates i() {
        return (CombinedLoadStates) this.loadState.getValue();
    }

    @Nullable
    public final T j(int index) {
        return h().get(index);
    }
}
