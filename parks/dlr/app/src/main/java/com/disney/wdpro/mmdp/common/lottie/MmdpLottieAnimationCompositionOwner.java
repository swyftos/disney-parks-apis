package com.disney.wdpro.mmdp.common.lottie;

import android.content.Context;
import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import be.b0;
import be.j;
import be.v;
import com.airbnb.lottie.r;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.lottie.MmdpLottieAnimationCompositionOwner;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0015\u001a\u00020\u00142'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006#"}, d2 = {"Lcom/disney/wdpro/mmdp/common/lottie/MmdpLottieAnimationCompositionOwner;", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/lifecycle/u;)V", "Landroid/content/Context;", "context", "", "url", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lbe/j;", "Lkotlin/ParameterName;", "name", "result", "", "onCompositionResult", "loadCompositionUrl", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "res", "loadCompositionRawRes", "(Landroid/content/Context;ILkotlin/jvm/functions/Function1;)V", "onStop", "()V", "Landroidx/lifecycle/u;", "Lcom/airbnb/lottie/r;", "lottieTask", "Lcom/airbnb/lottie/r;", "Lbe/b0;", "successListener", "Lbe/b0;", "", "failureListener", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class MmdpLottieAnimationCompositionOwner implements d0 {

    @Nullable
    private b0<Throwable> failureListener;

    @NotNull
    private final u lifecycle;

    @Nullable
    private r<j> lottieTask;

    @Nullable
    private b0<j> successListener;

    @Inject
    public MmdpLottieAnimationCompositionOwner(@MmdpLottieOwnerLifecycle @NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.lifecycle = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadCompositionRawRes$lambda$0(Function1 function1, j jVar) {
        LogInstrumentation.d("Animation", "Composition loaded");
        function1.invoke(new Result.Success(jVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadCompositionRawRes$lambda$1(Function1 function1, Throwable th) {
        LogInstrumentation.d("Animation", "Composition load failed");
        function1.invoke(new Result.Failure(new Exception(th)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadCompositionUrl$lambda$0(Function1 function1, j jVar) {
        LogInstrumentation.d("Animation", "Composition loaded");
        function1.invoke(new Result.Success(jVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadCompositionUrl$lambda$1(Function1 function1, Throwable th) {
        LogInstrumentation.d("Animation", "Composition load failed");
        function1.invoke(new Result.Failure(new Exception(th)));
    }

    public final void loadCompositionRawRes(@NotNull Context context, int res, @NotNull final Function1<? super Result<? extends j>, Unit> onCompositionResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCompositionResult, "onCompositionResult");
        this.lifecycle.a(this);
        this.successListener = new b0() { // from class: m20.a
            public final void onResult(Object obj) {
                MmdpLottieAnimationCompositionOwner.loadCompositionRawRes$lambda$0(onCompositionResult, (j) obj);
            }
        };
        this.failureListener = new b0() { // from class: m20.b
            public final void onResult(Object obj) {
                MmdpLottieAnimationCompositionOwner.loadCompositionRawRes$lambda$1(onCompositionResult, (Throwable) obj);
            }
        };
        this.lottieTask = v.F(context, res).d(this.successListener).c(this.failureListener);
    }

    public final void loadCompositionUrl(@NotNull Context context, @NotNull String url, @NotNull final Function1<? super Result<? extends j>, Unit> onCompositionResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(onCompositionResult, "onCompositionResult");
        this.lifecycle.a(this);
        this.successListener = new b0() { // from class: m20.c
            public final void onResult(Object obj) {
                MmdpLottieAnimationCompositionOwner.loadCompositionUrl$lambda$0(onCompositionResult, (j) obj);
            }
        };
        this.failureListener = new b0() { // from class: m20.d
            public final void onResult(Object obj) {
                MmdpLottieAnimationCompositionOwner.loadCompositionUrl$lambda$1(onCompositionResult, (Throwable) obj);
            }
        };
        this.lottieTask = v.J(context, url).d(this.successListener).c(this.failureListener);
    }

    @t0(u.a.ON_STOP)
    public final void onStop() {
        r<j> rVar = this.lottieTask;
        if (rVar != null) {
            rVar.k(this.successListener);
            rVar.j(this.failureListener);
        }
        this.successListener = null;
        this.failureListener = null;
        this.lottieTask = null;
    }
}
