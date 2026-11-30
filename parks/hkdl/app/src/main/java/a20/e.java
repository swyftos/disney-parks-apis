package a20;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.launchdarkly.sdk.EvaluationDetail;
import com.launchdarkly.sdk.LDValue;
import com.launchdarkly.sdk.android.b1;
import com.launchdarkly.sdk.android.n0;
import java.util.concurrent.CancellationException;
import kn0.v;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.i;
import ln0.j;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ9\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0017\"\b\b\u0000\u0010\f*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0000¢\u0006\u0004\b\u001a\u0010\u0016R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e¨\u0006\u001f"}, d2 = {"La20/e;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "primary", "La20/a;", "launchDarklyClientManager", "", "preferLaunchDarkly", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;La20/a;ZLcom/fasterxml/jackson/databind/ObjectMapper;)V", "", "T", "Lcom/launchdarkly/sdk/android/b1;", "client", "", "key", "Ljava/lang/Class;", "clazz", "c", "(Lcom/launchdarkly/sdk/android/b1;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "getAsType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "Lln0/i;", "getAsTypeFlow", "(Ljava/lang/String;Ljava/lang/Class;)Lln0/i;", "d", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "La20/a;", "Z", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLaunchDarklyFallbackRemoteConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchDarklyFallbackRemoteConfiguration.kt\ncom/disney/wdpro/park/feature_flags/LaunchDarklyFallbackRemoteConfiguration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
public final class e implements RemoteConfiguration {
    private final a20.a launchDarklyClientManager;
    private final ObjectMapper objectMapper;
    private final boolean preferLaunchDarkly;
    private final RemoteConfiguration primary;

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkn0/v;", "", "<anonymous>", "(Lkn0/v;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.feature_flags.LaunchDarklyFallbackRemoteConfiguration$getAsTypeFlow$1", f = "LaunchDarklyFallbackRemoteConfiguration.kt", i = {0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {46, 62}, m = "invokeSuspend", n = {"$this$callbackFlow", "$this$callbackFlow", "collectJob", "client", "listener"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class a<T> extends SuspendLambda implements Function2<v<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Class<T> $clazz;
        final /* synthetic */ String $key;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: a20.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.feature_flags.LaunchDarklyFallbackRemoteConfiguration$getAsTypeFlow$1$collectJob$1", f = "LaunchDarklyFallbackRemoteConfiguration.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class C0001a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ v<T> $$this$callbackFlow;
            final /* synthetic */ Class<T> $clazz;
            final /* synthetic */ String $key;
            int label;
            final /* synthetic */ e this$0;

            /* JADX INFO: renamed from: a20.e$a$a$a, reason: collision with other inner class name */
            @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
            static final class C0002a<T> implements j {
                final /* synthetic */ v<T> $$this$callbackFlow;
                final /* synthetic */ Class<T> $clazz;
                final /* synthetic */ String $key;
                final /* synthetic */ e this$0;

                /* JADX WARN: Multi-variable type inference failed */
                C0002a(v<? super T> vVar, e eVar, String str, Class<T> cls) {
                    this.$$this$callbackFlow = vVar;
                    this.this$0 = eVar;
                    this.$key = str;
                    this.$clazz = cls;
                }

                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    Object objO = this.$$this$callbackFlow.o(this.this$0.d(this.$key, this.$clazz), continuation);
                    return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0001a(e eVar, String str, Class<T> cls, v<? super T> vVar, Continuation<? super C0001a> continuation) {
                super(2, continuation);
                this.this$0 = eVar;
                this.$key = str;
                this.$clazz = cls;
                this.$$this$callbackFlow = vVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0001a(this.this$0, this.$key, this.$clazz, this.$$this$callbackFlow, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i asTypeFlow = this.this$0.primary.getAsTypeFlow(this.$key, this.$clazz);
                    C0002a c0002a = new C0002a(this.$$this$callbackFlow, this.this$0, this.$key, this.$clazz);
                    this.label = 1;
                    if (asTypeFlow.collect(c0002a, this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.feature_flags.LaunchDarklyFallbackRemoteConfiguration$getAsTypeFlow$1$listener$1$1", f = "LaunchDarklyFallbackRemoteConfiguration.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ v<T> $$this$callbackFlow;
            final /* synthetic */ Class<T> $clazz;
            final /* synthetic */ String $key;
            int label;
            final /* synthetic */ e this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(v<? super T> vVar, e eVar, String str, Class<T> cls, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$$this$callbackFlow = vVar;
                this.this$0 = eVar;
                this.$key = str;
                this.$clazz = cls;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$$this$callbackFlow, this.this$0, this.$key, this.$clazz, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    v<T> vVar = this.$$this$callbackFlow;
                    Object objD = this.this$0.d(this.$key, this.$clazz);
                    this.label = 1;
                    if (vVar.o(objD, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Class<T> cls, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$clazz = cls;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(v vVar, e eVar, String str, Class cls, String str2) {
            kotlinx.coroutines.i.d(vVar, (CoroutineContext) null, (r0) null, new b(vVar, eVar, str, cls, null), 3, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(f2 f2Var, b1 b1Var, String str, n0 n0Var) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            if (b1Var != null) {
                b1Var.a0(str, n0Var);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e.this.new a(this.$key, this.$clazz, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x00a2, code lost:
        
            if (kn0.t.b(r1, r3, r8) == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            final v vVar = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object objD = e.this.d(this.$key, this.$clazz);
                this.L$0 = vVar;
                this.label = 1;
                if (vVar.o(objD, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            final f2 f2VarD = kotlinx.coroutines.i.d(vVar, (CoroutineContext) null, (r0) null, new C0001a(e.this, this.$key, this.$clazz, vVar, null), 3, (Object) null);
            final b1 b1VarB = e.this.launchDarklyClientManager.b();
            final e eVar = e.this;
            final String str = this.$key;
            final Class<T> cls = this.$clazz;
            final n0 n0Var = new n0() { // from class: a20.c
                public final void a(String str2) {
                    e.a.d(vVar, eVar, str, cls, str2);
                }
            };
            if (b1VarB != null) {
                b1VarB.X(this.$key, n0Var);
            }
            final String str2 = this.$key;
            Function0 function0 = new Function0() { // from class: a20.d
                public final Object invoke() {
                    return e.a.e(f2VarD, b1VarB, str2, n0Var);
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
            this.L$1 = SpillingKt.nullOutSpilledVariable(f2VarD);
            this.L$2 = SpillingKt.nullOutSpilledVariable(b1VarB);
            this.L$3 = SpillingKt.nullOutSpilledVariable(n0Var);
            this.label = 2;
        }

        public final Object invoke(v<? super T> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public e(RemoteConfiguration remoteConfiguration, a20.a aVar, boolean z) {
        this(remoteConfiguration, aVar, z, null, 8, null);
        Intrinsics.checkNotNullParameter(remoteConfiguration, "primary");
        Intrinsics.checkNotNullParameter(aVar, "launchDarklyClientManager");
    }

    private final <T> T c(b1 client, String key, Class<T> clazz) {
        try {
            if (Intrinsics.areEqual(clazz, String.class)) {
                EvaluationDetail evaluationDetailY = client.Y(key, "");
                if (evaluationDetailY.f()) {
                    return null;
                }
                T t = (T) evaluationDetailY.d();
                Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.disney.wdpro.park.feature_flags.LaunchDarklyFallbackRemoteConfiguration.getFromLaunchDarkly");
                return t;
            }
            if (!Intrinsics.areEqual(clazz, Boolean.class) && !Intrinsics.areEqual(clazz, Boolean.TYPE)) {
                if (!Intrinsics.areEqual(clazz, Integer.class) && !Intrinsics.areEqual(clazz, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(clazz, Long.class) && !Intrinsics.areEqual(clazz, Long.TYPE)) {
                        if (!Intrinsics.areEqual(clazz, Double.class) && !Intrinsics.areEqual(clazz, Double.TYPE)) {
                            if (!Intrinsics.areEqual(clazz, Float.class) && !Intrinsics.areEqual(clazz, Float.TYPE)) {
                                EvaluationDetail evaluationDetailW = client.W(key, LDValue.v());
                                if (!evaluationDetailW.f() && !((LDValue) evaluationDetailW.d()).k()) {
                                    return (T) this.objectMapper.readValue(((LDValue) evaluationDetailW.d()).y(), clazz);
                                }
                                return null;
                            }
                            EvaluationDetail evaluationDetailA = client.A(key, 0.0d);
                            if (evaluationDetailA.f()) {
                                return null;
                            }
                            return (T) Float.valueOf((float) ((Number) evaluationDetailA.d()).doubleValue());
                        }
                        EvaluationDetail evaluationDetailA2 = client.A(key, 0.0d);
                        if (evaluationDetailA2.f()) {
                            return null;
                        }
                        T t2 = (T) evaluationDetailA2.d();
                        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.disney.wdpro.park.feature_flags.LaunchDarklyFallbackRemoteConfiguration.getFromLaunchDarkly");
                        return t2;
                    }
                    EvaluationDetail evaluationDetailW2 = client.W(key, LDValue.v());
                    if (!evaluationDetailW2.f() && !((LDValue) evaluationDetailW2.d()).k()) {
                        if (((LDValue) evaluationDetailW2.d()).l()) {
                            return (T) Long.valueOf(((LDValue) evaluationDetailW2.d()).o());
                        }
                        if (((LDValue) evaluationDetailW2.d()).m()) {
                            String strX = ((LDValue) evaluationDetailW2.d()).x();
                            T t3 = strX != null ? (T) StringsKt.toLongOrNull(strX) : null;
                            if (t3 == null) {
                                return null;
                            }
                            return t3;
                        }
                    }
                    return null;
                }
                EvaluationDetail evaluationDetailV = client.V(key, 0);
                if (evaluationDetailV.f()) {
                    return null;
                }
                T t4 = (T) evaluationDetailV.d();
                Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type T of com.disney.wdpro.park.feature_flags.LaunchDarklyFallbackRemoteConfiguration.getFromLaunchDarkly");
                return t4;
            }
            EvaluationDetail evaluationDetailL = client.l(key, false);
            if (evaluationDetailL.f()) {
                return null;
            }
            T t5 = (T) evaluationDetailL.d();
            Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type T of com.disney.wdpro.park.feature_flags.LaunchDarklyFallbackRemoteConfiguration.getFromLaunchDarkly");
            return t5;
        } catch (Exception unused) {
            return null;
        }
    }

    public final <T> T d(String key, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t = null;
        if (this.preferLaunchDarkly) {
            b1 b1VarB = this.launchDarklyClientManager.b();
            if (b1VarB != null) {
                t = (T) c(b1VarB, key, clazz);
            }
            return t != null ? t : (T) this.primary.getAsType(key, clazz);
        }
        T t2 = (T) this.primary.getAsType(key, clazz);
        if (t2 != null) {
            return t2;
        }
        b1 b1VarB2 = this.launchDarklyClientManager.b();
        if (b1VarB2 == null) {
            return null;
        }
        return (T) c(b1VarB2, key, clazz);
    }

    public <T> T getAsType(String key, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) d(key, clazz);
    }

    public <T> i<T> getAsTypeFlow(String key, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return k.t(k.f(new a(key, clazz, null)));
    }

    @JvmOverloads
    public e(RemoteConfiguration remoteConfiguration, a20.a aVar, boolean z, ObjectMapper objectMapper) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "primary");
        Intrinsics.checkNotNullParameter(aVar, "launchDarklyClientManager");
        Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
        this.primary = remoteConfiguration;
        this.launchDarklyClientManager = aVar;
        this.preferLaunchDarkly = z;
        this.objectMapper = objectMapper;
    }

    public /* synthetic */ e(RemoteConfiguration remoteConfiguration, a20.a aVar, boolean z, ObjectMapper objectMapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteConfiguration, aVar, (i & 4) != 0 ? false : z, (i & 8) != 0 ? new ObjectMapper() : objectMapper);
    }
}
