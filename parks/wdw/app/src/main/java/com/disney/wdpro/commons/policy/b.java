package com.disney.wdpro.commons.policy;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.x;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 12\u00020\u0001:\u0001\u001cB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\u000fJ\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\rH\u0000¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/disney/wdpro/commons/policy/b;", "Lcom/disney/wdpro/commons/policy/a;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lkotlinx/coroutines/l0;", com.disney.wdpro.commons.di.c.IO_DISPATCHER, "Lkb0/b;", "ageSignalsManager", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lkotlinx/coroutines/l0;Lkb0/b;)V", "Lkotlin/Result;", "Lkb0/e;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "error", "", "j", "(Ljava/lang/Throwable;)Z", "Lcom/disney/wdpro/commons/policy/a$a;", "c", "Lcom/disney/wdpro/commons/policy/a$b;", "d", "", "b", "()Ljava/lang/String;", "a", "()Lcom/disney/wdpro/commons/policy/a$a;", "i", "(Ljava/lang/Throwable;)Ljava/lang/String;", "lastException", "", "k", "(Ljava/lang/Throwable;)V", "result", "l", "(Lkb0/e;)Lcom/disney/wdpro/commons/policy/a$a;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lkotlinx/coroutines/l0;", "Lkb0/b;", "cachedAgeGatingResult", "Lcom/disney/wdpro/commons/policy/a$b;", "cachedAgeBandResult", "Lcom/disney/wdpro/commons/policy/a$a;", "lastErrorCode", "Ljava/lang/String;", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    private final kb0.b ageSignalsManager;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @Nullable
    private volatile a.AbstractC0010a cachedAgeBandResult;

    @Nullable
    private volatile a.b cachedAgeGatingResult;

    @NotNull
    private final l0 ioDispatcher;

    @Nullable
    private volatile String lastErrorCode;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commons/policy/b$a;", "", "<init>", "()V", "Lmb0/a;", "fake", "Landroid/content/Context;", "context", "", "a", "(Lmb0/a;Landroid/content/Context;)V", "", "MAX_RETRIES", "I", "", "INITIAL_BACKOFF_MS", "J", "NON_RETRYABLE_APP_NOT_OWNED", "NON_RETRYABLE_INTERNAL_ERROR", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:30:0x008a  */
        @JvmStatic
        public final void a(@NotNull mb0.a fake, @NotNull Context context) {
            int i;
            Intrinsics.checkNotNullParameter(fake, "fake");
            Intrinsics.checkNotNullParameter(context, "context");
            String strL = x.l(context, "age_gating_fake_error_code", null);
            if (strL != null && !StringsKt.isBlank(strL)) {
                Integer intOrNull = StringsKt.toIntOrNull(strL);
                if (intOrNull != null) {
                    fake.b(new kb0.a(intOrNull.intValue()));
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
            fake.c(kb0.e.d().g(Integer.valueOf(i)).b(Integer.valueOf(iH)).d(Integer.valueOf(iH2)).a());
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.policy.AgeBandPolicyImpl", f = "AgeBandPolicyImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {161, 175}, m = "awaitAgeSignals-IoAF18A", n = {"lastException", "$this$awaitAgeSignals_IoAF18A_u24lambda_u240_u240", "attempt", "$i$a$-repeat-AgeBandPolicyImpl$awaitAgeSignals$2", "$i$a$-runCatching-AgeBandPolicyImpl$awaitAgeSignals$2$result$1", "lastException", "result", "attempt", "$i$a$-repeat-AgeBandPolicyImpl$awaitAgeSignals$2"}, s = {"L$0", "L$1", "I$2", "I$3", "I$4", "L$0", "L$1", "I$2", "I$3"}, v = 1)
    static final class C0012b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C0012b(Continuation<? super C0012b> continuation) {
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
    public b(@NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @Named(com.disney.wdpro.commons.di.c.IO_DISPATCHER) @NotNull l0 l0Var, @NotNull kb0.b bVar) {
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
    
        if (kotlinx.coroutines.z0.b(r12, r2) == r3) goto L39;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f5 -> B:40:0x00f8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(kotlin.coroutines.Continuation<? super kotlin.Result<? extends kb0.e>> r18) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.commons.policy.b.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @JvmStatic
    public static final void h(@NotNull mb0.a aVar, @NotNull Context context) {
        INSTANCE.a(aVar, context);
    }

    private final boolean j(Throwable error) {
        kb0.a aVar = error instanceof kb0.a ? (kb0.a) error : null;
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.getErrorCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == NON_RETRYABLE_APP_NOT_OWNED) {
            return false;
        }
        return numValueOf == null || numValueOf.intValue() != NON_RETRYABLE_INTERNAL_ERROR;
    }

    @Override // com.disney.wdpro.commons.policy.a
    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public a.AbstractC0010a getCachedAgeBandResult() {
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
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.disney.wdpro.commons.policy.a.AbstractC0010a> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.disney.wdpro.commons.policy.b.e
            if (r0 == 0) goto L13
            r0 = r7
            com.disney.wdpro.commons.policy.b$e r0 = (com.disney.wdpro.commons.policy.b.e) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.disney.wdpro.commons.policy.b$e r0 = new com.disney.wdpro.commons.policy.b$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.unbox-impl()
            goto L78
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5b
        L43:
            kotlin.ResultKt.throwOnFailure(r7)
            com.disney.wdpro.commons.policy.a$a r7 = r6.cachedAgeBandResult
            if (r7 == 0) goto L4b
            return r7
        L4b:
            kotlinx.coroutines.l0 r7 = r6.ioDispatcher
            com.disney.wdpro.commons.policy.b$f r2 = new com.disney.wdpro.commons.policy.b$f
            r2.<init>(r3)
            r0.label = r5
            java.lang.Object r7 = kotlinx.coroutines.i.g(r7, r2, r0)
            if (r7 != r1) goto L5b
            goto L77
        L5b:
            java.lang.String r7 = (java.lang.String) r7
            com.disney.wdpro.commons.utils.a r2 = r6.appVersionUtils
            r5 = 0
            boolean r2 = r2.b(r7, r5)
            if (r2 != 0) goto L69
            com.disney.wdpro.commons.policy.a$a$d r6 = com.disney.wdpro.commons.policy.a.AbstractC0010a.d.INSTANCE
            return r6
        L69:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r7 = r6.g(r0)
            if (r7 != r1) goto L78
        L77:
            return r1
        L78:
            java.lang.Throwable r0 = kotlin.Result.exceptionOrNull-impl(r7)
            if (r0 != 0) goto L85
            kb0.e r7 = (kb0.e) r7
            com.disney.wdpro.commons.policy.a$a r7 = r6.l(r7)
            goto L9e
        L85:
            boolean r7 = r0 instanceof java.lang.Exception
            if (r7 == 0) goto L8c
            r3 = r0
            java.lang.Exception r3 = (java.lang.Exception) r3
        L8c:
            if (r3 != 0) goto L93
            java.lang.Exception r3 = new java.lang.Exception
            r3.<init>(r0)
        L93:
            java.lang.String r7 = r6.i(r0)
            r6.lastErrorCode = r7
            com.disney.wdpro.commons.policy.a$a$c r7 = new com.disney.wdpro.commons.policy.a$a$c
            r7.<init>(r3)
        L9e:
            r6.cachedAgeBandResult = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.commons.policy.b.c(kotlin.coroutines.Continuation):java.lang.Object");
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
        a.AbstractC0010a abstractC0010a;
        Integer num;
        a.b bVar;
        a.AbstractC0010a.SharedAge sharedAge;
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
            abstractC0010a = (a.AbstractC0010a) cVar.L$0;
            ResultKt.throwOnFailure(objC);
        }
        num = (Integer) objC;
        if (abstractC0010a instanceof a.AbstractC0010a.SharedAge) {
            if (num != null) {
                sharedAge = (a.AbstractC0010a.SharedAge) abstractC0010a;
                if (sharedAge.getUpperBound() != null || sharedAge.getUpperBound().intValue() > num.intValue()) {
                    bVar = a.b.ALLOWED;
                } else {
                    bVar = a.b.UNDERAGE;
                }
            } else {
                bVar = a.b.ALLOWED;
            }
        } else if (abstractC0010a instanceof a.AbstractC0010a.C0011a) {
            bVar = a.b.APPROVAL_DENIED;
        } else if (!(abstractC0010a instanceof a.AbstractC0010a.Error) || (abstractC0010a instanceof a.AbstractC0010a.f)) {
            bVar = a.b.ERROR;
        } else if (abstractC0010a instanceof a.AbstractC0010a.b) {
            bVar = a.b.APPROVAL_PENDING;
        } else {
            if (!(abstractC0010a instanceof a.AbstractC0010a.g) && !(abstractC0010a instanceof a.AbstractC0010a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = a.b.ALLOWED;
        }
        this.cachedAgeGatingResult = bVar;
        Objects.toString(bVar);
        Objects.toString(abstractC0010a);
        return bVar;
        a.AbstractC0010a abstractC0010a2 = (a.AbstractC0010a) objC;
        l0 l0Var = this.ioDispatcher;
        d dVar = new d(null);
        cVar.L$0 = abstractC0010a2;
        cVar.label = 2;
        Object objG = i.g(l0Var, dVar, cVar);
        if (objG != coroutine_suspended) {
            abstractC0010a = abstractC0010a2;
            objC = objG;
            num = (Integer) objC;
            if (abstractC0010a instanceof a.AbstractC0010a.SharedAge) {
                if (num != null) {
                    sharedAge = (a.AbstractC0010a.SharedAge) abstractC0010a;
                    if (sharedAge.getUpperBound() != null) {
                        bVar = a.b.ALLOWED;
                    } else {
                        bVar = a.b.ALLOWED;
                    }
                } else {
                    bVar = a.b.ALLOWED;
                }
            } else if (abstractC0010a instanceof a.AbstractC0010a.C0011a) {
                bVar = a.b.APPROVAL_DENIED;
            } else if (abstractC0010a instanceof a.AbstractC0010a.Error) {
                bVar = a.b.ERROR;
            } else {
                bVar = a.b.ERROR;
            }
            this.cachedAgeGatingResult = bVar;
            Objects.toString(bVar);
            Objects.toString(abstractC0010a);
            return bVar;
        }
        return coroutine_suspended;
    }

    @Nullable
    public final String i(@NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        kb0.a aVar = error instanceof kb0.a ? (kb0.a) error : null;
        if (aVar != null) {
            return String.valueOf(aVar.getErrorCode());
        }
        return null;
    }

    public final void k(@Nullable Throwable lastException) {
        kb0.a aVar = lastException instanceof kb0.a ? (kb0.a) lastException : null;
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
    public final a.AbstractC0010a l(@NotNull kb0.e result) {
        a.AbstractC0010a sharedAge;
        Intrinsics.checkNotNullParameter(result, "result");
        Integer numG = result.g();
        if (numG != null && numG.intValue() == 0) {
            sharedAge = a.AbstractC0010a.g.INSTANCE;
        } else if (numG != null && numG.intValue() == 1) {
            sharedAge = new a.AbstractC0010a.SharedAge(result.a(), result.c());
        } else if (numG != null && numG.intValue() == 2) {
            sharedAge = a.AbstractC0010a.b.INSTANCE;
        } else if (numG != null && numG.intValue() == 3) {
            sharedAge = a.AbstractC0010a.C0011a.INSTANCE;
        } else {
            sharedAge = (numG != null && numG.intValue() == 4) ? a.AbstractC0010a.f.INSTANCE : a.AbstractC0010a.d.INSTANCE;
        }
        result.g();
        result.a();
        result.c();
        Objects.toString(sharedAge);
        return sharedAge;
    }
}
