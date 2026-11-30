package androidx.compose.ui.platform;

import android.view.View;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/platform/t3;", "", "<init>", "()V", "Landroid/view/View;", "rootView", "Ln1/j3;", "a", "(Landroid/view/View;)Ln1/j3;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/platform/s3;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "factory", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t3 f5968a = new t3();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final AtomicReference<s3> factory = new AtomicReference<>(s3.INSTANCE.c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5970c = 8;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/t3$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.f2 f5971a;

        a(kotlinx.coroutines.f2 f2Var) {
            this.f5971a = f2Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v5) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v5) {
            v5.removeOnAttachStateChangeListener(this);
            kotlinx.coroutines.f2.a.b(this.f5971a, (CancellationException) null, 1, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", f = "WindowRecomposer.android.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f5972o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p008n1.j3 f5973p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f5974q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p008n1.j3 j3Var, View view, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f5973p = j3Var;
            this.f5974q = view;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f5973p, this.f5974q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f5972o;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p008n1.j3 j3Var = this.f5973p;
                    this.f5972o = 1;
                    if (j3Var.w0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (u3.f(this.f5974q) == this.f5973p) {
                    u3.i(this.f5974q, null);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                if (u3.f(this.f5974q) == this.f5973p) {
                    u3.i(this.f5974q, null);
                }
                throw th;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private t3() {
    }

    @NotNull
    public final p008n1.j3 a(@NotNull View rootView) {
        p008n1.j3 j3VarA = factory.get().a(rootView);
        u3.i(rootView, j3VarA);
        rootView.addOnAttachStateChangeListener(new a(kotlinx.coroutines.i.d(kotlinx.coroutines.x1.a, HandlerDispatcherKt.from(rootView.getHandler(), "windowRecomposer cleanup").getImmediate(), (kotlinx.coroutines.r0) null, new b(j3VarA, rootView, null), 2, (Object) null)));
        return j3VarA;
    }
}
