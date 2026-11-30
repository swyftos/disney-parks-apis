package com.disney.hkdluilib.view.scanner;

import android.view.View;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u001a\u0014\u0010\t\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0004\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0004¨\u0006\f"}, d2 = {"slideUpWithFadeOut", "", "Landroid/view/View;", "slideUpDuration", "", "fadeOutDelayMs", "fadeOutDuration", "onEnd", "Lkotlin/Function0;", "animateSlidingUp", "duration", "fadeOut", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraScanView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraScanView.kt\ncom/disney/hkdluilib/view/scanner/CameraScanViewKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,199:1\n257#2,2:200\n*S KotlinDebug\n*F\n+ 1 CameraScanView.kt\ncom/disney/hkdluilib/view/scanner/CameraScanViewKt\n*L\n186#1:200,2\n*E\n"})
public final class CameraScanViewKt {

    /* JADX INFO: renamed from: com.disney.hkdluilib.view.scanner.CameraScanViewKt$slideUpWithFadeOut$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdluilib.view.scanner.CameraScanViewKt$slideUpWithFadeOut$1", f = "CameraScanView.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $fadeOutDelayMs;
        final /* synthetic */ long $fadeOutDuration;
        final /* synthetic */ Function0<Unit> $onEnd;
        final /* synthetic */ long $slideUpDuration;
        final /* synthetic */ View $this_slideUpWithFadeOut;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(View view, long j, long j2, long j3, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_slideUpWithFadeOut = view;
            this.$slideUpDuration = j;
            this.$fadeOutDelayMs = j2;
            this.$fadeOutDuration = j3;
            this.$onEnd = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_slideUpWithFadeOut, this.$slideUpDuration, this.$fadeOutDelayMs, this.$fadeOutDuration, this.$onEnd, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CameraScanViewKt.animateSlidingUp(this.$this_slideUpWithFadeOut, this.$slideUpDuration);
                long j = this.$slideUpDuration + this.$fadeOutDelayMs;
                this.label = 1;
                if (z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CameraScanViewKt.fadeOut(this.$this_slideUpWithFadeOut, this.$fadeOutDuration);
            Function0<Unit> function0 = this.$onEnd;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void animateSlidingUp(final View view, final long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.measure(0, 0);
        view.animate().alpha(0.0f).translationYBy(view.getMeasuredHeight()).setDuration(0L).withEndAction(new Runnable() { // from class: com.disney.hkdluilib.view.scanner.i
            @Override // java.lang.Runnable
            public final void run() {
                CameraScanViewKt.animateSlidingUp$lambda$0(view, j);
            }
        });
    }

    public static /* synthetic */ void animateSlidingUp$default(View view, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 100;
        }
        animateSlidingUp(view, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateSlidingUp$lambda$0(View view, long j) {
        view.setVisibility(0);
        view.animate().translationYBy(-view.getMeasuredHeight()).alpha(1.0f).setDuration(j).start();
    }

    public static final void fadeOut(View view, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().alpha(0.0f).setDuration(j);
    }

    public static /* synthetic */ void fadeOut$default(View view, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        fadeOut(view, j);
    }

    public static final void slideUpWithFadeOut(View view, long j, long j2, long j3, Function0<Unit> function0) {
        x xVarA;
        Intrinsics.checkNotNullParameter(view, "<this>");
        e0 context = view.getContext();
        e0 e0Var = context instanceof e0 ? context : null;
        if (e0Var == null || (xVarA = f0.a(e0Var)) == null || kotlinx.coroutines.i.d(xVarA, (CoroutineContext) null, (r0) null, new AnonymousClass1(view, j, j2, j3, function0, null), 3, (Object) null) == null) {
            kotlinx.coroutines.i.d(q0.a(g1.c()), (CoroutineContext) null, (r0) null, new CameraScanViewKt$slideUpWithFadeOut$2$1(view, j, j2, j3, function0, null), 3, (Object) null);
        }
    }
}
