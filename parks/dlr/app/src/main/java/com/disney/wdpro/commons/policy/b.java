package com.disney.wdpro.commons.policy;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.x;
import com.google.android.gms.tasks.Task;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 12\u00020\u0001:\u0001\u001cB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\u000fJ\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\rH\u0000¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/disney/wdpro/commons/policy/b;", "Lcom/disney/wdpro/commons/policy/a;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lkotlinx/coroutines/l0;", com.disney.wdpro.commons.di.c.IO_DISPATCHER, "Lca0/b;", "ageSignalsManager", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lkotlinx/coroutines/l0;Lca0/b;)V", "Lkotlin/Result;", "Lca0/e;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "error", "", "j", "(Ljava/lang/Throwable;)Z", "Lcom/disney/wdpro/commons/policy/a$a;", "c", "Lcom/disney/wdpro/commons/policy/a$b;", "d", "", "b", "()Ljava/lang/String;", "a", "()Lcom/disney/wdpro/commons/policy/a$a;", "i", "(Ljava/lang/Throwable;)Ljava/lang/String;", "lastException", "", "k", "(Ljava/lang/Throwable;)V", "result", "l", "(Lca0/e;)Lcom/disney/wdpro/commons/policy/a$a;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lkotlinx/coroutines/l0;", "Lca0/b;", "cachedAgeGatingResult", "Lcom/disney/wdpro/commons/policy/a$b;", "cachedAgeBandResult", "Lcom/disney/wdpro/commons/policy/a$a;", "lastErrorCode", "Ljava/lang/String;", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAgeBandPolicyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AgeBandPolicyImpl.kt\ncom/disney/wdpro/commons/policy/AgeBandPolicyImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
public final class b implements a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long INITIAL_BACKOFF_MS = 1000;
    private static final int MAX_RETRIES = 3;
    private static final int NON_RETRYABLE_APP_NOT_OWNED = -9;
    private static final int NON_RETRYABLE_INTERNAL_ERROR = -100;

    @NotNull
    private final ca0.b ageSignalsManager;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @Nullable
    private volatile a.AbstractC0018a cachedAgeBandResult;

    @Nullable
    private volatile a.b cachedAgeGatingResult;

    @NotNull
    private final l0 ioDispatcher;

    @Nullable
    private volatile String lastErrorCode;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commons/policy/b$a;", "", "<init>", "()V", "Lea0/a;", "fake", "Landroid/content/Context;", "context", "", "a", "(Lea0/a;Landroid/content/Context;)V", "", "MAX_RETRIES", "I", "", "INITIAL_BACKOFF_MS", "J", "NON_RETRYABLE_APP_NOT_OWNED", "NON_RETRYABLE_INTERNAL_ERROR", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:30:0x008a  */
        @JvmStatic
        public final void a(@NotNull ea0.a fake, @NotNull Context context) {
            int i;
            Intrinsics.checkNotNullParameter(fake, "fake");
            Intrinsics.checkNotNullParameter(context, "context");
            String strL = x.l(context, "age_gating_fake_error_code", null);
            if (strL != null && !StringsKt.isBlank(strL)) {
                Integer intOrNull = StringsKt.toIntOrNull(strL);
                if (intOrNull != null) {
                    fake.b(new ca0.a(intOrNull.intValue()));
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Unknown fake error code '");
                sb.append(strL);
                sb.append("', falling through to result config");
            }
            String strL2 = x.l(context, "age_gating_fake_status", "SUPERVISED");
            int iH = x.h(context, "age_gating_fake_age_lower", 13);
            int iH2 = x.h(context, "age_gating_fake_age_upper", 15);
            switch (strL2) {
                case "VERIFIED":
                    i = 0;
                    break;
                case "SUPERVISED_APPROVAL_PENDING":
                    i = 2;
                    break;
                case "UNKNOWN":
                    i = 4;
                    break;
                case "SUPERVISED_APPROVAL_DENIED":
                    i = 3;
                    break;
                default:
                    i = 1;
                    break;
            }
            fake.c(ca0.e.d().g(Integer.valueOf(i)).b(Integer.valueOf(iH)).d(Integer.valueOf(iH2)).a());
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.policy.AgeBandPolicyImpl", f = "AgeBandPolicyImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {161, 175}, m = "awaitAgeSignals-IoAF18A", n = {"lastException", "$this$awaitAgeSignals_IoAF18A_u24lambda_u240_u240", "attempt", "$i$a$-repeat-AgeBandPolicyImpl$awaitAgeSignals$2", "$i$a$-runCatching-AgeBandPolicyImpl$awaitAgeSignals$2$result$1", "lastException", "result", "attempt", "$i$a$-repeat-AgeBandPolicyImpl$awaitAgeSignals$2"}, s = {"L$0", "L$1", "I$2", "I$3", "I$4", "L$0", "L$1", "I$2", "I$3"}, v = 1)
    static final class C0020b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C0020b(Continuation<? super C0020b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objG = b.this.g(this);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Result.box-impl(objG);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.policy.AgeBandPolicyImpl", f = "AgeBandPolicyImpl.kt", i = {1}, l = {89, 91}, m = "evaluateAgeGating", n = {"ageBand"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.d(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)I"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.commons.policy.AgeBandPolicyImpl$evaluateAgeGating$upperBoundLimit$1", f = "AgeBandPolicyImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Integer>, Object> {
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return RemoteConfigurationKt.getAsInt(b.this.remoteConfiguration, "minAgeBandToBlockApp");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Integer> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.policy.AgeBandPolicyImpl", f = "AgeBandPolicyImpl.kt", i = {1}, l = {53, 67}, m = "fetchAgeBand", n = {"minVersion"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.c(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.commons.policy.AgeBandPolicyImpl$fetchAgeBand$minVersion$1", f = "AgeBandPolicyImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return RemoteConfigurationKt.getAsString(b.this.remoteConfiguration, "minAppVersionForPlayAgeSignals");
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public b(@NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @Named(com.disney.wdpro.commons.di.c.IO_DISPATCHER) @NotNull l0 l0Var, @NotNull ca0.b bVar) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(l0Var, com.disney.wdpro.commons.di.c.IO_DISPATCHER);
        Intrinsics.checkNotNullParameter(bVar, "ageSignalsManager");
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.ioDispatcher = l0Var;
        this.ageSignalsManager = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(4:46|22|(6:25|26|27|31|(2:34|(1:37))|36)|39) */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0104  */
    /* JADX WARN: Code duplicated, block: B:46:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a8, code lost:
    
        r4 = 0;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f5, code lost:
    
        if (kotlinx.coroutines.z0.b((1 << r16) * 1000, r2) == r3) goto L39;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f5 -> B:40:0x00f8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Continuation<? super Result<? extends ca0.e>> continuation) {
        C0020b c0020b;
        Ref.ObjectRef objectRef;
        int i;
        int i2;
        int i3;
        int i4;
        Object obj;
        int i5;
        int i6;
        int i7;
        Throwable th;
        Throwable exc;
        if (continuation instanceof C0020b) {
            c0020b = (C0020b) continuation;
            int i8 = c0020b.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c0020b.label = i8 - Integer.MIN_VALUE;
            } else {
                c0020b = new C0020b(continuation);
            }
        } else {
            c0020b = new C0020b(continuation);
        }
        Object objA = c0020b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = c0020b.label;
        if (i9 == 0) {
            ResultKt.throwOnFailure(objA);
            objectRef = new Ref.ObjectRef();
            i = 3;
            i2 = 0;
            if (i2 < i) {
                Result.Companion companion = Result.Companion;
                exc = (Throwable) objectRef.element;
                if (exc == null) {
                    exc = new Exception("Age signals retries exhausted");
                }
                return Result.constructor-impl(ResultKt.createFailure(exc));
            }
            Result.Companion companion2 = Result.Companion;
            Task taskA = this.ageSignalsManager.a(ca0.d.a().a());
            Intrinsics.checkNotNullExpressionValue(taskA, "checkAgeSignals(...)");
            c0020b.L$0 = objectRef;
            c0020b.L$1 = SpillingKt.nullOutSpilledVariable(this);
            c0020b.I$0 = i;
            c0020b.I$1 = i2;
            c0020b.I$2 = i2;
            c0020b.I$3 = 0;
            c0020b.I$4 = 0;
            c0020b.label = 1;
            objA = hn0.b.a(taskA, c0020b);
            if (objA != coroutine_suspended) {
                i4 = 0;
                i3 = i2;
                obj = Result.constructor-impl((ca0.e) objA);
                i5 = i2;
                i6 = i4;
                i7 = i3;
                if (!Result.isSuccess-impl(obj)) {
                    th = Result.exceptionOrNull-impl(obj);
                    objectRef.element = th;
                    if (j(th)) {
                        k((Throwable) objectRef.element);
                        new Exception((Throwable) objectRef.element);
                        c0020b.L$0 = objectRef;
                        c0020b.L$1 = SpillingKt.nullOutSpilledVariable(obj);
                        c0020b.I$0 = i;
                        c0020b.I$1 = i7;
                        c0020b.I$2 = i5;
                        c0020b.I$3 = i6;
                        c0020b.label = 2;
                    }
                }
                return obj;
            }
            return coroutine_suspended;
        }
        if (i9 == 1) {
            i4 = c0020b.I$3;
            i2 = c0020b.I$2;
            i3 = c0020b.I$1;
            i = c0020b.I$0;
            objectRef = (Ref.ObjectRef) c0020b.L$0;
            try {
                ResultKt.throwOnFailure(objA);
            } catch (Throwable th2) {
                Throwable th3 = th2;
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th3));
                i5 = i2;
                i6 = i4;
                i7 = i3;
                if (!Result.isSuccess-impl(obj)) {
                    th = Result.exceptionOrNull-impl(obj);
                    objectRef.element = th;
                    if (j(th)) {
                        k((Throwable) objectRef.element);
                        new Exception((Throwable) objectRef.element);
                        c0020b.L$0 = objectRef;
                        c0020b.L$1 = SpillingKt.nullOutSpilledVariable(obj);
                        c0020b.I$0 = i;
                        c0020b.I$1 = i7;
                        c0020b.I$2 = i5;
                        c0020b.I$3 = i6;
                        c0020b.label = 2;
                    }
                }
                return obj;
            }
            obj = Result.constructor-impl((ca0.e) objA);
            i5 = i2;
            i6 = i4;
            i7 = i3;
            if (!Result.isSuccess-impl(obj)) {
                th = Result.exceptionOrNull-impl(obj);
                objectRef.element = th;
                if (j(th)) {
                    k((Throwable) objectRef.element);
                    new Exception((Throwable) objectRef.element);
                    c0020b.L$0 = objectRef;
                    c0020b.L$1 = SpillingKt.nullOutSpilledVariable(obj);
                    c0020b.I$0 = i;
                    c0020b.I$1 = i7;
                    c0020b.I$2 = i5;
                    c0020b.I$3 = i6;
                    c0020b.label = 2;
                }
            }
            return obj;
        }
        if (i9 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i7 = c0020b.I$1;
        int i10 = c0020b.I$0;
        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) c0020b.L$0;
        ResultKt.throwOnFailure(objA);
        i = i10;
        objectRef = objectRef2;
        i2 = i7 + 1;
        if (i2 < i) {
            Result.Companion companion4 = Result.Companion;
            exc = (Throwable) objectRef.element;
            if (exc == null) {
                exc = new Exception("Age signals retries exhausted");
            }
            return Result.constructor-impl(ResultKt.createFailure(exc));
        }
        Result.Companion companion5 = Result.Companion;
        Task taskA2 = this.ageSignalsManager.a(ca0.d.a().a());
        Intrinsics.checkNotNullExpressionValue(taskA2, "checkAgeSignals(...)");
        c0020b.L$0 = objectRef;
        c0020b.L$1 = SpillingKt.nullOutSpilledVariable(this);
        c0020b.I$0 = i;
        c0020b.I$1 = i2;
        c0020b.I$2 = i2;
        c0020b.I$3 = 0;
        c0020b.I$4 = 0;
        c0020b.label = 1;
        objA = hn0.b.a(taskA2, c0020b);
        if (objA != coroutine_suspended) {
            i4 = 0;
            i3 = i2;
            obj = Result.constructor-impl((ca0.e) objA);
            i5 = i2;
            i6 = i4;
            i7 = i3;
            if (!Result.isSuccess-impl(obj)) {
                th = Result.exceptionOrNull-impl(obj);
                objectRef.element = th;
                if (j(th)) {
                    k((Throwable) objectRef.element);
                    new Exception((Throwable) objectRef.element);
                    c0020b.L$0 = objectRef;
                    c0020b.L$1 = SpillingKt.nullOutSpilledVariable(obj);
                    c0020b.I$0 = i;
                    c0020b.I$1 = i7;
                    c0020b.I$2 = i5;
                    c0020b.I$3 = i6;
                    c0020b.label = 2;
                }
            }
            return obj;
        }
        return coroutine_suspended;
    }

    @JvmStatic
    public static final void h(@NotNull ea0.a aVar, @NotNull Context context) {
        INSTANCE.a(aVar, context);
    }

    private final boolean j(Throwable error) {
        ca0.a aVar = error instanceof ca0.a ? (ca0.a) error : null;
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.getErrorCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == NON_RETRYABLE_APP_NOT_OWNED) {
            return false;
        }
        return numValueOf == null || numValueOf.intValue() != NON_RETRYABLE_INTERNAL_ERROR;
    }

    @Override // com.disney.wdpro.commons.policy.a
    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public a.AbstractC0018a getCachedAgeBandResult() {
        return this.cachedAgeBandResult;
    }

    @Override // com.disney.wdpro.commons.policy.a
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getLastErrorCode() {
        return this.lastErrorCode;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r7 == r1) goto L28;
     */
    @Override // com.disney.wdpro.commons.policy.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(@NotNull Continuation<? super a.AbstractC0018a> continuation) {
        e eVar;
        Object objG;
        a.AbstractC0018a error;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.label = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objG2 = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG2);
            a.AbstractC0018a abstractC0018a = this.cachedAgeBandResult;
            if (abstractC0018a != null) {
                return abstractC0018a;
            }
            l0 l0Var = this.ioDispatcher;
            f fVar = new f(null);
            eVar.label = 1;
            objG2 = i.g(l0Var, fVar, eVar);
            if (objG2 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objG2);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG2);
            objG = ((Result) objG2).unbox-impl();
        }
        Throwable th = Result.exceptionOrNull-impl(objG);
        if (th == null) {
            error = l((ca0.e) objG);
        } else {
            Exception exc = th instanceof Exception ? (Exception) th : null;
            if (exc == null) {
                exc = new Exception(th);
            }
            this.lastErrorCode = i(th);
            error = new a.AbstractC0018a.Error(exc);
        }
        this.cachedAgeBandResult = error;
        return error;
        String str = (String) objG2;
        if (!this.appVersionUtils.b(str, false)) {
            return a.AbstractC0018a.d.INSTANCE;
        }
        eVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
        eVar.label = 2;
        objG = g(eVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.commons.policy.a
    @Nullable
    public Object d(@NotNull Continuation<? super a.b> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        a.AbstractC0018a abstractC0018a;
        Integer num;
        a.b bVar;
        a.AbstractC0018a.SharedAge sharedAge;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objC = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            a.b bVar2 = this.cachedAgeGatingResult;
            if (bVar2 != null) {
                return bVar2;
            }
            cVar.label = 1;
            objC = c(cVar);
            if (objC != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objC);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC0018a = (a.AbstractC0018a) cVar.L$0;
            ResultKt.throwOnFailure(objC);
        }
        num = (Integer) objC;
        if (abstractC0018a instanceof a.AbstractC0018a.SharedAge) {
            if (num != null) {
                sharedAge = (a.AbstractC0018a.SharedAge) abstractC0018a;
                if (sharedAge.getUpperBound() != null || sharedAge.getUpperBound().intValue() > num.intValue()) {
                    bVar = a.b.ALLOWED;
                } else {
                    bVar = a.b.UNDERAGE;
                }
            } else {
                bVar = a.b.ALLOWED;
            }
        } else if (abstractC0018a instanceof a.AbstractC0018a.C0019a) {
            bVar = a.b.APPROVAL_DENIED;
        } else if (!(abstractC0018a instanceof a.AbstractC0018a.Error) || (abstractC0018a instanceof a.AbstractC0018a.f)) {
            bVar = a.b.ERROR;
        } else if (abstractC0018a instanceof a.AbstractC0018a.b) {
            bVar = a.b.APPROVAL_PENDING;
        } else {
            if (!(abstractC0018a instanceof a.AbstractC0018a.g) && !(abstractC0018a instanceof a.AbstractC0018a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = a.b.ALLOWED;
        }
        this.cachedAgeGatingResult = bVar;
        Objects.toString(bVar);
        Objects.toString(abstractC0018a);
        return bVar;
        a.AbstractC0018a abstractC0018a2 = (a.AbstractC0018a) objC;
        l0 l0Var = this.ioDispatcher;
        d dVar = new d(null);
        cVar.L$0 = abstractC0018a2;
        cVar.label = 2;
        Object objG = i.g(l0Var, dVar, cVar);
        if (objG != coroutine_suspended) {
            abstractC0018a = abstractC0018a2;
            objC = objG;
            num = (Integer) objC;
            if (abstractC0018a instanceof a.AbstractC0018a.SharedAge) {
                if (num != null) {
                    sharedAge = (a.AbstractC0018a.SharedAge) abstractC0018a;
                    if (sharedAge.getUpperBound() != null) {
                        bVar = a.b.ALLOWED;
                    } else {
                        bVar = a.b.ALLOWED;
                    }
                } else {
                    bVar = a.b.ALLOWED;
                }
            } else if (abstractC0018a instanceof a.AbstractC0018a.C0019a) {
                bVar = a.b.APPROVAL_DENIED;
            } else if (abstractC0018a instanceof a.AbstractC0018a.Error) {
                bVar = a.b.ERROR;
            } else {
                bVar = a.b.ERROR;
            }
            this.cachedAgeGatingResult = bVar;
            Objects.toString(bVar);
            Objects.toString(abstractC0018a);
            return bVar;
        }
        return coroutine_suspended;
    }

    @Nullable
    public final String i(@NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        ca0.a aVar = error instanceof ca0.a ? (ca0.a) error : null;
        if (aVar != null) {
            return String.valueOf(aVar.getErrorCode());
        }
        return null;
    }

    public final void k(@Nullable Throwable lastException) {
        ca0.a aVar = lastException instanceof ca0.a ? (ca0.a) lastException : null;
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.getErrorCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            new Exception(lastException);
            aVar.getErrorCode();
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == -6) || ((numValueOf != null && numValueOf.intValue() == -7) || (numValueOf != null && numValueOf.intValue() == -10))) {
            new Exception(lastException);
            aVar.getErrorCode();
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == -3) || ((numValueOf != null && numValueOf.intValue() == -8) || ((numValueOf != null && numValueOf.intValue() == -5) || (numValueOf != null && numValueOf.intValue() == NON_RETRYABLE_INTERNAL_ERROR)))) {
            new Exception(lastException);
            aVar.getErrorCode();
        } else if (numValueOf != null && numValueOf.intValue() == NON_RETRYABLE_APP_NOT_OWNED) {
            new Exception(lastException);
            aVar.getErrorCode();
        } else {
            new Exception(lastException);
            if (aVar != null) {
                aVar.getErrorCode();
            }
        }
    }

    @NotNull
    public final a.AbstractC0018a l(@NotNull ca0.e result) {
        a.AbstractC0018a sharedAge;
        Intrinsics.checkNotNullParameter(result, "result");
        Integer numG = result.g();
        if (numG != null && numG.intValue() == 0) {
            sharedAge = a.AbstractC0018a.g.INSTANCE;
        } else if (numG != null && numG.intValue() == 1) {
            sharedAge = new a.AbstractC0018a.SharedAge(result.a(), result.c());
        } else if (numG != null && numG.intValue() == 2) {
            sharedAge = a.AbstractC0018a.b.INSTANCE;
        } else if (numG != null && numG.intValue() == 3) {
            sharedAge = a.AbstractC0018a.C0019a.INSTANCE;
        } else {
            sharedAge = (numG != null && numG.intValue() == 4) ? a.AbstractC0018a.f.INSTANCE : a.AbstractC0018a.d.INSTANCE;
        }
        result.g();
        result.a();
        result.c();
        Objects.toString(sharedAge);
        return sharedAge;
    }
}
