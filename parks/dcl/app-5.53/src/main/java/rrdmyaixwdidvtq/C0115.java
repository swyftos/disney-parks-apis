package rrdmyaixwdidvtq;

import android.content.Context;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultRegistry;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.tagmanager.DataLayer;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidConfigException;
import com.inmobile.auth.InMobileFIDO;
import com.inmobile.auth.api.AFAServerApi;
import com.inmobile.auth.api.AuthenticatorSiteConfig;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u00015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0016\u0010*\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002030%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010(¨\u00066"}, d2 = {"Lcom/inmobile/auth/InMobileFIDOImpl;", "Lcom/inmobile/auth/InMobileFIDO;", "Lcom/inmobile/sse/core/api/ApiCore;", "apiCore", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/auth/FidoSessionStorage;", "fidoContext", "<init>", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/auth/FidoSessionStorage;)V", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "authenticationMode", "", "setup", "(Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;)V", "", "userAccountId", "", "username", "displayName", "startRegistration", "([BLjava/lang/String;Ljava/lang/String;)V", "startAuthentication", "([B)V", "Landroidx/activity/ComponentActivity;", "activity", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "callback", "bindToLifecycle", "(Landroidx/activity/ComponentActivity;Lcom/inmobile/auth/InMobileFIDO$Callback;)V", "Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "getActivityBindingOrThrow", "()Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "requireExecutionOnBackgroundThread", "()V", "requireInMobileRegistration", "requireSetupComplete", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/inmobile/auth/api/AFAServerApi;", "afaRemoteApiDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/inmobile/sse/core/api/ApiCore;", "authMode", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/auth/FidoSessionStorage;", "lifecycleBinding", "Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "", "setupIsComplete", "Z", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "siteConfigDeferred", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0115 implements InMobileFIDO {

    /* JADX INFO: renamed from: Ю042EЮЮЮ042EЮ, reason: contains not printable characters */
    public static final C0118 f364042E042E;

    /* JADX INFO: renamed from: ї0457її04570457ї, reason: contains not printable characters */
    public static int f365045704570457 = 94;

    /* JADX INFO: renamed from: її0457045704570457ї, reason: contains not printable characters */
    public static int f3660457045704570457 = 1;

    /* JADX INFO: renamed from: її0457ї04570457ї, reason: contains not printable characters */
    public static int f367045704570457 = 0;

    /* JADX INFO: renamed from: їїї045704570457ї, reason: contains not printable characters */
    public static int f368045704570457 = 2;

    /* JADX INFO: renamed from: Ю042E042E042EЮ042EЮ, reason: contains not printable characters */
    private final CompletableDeferred<AuthenticatorSiteConfig> f369042E042E042E042E;

    /* JADX INFO: renamed from: Ю042E042EЮЮ042EЮ, reason: contains not printable characters */
    private final C0089 f370042E042E042E;

    /* JADX INFO: renamed from: Ю042EЮ042EЮ042EЮ, reason: contains not printable characters */
    private volatile boolean f371042E042E042E;

    /* JADX INFO: renamed from: Ю042EЮЮ042E042EЮ, reason: contains not printable characters */
    private C0151 f372042E042E042E;

    /* JADX INFO: renamed from: ЮЮ042E042EЮ042EЮ, reason: contains not printable characters */
    private InMobileFIDO.AuthenticationMode f373042E042E042E;

    /* JADX INFO: renamed from: ЮЮ042EЮЮ042EЮ, reason: contains not printable characters */
    private final C0356 f374042E042E;

    /* JADX INFO: renamed from: ЮЮЮ042EЮ042EЮ, reason: contains not printable characters */
    private final C0144 f375042E042E;

    /* JADX INFO: renamed from: ЮЮЮЮ042E042EЮ, reason: contains not printable characters */
    private final CompletableDeferred<AFAServerApi> f376042E042E;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$αίίίίία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$bindToLifecycle$1", f = "InMobileFIDOImpl.kt", i = {0}, l = {148}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C0116 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ю042E042E042E042E042EЮ, reason: contains not printable characters */
        private /* synthetic */ Object f377042E042E042E042E042E;

        /* JADX INFO: renamed from: Ю042EЮЮЮЮ042E, reason: contains not printable characters */
        public final /* synthetic */ ComponentActivity f378042E042E;

        /* JADX INFO: renamed from: ЮЮ042E042E042E042EЮ, reason: contains not printable characters */
        public int f379042E042E042E042E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0116(ComponentActivity componentActivity, Continuation<? super C0116> continuation) {
            super(2, continuation);
            this.f378042E042E = componentActivity;
        }

        /* JADX INFO: renamed from: ї04570457її04570457, reason: contains not printable characters */
        public static int m21900457045704570457() {
            return 0;
        }

        /* JADX INFO: renamed from: ї0457ї0457ї04570457, reason: contains not printable characters */
        public static int m21910457045704570457() {
            return 2;
        }

        /* JADX INFO: renamed from: її0457її04570457, reason: contains not printable characters */
        public static int m2192045704570457() {
            return 20;
        }

        /* JADX INFO: renamed from: їїї0457ї04570457, reason: contains not printable characters */
        public static int m2193045704570457() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0116 c0116 = C0115.this.new C0116(this.f378042E042E, continuation);
            if (((m2192045704570457() + m2193045704570457()) * m2192045704570457()) % m21910457045704570457() != m21900457045704570457()) {
                int iM2192045704570457 = ((m2192045704570457() + m2193045704570457()) * m2192045704570457()) % m21910457045704570457();
                m21900457045704570457();
            }
            c0116.f377042E042E042E042E042E = obj;
            return c0116;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM2192045704570457 = m2192045704570457();
            int iM2193045704570457 = m2193045704570457();
            int iM2192045704570458 = ((m2192045704570457() + m2193045704570457()) * m2192045704570457()) % m21910457045704570457();
            m21900457045704570457();
            int iM2192045704570459 = ((iM2192045704570457 + iM2193045704570457) * m2192045704570457()) % m21910457045704570457();
            m21900457045704570457();
            return m219404080408((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f379042E042E042E042E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f377042E042E042E042E042E;
                    ComponentActivity componentActivity = this.f378042E042E;
                    Result.Companion companion = Result.Companion;
                    C0118 c0118 = C0115.f364042E042E;
                    this.f377042E042E042E042E042E = coroutineScope;
                    this.f379042E042E042E042E = 1;
                    obj = C0118.m2199040804080408(c0118, componentActivity, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        int iM2192045704570457 = ((m2192045704570457() + m2193045704570457()) * m2192045704570457()) % m21910457045704570457();
                        m21900457045704570457();
                        throw illegalStateException;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl((AuthenticatorSiteConfig) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            CompletableDeferredKt.completeWith(C0115.m21770408040804080408(C0115.this), obj2);
            try {
                ResultKt.throwOnFailure(obj2);
                obj3 = Result.constructor-impl(new AFAServerApi((AuthenticatorSiteConfig) obj2, (C0456.C0457) null, 2, (DefaultConstructorMarker) null));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            CompletableDeferredKt.completeWith(C0115.this.f376042E042E, obj3);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЈЈЈЈЈ04080408, reason: contains not printable characters */
        public final Object m219404080408(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM2192045704570457 = ((m2192045704570457() + m2193045704570457()) * m2192045704570457()) % m21910457045704570457();
            m21900457045704570457();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$ααίίίία, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class C0117 {

        /* JADX INFO: renamed from: Ю042EЮ042E042E042EЮ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f381042E042E042E042E;

        /* JADX INFO: renamed from: ї0457045704570457ї0457, reason: contains not printable characters */
        public static int f38204570457045704570457 = 0;

        /* JADX INFO: renamed from: ї0457ї04570457ї0457, reason: contains not printable characters */
        public static int f3830457045704570457 = 1;

        /* JADX INFO: renamed from: їїї04570457ї0457, reason: contains not printable characters */
        public static int f384045704570457 = 27;

        /* JADX INFO: renamed from: їїїїї04570457, reason: contains not printable characters */
        public static int f38504570457 = 2;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            int i = f384045704570457;
            if ((i * (f3830457045704570457 + i)) % m21960457045704570457() != 0) {
                f384045704570457 = 8;
                if (((f3830457045704570457 + 8) * 8) % f38504570457 != f38204570457045704570457) {
                    f384045704570457 = 54;
                    f38204570457045704570457 = m2195045704570457();
                }
                f3830457045704570457 = 92;
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            f381042E042E042E042E = iArr;
        }

        /* JADX INFO: renamed from: ї0457їїї04570457, reason: contains not printable characters */
        public static int m2195045704570457() {
            return 18;
        }

        /* JADX INFO: renamed from: її045704570457ї0457, reason: contains not printable characters */
        public static int m21960457045704570457() {
            return 2;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$αααίίία, reason: contains not printable characters */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/inmobile/auth/InMobileFIDOImpl$Companion;", "", "()V", "create", "Lcom/inmobile/auth/InMobileFIDOImpl;", "activity", "Landroidx/activity/ComponentActivity;", "callback", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "loadSiteConfig", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireExecutionOnMainThread", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0118 {

        /* JADX INFO: renamed from: ї04570457їїї0457, reason: contains not printable characters */
        public static int f386045704570457 = 2;

        /* JADX INFO: renamed from: ї0457їїїї0457, reason: contains not printable characters */
        public static int f38704570457 = 95;

        /* JADX INFO: renamed from: її04570457її0457, reason: contains not printable characters */
        public static int f388045704570457 = 0;

        /* JADX INFO: renamed from: її0457їїї0457, reason: contains not printable characters */
        public static int f38904570457 = 1;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$αααίίία$αίαίίία, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$Companion$loadSiteConfig$2", f = "InMobileFIDOImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0119 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AuthenticatorSiteConfig>, Object> {

            /* JADX INFO: renamed from: Ю042E042EЮ042E042EЮ, reason: contains not printable characters */
            private /* synthetic */ Object f390042E042E042E042E;

            /* JADX INFO: renamed from: ЮЮ042EЮ042E042EЮ, reason: contains not printable characters */
            public int f391042E042E042E;

            /* JADX INFO: renamed from: ЮЮЮ042E042E042EЮ, reason: contains not printable characters */
            public final /* synthetic */ Context f392042E042E042E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0119(Context context, Continuation<? super C0119> continuation) {
                super(2, continuation);
                this.f392042E042E042E = context;
            }

            /* JADX INFO: renamed from: ї04570457ї0457ї0457, reason: contains not printable characters */
            public static int m22040457045704570457() {
                return 2;
            }

            /* JADX INFO: renamed from: ї0457її0457ї0457, reason: contains not printable characters */
            public static int m2205045704570457() {
                return 0;
            }

            /* JADX INFO: renamed from: її0457ї0457ї0457, reason: contains not printable characters */
            public static int m2206045704570457() {
                return 1;
            }

            /* JADX INFO: renamed from: їїїї0457ї0457, reason: contains not printable characters */
            public static int m220704570457() {
                return 97;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                int iM220704570457 = m220704570457();
                int iM2206045704570457 = (iM220704570457 * (m2206045704570457() + iM220704570457)) % m22040457045704570457();
                C0119 c0119 = new C0119(this.f392042E042E042E, continuation);
                c0119.f390042E042E042E042E = obj;
                return c0119;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM220704570457 = m220704570457();
                int iM220704570458 = ((m220704570457() + m2206045704570457()) * m220704570457()) % m22040457045704570457();
                m2205045704570457();
                int iM2206045704570457 = (iM220704570457 * (m2206045704570457() + iM220704570457)) % m22040457045704570457();
                return m22080408040804080408((CoroutineScope) obj, (Continuation) obj2);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidConfigException */
            public final Object invokeSuspend(Object obj) throws InvalidConfigException {
                Object obj2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f391042E042E042E != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Context context = this.f392042E042E042E;
                try {
                    Result.Companion companion = Result.Companion;
                    Properties properties = new Properties();
                    properties.load(context.getAssets().open("inmobile.properties"));
                    obj2 = Result.constructor-impl(new AuthenticatorSiteConfig(C0143.m2331046F(properties, "fido.passkeyRegistrationURL"), C0143.m2331046F(properties, "fido.passkeyAuthenticationURL"), C0143.m2331046F(properties, "fido.relyingPartyDomain")));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    int iM220704570457 = ((m220704570457() + m2206045704570457()) * m220704570457()) % m22040457045704570457();
                    m2205045704570457();
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj2);
                if (th2 == null) {
                    return obj2;
                }
                C0456.C0457 c0457 = C0456.f1863043E043E;
                int iM220704570458 = m220704570457();
                int iM2206045704570457 = (iM220704570458 * (m2206045704570457() + iM220704570458)) % m22040457045704570457();
                c0457.m3807047F047F047F047F("Error loading config from inmobile.properties", new Object[0]);
                c0457.m3803047F047F047F047F047F(th2);
                throw new InvalidConfigException("Error loading config from inmobile.properties: " + th2.getMessage(), (String) null, 2, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: renamed from: Ј04080408Ј0408Ј0408, reason: contains not printable characters */
            public final Object m22080408040804080408(CoroutineScope coroutineScope, Continuation<? super AuthenticatorSiteConfig> continuation) {
                int iM220704570457 = ((m220704570457() + m2206045704570457()) * m220704570457()) % m22040457045704570457();
                m2205045704570457();
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        private C0118() {
        }

        public /* synthetic */ C0118(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: renamed from: Ј0408040804080408Ј0408, reason: contains not printable characters */
        private final void m219704080408040804080408() throws InMobileFailedException {
            int i = f38704570457;
            if ((i * (f38904570457 + i)) % m22000457045704570457() != 0) {
                f38704570457 = 16;
                f388045704570457 = m2201045704570457();
            }
            if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                return;
            }
            int i2 = f38704570457;
            if (((f38904570457 + i2) * i2) % f386045704570457 != f388045704570457) {
                f38704570457 = 25;
                f388045704570457 = 3;
            }
            throw new InMobileFailedException("This method must be called from the main Thread", (String) null, 2, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: renamed from: ЈЈ040804080408Ј0408, reason: contains not printable characters */
        private final Object m21980408040804080408(Context context, Continuation<? super AuthenticatorSiteConfig> continuation) {
            CoroutineDispatcher io = Dispatchers.getIO();
            if (((m2201045704570457() + f38904570457) * m2201045704570457()) % f386045704570457 != f388045704570457) {
                f38704570457 = 47;
                f388045704570457 = m2201045704570457();
            }
            C0119 c0119 = new C0119(context, null);
            int i = f38704570457;
            if (((f38904570457 + i) * i) % f386045704570457 != f388045704570457) {
                f38704570457 = m2201045704570457();
                f388045704570457 = 61;
            }
            return BuildersKt.withContext(io, c0119, continuation);
        }

        /* JADX INFO: renamed from: ЈЈЈ04080408Ј0408, reason: contains not printable characters */
        public static final /* synthetic */ Object m2199040804080408(C0118 c0118, Context context, Continuation continuation) {
            Object objM21980408040804080408 = c0118.m21980408040804080408(context, continuation);
            int i = f38704570457;
            int i2 = f38904570457;
            int i3 = f386045704570457;
            if (((i + i2) * i) % i3 != f388045704570457) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f38704570457 = 32;
                    f388045704570457 = 64;
                }
                f38704570457 = 26;
                f388045704570457 = m2201045704570457();
            }
            return objM21980408040804080408;
        }

        /* JADX INFO: renamed from: ї045704570457її0457, reason: contains not printable characters */
        public static int m22000457045704570457() {
            return 2;
        }

        /* JADX INFO: renamed from: ї0457ї0457її0457, reason: contains not printable characters */
        public static int m2201045704570457() {
            return 37;
        }

        /* JADX INFO: renamed from: їїї0457її0457, reason: contains not printable characters */
        public static int m220204570457() {
            return 0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: renamed from: Ј0408Ј04080408Ј0408, reason: contains not printable characters */
        public final C0115 m22030408040804080408(ComponentActivity componentActivity, InMobileFIDO.Callback callback) throws InMobileFailedException {
            Intrinsics.checkNotNullParameter(componentActivity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            m219704080408040804080408();
            C0351 c0351M320804070407 = C0336.f1351044A044A.m320804070407(componentActivity);
            C0115 c0115 = new C0115(c0351M320804070407.m328704070407040704070407(), c0351M320804070407.m328804070407040704070407(), new C0144(c0351M320804070407.m329704290429()));
            int i = f38704570457;
            if (((f38904570457 + i) * i) % f386045704570457 != m220204570457()) {
                f38704570457 = m2201045704570457();
                f38904570457 = m2201045704570457();
            }
            int i2 = f38704570457;
            if ((i2 * (f38904570457 + i2)) % f386045704570457 != 0) {
                f38704570457 = 26;
                f38904570457 = 34;
            }
            C0115.m2182040804080408(c0115, componentActivity, callback);
            return c0115;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$ααααααί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$setup$1", f = "InMobileFIDOImpl.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nInMobileFIDOImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileFIDOImpl.kt\ncom/inmobile/auth/InMobileFIDOImpl$setup$1\n+ 2 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,245:1\n77#2:246\n800#3,11:247\n*S KotlinDebug\n*F\n+ 1 InMobileFIDOImpl.kt\ncom/inmobile/auth/InMobileFIDOImpl$setup$1\n*L\n104#1:246\n104#1:247,11\n*E\n"})
    public static final class C0120 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ю042E042EЮЮЮ042E, reason: contains not printable characters */
        private /* synthetic */ Object f393042E042E042E;

        /* JADX INFO: renamed from: Ю042EЮ042EЮЮ042E, reason: contains not printable characters */
        public final /* synthetic */ InMobileFIDO.AuthenticationMode f394042E042E042E;

        /* JADX INFO: renamed from: ЮЮ042EЮЮЮ042E, reason: contains not printable characters */
        public int f395042E042E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0120(InMobileFIDO.AuthenticationMode authenticationMode, Continuation<? super C0120> continuation) {
            super(2, continuation);
            this.f394042E042E042E = authenticationMode;
        }

        /* JADX INFO: renamed from: ї045704570457ї04570457, reason: contains not printable characters */
        public static int m220904570457045704570457() {
            return 1;
        }

        /* JADX INFO: renamed from: ї0457її045704570457, reason: contains not printable characters */
        public static int m22100457045704570457() {
            return 0;
        }

        /* JADX INFO: renamed from: її04570457ї04570457, reason: contains not printable characters */
        public static int m22110457045704570457() {
            return 57;
        }

        /* JADX INFO: renamed from: їїїї045704570457, reason: contains not printable characters */
        public static int m2212045704570457() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0120 c0120 = C0115.this.new C0120(this.f394042E042E042E, continuation);
            c0120.f393042E042E042E = obj;
            if (((m22110457045704570457() + m220904570457045704570457()) * m22110457045704570457()) % m2212045704570457() != m22100457045704570457()) {
                int iM22110457045704570457 = m22110457045704570457();
                int iM220904570457045704570457 = (iM22110457045704570457 * (m220904570457045704570457() + iM22110457045704570457)) % m2212045704570457();
            }
            return c0120;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation<? super Unit> continuation = (Continuation) obj2;
            if (((m22110457045704570457() + m220904570457045704570457()) * m22110457045704570457()) % m2212045704570457() != m22100457045704570457()) {
                int iM22110457045704570457 = m22110457045704570457();
                int iM220904570457045704570457 = (iM22110457045704570457 * (m220904570457045704570457() + iM22110457045704570457)) % m2212045704570457();
            }
            return m2213040804080408(coroutineScope, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileException, InMobileFailedException {
            Object obj2;
            int iM22110457045704570457 = ((m22110457045704570457() + m220904570457045704570457()) * m22110457045704570457()) % m2212045704570457();
            m22100457045704570457();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f395042E042E;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0115.this.m217604080408040804080408();
                C0115.m21750408040804080408(C0115.this);
                try {
                    Result.Companion companion = Result.Companion;
                    Set setM3281040704070407 = C0351.m3281040704070407();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : setM3281040704070407) {
                        if (obj3 instanceof C0315) {
                            arrayList.add(obj3);
                        }
                    }
                    InterfaceC0345 interfaceC0345 = (InterfaceC0345) CollectionsKt.firstOrNull(arrayList);
                    if (interfaceC0345 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    obj2 = Result.constructor-impl(((C0315) interfaceC0345).m3132046404640464());
                    Throwable th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        C0456.f1863043E043E.m3803047F047F047F047F047F(th);
                        throw new InMobileException("AFA Token unavailable", th.getMessage(), (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
                    }
                    CompletableDeferred completableDeferred = C0115.this.f376042E042E;
                    int iM22110457045704570458 = m22110457045704570457();
                    int iM220904570457045704570457 = (iM22110457045704570458 * (m220904570457045704570457() + iM22110457045704570458)) % m2212045704570457();
                    this.f395042E042E = 1;
                    if (completableDeferred.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            C0115.m217304080408040804080408(C0115.this, this.f394042E042E042E);
            C0115.m2185040804080408(C0115.this, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ј0408ЈЈЈ04080408, reason: contains not printable characters */
        public final Object m2213040804080408(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM22110457045704570457 = ((m22110457045704570457() + m220904570457045704570457()) * m22110457045704570457()) % m2212045704570457();
            m22100457045704570457();
            int iM22110457045704570458 = ((m22110457045704570457() + m220904570457045704570457()) * m22110457045704570457()) % m2212045704570457();
            m22100457045704570457();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        C0118 c0118 = new C0118(null);
        if (((m21880457045704570457() + m21870457045704570457()) * m21880457045704570457()) % f368045704570457 != m21890457()) {
            int iM21880457045704570457 = m21880457045704570457();
            if ((iM21880457045704570457 * (f3660457045704570457 + iM21880457045704570457)) % f368045704570457 != 0) {
                f365045704570457 = 66;
                f367045704570457 = m21880457045704570457();
            }
            f365045704570457 = m21880457045704570457();
            f367045704570457 = m21880457045704570457();
        }
        f364042E042E = c0118;
    }

    public C0115(C0356 c0356, C0089 c0089, C0144 c0144) {
        Intrinsics.checkNotNullParameter(c0356, "apiCore");
        Intrinsics.checkNotNullParameter(c0089, "dataManager");
        Intrinsics.checkNotNullParameter(c0144, "fidoContext");
        this.f374042E042E = c0356;
        this.f370042E042E042E = c0089;
        this.f375042E042E = c0144;
        this.f373042E042E042E = InMobileFIDO.AuthenticationMode.CLOUD;
        this.f369042E042E042E042E = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
        this.f376042E042E = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: Ј040804080408Ј04080408, reason: contains not printable characters */
    public static final /* synthetic */ void m217304080408040804080408(C0115 c0115, InMobileFIDO.AuthenticationMode authenticationMode) {
        int i = f365045704570457;
        if (((f3660457045704570457 + i) * i) % f368045704570457 != f367045704570457) {
            f365045704570457 = m21880457045704570457();
            f367045704570457 = m21880457045704570457();
        }
        int i2 = f365045704570457;
        if (((f3660457045704570457 + i2) * i2) % f368045704570457 != f367045704570457) {
            f365045704570457 = 33;
            f367045704570457 = 10;
        }
        c0115.f373042E042E042E = authenticationMode;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: Ј04080408Ј040804080408, reason: contains not printable characters */
    private final C0151 m217404080408040804080408() throws InMobileFailedException {
        int i = f365045704570457;
        if (((f3660457045704570457 + i) * i) % f368045704570457 != m21890457()) {
            f365045704570457 = m21880457045704570457();
            f367045704570457 = m21880457045704570457();
        }
        C0151 c0151 = this.f372042E042E042E;
        if (c0151 != null) {
            return c0151;
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("This InMobileFIDO instance is not bound to an active Activity lifecycle", (String) null, 2, (DefaultConstructorMarker) null);
        if (((m21880457045704570457() + f3660457045704570457) * m21880457045704570457()) % f368045704570457 == f367045704570457) {
            throw inMobileFailedException;
        }
        f365045704570457 = 58;
        f367045704570457 = 88;
        throw inMobileFailedException;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: Ј04080408ЈЈ04080408, reason: contains not printable characters */
    public static final /* synthetic */ C0151 m21750408040804080408(C0115 c0115) throws InMobileFailedException {
        C0151 c0151M217404080408040804080408 = c0115.m217404080408040804080408();
        int i = f365045704570457;
        if ((i * (m21870457045704570457() + i)) % f368045704570457 != 0) {
            f365045704570457 = m21880457045704570457();
            f367045704570457 = m21880457045704570457();
        }
        return c0151M217404080408040804080408;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: Ј0408Ј0408040804080408, reason: contains not printable characters */
    public final void m217604080408040804080408() throws InMobileFailedException {
        int i = f365045704570457;
        int i2 = f3660457045704570457;
        int i3 = f368045704570457;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f367045704570457;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f365045704570457 = 19;
                f367045704570457 = 11;
            }
            f365045704570457 = 86;
            f367045704570457 = m21880457045704570457();
        }
        this.f374042E042E.m334504290429042904290429();
    }

    /* JADX INFO: renamed from: Ј0408Ј0408Ј04080408, reason: contains not printable characters */
    public static final /* synthetic */ CompletableDeferred m21770408040804080408(C0115 c0115) {
        CompletableDeferred<AuthenticatorSiteConfig> completableDeferred = c0115.f369042E042E042E042E;
        int i = f365045704570457;
        int i2 = f3660457045704570457;
        if (((i + i2) * i) % f368045704570457 != f367045704570457) {
            if (((i2 + i) * i) % m218604570457045704570457() != f367045704570457) {
                f365045704570457 = 40;
                f367045704570457 = m21880457045704570457();
            }
            f365045704570457 = m21880457045704570457();
            f367045704570457 = 27;
        }
        return completableDeferred;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ј0408ЈЈ040804080408, reason: contains not printable characters */
    public static final void m21780408040804080408(C0115 c0115, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i = f365045704570457;
        if ((i * (f3660457045704570457 + i)) % f368045704570457 != 0) {
            f365045704570457 = 48;
            f367045704570457 = m21880457045704570457();
        }
        Intrinsics.checkNotNullParameter(c0115, "this$0");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, DataLayer.EVENT_KEY);
        if (C0117.f381042E042E042E042E[event.ordinal()] == 1) {
            c0115.f372042E042E042E = null;
            int i2 = f365045704570457;
            if ((i2 * (f3660457045704570457 + i2)) % f368045704570457 != 0) {
                f365045704570457 = 21;
                f367045704570457 = 66;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЈЈ04080408040804080408, reason: contains not printable characters */
    private final void m217904080408040804080408() throws InMobileFailedException {
        if (this.f371042E042E042E) {
            return;
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("InMobileFIDO.setup() was not called, or did not complete", (String) null, 2, (DefaultConstructorMarker) null);
        int i = f365045704570457;
        if (((f3660457045704570457 + i) * i) % f368045704570457 == f367045704570457) {
            throw inMobileFailedException;
        }
        f365045704570457 = m21880457045704570457();
        f367045704570457 = m21880457045704570457();
        int i2 = f365045704570457;
        if ((i2 * (f3660457045704570457 + i2)) % f368045704570457 == 0) {
            throw inMobileFailedException;
        }
        f365045704570457 = 41;
        f367045704570457 = m21880457045704570457();
        throw inMobileFailedException;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЈЈ0408Ј040804080408, reason: contains not printable characters */
    private final void m21810408040804080408(ComponentActivity componentActivity, InMobileFIDO.Callback callback) throws InMobileFailedException {
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity);
        if (!this.f376042E042E.isCompleted()) {
            BuildersKt.launch$default(lifecycleScope, (CoroutineContext) null, (CoroutineStart) null, new C0116(componentActivity, null), 3, (Object) null);
        }
        Lifecycle.State currentState = componentActivity.getLifecycle().getCurrentState();
        if (currentState.isAtLeast(Lifecycle.State.STARTED)) {
            throw new InMobileFailedException("Activity " + componentActivity + " is attempting to create an InMobileFIDO instance while current state is " + currentState + ". Activities must call InMobileFIDO.create(...) before they are STARTED.", (String) null, 2, (DefaultConstructorMarker) null);
        }
        ActivityResultRegistry activityResultRegistry = componentActivity.getActivityResultRegistry();
        CompletableDeferred<AFAServerApi> completableDeferred = this.f376042E042E;
        CompletableDeferred<AuthenticatorSiteConfig> completableDeferred2 = this.f369042E042E042E042E;
        C0089 c0089 = this.f370042E042E042E;
        C0144 c0144 = this.f375042E042E;
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry, "activityResultRegistry");
        C0151 c0151 = new C0151(componentActivity, c0089, componentActivity, activityResultRegistry, callback, completableDeferred, completableDeferred2, c0144);
        int iM21870457045704570457 = (f365045704570457 + m21870457045704570457()) * f365045704570457;
        int i = f368045704570457;
        if (iM21870457045704570457 % i != f367045704570457) {
            f365045704570457 = 34;
            f367045704570457 = 11;
        }
        int i2 = f365045704570457;
        if ((i2 * (f3660457045704570457 + i2)) % i != 0) {
            f365045704570457 = m21880457045704570457();
            f367045704570457 = m21880457045704570457();
        }
        this.f372042E042E042E = c0151;
        componentActivity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: rrdmyaixwdidvtq.αίίαίία$$ExternalSyntheticLambda0
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                C0115.m21780408040804080408(this.f$0, lifecycleOwner, event);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЈЈ0408ЈЈ04080408, reason: contains not printable characters */
    public static final /* synthetic */ void m2182040804080408(C0115 c0115, ComponentActivity componentActivity, InMobileFIDO.Callback callback) throws InMobileFailedException {
        int i = f365045704570457;
        int i2 = f3660457045704570457;
        if (((m21870457045704570457() + i) * f365045704570457) % f368045704570457 != f367045704570457) {
            f365045704570457 = m21880457045704570457();
            f367045704570457 = 5;
        }
        if (((i + i2) * f365045704570457) % f368045704570457 != f367045704570457) {
            f365045704570457 = 10;
            f367045704570457 = m21880457045704570457();
        }
        c0115.m21810408040804080408(componentActivity, callback);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЈЈЈ0408040804080408, reason: contains not printable characters */
    private final void m21830408040804080408() throws InMobileFailedException {
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            InMobileFailedException inMobileFailedException = new InMobileFailedException("This method cannot be called from the main Thread", (String) null, 2, (DefaultConstructorMarker) null);
            int i = f365045704570457;
            if (((f3660457045704570457 + i) * i) % f368045704570457 != f367045704570457) {
                f365045704570457 = m21880457045704570457();
                f367045704570457 = m21880457045704570457();
            }
            int i2 = f365045704570457;
            if (((f3660457045704570457 + i2) * i2) % f368045704570457 == f367045704570457) {
                throw inMobileFailedException;
            }
            f365045704570457 = 11;
            f367045704570457 = 93;
            throw inMobileFailedException;
        }
    }

    /* JADX INFO: renamed from: ЈЈЈЈ040804080408, reason: contains not printable characters */
    public static final /* synthetic */ void m2185040804080408(C0115 c0115, boolean z) {
        int i = f365045704570457;
        int i2 = f3660457045704570457;
        int i3 = (i + i2) * i;
        int i4 = f368045704570457;
        if (i3 % i4 != f367045704570457) {
            f365045704570457 = 17;
            f367045704570457 = 75;
        }
        int i5 = f365045704570457;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f365045704570457 = 94;
            f367045704570457 = m21880457045704570457();
        }
        c0115.f371042E042E042E = z;
    }

    /* JADX INFO: renamed from: ї04570457045704570457ї, reason: contains not printable characters */
    public static int m218604570457045704570457() {
        return 2;
    }

    /* JADX INFO: renamed from: ї04570457ї04570457ї, reason: contains not printable characters */
    public static int m21870457045704570457() {
        return 1;
    }

    /* JADX INFO: renamed from: ї0457ї045704570457ї, reason: contains not printable characters */
    public static int m21880457045704570457() {
        return 84;
    }

    /* JADX INFO: renamed from: їїїїїї0457, reason: contains not printable characters */
    public static int m21890457() {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public void setup(InMobileFIDO.AuthenticationMode authenticationMode) throws InMobileFailedException {
        Intrinsics.checkNotNullParameter(authenticationMode, "authenticationMode");
        m21830408040804080408();
        if (this.f371042E042E042E) {
            return;
        }
        if (((m21880457045704570457() + f3660457045704570457) * m21880457045704570457()) % m218604570457045704570457() != f367045704570457) {
            f365045704570457 = m21880457045704570457();
            f367045704570457 = m21880457045704570457();
        }
        BuildersKt.runBlocking(Dispatchers.getIO(), new C0120(authenticationMode, null));
        if (((f365045704570457 + m21870457045704570457()) * f365045704570457) % f368045704570457 != f367045704570457) {
            f365045704570457 = 84;
            f367045704570457 = 22;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public void startAuthentication(byte[] userAccountId) throws InMobileFailedException {
        int i = f365045704570457;
        if ((i * (f3660457045704570457 + i)) % f368045704570457 != 0) {
            if (((m21880457045704570457() + f3660457045704570457) * m21880457045704570457()) % f368045704570457 != f367045704570457) {
                f365045704570457 = m21880457045704570457();
                f367045704570457 = 85;
            }
            f365045704570457 = m21880457045704570457();
            f367045704570457 = 12;
        }
        m217904080408040804080408();
        m217404080408040804080408().m2391046F046F046F(userAccountId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public void startRegistration(byte[] userAccountId, String username, String displayName) throws InMobileFailedException {
        int i = f365045704570457;
        int iM21870457045704570457 = i * (m21870457045704570457() + i);
        int i2 = f368045704570457;
        if (iM21870457045704570457 % i2 != 0) {
            f365045704570457 = 25;
            f367045704570457 = 23;
            if (((f3660457045704570457 + 25) * 25) % i2 != m21890457()) {
                f365045704570457 = m21880457045704570457();
                f367045704570457 = 62;
            }
        }
        Intrinsics.checkNotNullParameter(userAccountId, "userAccountId");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        m217904080408040804080408();
        m217404080408040804080408().m2392046F046F046F(userAccountId, username, displayName, this.f373042E042E042E);
    }
}
