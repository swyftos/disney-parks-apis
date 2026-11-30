package rrdmyaixwdidvtq;

import android.content.Context;
import android.os.Looper;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidConfigException;
import com.inmobile.auth.InMobileFIDO;
import com.inmobile.auth.api.AFAServerApi;
import com.inmobile.auth.api.AuthenticatorSiteConfig;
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
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u00015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0016\u0010*\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002030%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010(¨\u00066"}, d2 = {"Lcom/inmobile/auth/InMobileFIDOImpl;", "Lcom/inmobile/auth/InMobileFIDO;", "Lcom/inmobile/sse/core/api/ApiCore;", "apiCore", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/auth/FidoSessionStorage;", "fidoContext", "<init>", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/auth/FidoSessionStorage;)V", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "authenticationMode", "", "setup", "(Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;)V", "", "userAccountId", "", "username", "displayName", "startRegistration", "([BLjava/lang/String;Ljava/lang/String;)V", "startAuthentication", "([B)V", "Landroidx/activity/s;", "activity", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "callback", "bindToLifecycle", "(Landroidx/activity/s;Lcom/inmobile/auth/InMobileFIDO$Callback;)V", "Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "getActivityBindingOrThrow", "()Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "requireExecutionOnBackgroundThread", "()V", "requireInMobileRegistration", "requireSetupComplete", "Lkotlinx/coroutines/x;", "Lcom/inmobile/auth/api/AFAServerApi;", "afaRemoteApiDeferred", "Lkotlinx/coroutines/x;", "Lcom/inmobile/sse/core/api/ApiCore;", "authMode", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/auth/FidoSessionStorage;", "lifecycleBinding", "Lcom/inmobile/auth/LifecycleAwareFidoAgent;", "", "setupIsComplete", "Z", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "siteConfigDeferred", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class o implements InMobileFIDO {
    public static final c i;
    public static int j = 94;
    public static int k = 0;
    public static int l = 2;
    public static int m = 1;
    private final C0155 a;
    private final j b;
    private final gq0.s c;
    private volatile boolean d;
    private InMobileFIDO.AuthenticationMode e;
    private final kotlinx.coroutines.x<AuthenticatorSiteConfig> f;
    private final kotlinx.coroutines.x<AFAServerApi> g;
    private p h;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$bindToLifecycle$1", f = "InMobileFIDOImpl.kt", i = {0}, l = {148}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        private /* synthetic */ Object k;
        public final /* synthetic */ androidx.activity.s m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.s sVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.m = sVar;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 20;
        }

        public static int n() {
            return 1;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = o.this.new a(this.m, continuation);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = ((m() + n()) * m()) % l();
                k();
            }
            aVar.k = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = m();
            int iN = n();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            int iM3 = ((iM + iN) * m()) % l();
            k();
            return a(p0Var, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM21constructorimpl;
            Object objM21constructorimpl2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.k;
                    androidx.activity.s sVar = this.m;
                    Result.Companion companion = Result.INSTANCE;
                    c cVar = o.i;
                    this.k = p0Var;
                    this.j = 1;
                    obj = c.d(cVar, sVar, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        int iM = ((m() + n()) * m()) % l();
                        k();
                        throw illegalStateException;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM21constructorimpl = Result.m21constructorimpl((AuthenticatorSiteConfig) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
            kotlinx.coroutines.z.c(o.f(o.this), objM21constructorimpl);
            try {
                ResultKt.throwOnFailure(objM21constructorimpl);
                objM21constructorimpl2 = Result.m21constructorimpl(new AFAServerApi((AuthenticatorSiteConfig) objM21constructorimpl, (s0.a) null, 2, (DefaultConstructorMarker) null));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM21constructorimpl2 = Result.m21constructorimpl(ResultKt.createFailure(th2));
            }
            kotlinx.coroutines.z.c(o.this.g, objM21constructorimpl2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static int b = 27;
        public static int c = 1;
        public static int d = 0;
        public static int e = 2;

        static {
            int[] iArr = new int[androidx.lifecycle.u.a.values().length];
            int i = b;
            if ((i * (c + i)) % b() != 0) {
                b = 8;
                if (((c + 8) * 8) % e != d) {
                    b = 54;
                    d = a();
                }
                c = 92;
            }
            try {
                iArr[androidx.lifecycle.u.a.ON_DESTROY.ordinal()] = 1;
            } catch (Exception e2) {
                throw e2;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }

        public static int a() {
            return 18;
        }

        public static int b() {
            return 2;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/inmobile/auth/InMobileFIDOImpl$Companion;", "", "<init>", "()V", "Landroidx/activity/s;", "activity", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "callback", "Lcom/inmobile/auth/InMobileFIDOImpl;", "create", "(Landroidx/activity/s;Lcom/inmobile/auth/InMobileFIDO$Callback;)Lcom/inmobile/auth/InMobileFIDOImpl;", "Landroid/content/Context;", "context", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "loadSiteConfig", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requireExecutionOnMainThread", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {
        public static int a = 95;
        public static int b = 1;
        public static int c = 2;
        public static int d;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/auth/api/AuthenticatorSiteConfig;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$Companion$loadSiteConfig$2", f = "InMobileFIDOImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super AuthenticatorSiteConfig>, Object> {
            public int j;
            private /* synthetic */ Object k;
            public final /* synthetic */ Context l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, Continuation<? super a> continuation) {
                super(2, continuation);
                this.l = context;
            }

            public static int k() {
                return 2;
            }

            public static int l() {
                return 0;
            }

            public static int m() {
                return 1;
            }

            public static int n() {
                return 97;
            }

            public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super AuthenticatorSiteConfig> continuation) {
                int iN = ((n() + m()) * n()) % k();
                l();
                return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                int iN = n();
                int iM = (iN * (m() + iN)) % k();
                a aVar = new a(this.l, continuation);
                aVar.k = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super AuthenticatorSiteConfig> continuation) {
                int iN = n();
                int iN2 = ((n() + m()) * n()) % k();
                l();
                int iM = (iN * (m() + iN)) % k();
                return a(p0Var, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidConfigException */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws InvalidConfigException {
                Object objM21constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Context context = this.l;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Properties properties = new Properties();
                    properties.load(context.getAssets().open("inmobile.properties"));
                    objM21constructorimpl = Result.m21constructorimpl(new AuthenticatorSiteConfig(gq0.r.c(properties, "fido.passkeyRegistrationURL"), gq0.r.c(properties, "fido.passkeyAuthenticationURL"), gq0.r.c(properties, "fido.relyingPartyDomain")));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    int iN = ((n() + m()) * n()) % k();
                    l();
                    objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                if (thM24exceptionOrNullimpl == null) {
                    return objM21constructorimpl;
                }
                s0.a aVar = s0.a;
                int iN2 = n();
                int iM = (iN2 * (m() + iN2)) % k();
                aVar.h("Error loading config from inmobile.properties", new Object[0]);
                aVar.d(thM24exceptionOrNullimpl);
                throw new InvalidConfigException("Error loading config from inmobile.properties: " + thM24exceptionOrNullimpl.getMessage(), (String) null, 2, (DefaultConstructorMarker) null);
            }
        }

        private c() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        private final void a() throws InMobileFailedException {
            int i = a;
            if ((i * (b + i)) % e() != 0) {
                a = 16;
                d = f();
            }
            if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                return;
            }
            int i2 = a;
            if (((b + i2) * i2) % c != d) {
                a = 25;
                d = 3;
            }
            throw new InMobileFailedException("This method must be called from the main Thread", (String) null, 2, (DefaultConstructorMarker) null);
        }

        private final Object c(Context context, Continuation<? super AuthenticatorSiteConfig> continuation) {
            kotlinx.coroutines.l0 l0VarB = g1.b();
            if (((f() + b) * f()) % c != d) {
                a = 47;
                d = f();
            }
            a aVar = new a(context, null);
            int i = a;
            if (((b + i) * i) % c != d) {
                a = f();
                d = 61;
            }
            return kotlinx.coroutines.i.g(l0VarB, aVar, continuation);
        }

        public static final /* synthetic */ Object d(c cVar, Context context, Continuation continuation) {
            Object objC = cVar.c(context, continuation);
            int i = a;
            int i2 = b;
            int i3 = c;
            if (((i + i2) * i) % i3 != d) {
                if ((i * (i2 + i)) % i3 != 0) {
                    a = 32;
                    d = 64;
                }
                a = 26;
                d = f();
            }
            return objC;
        }

        public static int e() {
            return 2;
        }

        public static int f() {
            return 37;
        }

        public static int g() {
            return 0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final o b(androidx.activity.s activity, InMobileFIDO.Callback callback) throws InMobileFailedException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            a();
            n0 n0VarA = k0.a.a(activity);
            o oVar = new o(n0VarA.b(), n0VarA.d(), new gq0.s(n0VarA.q()));
            int i = a;
            if (((b + i) * i) % c != g()) {
                a = f();
                b = f();
            }
            int i2 = a;
            if ((i2 * (b + i2)) % c != 0) {
                a = 26;
                b = 34;
            }
            o.k(oVar, activity, callback);
            return oVar;
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.auth.InMobileFIDOImpl$setup$1", f = "InMobileFIDOImpl.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nInMobileFIDOImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileFIDOImpl.kt\ncom/inmobile/auth/InMobileFIDOImpl$setup$1\n+ 2 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,245:1\n77#2:246\n800#3,11:247\n*S KotlinDebug\n*F\n+ 1 InMobileFIDOImpl.kt\ncom/inmobile/auth/InMobileFIDOImpl$setup$1\n*L\n104#1:246\n104#1:247,11\n*E\n"})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        private /* synthetic */ Object k;
        public final /* synthetic */ InMobileFIDO.AuthenticationMode m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InMobileFIDO.AuthenticationMode authenticationMode, Continuation<? super d> continuation) {
            super(2, continuation);
            this.m = authenticationMode;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 57;
        }

        public static int n() {
            return 2;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = ((m() + k()) * m()) % n();
            l();
            int iM2 = ((m() + k()) * m()) % n();
            l();
            return ((d) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = o.this.new d(this.m, continuation);
            dVar.k = obj;
            if (((m() + k()) * m()) % n() != l()) {
                int iM = m();
                int iK = (iM * (k() + iM)) % n();
            }
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p0 p0Var2 = p0Var;
            Continuation<? super Unit> continuation2 = continuation;
            if (((m() + k()) * m()) % n() != l()) {
                int iM = m();
                int iK = (iM * (k() + iM)) % n();
            }
            return a(p0Var2, continuation2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileException, InMobileFailedException {
            Object objM21constructorimpl;
            int iM = ((m() + k()) * m()) % n();
            l();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                o.this.e();
                o.d(o.this);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Set setH = n0.h();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : setH) {
                        if (obj2 instanceof f0) {
                            arrayList.add(obj2);
                        }
                    }
                    gq0.q0 q0Var = (gq0.q0) CollectionsKt.firstOrNull((List) arrayList);
                    if (q0Var == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    objM21constructorimpl = Result.m21constructorimpl(((f0) q0Var).l());
                    Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                    if (thM24exceptionOrNullimpl != null) {
                        s0.a.d(thM24exceptionOrNullimpl);
                        throw new InMobileException("AFA Token unavailable", thM24exceptionOrNullimpl.getMessage(), (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
                    }
                    kotlinx.coroutines.x xVar = o.this.g;
                    int iM2 = m();
                    int iK = (iM2 * (k() + iM2)) % n();
                    this.j = 1;
                    if (xVar.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            o.b(o.this, this.m);
            o.n(o.this, true);
            return Unit.INSTANCE;
        }
    }

    static {
        c cVar = new c(null);
        if (((q() + p()) * q()) % l != r()) {
            int iQ = q();
            if ((iQ * (m + iQ)) % l != 0) {
                j = 66;
                k = q();
            }
            j = q();
            k = q();
        }
        i = cVar;
    }

    public o(C0155 apiCore, j dataManager, gq0.s fidoContext) {
        Intrinsics.checkNotNullParameter(apiCore, "apiCore");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(fidoContext, "fidoContext");
        this.a = apiCore;
        this.b = dataManager;
        this.c = fidoContext;
        this.e = InMobileFIDO.AuthenticationMode.CLOUD;
        this.f = kotlinx.coroutines.z.b(null, 1, null);
        this.g = kotlinx.coroutines.z.b(null, 1, null);
    }

    public static final /* synthetic */ void b(o oVar, InMobileFIDO.AuthenticationMode authenticationMode) {
        int i2 = j;
        if (((m + i2) * i2) % l != k) {
            j = q();
            k = q();
        }
        int i3 = j;
        if (((m + i3) * i3) % l != k) {
            j = 33;
            k = 10;
        }
        oVar.e = authenticationMode;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final p c() throws InMobileFailedException {
        int i2 = j;
        if (((m + i2) * i2) % l != r()) {
            j = q();
            k = q();
        }
        p pVar = this.h;
        if (pVar != null) {
            return pVar;
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("This InMobileFIDO instance is not bound to an active Activity lifecycle", (String) null, 2, (DefaultConstructorMarker) null);
        if (((q() + m) * q()) % l == k) {
            throw inMobileFailedException;
        }
        j = 58;
        k = 88;
        throw inMobileFailedException;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public static final /* synthetic */ p d(o oVar) throws InMobileFailedException {
        p pVarC = oVar.c();
        int i2 = j;
        if ((i2 * (p() + i2)) % l != 0) {
            j = q();
            k = q();
        }
        return pVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public final void e() throws InMobileFailedException {
        int i2 = j;
        int i3 = m;
        int i4 = l;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = k;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                j = 19;
                k = 11;
            }
            j = 86;
            k = q();
        }
        this.a.i();
    }

    public static final /* synthetic */ kotlinx.coroutines.x f(o oVar) {
        kotlinx.coroutines.x<AuthenticatorSiteConfig> xVar = oVar.f;
        int i2 = j;
        int i3 = m;
        if (((i2 + i3) * i2) % l != k) {
            if (((i3 + i2) * i2) % o() != k) {
                j = 40;
                k = q();
            }
            j = q();
            k = 27;
        }
        return xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(o this$0, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a event) {
        int i2 = j;
        if ((i2 * (m + i2)) % l != 0) {
            j = 48;
            k = q();
        }
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(e0Var, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (b.a[event.ordinal()] == 1) {
            this$0.h = null;
            int i3 = j;
            if ((i3 * (m + i3)) % l != 0) {
                j = 21;
                k = 66;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final void h() throws InMobileFailedException {
        if (this.d) {
            return;
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("InMobileFIDO.setup() was not called, or did not complete", (String) null, 2, (DefaultConstructorMarker) null);
        int i2 = j;
        if (((m + i2) * i2) % l == k) {
            throw inMobileFailedException;
        }
        j = q();
        k = q();
        int i3 = j;
        if ((i3 * (m + i3)) % l == 0) {
            throw inMobileFailedException;
        }
        j = 41;
        k = q();
        throw inMobileFailedException;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final void j(androidx.activity.s sVar, InMobileFIDO.Callback callback) throws InMobileFailedException {
        androidx.lifecycle.x xVarA = androidx.lifecycle.f0.a(sVar);
        if (!this.g.isCompleted()) {
            kotlinx.coroutines.k.d(xVarA, null, null, new a(sVar, null), 3, null);
        }
        androidx.lifecycle.u.b bVarB = sVar.getLifecycle().b();
        if (bVarB.isAtLeast(androidx.lifecycle.u.b.STARTED)) {
            throw new InMobileFailedException("Activity " + sVar + " is attempting to create an InMobileFIDO instance while current state is " + bVarB + ". Activities must call InMobileFIDO.create(...) before they are STARTED.", (String) null, 2, (DefaultConstructorMarker) null);
        }
        g.e activityResultRegistry = sVar.getActivityResultRegistry();
        kotlinx.coroutines.x<AFAServerApi> xVar = this.g;
        kotlinx.coroutines.x<AuthenticatorSiteConfig> xVar2 = this.f;
        j jVar = this.b;
        gq0.s sVar2 = this.c;
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry, "activityResultRegistry");
        p pVar = new p(sVar, jVar, sVar, activityResultRegistry, callback, xVar, xVar2, sVar2);
        int iP = (j + p()) * j;
        int i2 = l;
        if (iP % i2 != k) {
            j = 34;
            k = 11;
        }
        int i3 = j;
        if ((i3 * (m + i3)) % i2 != 0) {
            j = q();
            k = q();
        }
        this.h = pVar;
        sVar.getLifecycle().a(new androidx.lifecycle.b0() { // from class: gq0.p
            public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                rrdmyaixwdidvtq.o.g(this.a, e0Var, aVar);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public static final /* synthetic */ void k(o oVar, androidx.activity.s sVar, InMobileFIDO.Callback callback) throws InMobileFailedException {
        int i2 = j;
        int i3 = m;
        if (((p() + i2) * j) % l != k) {
            j = q();
            k = 5;
        }
        if (((i2 + i3) * j) % l != k) {
            j = 10;
            k = q();
        }
        oVar.j(sVar, callback);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final void l() throws InMobileFailedException {
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            InMobileFailedException inMobileFailedException = new InMobileFailedException("This method cannot be called from the main Thread", (String) null, 2, (DefaultConstructorMarker) null);
            int i2 = j;
            if (((m + i2) * i2) % l != k) {
                j = q();
                k = q();
            }
            int i3 = j;
            if (((m + i3) * i3) % l == k) {
                throw inMobileFailedException;
            }
            j = 11;
            k = 93;
            throw inMobileFailedException;
        }
    }

    public static final /* synthetic */ void n(o oVar, boolean z) {
        int i2 = j;
        int i3 = m;
        int i4 = (i2 + i3) * i2;
        int i5 = l;
        if (i4 % i5 != k) {
            j = 17;
            k = 75;
        }
        int i6 = j;
        if ((i6 * (i3 + i6)) % i5 != 0) {
            j = 94;
            k = q();
        }
        oVar.d = z;
    }

    public static int o() {
        return 2;
    }

    public static int p() {
        return 1;
    }

    public static int q() {
        return 84;
    }

    public static int r() {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public void setup(InMobileFIDO.AuthenticationMode authenticationMode) throws InterruptedException, InMobileFailedException {
        Intrinsics.checkNotNullParameter(authenticationMode, "authenticationMode");
        l();
        if (this.d) {
            return;
        }
        if (((q() + m) * q()) % o() != k) {
            j = q();
            k = q();
        }
        kotlinx.coroutines.i.e(g1.b(), new d(authenticationMode, null));
        if (((j + p()) * j) % l != k) {
            j = 84;
            k = 22;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public void startAuthentication(byte[] userAccountId) throws InMobileFailedException {
        int i2 = j;
        if ((i2 * (m + i2)) % l != 0) {
            if (((q() + m) * q()) % l != k) {
                j = q();
                k = 85;
            }
            j = q();
            k = 12;
        }
        h();
        c().q(userAccountId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public void startRegistration(byte[] userAccountId, String username, String displayName) throws InMobileFailedException {
        int i2 = j;
        int iP = i2 * (p() + i2);
        int i3 = l;
        if (iP % i3 != 0) {
            j = 25;
            k = 23;
            if (((m + 25) * 25) % i3 != r()) {
                j = q();
                k = 62;
            }
        }
        Intrinsics.checkNotNullParameter(userAccountId, "userAccountId");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        h();
        c().x(userAccountId, username, displayName, this.e);
    }
}
