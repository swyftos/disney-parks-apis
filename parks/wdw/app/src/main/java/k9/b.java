package k9;

import androidx.coroutines.a1;
import androidx.coroutines.f0;
import androidx.coroutines.q0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import d9.PagingState;
import d9.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0004\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001at\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00012.\u0010\u0010\u001a*\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0087@¢\u0006\u0004\b\u0012\u0010\u0013\u001a \u0010\u0016\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0087@¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0019\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\n*\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001b\u001a\u00020\u00018\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ld9/o0$a;", ResidentOffersDataFactory.EMPTY_STRING, "params", "key", "b", "(Ld9/o0$a;I)I", "itemCount", "c", "(Ld9/o0$a;II)I", ResidentOffersDataFactory.EMPTY_STRING, "Value", "Landroidx/room/q0;", "sourceQuery", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "convertRows", "Ld9/o0$b;", "d", "(Ld9/o0$a;Landroidx/room/q0;ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "db", "e", "(Landroidx/room/q0;Landroidx/room/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/p0;", "a", "(Ld9/p0;)Ljava/lang/Integer;", "INITIAL_ITEM_COUNT", "I", "room-paging"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/paging/util/RoomPagingUtil")
final /* synthetic */ class b {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.paging.util.RoomPagingUtil__RoomPagingUtilKt", f = "RoomPagingUtil.kt", i = {0, 0, 0}, l = {130}, m = "queryDatabase", n = {"itemCount", "limit", "offset"}, s = {"I$0", "I$1", "I$2"})
    static final class a<Value> extends ContinuationImpl {
        int o;
        int p;
        int q;
        /* synthetic */ Object r;
        int s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.s |= Integer.MIN_VALUE;
            return k9.a.d(null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: k9.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.paging.util.RoomPagingUtil__RoomPagingUtilKt$queryItemCount$2", f = "RoomPagingUtil.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
    static final class C0247b extends SuspendLambda implements Function2<p0, Continuation<? super Integer>, Object> {
        int o;
        final /* synthetic */ f0 p;
        final /* synthetic */ String q;
        final /* synthetic */ q0 r;

        /* JADX INFO: renamed from: k9.b$b$a */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/a1;", "connection", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Landroidx/room/a1;)I"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.paging.util.RoomPagingUtil__RoomPagingUtilKt$queryItemCount$2$1", f = "RoomPagingUtil.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<a1, Continuation<? super Integer>, Object> {
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ String q;
            final /* synthetic */ q0 r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, q0 q0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = str;
                this.r = q0Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int d(q0 q0Var, d dVar) {
                q0Var.c().invoke(dVar);
                if (dVar.A0()) {
                    return dVar.getInt(0);
                }
                return 0;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(a1 a1Var, Continuation<? super Integer> continuation) {
                return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.q, this.r, continuation);
                aVar.p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                a1 a1Var = (a1) this.p;
                String str = this.q;
                final q0 q0Var = this.r;
                Function1 function1 = new Function1() { // from class: k9.c
                    public final Object invoke(Object obj2) {
                        return Integer.valueOf(b.C0247b.a.d(q0Var, (d) obj2));
                    }
                };
                this.o = 1;
                Object objB = a1Var.b(str, function1, this);
                return objB == coroutine_suspended ? coroutine_suspended : objB;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0247b(f0 f0Var, String str, q0 q0Var, Continuation<? super C0247b> continuation) {
            super(2, continuation);
            this.p = f0Var;
            this.q = str;
            this.r = q0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0247b(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            f0 f0Var = this.p;
            a aVar = new a(this.q, this.r, null);
            this.o = 1;
            Object objUseConnection = f0Var.useConnection(true, aVar, this);
            return objUseConnection == coroutine_suspended ? coroutine_suspended : objUseConnection;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Integer> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Nullable
    public static final <Value> Integer a(@NotNull PagingState<Integer, Value> pagingState) {
        Intrinsics.checkNotNullParameter(pagingState, "<this>");
        Integer anchorPosition = pagingState.getAnchorPosition();
        if (anchorPosition != null) {
            return Integer.valueOf(Math.max(0, anchorPosition.intValue() - (pagingState.getConfig().initialLoadSize / 2)));
        }
        return null;
    }

    public static final int b(@NotNull o0.a<Integer> aVar, int i) {
        Intrinsics.checkNotNullParameter(aVar, "params");
        if (!(aVar instanceof o0.a.c)) {
            return aVar.getLoadSize();
        }
        o0.a.c cVar = (o0.a.c) aVar;
        return i < cVar.getLoadSize() ? i : cVar.getLoadSize();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int c(@NotNull o0.a<Integer> aVar, int i, int i2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(aVar, "params");
        if (aVar instanceof o0.a.c) {
            o0.a.c cVar = (o0.a.c) aVar;
            if (i < cVar.getLoadSize()) {
                return 0;
            }
            return i - cVar.getLoadSize();
        }
        if (aVar instanceof o0.a.C0168a) {
            return i;
        }
        if (!(aVar instanceof o0.a.d)) {
            throw new NoWhenBranchMatchedException();
        }
        o0.a.d dVar = (o0.a.d) aVar;
        return i >= i2 - dVar.getLoadSize() ? Math.max(0, i2 - dVar.getLoadSize()) : i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <Value> Object d(@NotNull o0.a<Integer> aVar, @NotNull q0 q0Var, int i, @NotNull Function3<? super q0, ? super Integer, ? super Continuation<? super List<? extends Value>>, ? extends Object> function3, @NotNull Continuation<? super o0.b<Integer, Value>> continuation) {
        a aVar2;
        int iC;
        int i2;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i3 = aVar2.s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar2.s = i3 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        } else {
            aVar2 = new a(continuation);
        }
        Object objInvoke = aVar2.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = aVar2.s;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Integer numA = aVar.a();
            int iIntValue = numA != null ? numA.intValue() : 0;
            int iB = k9.a.b(aVar, iIntValue);
            iC = k9.a.c(aVar, iIntValue, i);
            int i5 = iB + iC > i ? i - iC : iB;
            q0 q0Var2 = new q0("SELECT * FROM ( " + q0Var.getSql() + " ) LIMIT " + iB + " OFFSET " + iC, q0Var.c());
            Integer numBoxInt = Boxing.boxInt(i5);
            aVar2.o = i;
            aVar2.p = iB;
            aVar2.q = iC;
            aVar2.s = 1;
            objInvoke = function3.invoke(q0Var2, numBoxInt, aVar2);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = iB;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iC = aVar2.q;
            i2 = aVar2.p;
            i = aVar2.o;
            ResultKt.throwOnFailure(objInvoke);
        }
        int i10 = iC;
        List list = (List) objInvoke;
        int size = list.size() + i10;
        Integer numBoxInt2 = null;
        Integer numBoxInt3 = (list.isEmpty() || list.size() < i2 || size >= i) ? null : Boxing.boxInt(size);
        if (i10 > 0 && !list.isEmpty()) {
            numBoxInt2 = Boxing.boxInt(i10);
        }
        return new o0.b.c(list, numBoxInt2, numBoxInt3, i10, Math.max(0, i - size));
    }

    @Nullable
    public static final Object e(@NotNull q0 q0Var, @NotNull f0 f0Var, @NotNull Continuation<? super Integer> continuation) {
        return i.g(f0Var.getCoroutineScope().getCoroutineContext(), new C0247b(f0Var, "SELECT COUNT(*) FROM ( " + q0Var.getSql() + " )", q0Var, null), continuation);
    }
}
