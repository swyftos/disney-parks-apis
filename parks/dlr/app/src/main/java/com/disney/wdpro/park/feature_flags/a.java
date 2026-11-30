package com.disney.wdpro.park.feature_flags;

import android.app.Application;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.android.b1;
import com.launchdarkly.sdk.android.c1;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/feature_flags/a;", "", "Lcom/disney/wdpro/park/feature_flags/f;", "mobileKeys", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lcom/disney/wdpro/park/feature_flags/f;Lkotlinx/coroutines/l0;)V", "Landroid/app/Application;", "application", "", "c", "(Landroid/app/Application;)V", "Lcom/launchdarkly/sdk/android/b1;", "b", "()Lcom/launchdarkly/sdk/android/b1;", "Lcom/disney/wdpro/park/feature_flags/f;", "Lkotlinx/coroutines/l0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlinx/coroutines/p0;", "initScope", "Lkotlinx/coroutines/p0;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @Deprecated
    public static final int START_WAIT_SECONDS = 5;

    @Deprecated
    @NotNull
    public static final String TAG = "ParkLibLaunchDarkly";

    @NotNull
    private final p0 initScope;

    @NotNull
    private final AtomicBoolean initialized;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final f mobileKeys;

    @NotNull
    private static final C0011a Companion = new C0011a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.feature_flags.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/feature_flags/a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "START_WAIT_SECONDS", "I", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class C0011a {
        public /* synthetic */ C0011a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0011a() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.feature_flags.LaunchDarklyClientManager$init$1", f = "LaunchDarklyClientManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Application $application;
        final /* synthetic */ String $mobileKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Application application, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$mobileKey = str;
            this.$application = application;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.$mobileKey, this.$application, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                LDContext lDContextB = LDContext.b(a.this.mobileKeys.a()).a(true).b();
                b1.Q(this.$application, new c1.a(c1.a.a.Enabled).c(this.$mobileKey).a(), lDContextB, 5);
            } catch (RuntimeException unused) {
                a.this.mobileKeys.c();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull f fVar, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(fVar, "mobileKeys");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.mobileKeys = fVar;
        this.ioDispatcher = l0Var;
        this.initialized = new AtomicBoolean(false);
        this.initScope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
    }

    @Nullable
    public final b1 b() {
        try {
            return b1.K();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void c(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (this.initialized.compareAndSet(false, true)) {
            String strB = this.mobileKeys.b();
            if (strB.length() == 0) {
                this.mobileKeys.c();
            } else {
                i.d(this.initScope, (CoroutineContext) null, (r0) null, new b(strB, application, null), 3, (Object) null);
            }
        }
    }
}
