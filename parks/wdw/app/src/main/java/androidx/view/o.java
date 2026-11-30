package androidx.view;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import oo0.v;
import oo0.y;
import org.jetbrains.annotations.NotNull;
import po0.i;
import po0.j;
import po0.k;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Lpo0/i;", "Landroidx/lifecycle/u;", "lifecycle", "Landroidx/lifecycle/u$b;", "minActiveState", "a", "(Lpo0/i;Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;)Lpo0/i;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Loo0/v;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Loo0/v;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", i = {0}, l = {92}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"}, v = 1)
    static final class a<T> extends SuspendLambda implements Function2<v<? super T>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ u q;
        final /* synthetic */ u.b r;
        final /* synthetic */ i<T> s;

        /* JADX INFO: renamed from: androidx.lifecycle.o$a$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ i<T> p;
            final /* synthetic */ v<T> q;

            /* JADX INFO: renamed from: androidx.lifecycle.o$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0021a<T> implements j {
                final /* synthetic */ v<T> a;

                /* JADX WARN: Multi-variable type inference failed */
                C0021a(v<? super T> vVar) {
                    this.a = vVar;
                }

                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    Object objR = this.a.r(t, continuation);
                    return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            p0(i<? extends T> iVar, v<? super T> vVar, Continuation<? super p0> continuation) {
                super(2, continuation);
                this.p = iVar;
                this.q = vVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new p0(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i<T> iVar = this.p;
                    C0021a c0021a = new C0021a(this.q);
                    this.o = 1;
                    if (iVar.collect(c0021a, this) == coroutine_suspended) {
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

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(u uVar, u.b bVar, i<? extends T> iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = uVar;
            this.r = bVar;
            this.s = iVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.q, this.r, this.s, continuation);
            aVar.p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            v vVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v vVar2 = (v) this.p;
                u uVar = this.q;
                u.b bVar = this.r;
                p0 p0Var = new p0(this.s, vVar2, null);
                this.p = vVar2;
                this.o = 1;
                if (z0.a(uVar, bVar, p0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vVar = vVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vVar = (v) this.p;
                ResultKt.throwOnFailure(obj);
            }
            y.a.a(vVar, (Throwable) null, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(v<? super T> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final <T> i<T> a(@NotNull i<? extends T> iVar, @NotNull u uVar, @NotNull u.b bVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        Intrinsics.checkNotNullParameter(bVar, "minActiveState");
        return k.f(new a(uVar, bVar, iVar, null));
    }

    public static /* synthetic */ i b(i iVar, u uVar, u.b bVar, int i, Object obj) {
        if ((i & 2) != 0) {
            bVar = u.b.STARTED;
        }
        return a(iVar, uVar, bVar);
    }
}
