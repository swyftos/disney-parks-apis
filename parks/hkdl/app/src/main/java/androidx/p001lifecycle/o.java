package androidx.p001lifecycle;

import kn0.v;
import kn0.y;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln0.i;
import ln0.j;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Lln0/i;", "Landroidx/lifecycle/u;", "lifecycle", "Landroidx/lifecycle/u$b;", "minActiveState", "a", "(Lln0/i;Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;)Lln0/i;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkn0/v;", "", "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", i = {0}, l = {92}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"}, v = 1)
    static final class a<T> extends SuspendLambda implements Function2<v<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8498j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f8499k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ u f8500l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ u.b f8501m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ i<T> f8502n;

        /* JADX INFO: renamed from: androidx.lifecycle.o$a$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f8503j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ i<T> f8504k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ v<T> f8505l;

            /* JADX INFO: renamed from: androidx.lifecycle.o$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0111a<T> implements j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ v<T> f8506a;

                /* JADX WARN: Multi-variable type inference failed */
                C0111a(v<? super T> vVar) {
                    this.f8506a = vVar;
                }

                public final Object emit(T t6, Continuation<? super Unit> continuation) {
                    Object objO = this.f8506a.o(t6, continuation);
                    return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            p0(i<? extends T> iVar, v<? super T> vVar, Continuation<? super p0> continuation) {
                super(2, continuation);
                this.f8504k = iVar;
                this.f8505l = vVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new p0(this.f8504k, this.f8505l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f8503j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    i<T> iVar = this.f8504k;
                    C0111a c0111a = new C0111a(this.f8505l);
                    this.f8503j = 1;
                    if (iVar.collect(c0111a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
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
            this.f8500l = uVar;
            this.f8501m = bVar;
            this.f8502n = iVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8500l, this.f8501m, this.f8502n, continuation);
            aVar.f8499k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            v vVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8498j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                v vVar2 = (v) this.f8499k;
                u uVar = this.f8500l;
                u.b bVar = this.f8501m;
                p0 p0Var = new p0(this.f8502n, vVar2, null);
                this.f8499k = vVar2;
                this.f8498j = 1;
                if (z0.a(uVar, bVar, p0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vVar = vVar2;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vVar = (v) this.f8499k;
                ResultKt.throwOnFailure(obj);
            }
            y.a.a(vVar, (Throwable) null, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(v<? super T> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final <T> i<T> a(i<? extends T> iVar, u uVar, u.b bVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        Intrinsics.checkNotNullParameter(bVar, "minActiveState");
        return k.f(new a(uVar, bVar, iVar, null));
    }

    public static /* synthetic */ i b(i iVar, u uVar, u.b bVar, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            bVar = u.b.STARTED;
        }
        return a(iVar, uVar, bVar);
    }
}
