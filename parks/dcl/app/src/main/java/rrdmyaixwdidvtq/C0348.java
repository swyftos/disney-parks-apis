package rrdmyaixwdidvtq;

import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.p001activity.ComponentActivity;
import androidx.p001activity.result.ActivityResultRegistry;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidConfigException;
import com.inmobile.auth.InMobileFIDO;
import com.inmobile.auth.api.AFAServerApi;
import com.inmobile.auth.api.AuthenticatorSiteConfig;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u00015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0016\u0010*\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002030%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010(¨\u00066"}, d2 = {"Lcom/inmobile/auth/InMobileFIDOImpl;", "Lcom/inmobile/auth/InMobileFIDO;", "Lcom/inmobile/sse/core/api/ApiCore;", "apiCore", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/auth/FidoSessionStorage;", "fidoContext", "<init>", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/auth/FidoSessionStorage;)V", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "authenticationMode", "", "setup", "(Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;)V", "", "userAccountId", "", C4Replicator.REPLICATOR_AUTH_USER_NAME, "displayName", "startRegistration", "([BLjava/lang/String;Ljava/lang/String;)V", "startAuthentication", "([B)V", "Landroidx/activity/ComponentActivity;", "activity", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "callback", "bindToLifecycle", "(Landroidx/activity/ComponentActivity;Lcom/inmobile/auth/InMobileFIDO$Callback;)V", "Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "getActivityBindingOrThrow", "()Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "requireExecutionOnBackgroundThread", "()V", "requireInMobileRegistration", "requireSetupComplete", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/inmobile/auth/api/AFAServerApi;", "afaRemoteApiDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/inmobile/sse/core/api/ApiCore;", "authMode", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/auth/FidoSessionStorage;", "lifecycleBinding", "Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "", "setupIsComplete", "Z", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "siteConfigDeferred", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0348 implements InMobileFIDO {

    /* JADX INFO: renamed from: Ю042EЮЮЮ042EЮ, reason: contains not printable characters */
    public static final C0351 f3027042E042E;

    /* JADX INFO: renamed from: ї0457її04570457ї, reason: contains not printable characters */
    public static int f3028045704570457 = 94;

    /* JADX INFO: renamed from: її0457045704570457ї, reason: contains not printable characters */
    public static int f30290457045704570457 = 1;

    /* JADX INFO: renamed from: її0457ї04570457ї, reason: contains not printable characters */
    public static int f3030045704570457 = 0;

    /* JADX INFO: renamed from: їїї045704570457ї, reason: contains not printable characters */
    public static int f3031045704570457 = 2;

    /* JADX INFO: renamed from: Ю042E042E042EЮ042EЮ, reason: contains not printable characters */
    private final CompletableDeferred<AuthenticatorSiteConfig> f3032042E042E042E042E;

    /* JADX INFO: renamed from: Ю042E042EЮЮ042EЮ, reason: contains not printable characters */
    private final C0322 f3033042E042E042E;

    /* JADX INFO: renamed from: Ю042EЮ042EЮ042EЮ, reason: contains not printable characters */
    private volatile boolean f3034042E042E042E;

    /* JADX INFO: renamed from: Ю042EЮЮ042E042EЮ, reason: contains not printable characters */
    private C0384 f3035042E042E042E;

    /* JADX INFO: renamed from: ЮЮ042E042EЮ042EЮ, reason: contains not printable characters */
    private InMobileFIDO.AuthenticationMode f3036042E042E042E;

    /* JADX INFO: renamed from: ЮЮ042EЮЮ042EЮ, reason: contains not printable characters */
    private final C0589 f3037042E042E;

    /* JADX INFO: renamed from: ЮЮЮ042EЮ042EЮ, reason: contains not printable characters */
    private final C0377 f3038042E042E;

    /* JADX INFO: renamed from: ЮЮЮЮ042E042EЮ, reason: contains not printable characters */
    private final CompletableDeferred<AFAServerApi> f3039042E042E;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$αίίίίία, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$bindToLifecycle$1", f = "InMobileFIDOImpl.kt", i = {0}, l = {148}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C0349 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ю042E042E042E042E042EЮ, reason: contains not printable characters */
        private /* synthetic */ Object f3040042E042E042E042E042E;

        /* JADX INFO: renamed from: Ю042EЮЮЮЮ042E, reason: contains not printable characters */
        public final /* synthetic */ ComponentActivity f3041042E042E;

        /* JADX INFO: renamed from: ЮЮ042E042E042E042EЮ, reason: contains not printable characters */
        public int f3042042E042E042E042E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0349(ComponentActivity componentActivity, Continuation<? super C0349> continuation) {
            super(2, continuation);
            this.f3041042E042E = componentActivity;
        }

        /* JADX INFO: renamed from: ї04570457її04570457, reason: contains not printable characters */
        public static int m95200457045704570457() {
            return 0;
        }

        /* JADX INFO: renamed from: ї0457ї0457ї04570457, reason: contains not printable characters */
        public static int m95210457045704570457() {
            return 2;
        }

        /* JADX INFO: renamed from: її0457її04570457, reason: contains not printable characters */
        public static int m9522045704570457() {
            return 20;
        }

        /* JADX INFO: renamed from: їїї0457ї04570457, reason: contains not printable characters */
        public static int m9523045704570457() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0349 c0349 = C0348.this.new C0349(this.f3041042E042E, continuation);
            if (((m9522045704570457() + m9523045704570457()) * m9522045704570457()) % m95210457045704570457() != m95200457045704570457()) {
                int iM9522045704570457 = ((m9522045704570457() + m9523045704570457()) * m9522045704570457()) % m95210457045704570457();
                m95200457045704570457();
            }
            c0349.f3040042E042E042E042E042E = obj;
            return c0349;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM9522045704570457 = m9522045704570457();
            int iM9523045704570457 = m9523045704570457();
            int iM9522045704570458 = ((m9522045704570457() + m9523045704570457()) * m9522045704570457()) % m95210457045704570457();
            m95200457045704570457();
            int iM9522045704570459 = ((iM9522045704570457 + iM9523045704570457) * m9522045704570457()) % m95210457045704570457();
            m95200457045704570457();
            return m952404080408(coroutineScope, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM7411constructorimpl;
            Object objM7411constructorimpl2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f3042042E042E042E042E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f3040042E042E042E042E042E;
                    ComponentActivity componentActivity = this.f3041042E042E;
                    Result.Companion companion = Result.INSTANCE;
                    C0351 c0351 = C0348.f3027042E042E;
                    this.f3040042E042E042E042E042E = coroutineScope;
                    this.f3042042E042E042E042E = 1;
                    obj = C0351.m9529040804080408(c0351, componentActivity, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        int iM9522045704570457 = ((m9522045704570457() + m9523045704570457()) * m9522045704570457()) % m95210457045704570457();
                        m95200457045704570457();
                        throw illegalStateException;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM7411constructorimpl = Result.m7411constructorimpl((AuthenticatorSiteConfig) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
            CompletableDeferredKt.completeWith(C0348.m95070408040804080408(C0348.this), objM7411constructorimpl);
            try {
                ResultKt.throwOnFailure(objM7411constructorimpl);
                objM7411constructorimpl2 = Result.m7411constructorimpl(new AFAServerApi((AuthenticatorSiteConfig) objM7411constructorimpl, null, 2, 0 == true ? 1 : 0));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM7411constructorimpl2 = Result.m7411constructorimpl(ResultKt.createFailure(th2));
            }
            CompletableDeferredKt.completeWith(C0348.this.f3039042E042E, objM7411constructorimpl2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЈЈЈЈЈ04080408, reason: contains not printable characters */
        public final Object m952404080408(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM9522045704570457 = ((m9522045704570457() + m9523045704570457()) * m9522045704570457()) % m95210457045704570457();
            m95200457045704570457();
            return ((C0349) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$ααίίίία, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class C0350 {

        /* JADX INFO: renamed from: Ю042EЮ042E042E042EЮ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3044042E042E042E042E;

        /* JADX INFO: renamed from: ї0457045704570457ї0457, reason: contains not printable characters */
        public static int f304504570457045704570457 = 0;

        /* JADX INFO: renamed from: ї0457ї04570457ї0457, reason: contains not printable characters */
        public static int f30460457045704570457 = 1;

        /* JADX INFO: renamed from: їїї04570457ї0457, reason: contains not printable characters */
        public static int f3047045704570457 = 27;

        /* JADX INFO: renamed from: їїїїї04570457, reason: contains not printable characters */
        public static int f304804570457 = 2;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            int i = f3047045704570457;
            if ((i * (f30460457045704570457 + i)) % m95260457045704570457() != 0) {
                f3047045704570457 = 8;
                if (((f30460457045704570457 + 8) * 8) % f304804570457 != f304504570457045704570457) {
                    f3047045704570457 = 54;
                    f304504570457045704570457 = m9525045704570457();
                }
                f30460457045704570457 = 92;
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            f3044042E042E042E042E = iArr;
        }

        /* JADX INFO: renamed from: ї0457їїї04570457, reason: contains not printable characters */
        public static int m9525045704570457() {
            return 18;
        }

        /* JADX INFO: renamed from: її045704570457ї0457, reason: contains not printable characters */
        public static int m95260457045704570457() {
            return 2;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$αααίίία, reason: contains not printable characters */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/inmobile/auth/InMobileFIDOImpl$Companion;", "", "()V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Lcom/inmobile/auth/InMobileFIDOImpl;", "activity", "Landroidx/activity/ComponentActivity;", "callback", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "loadSiteConfig", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireExecutionOnMainThread", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0351 {

        /* JADX INFO: renamed from: ї04570457їїї0457, reason: contains not printable characters */
        public static int f3049045704570457 = 2;

        /* JADX INFO: renamed from: ї0457їїїї0457, reason: contains not printable characters */
        public static int f305004570457 = 95;

        /* JADX INFO: renamed from: її04570457її0457, reason: contains not printable characters */
        public static int f3051045704570457 = 0;

        /* JADX INFO: renamed from: її0457їїї0457, reason: contains not printable characters */
        public static int f305204570457 = 1;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$αααίίία$αίαίίία, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$Companion$loadSiteConfig$2", f = "InMobileFIDOImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AuthenticatorSiteConfig>, Object> {

            /* JADX INFO: renamed from: Ю042E042EЮ042E042EЮ, reason: contains not printable characters */
            private /* synthetic */ Object f3053042E042E042E042E;

            /* JADX INFO: renamed from: ЮЮ042EЮ042E042EЮ, reason: contains not printable characters */
            public int f3054042E042E042E;

            /* JADX INFO: renamed from: ЮЮЮ042E042E042EЮ, reason: contains not printable characters */
            public final /* synthetic */ Context f3055042E042E042E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0352(Context context, Continuation<? super C0352> continuation) {
                super(2, continuation);
                this.f3055042E042E042E = context;
            }

            /* JADX INFO: renamed from: ї04570457ї0457ї0457, reason: contains not printable characters */
            public static int m95340457045704570457() {
                return 2;
            }

            /* JADX INFO: renamed from: ї0457її0457ї0457, reason: contains not printable characters */
            public static int m9535045704570457() {
                return 0;
            }

            /* JADX INFO: renamed from: її0457ї0457ї0457, reason: contains not printable characters */
            public static int m9536045704570457() {
                return 1;
            }

            /* JADX INFO: renamed from: їїїї0457ї0457, reason: contains not printable characters */
            public static int m953704570457() {
                return 97;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                int iM953704570457 = m953704570457();
                int iM9536045704570457 = (iM953704570457 * (m9536045704570457() + iM953704570457)) % m95340457045704570457();
                C0352 c0352 = new C0352(this.f3055042E042E042E, continuation);
                c0352.f3053042E042E042E042E = obj;
                return c0352;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super AuthenticatorSiteConfig> continuation) {
                int iM953704570457 = m953704570457();
                int iM953704570458 = ((m953704570457() + m9536045704570457()) * m953704570457()) % m95340457045704570457();
                m9535045704570457();
                int iM9536045704570457 = (iM953704570457 * (m9536045704570457() + iM953704570457)) % m95340457045704570457();
                return m95380408040804080408(coroutineScope, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws InvalidConfigException {
                Object objM7411constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f3054042E042E042E != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Context context = this.f3055042E042E042E;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Properties properties = new Properties();
                    properties.load(context.getAssets().open("inmobile.properties"));
                    objM7411constructorimpl = Result.m7411constructorimpl(new AuthenticatorSiteConfig(C0376.m9661046F(properties, "fido.passkeyRegistrationURL"), C0376.m9661046F(properties, "fido.passkeyAuthenticationURL"), C0376.m9661046F(properties, "fido.relyingPartyDomain")));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    int iM953704570457 = ((m953704570457() + m9536045704570457()) * m953704570457()) % m95340457045704570457();
                    m9535045704570457();
                    objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                if (thM7414exceptionOrNullimpl == null) {
                    return objM7411constructorimpl;
                }
                C0689.C0690 c0690 = C0689.f4526043E043E;
                int iM953704570458 = m953704570457();
                int iM9536045704570457 = (iM953704570458 * (m9536045704570457() + iM953704570458)) % m95340457045704570457();
                c0690.m11137047F047F047F047F("Error loading config from inmobile.properties", new Object[0]);
                c0690.m11133047F047F047F047F047F(thM7414exceptionOrNullimpl);
                throw new InvalidConfigException("Error loading config from inmobile.properties: " + thM7414exceptionOrNullimpl.getMessage(), null, 2, null);
            }

            /* JADX INFO: renamed from: Ј04080408Ј0408Ј0408, reason: contains not printable characters */
            public final Object m95380408040804080408(CoroutineScope coroutineScope, Continuation<? super AuthenticatorSiteConfig> continuation) {
                int iM953704570457 = ((m953704570457() + m9536045704570457()) * m953704570457()) % m95340457045704570457();
                m9535045704570457();
                return ((C0352) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        private C0351() {
        }

        public /* synthetic */ C0351(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: Ј0408040804080408Ј0408, reason: contains not printable characters */
        private final void m952704080408040804080408() throws InMobileFailedException {
            int i = f305004570457;
            if ((i * (f305204570457 + i)) % m95300457045704570457() != 0) {
                f305004570457 = 16;
                f3051045704570457 = m9531045704570457();
            }
            if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                return;
            }
            int i2 = f305004570457;
            if (((f305204570457 + i2) * i2) % f3049045704570457 != f3051045704570457) {
                f305004570457 = 25;
                f3051045704570457 = 3;
            }
            throw new InMobileFailedException("This method must be called from the main Thread", null, 2, null);
        }

        /* JADX INFO: renamed from: ЈЈ040804080408Ј0408, reason: contains not printable characters */
        private final Object m95280408040804080408(Context context, Continuation<? super AuthenticatorSiteConfig> continuation) {
            CoroutineDispatcher io2 = Dispatchers.getIO();
            if (((m9531045704570457() + f305204570457) * m9531045704570457()) % f3049045704570457 != f3051045704570457) {
                f305004570457 = 47;
                f3051045704570457 = m9531045704570457();
            }
            C0352 c0352 = new C0352(context, null);
            int i = f305004570457;
            if (((f305204570457 + i) * i) % f3049045704570457 != f3051045704570457) {
                f305004570457 = m9531045704570457();
                f3051045704570457 = 61;
            }
            return BuildersKt.withContext(io2, c0352, continuation);
        }

        /* JADX INFO: renamed from: ЈЈЈ04080408Ј0408, reason: contains not printable characters */
        public static final /* synthetic */ Object m9529040804080408(C0351 c0351, Context context, Continuation continuation) {
            Object objM95280408040804080408 = c0351.m95280408040804080408(context, continuation);
            int i = f305004570457;
            int i2 = f305204570457;
            int i3 = f3049045704570457;
            if (((i + i2) * i) % i3 != f3051045704570457) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f305004570457 = 32;
                    f3051045704570457 = 64;
                }
                f305004570457 = 26;
                f3051045704570457 = m9531045704570457();
            }
            return objM95280408040804080408;
        }

        /* JADX INFO: renamed from: ї045704570457її0457, reason: contains not printable characters */
        public static int m95300457045704570457() {
            return 2;
        }

        /* JADX INFO: renamed from: ї0457ї0457її0457, reason: contains not printable characters */
        public static int m9531045704570457() {
            return 37;
        }

        /* JADX INFO: renamed from: їїї0457її0457, reason: contains not printable characters */
        public static int m953204570457() {
            return 0;
        }

        /* JADX INFO: renamed from: Ј0408Ј04080408Ј0408, reason: contains not printable characters */
        public final C0348 m95330408040804080408(ComponentActivity activity, InMobileFIDO.Callback callback) throws InMobileException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            m952704080408040804080408();
            C0584 c0584M1053804070407 = C0569.f4014044A044A.m1053804070407(activity);
            C0348 c0348 = new C0348(c0584M1053804070407.m1061704070407040704070407(), c0584M1053804070407.m1061804070407040704070407(), new C0377(c0584M1053804070407.m1062704290429()));
            int i = f305004570457;
            if (((f305204570457 + i) * i) % f3049045704570457 != m953204570457()) {
                f305004570457 = m9531045704570457();
                f305204570457 = m9531045704570457();
            }
            int i2 = f305004570457;
            if ((i2 * (f305204570457 + i2)) % f3049045704570457 != 0) {
                f305004570457 = 26;
                f305204570457 = 34;
            }
            C0348.m9512040804080408(c0348, activity, callback);
            return c0348;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίίαίία$ααααααί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$setup$1", f = "InMobileFIDOImpl.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nInMobileFIDOImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileFIDOImpl.kt\ncom/inmobile/auth/InMobileFIDOImpl$setup$1\n+ 2 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,245:1\n77#2:246\n800#3,11:247\n*S KotlinDebug\n*F\n+ 1 InMobileFIDOImpl.kt\ncom/inmobile/auth/InMobileFIDOImpl$setup$1\n*L\n104#1:246\n104#1:247,11\n*E\n"})
    public static final class C0353 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ю042E042EЮЮЮ042E, reason: contains not printable characters */
        private /* synthetic */ Object f3056042E042E042E;

        /* JADX INFO: renamed from: Ю042EЮ042EЮЮ042E, reason: contains not printable characters */
        public final /* synthetic */ InMobileFIDO.AuthenticationMode f3057042E042E042E;

        /* JADX INFO: renamed from: ЮЮ042EЮЮЮ042E, reason: contains not printable characters */
        public int f3058042E042E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0353(InMobileFIDO.AuthenticationMode authenticationMode, Continuation<? super C0353> continuation) {
            super(2, continuation);
            this.f3057042E042E042E = authenticationMode;
        }

        /* JADX INFO: renamed from: ї045704570457ї04570457, reason: contains not printable characters */
        public static int m953904570457045704570457() {
            return 1;
        }

        /* JADX INFO: renamed from: ї0457її045704570457, reason: contains not printable characters */
        public static int m95400457045704570457() {
            return 0;
        }

        /* JADX INFO: renamed from: її04570457ї04570457, reason: contains not printable characters */
        public static int m95410457045704570457() {
            return 57;
        }

        /* JADX INFO: renamed from: їїїї045704570457, reason: contains not printable characters */
        public static int m9542045704570457() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0353 c0353 = C0348.this.new C0353(this.f3057042E042E042E, continuation);
            c0353.f3056042E042E042E = obj;
            if (((m95410457045704570457() + m953904570457045704570457()) * m95410457045704570457()) % m9542045704570457() != m95400457045704570457()) {
                int iM95410457045704570457 = m95410457045704570457();
                int iM953904570457045704570457 = (iM95410457045704570457 * (m953904570457045704570457() + iM95410457045704570457)) % m9542045704570457();
            }
            return c0353;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            CoroutineScope coroutineScope2 = coroutineScope;
            Continuation<? super Unit> continuation2 = continuation;
            if (((m95410457045704570457() + m953904570457045704570457()) * m95410457045704570457()) % m9542045704570457() != m95400457045704570457()) {
                int iM95410457045704570457 = m95410457045704570457();
                int iM953904570457045704570457 = (iM95410457045704570457 * (m953904570457045704570457() + iM95410457045704570457)) % m9542045704570457();
            }
            return m9543040804080408(coroutineScope2, continuation2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object objM7411constructorimpl;
            int iM95410457045704570457 = ((m95410457045704570457() + m953904570457045704570457()) * m95410457045704570457()) % m9542045704570457();
            m95400457045704570457();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f3058042E042E;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0348.this.m950604080408040804080408();
                C0348.m95050408040804080408(C0348.this);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Set setM10611040704070407 = C0584.m10611040704070407();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : setM10611040704070407) {
                        if (obj2 instanceof C0548) {
                            arrayList.add(obj2);
                        }
                    }
                    InterfaceC0578 interfaceC0578 = (InterfaceC0578) CollectionsKt.firstOrNull((List) arrayList);
                    if (interfaceC0578 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    objM7411constructorimpl = Result.m7411constructorimpl(((C0548) interfaceC0578).m10462046404640464());
                    Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                    if (thM7414exceptionOrNullimpl != null) {
                        C0689.f4526043E043E.m11133047F047F047F047F047F(thM7414exceptionOrNullimpl);
                        throw new InMobileException("AFA Token unavailable", thM7414exceptionOrNullimpl.getMessage(), null, 4, null);
                    }
                    CompletableDeferred completableDeferred = C0348.this.f3039042E042E;
                    int iM95410457045704570458 = m95410457045704570457();
                    int iM953904570457045704570457 = (iM95410457045704570458 * (m953904570457045704570457() + iM95410457045704570458)) % m9542045704570457();
                    this.f3058042E042E = 1;
                    if (completableDeferred.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            C0348.m950304080408040804080408(C0348.this, this.f3057042E042E042E);
            C0348.m9515040804080408(C0348.this, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ј0408ЈЈЈ04080408, reason: contains not printable characters */
        public final Object m9543040804080408(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM95410457045704570457 = ((m95410457045704570457() + m953904570457045704570457()) * m95410457045704570457()) % m9542045704570457();
            m95400457045704570457();
            int iM95410457045704570458 = ((m95410457045704570457() + m953904570457045704570457()) * m95410457045704570457()) % m9542045704570457();
            m95400457045704570457();
            return ((C0353) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        C0351 c0351 = new C0351(null);
        if (((m95180457045704570457() + m95170457045704570457()) * m95180457045704570457()) % f3031045704570457 != m95190457()) {
            int iM95180457045704570457 = m95180457045704570457();
            if ((iM95180457045704570457 * (f30290457045704570457 + iM95180457045704570457)) % f3031045704570457 != 0) {
                f3028045704570457 = 66;
                f3030045704570457 = m95180457045704570457();
            }
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = m95180457045704570457();
        }
        f3027042E042E = c0351;
    }

    public C0348(C0589 apiCore, C0322 dataManager, C0377 fidoContext) {
        Intrinsics.checkNotNullParameter(apiCore, "apiCore");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(fidoContext, "fidoContext");
        this.f3037042E042E = apiCore;
        this.f3033042E042E042E = dataManager;
        this.f3038042E042E = fidoContext;
        this.f3036042E042E042E = InMobileFIDO.AuthenticationMode.CLOUD;
        this.f3032042E042E042E042E = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.f3039042E042E = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    /* JADX INFO: renamed from: Ј040804080408Ј04080408, reason: contains not printable characters */
    public static final /* synthetic */ void m950304080408040804080408(C0348 c0348, InMobileFIDO.AuthenticationMode authenticationMode) {
        int i = f3028045704570457;
        if (((f30290457045704570457 + i) * i) % f3031045704570457 != f3030045704570457) {
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = m95180457045704570457();
        }
        int i2 = f3028045704570457;
        if (((f30290457045704570457 + i2) * i2) % f3031045704570457 != f3030045704570457) {
            f3028045704570457 = 33;
            f3030045704570457 = 10;
        }
        c0348.f3036042E042E042E = authenticationMode;
    }

    /* JADX INFO: renamed from: Ј04080408Ј040804080408, reason: contains not printable characters */
    private final C0384 m950404080408040804080408() throws InMobileFailedException {
        int i = f3028045704570457;
        if (((f30290457045704570457 + i) * i) % f3031045704570457 != m95190457()) {
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = m95180457045704570457();
        }
        C0384 c0384 = this.f3035042E042E042E;
        if (c0384 != null) {
            return c0384;
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("This InMobileFIDO instance is not bound to an active Activity lifecycle", null, 2, null);
        if (((m95180457045704570457() + f30290457045704570457) * m95180457045704570457()) % f3031045704570457 == f3030045704570457) {
            throw inMobileFailedException;
        }
        f3028045704570457 = 58;
        f3030045704570457 = 88;
        throw inMobileFailedException;
    }

    /* JADX INFO: renamed from: Ј04080408ЈЈ04080408, reason: contains not printable characters */
    public static final /* synthetic */ C0384 m95050408040804080408(C0348 c0348) throws InMobileFailedException {
        C0384 c0384M950404080408040804080408 = c0348.m950404080408040804080408();
        int i = f3028045704570457;
        if ((i * (m95170457045704570457() + i)) % f3031045704570457 != 0) {
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = m95180457045704570457();
        }
        return c0384M950404080408040804080408;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ј0408Ј0408040804080408, reason: contains not printable characters */
    public final void m950604080408040804080408() throws InMobileFailedException {
        int i = f3028045704570457;
        int i2 = f30290457045704570457;
        int i3 = f3031045704570457;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f3030045704570457;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f3028045704570457 = 19;
                f3030045704570457 = 11;
            }
            f3028045704570457 = 86;
            f3030045704570457 = m95180457045704570457();
        }
        this.f3037042E042E.m1067504290429042904290429();
    }

    /* JADX INFO: renamed from: Ј0408Ј0408Ј04080408, reason: contains not printable characters */
    public static final /* synthetic */ CompletableDeferred m95070408040804080408(C0348 c0348) {
        CompletableDeferred<AuthenticatorSiteConfig> completableDeferred = c0348.f3032042E042E042E042E;
        int i = f3028045704570457;
        int i2 = f30290457045704570457;
        if (((i + i2) * i) % f3031045704570457 != f3030045704570457) {
            if (((i2 + i) * i) % m951604570457045704570457() != f3030045704570457) {
                f3028045704570457 = 40;
                f3030045704570457 = m95180457045704570457();
            }
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = 27;
        }
        return completableDeferred;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ј0408ЈЈ040804080408, reason: contains not printable characters */
    public static final void m95080408040804080408(C0348 this$0, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i = f3028045704570457;
        if ((i * (f30290457045704570457 + i)) % f3031045704570457 != 0) {
            f3028045704570457 = 48;
            f3030045704570457 = m95180457045704570457();
        }
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (C0350.f3044042E042E042E042E[event.ordinal()] == 1) {
            this$0.f3035042E042E042E = null;
            int i2 = f3028045704570457;
            if ((i2 * (f30290457045704570457 + i2)) % f3031045704570457 != 0) {
                f3028045704570457 = 21;
                f3030045704570457 = 66;
            }
        }
    }

    /* JADX INFO: renamed from: ЈЈ04080408040804080408, reason: contains not printable characters */
    private final void m950904080408040804080408() throws InMobileFailedException {
        if (this.f3034042E042E042E) {
            return;
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("InMobileFIDO.setup() was not called, or did not complete", null, 2, null);
        int i = f3028045704570457;
        if (((f30290457045704570457 + i) * i) % f3031045704570457 == f3030045704570457) {
            throw inMobileFailedException;
        }
        f3028045704570457 = m95180457045704570457();
        f3030045704570457 = m95180457045704570457();
        int i2 = f3028045704570457;
        if ((i2 * (f30290457045704570457 + i2)) % f3031045704570457 == 0) {
            throw inMobileFailedException;
        }
        f3028045704570457 = 41;
        f3030045704570457 = m95180457045704570457();
        throw inMobileFailedException;
    }

    /* JADX INFO: renamed from: ЈЈ0408Ј040804080408, reason: contains not printable characters */
    private final void m95110408040804080408(ComponentActivity componentActivity, InMobileFIDO.Callback callback) throws InMobileFailedException {
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity);
        if (!this.f3039042E042E.isCompleted()) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new C0349(componentActivity, null), 3, null);
        }
        Lifecycle.State state = componentActivity.getLifecycle().getState();
        if (state.isAtLeast(Lifecycle.State.STARTED)) {
            throw new InMobileFailedException("Activity " + componentActivity + " is attempting to create an InMobileFIDO instance while current state is " + state + ". Activities must call InMobileFIDO.create(...) before they are STARTED.", null, 2, null);
        }
        ActivityResultRegistry activityResultRegistry = componentActivity.getActivityResultRegistry();
        CompletableDeferred<AFAServerApi> completableDeferred = this.f3039042E042E;
        CompletableDeferred<AuthenticatorSiteConfig> completableDeferred2 = this.f3032042E042E042E042E;
        C0322 c0322 = this.f3033042E042E042E;
        C0377 c0377 = this.f3038042E042E;
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry, "activityResultRegistry");
        C0384 c0384 = new C0384(componentActivity, c0322, componentActivity, activityResultRegistry, callback, completableDeferred, completableDeferred2, c0377);
        int iM95170457045704570457 = (f3028045704570457 + m95170457045704570457()) * f3028045704570457;
        int i = f3031045704570457;
        if (iM95170457045704570457 % i != f3030045704570457) {
            f3028045704570457 = 34;
            f3030045704570457 = 11;
        }
        int i2 = f3028045704570457;
        if ((i2 * (f30290457045704570457 + i2)) % i != 0) {
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = m95180457045704570457();
        }
        this.f3035042E042E042E = c0384;
        componentActivity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: rrdmyaixwdidvtq.αίίαίία$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                C0348.m95080408040804080408(this.f$0, lifecycleOwner, event);
            }
        });
    }

    /* JADX INFO: renamed from: ЈЈ0408ЈЈ04080408, reason: contains not printable characters */
    public static final /* synthetic */ void m9512040804080408(C0348 c0348, ComponentActivity componentActivity, InMobileFIDO.Callback callback) throws InMobileFailedException {
        int i = f3028045704570457;
        int i2 = f30290457045704570457;
        if (((m95170457045704570457() + i) * f3028045704570457) % f3031045704570457 != f3030045704570457) {
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = 5;
        }
        if (((i + i2) * f3028045704570457) % f3031045704570457 != f3030045704570457) {
            f3028045704570457 = 10;
            f3030045704570457 = m95180457045704570457();
        }
        c0348.m95110408040804080408(componentActivity, callback);
    }

    /* JADX INFO: renamed from: ЈЈЈ0408040804080408, reason: contains not printable characters */
    private final void m95130408040804080408() throws InMobileFailedException {
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            InMobileFailedException inMobileFailedException = new InMobileFailedException("This method cannot be called from the main Thread", null, 2, null);
            int i = f3028045704570457;
            if (((f30290457045704570457 + i) * i) % f3031045704570457 != f3030045704570457) {
                f3028045704570457 = m95180457045704570457();
                f3030045704570457 = m95180457045704570457();
            }
            int i2 = f3028045704570457;
            if (((f30290457045704570457 + i2) * i2) % f3031045704570457 == f3030045704570457) {
                throw inMobileFailedException;
            }
            f3028045704570457 = 11;
            f3030045704570457 = 93;
            throw inMobileFailedException;
        }
    }

    /* JADX INFO: renamed from: ЈЈЈЈ040804080408, reason: contains not printable characters */
    public static final /* synthetic */ void m9515040804080408(C0348 c0348, boolean z) {
        int i = f3028045704570457;
        int i2 = f30290457045704570457;
        int i3 = (i + i2) * i;
        int i4 = f3031045704570457;
        if (i3 % i4 != f3030045704570457) {
            f3028045704570457 = 17;
            f3030045704570457 = 75;
        }
        int i5 = f3028045704570457;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f3028045704570457 = 94;
            f3030045704570457 = m95180457045704570457();
        }
        c0348.f3034042E042E042E = z;
    }

    /* JADX INFO: renamed from: ї04570457045704570457ї, reason: contains not printable characters */
    public static int m951604570457045704570457() {
        return 2;
    }

    /* JADX INFO: renamed from: ї04570457ї04570457ї, reason: contains not printable characters */
    public static int m95170457045704570457() {
        return 1;
    }

    /* JADX INFO: renamed from: ї0457ї045704570457ї, reason: contains not printable characters */
    public static int m95180457045704570457() {
        return 84;
    }

    /* JADX INFO: renamed from: їїїїїї0457, reason: contains not printable characters */
    public static int m95190457() {
        return 0;
    }

    @Override // com.inmobile.auth.InMobileFIDO
    public void setup(InMobileFIDO.AuthenticationMode authenticationMode) throws InterruptedException, InMobileFailedException {
        Intrinsics.checkNotNullParameter(authenticationMode, "authenticationMode");
        m95130408040804080408();
        if (this.f3034042E042E042E) {
            return;
        }
        if (((m95180457045704570457() + f30290457045704570457) * m95180457045704570457()) % m951604570457045704570457() != f3030045704570457) {
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = m95180457045704570457();
        }
        BuildersKt.runBlocking(Dispatchers.getIO(), new C0353(authenticationMode, null));
        if (((f3028045704570457 + m95170457045704570457()) * f3028045704570457) % f3031045704570457 != f3030045704570457) {
            f3028045704570457 = 84;
            f3030045704570457 = 22;
        }
    }

    @Override // com.inmobile.auth.InMobileFIDO
    public void startAuthentication(byte[] userAccountId) throws InMobileFailedException {
        int i = f3028045704570457;
        if ((i * (f30290457045704570457 + i)) % f3031045704570457 != 0) {
            if (((m95180457045704570457() + f30290457045704570457) * m95180457045704570457()) % f3031045704570457 != f3030045704570457) {
                f3028045704570457 = m95180457045704570457();
                f3030045704570457 = 85;
            }
            f3028045704570457 = m95180457045704570457();
            f3030045704570457 = 12;
        }
        m950904080408040804080408();
        m950404080408040804080408().m9721046F046F046F(userAccountId);
    }

    @Override // com.inmobile.auth.InMobileFIDO
    public void startRegistration(byte[] userAccountId, String username, String displayName) throws InMobileFailedException {
        int i = f3028045704570457;
        int iM95170457045704570457 = i * (m95170457045704570457() + i);
        int i2 = f3031045704570457;
        if (iM95170457045704570457 % i2 != 0) {
            f3028045704570457 = 25;
            f3030045704570457 = 23;
            if (((f30290457045704570457 + 25) * 25) % i2 != m95190457()) {
                f3028045704570457 = m95180457045704570457();
                f3030045704570457 = 62;
            }
        }
        Intrinsics.checkNotNullParameter(userAccountId, "userAccountId");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        m950904080408040804080408();
        m950404080408040804080408().m9722046F046F046F(userAccountId, username, displayName, this.f3036042E042E042E);
    }
}
