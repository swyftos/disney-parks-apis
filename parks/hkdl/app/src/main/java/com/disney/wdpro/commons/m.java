package com.disney.wdpro.commons;

import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000e\u001a\u0004\u0018\u00018\u00022\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\f\"\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00018\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\t2\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\f\"\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/commons/m;", "Params", "Progress", "Result", "", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "", "f", "()V", "", UXProxyConstants.FlowControl.PARAMS_KEY, "b", "([Ljava/lang/Object;)Ljava/lang/Object;", UXProxyConstants.Telemetry.RESULT_KEY, "e", "(Ljava/lang/Object;)V", "c", "([Ljava/lang/Object;)V", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/f2;", "parentJob", "Lkotlinx/coroutines/f2;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class m<Params, Progress, Result> {
    private final l0 dispatcher;
    private f2 parentJob;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.commons.CoroutineTask$execute$1", f = "CoroutineTask.kt", i = {0}, l = {50}, m = "invokeSuspend", n = {UXProxyConstants.Telemetry.RESULT_KEY}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Params[] $params;
        Object L$0;
        int label;
        final /* synthetic */ m<Params, Progress, Result> this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.commons.m$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.commons.CoroutineTask$execute$1$1", f = "CoroutineTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0037a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Result $result;
            int label;
            final /* synthetic */ m<Params, Progress, Result> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0037a(m<Params, Progress, Result> mVar, Result result, Continuation<? super C0037a> continuation) {
                super(2, continuation);
                this.this$0 = mVar;
                this.$result = result;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0037a(this.this$0, this.$result, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.e(this.$result);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m<Params, Progress, Result> mVar, Params[] paramsArr, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = mVar;
            this.$params = paramsArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$params, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m<Params, Progress, Result> mVar = this.this$0;
                Params[] paramsArr = this.$params;
                Object objB = mVar.b(Arrays.copyOf(paramsArr, paramsArr.length));
                p2 p2VarC = g1.c();
                C0037a c0037a = new C0037a(this.this$0, objB, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(objB);
                this.label = 1;
                if (kotlinx.coroutines.i.g(p2VarC, c0037a, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public m() {
        l0 l0Var = null;
        this(l0Var, 1, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Throwable th) {
        return Unit.INSTANCE;
    }

    protected abstract Result b(Params... params);

    public final void c(Params... params) {
        Intrinsics.checkNotNullParameter(params, UXProxyConstants.FlowControl.PARAMS_KEY);
        f();
        f2 f2Var = null;
        f2 f2VarD = kotlinx.coroutines.i.d(q0.a(this.dispatcher), (CoroutineContext) null, (r0) null, new a(this, params, null), 3, (Object) null);
        this.parentJob = f2VarD;
        if (f2VarD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentJob");
        } else {
            f2Var = f2VarD;
        }
        f2Var.invokeOnCompletion(new Function1() { // from class: com.disney.wdpro.commons.l
            public final Object invoke(Object obj) {
                return m.d((Throwable) obj);
            }
        });
    }

    protected void e(Result result) {
    }

    protected void f() {
    }

    @JvmOverloads
    public m(l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        this.dispatcher = l0Var;
    }

    public /* synthetic */ m(l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? g1.a() : l0Var);
    }
}
