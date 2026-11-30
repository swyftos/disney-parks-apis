package androidx.p001lifecycle;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000b\u001a\u00020\n2'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ8\u0010\r\u001a\u00020\n2'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8 X \u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/lifecycle/x;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/f2;", "c", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "b", "Landroidx/lifecycle/u;", "a", "()Landroidx/lifecycle/u;", "lifecycle", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class x implements kotlinx.coroutines.p0 {

    /* JADX INFO: renamed from: androidx.lifecycle.x$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.jvm.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8572j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> f8574l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p0(Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.f8574l = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return x.this.new p0(this.f8574l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8572j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                u uVarA = x.this.a();
                Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> function2 = this.f8574l;
                this.f8572j = 1;
                if (v0.a(uVarA, function2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.lifecycle.x$b, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.jvm.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0327b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8575j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> f8577l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0327b(Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0327b> continuation) {
            super(2, continuation);
            this.f8577l = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return x.this.new C0327b(this.f8577l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8575j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                u uVarA = x.this.a();
                Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> function2 = this.f8577l;
                this.f8575j = 1;
                if (v0.b(uVarA, function2, this) == coroutine_suspended) {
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

    public abstract u a();

    @Deprecated(message = "launchWhenResumed is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.RESUMED.")
    public final f2 b(Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return i.d(this, (CoroutineContext) null, (r0) null, new p0(block, null), 3, (Object) null);
    }

    @Deprecated(message = "launchWhenStarted is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.STARTED.")
    public final f2 c(Function2<? super kotlinx.coroutines.p0, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return i.d(this, (CoroutineContext) null, (r0) null, new C0327b(block, null), 3, (Object) null);
    }
}
