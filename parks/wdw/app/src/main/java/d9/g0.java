package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n0\t¢\u0006\u0004\b\f\u0010\rR)\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e8\u0006¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0016"}, d2 = {"Ld9/g0;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/h0;", "config", "initialKey", "Ld9/r0;", "remoteMediator", "Lkotlin/Function0;", "Ld9/o0;", "pagingSourceFactory", "<init>", "(Ld9/h0;Ljava/lang/Object;Ld9/r0;Lkotlin/jvm/functions/Function0;)V", "Lpo0/i;", "Ld9/i0;", "a", "Lpo0/i;", "()Lpo0/i;", "getFlow$annotations", "()V", "flow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final po0.i<i0<Value>> flow;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Continuation<? super o0<Key, Value>>, Object>, SuspendFunction {
        a(Object obj) {
            super(1, obj, c1.class, "create", "create(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull Continuation<? super o0<Key, Value>> continuation) {
            return ((c1) ((CallableReference) this).receiver).b(continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/o0;", "<anonymous>", "()Ld9/o0;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.Pager$flow$2", f = "Pager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super o0<Key, Value>>, Object> {
        int o;
        final /* synthetic */ Function0<o0<Key, Value>> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function0<? extends o0<Key, Value>> function0, Continuation<? super b> continuation) {
            super(1, continuation);
            this.p = function0;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new b(this.p, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.p.invoke();
        }

        @Nullable
        public final Object invoke(@Nullable Continuation<? super o0<Key, Value>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public g0(@NotNull h0 h0Var, @Nullable Key key, @Nullable r0<Key, Value> r0Var, @NotNull Function0<? extends o0<Key, Value>> function0) {
        Intrinsics.checkNotNullParameter(h0Var, "config");
        Intrinsics.checkNotNullParameter(function0, "pagingSourceFactory");
        this.flow = new b0(function0 instanceof c1 ? new a(function0) : new b(function0, null), key, h0Var, r0Var).i();
    }

    @NotNull
    public final po0.i<i0<Value>> a() {
        return this.flow;
    }

    public /* synthetic */ g0(h0 h0Var, Object obj, r0 r0Var, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(h0Var, (i & 2) != 0 ? null : obj, r0Var, function0);
    }
}
