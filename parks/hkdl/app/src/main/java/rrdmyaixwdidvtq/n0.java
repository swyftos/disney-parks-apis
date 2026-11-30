package rrdmyaixwdidvtq;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.inmobile.InMobileFailedException;
import com.inmobile.MMEControllerSuspendable;
import com.inmobile.MMENetworking;
import com.inmobile.MMESuspendable;
import com.inmobile.MMEWrapperSuspendable;
import gq0.n1;
import gq0.p1;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001dB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00101\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u00106\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010;\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010@\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010E\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010J\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\"\u0010Q\u001a\u0010\u0012\f\u0012\n P*\u0004\u0018\u00010O0O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0017\u0010T\u001a\u00020S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0014\u0010X\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0017\u0010[\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010`\u001a\u00020_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006e"}, d2 = {"Lcom/inmobile/sse/core/MMECore;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "initProviders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/api/ApiCore;", "api", "Lcom/inmobile/sse/core/api/ApiCore;", "getApi", "()Lcom/inmobile/sse/core/api/ApiCore;", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "Lcom/inmobile/sse/core/crypto/ICrypto;", "crypto", "Lcom/inmobile/sse/core/crypto/ICrypto;", "getCrypto", "()Lcom/inmobile/sse/core/crypto/ICrypto;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "getDataManager", "()Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/sse/core/api/EntitlementsService;", "entitlements", "Lcom/inmobile/sse/core/api/EntitlementsService;", "Lcom/inmobile/sse/core/MigrationManager;", "migrationManager", "Lcom/inmobile/sse/core/MigrationManager;", "Lcom/inmobile/sse/MMECommon;", "mmeCommon", "Lcom/inmobile/sse/MMECommon;", "getMmeCommon", "()Lcom/inmobile/sse/MMECommon;", "Lcom/inmobile/MMEControllerSuspendable;", "mmeControllerSuspendable", "Lcom/inmobile/MMEControllerSuspendable;", "getMmeControllerSuspendable", "()Lcom/inmobile/MMEControllerSuspendable;", "Lcom/inmobile/MMENetworking;", "mmeNetworking", "Lcom/inmobile/MMENetworking;", "getMmeNetworking", "()Lcom/inmobile/MMENetworking;", "Lcom/inmobile/MMESuspendable;", "mmeSuspendable", "Lcom/inmobile/MMESuspendable;", "getMmeSuspendable", "()Lcom/inmobile/MMESuspendable;", "Lcom/inmobile/sse/MMEWrapperCommon;", "mmeWrapperCommon", "Lcom/inmobile/sse/MMEWrapperCommon;", "getMmeWrapperCommon", "()Lcom/inmobile/sse/MMEWrapperCommon;", "Lcom/inmobile/MMEWrapperSuspendable;", "mmeWrapperSuspendable", "Lcom/inmobile/MMEWrapperSuspendable;", "getMmeWrapperSuspendable", "()Lcom/inmobile/MMEWrapperSuspendable;", "Lcom/inmobile/sse/networking/NetworkRequestService;", "network", "Lcom/inmobile/sse/networking/NetworkRequestService;", "getNetwork", "()Lcom/inmobile/sse/networking/NetworkRequestService;", "Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "opaqueObjectCore", "Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "getOpaqueObjectCore", "()Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "secureStores", "Ljava/util/List;", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializer", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "getSerializer", "()Lcom/inmobile/sse/serialization/JsonSerializationService;", "sharedPrefs", "Landroid/content/SharedPreferences;", "Lcom/inmobile/sse/core/InMobileStateManager;", "stateManager", "Lcom/inmobile/sse/core/InMobileStateManager;", "getStateManager", "()Lcom/inmobile/sse/core/InMobileStateManager;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "getStorage", "()Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMMECore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECore.kt\ncom/inmobile/sse/core/MMECore\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,176:1\n11335#2:177\n11670#2,3:178\n49#3,4:181\n*S KotlinDebug\n*F\n+ 1 MMECore.kt\ncom/inmobile/sse/core/MMECore\n*L\n90#1:177\n90#1:178,3\n99#1:181,4\n*E\n"})
public final class n0 {
    public static int A = 1;
    public static int B = 2;
    public static final d u;
    private static Application v = null;
    private static final Lazy<n0> w;
    private static final Set<Object> x;
    public static int y = 19;
    public static int z;
    private final Context a;
    private final List<SharedPreferences> b;
    private final SharedPreferences c;
    private final kotlinx.coroutines.p0 d;
    private final j e;
    private final n1 f;
    private final p1 g;
    private final gq0.i0 h;
    private final gq0.h0 i;
    private final C0145 j;
    private final m0 k;
    private final j0 l;
    private final C0140 m;
    private final C0155 n;
    private final MMENetworking o;
    private final MMESuspendable p;
    private final C0109 q;
    private final MMEControllerSuspendable r;
    private final gq0.r0 s;
    private final MMEWrapperSuspendable t;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.MMECore$1", f = "MMECore.kt", i = {}, l = {167, 168}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 42;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            a aVar = (a) create(p0Var, continuation);
            Unit unit = Unit.INSTANCE;
            int iL = ((l() + m()) * l()) % k();
            n();
            Object objInvokeSuspend = aVar.invokeSuspend(unit);
            if (((l() + m()) * l()) % k() != n()) {
                int iL2 = l();
                int iM = (iL2 * (m() + iL2)) % k();
            }
            return objInvokeSuspend;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = n0.this.new a(continuation);
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            if (((l() + m()) * l()) % k() != n() && ((l() + m()) * l()) % k() != n()) {
                int iL = ((l() + m()) * l()) % k();
                n();
            }
            return a(p0Var, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            n0 n0Var = n0.this;
            this.j = 1;
            if (n0.c(n0Var, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            gq0.v vVar = gq0.v.a;
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            int iL2 = ((l() + m()) * l()) % k();
            n();
            n0 n0Var2 = n0.this;
            this.j = 2;
            if (vVar.a(n0Var2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"rrdmyaixwdidvtq/n0$b", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 MMECore.kt\ncom/inmobile/sse/core/MMECore\n*L\n1#1,110:1\n100#2,2:111\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements kotlinx.coroutines.m0 {
        public static int a = 19;
        public static int b = 1;
        public static int c = 2;

        public b(kotlinx.coroutines.m0.Companion companion) {
            super(companion);
        }

        public static int O() {
            return 11;
        }

        @Override // kotlinx.coroutines.m0
        public void handleException(CoroutineContext context, Throwable exception) {
            int i = a;
            int i2 = b;
            int i3 = i * (i + i2);
            int i4 = c;
            if (i3 % i4 != 0) {
                a = 94;
                if ((94 * (i2 + 94)) % i4 != 0) {
                    a = O();
                    b = 10;
                }
                int iO = O();
                b = iO;
                int i5 = a;
                if ((i5 * (iO + i5)) % c != 0) {
                    a = 26;
                    b = 19;
                }
            }
            w0.f(s0.a, exception, e.a);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/MMECore;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<n0> {
        public static final c a = new c();

        static {
            int iC = ((c() + b()) * c()) % e();
            d();
        }

        public c() {
            super(0);
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 90;
        }

        public static int d() {
            return 0;
        }

        public static int e() {
            return 2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final n0 a() throws InMobileFailedException {
            Application applicationE;
            synchronized (n0.u) {
                applicationE = n0.e();
            }
            if (applicationE == null) {
                throw new InMobileFailedException("SDK_NOT_INITIALIZED", "initializeCore() was not called");
            }
            Context applicationContext = applicationE.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
            return new n0(applicationContext, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ n0 invoke() {
            int iC = c();
            int iB = (iC * (b() + iC)) % e();
            if (((c() + b()) * c()) % e() != d()) {
                int iC2 = ((c() + b()) * c()) % e();
                d();
            }
            return a();
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\f\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u000b\u0018\u0001*\u00020\nH\u0086\b¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001a\u001a\u00020\u00068@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/inmobile/sse/core/MMECore$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/inmobile/sse/core/MMECore;", "initializeCore$sse_stNormalRelease", "(Landroid/content/Context;)Lcom/inmobile/sse/core/MMECore;", "initializeCore", "Lcom/inmobile/sse/core/InMobileService;", "T", "locateService", "()Lcom/inmobile/sse/core/InMobileService;", "", "services", "", "registerServices", "(Ljava/util/List;)V", "Landroid/app/Application;", "application", "Landroid/app/Application;", "instance$delegate", "Lkotlin/Lazy;", "getInstance$sse_stNormalRelease", "()Lcom/inmobile/sse/core/MMECore;", "instance", "", "optionalServices", "Ljava/util/Set;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMMECore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n800#2,11:177\n*S KotlinDebug\n*F\n+ 1 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n*L\n77#1:177,11\n*E\n"})
    public static final class d {
        public static int a = 47;
        public static int b = 2;
        public static int c = 1;
        public static int d;

        private d() {
        }

        public static int d() {
            return 2;
        }

        public static int e() {
            return 1;
        }

        public static int f() {
            return 0;
        }

        public static int g() {
            return 57;
        }

        public final n0 a() {
            int i = a;
            if ((i * (e() + i)) % b != 0) {
                a = g();
                b = g();
                int i2 = a;
                if (((c + i2) * i2) % d() != d) {
                    a = 7;
                    d = g();
                }
            }
            Lazy lazyA = n0.a();
            int iG = g();
            if ((iG * (c + iG)) % b != 0) {
                a = 7;
                c = g();
            }
            return (n0) lazyA.getValue();
        }

        public final n0 b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            if (n0.e() == null) {
                synchronized (this) {
                    try {
                        if (n0.e() == null) {
                            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                            n0.f((Application) applicationContext);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return a();
        }

        public final void c(List<? extends gq0.q0> services) {
            Intrinsics.checkNotNullParameter(services, "services");
            int iE = a + e();
            int i = a;
            if ((iE * i) % b != d) {
                if ((i * (e() + i)) % b != 0) {
                    a = 60;
                    d = 21;
                }
                if (((a + e()) * a) % b != f()) {
                    a = 73;
                    d = 86;
                }
                a = g();
                d = 1;
            }
            n0.h().addAll(services);
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class e extends Lambda implements Function0<String> {
        public static final e a;

        static {
            e eVar = new e();
            int iC = ((c() + d()) * c()) % b();
            int iC2 = ((c() + d()) * c()) % b();
            e();
            e();
            int iC3 = ((c() + d()) * c()) % b();
            e();
            a = eVar;
        }

        public e() {
            super(0);
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 83;
        }

        public static int d() {
            return 1;
        }

        public static int e() {
            return 0;
        }

        public final String a() {
            int iC = c();
            int iD = d();
            int iC2 = c();
            int iD2 = (iC2 * (d() + iC2)) % b();
            if ((iC * (iD + iC)) % b() != 0) {
                int iC3 = ((c() + d()) * c()) % b();
                e();
            }
            return "An InMobile coroutine suffered an unhandled exception";
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            int iC = ((c() + d()) * c()) % b();
            e();
            int iC2 = c();
            int iD = (iC2 * (d() + iC2)) % b();
            int iC3 = c();
            int iD2 = (iC3 * (d() + iC3)) % b();
            return a();
        }
    }

    static {
        d dVar = new d(null);
        int iV = y + v();
        int i = y;
        if ((iV * i) % B != z) {
            int iV2 = (i + v()) * y;
            int i2 = B;
            if (iV2 % i2 != z) {
                y = 24;
                z = 23;
            }
            int i3 = y;
            if (((A + i3) * i3) % i2 != u()) {
                y = 17;
                z = s();
            }
            y = 31;
            z = s();
        }
        u = dVar;
        w = LazyKt.lazy(c.a);
        x = new LinkedHashSet();
    }

    private n0(Context context) {
        this.a = context;
        gq0.d0[] d0VarArrValues = gq0.d0.values();
        ArrayList arrayList = new ArrayList(d0VarArrValues.length);
        for (gq0.d0 d0Var : d0VarArrValues) {
            arrayList.add(this.a.getSharedPreferences(d0Var.m7046704670467(), 0));
        }
        this.b = arrayList;
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("1b765411-49d1-413b-b667-2950763a671a", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "appContext.getSharedPref…ontext.MODE_PRIVATE\n    )");
        this.c = sharedPreferences;
        kotlinx.coroutines.p0 p0VarA = kotlinx.coroutines.q0.a(g1.b().plus(b3.b(null, 1, null)).plus(new b(kotlinx.coroutines.m0.INSTANCE)));
        this.d = p0VarA;
        j jVar = new j();
        this.e = jVar;
        n1 n1Var = new n1(p0VarA);
        this.f = n1Var;
        p1 p1Var = new p1();
        this.g = p1Var;
        gq0.n0 n0Var = new gq0.n0();
        this.h = n0Var;
        gq0.h0 h0Var = new gq0.h0(p0VarA, n0Var, sharedPreferences, arrayList);
        this.i = h0Var;
        C0145 c0145 = new C0145(h0Var, p1Var);
        this.j = c0145;
        m0 m0Var = new m0(h0Var, p1Var);
        this.k = m0Var;
        j0 j0Var = new j0(p0VarA, h0Var, n0Var, m0Var);
        this.l = j0Var;
        C0140 c0140 = new C0140(this.a, n0Var, p1Var, h0Var, jVar, c0145, j0Var);
        this.m = c0140;
        C0155 c0155 = new C0155(c0140, p1Var, h0Var, jVar, c0145, j0Var);
        this.n = c0155;
        this.o = new gq0.u0(p0VarA, n1Var);
        this.p = new o0(c0155, new gq0.s0(n1Var));
        C0109 c0109 = new C0109(n1Var, c0155, p1Var, h0Var);
        this.q = c0109;
        this.r = new gq0.v0(c0155, c0109);
        gq0.r0 r0Var = new gq0.r0(this.a, c0109);
        this.s = r0Var;
        this.t = new gq0.p0(r0Var);
        q0.a.d(p0VarA, h0Var);
        kotlinx.coroutines.k.d(p0VarA, null, null, new a(null), 3, null);
    }

    public static final /* synthetic */ Lazy a() {
        Lazy<n0> lazy = w;
        int i = y;
        if (((A + i) * i) % B != z) {
            int iS = s();
            y = iS;
            z = 50;
            if (((A + iS) * iS) % B != 50) {
                y = s();
                z = 46;
            }
        }
        return lazy;
    }

    public static final /* synthetic */ Object c(n0 n0Var, Continuation continuation) {
        int iS = (s() + A) * s();
        int i = B;
        int i2 = iS % i;
        int i3 = z;
        if (i2 != i3) {
            int i4 = y;
            if (((A + i4) * i4) % i != i3) {
                y = s();
                z = s();
            }
            y = 28;
            z = s();
        }
        Object objK = n0Var.k(continuation);
        int i5 = y;
        if (((A + i5) * i5) % B != z) {
            y = 63;
            z = s();
        }
        return objK;
    }

    public static final /* synthetic */ Application e() {
        Application application = v;
        if (((s() + A) * s()) % B != z) {
            y = 14;
            int iS = s();
            int i = y;
            if (((A + i) * i) % B != z) {
                y = 92;
                z = s();
            }
            z = iS;
            if (((y + v()) * y) % B != z) {
                y = s();
                z = 53;
            }
        }
        return application;
    }

    public static final /* synthetic */ void f(Application application) {
        int i = 5;
        while (true) {
            if (((s() + v()) * s()) % B != z) {
                y = 8;
                z = 4;
            }
            try {
                i /= 0;
            } catch (Exception unused) {
                y = s();
                v = application;
                return;
            }
        }
    }

    public static final /* synthetic */ Set h() {
        int i = y;
        if ((i * (A + i)) % B != 0) {
            y = s();
            z = s();
            int i2 = y;
            if ((i2 * (A + i2)) % B != 0) {
                y = 18;
                z = s();
            }
        }
        return x;
    }

    private final Object k(Continuation<? super Unit> continuation) {
        int i = y;
        if (((A + i) * i) % B != z) {
            y = 45;
            z = s();
        }
        this.e.e(gq0.a0.a.a(this));
        if (((y + v()) * y) % B != z) {
            y = s();
            z = 12;
        }
        return Unit.INSTANCE;
    }

    public static int s() {
        return 47;
    }

    public static int t() {
        return 2;
    }

    public static int u() {
        return 0;
    }

    public static int v() {
        return 1;
    }

    public final C0155 b() {
        int i = y;
        if ((i * (v() + i)) % B != 0) {
            y = s();
            z = 34;
        }
        if (((y + v()) * y) % B != z) {
            y = s();
            int iS = s();
            if ((iS * (v() + iS)) % B != 0) {
                y = s();
                z = 95;
            }
            z = 27;
        }
        return this.n;
    }

    public final j d() {
        j jVar = this.e;
        int iV = y + v();
        int i = y;
        if (((A + i) * i) % B != z) {
            y = 92;
            z = s();
        }
        int i2 = iV * i;
        int i3 = B;
        if (i2 % i3 != z) {
            y = 7;
            z = 44;
            if (((A + 7) * 7) % i3 != 44) {
                y = 84;
                z = s();
            }
        }
        return jVar;
    }

    public final Context g() {
        int i = y;
        if ((i * (v() + i)) % t() != 0) {
            y = 63;
            z = 52;
        }
        Context context = this.a;
        int i2 = y;
        if (((A + i2) * i2) % B != z) {
            if (((i2 + v()) * y) % B != z) {
                y = 31;
                z = 51;
            }
            y = s();
            z = 56;
        }
        return context;
    }

    public final j0 i() {
        j0 j0Var = this.l;
        int i = y;
        int i2 = i * (A + i);
        int iT = t();
        int iS = s();
        if ((iS * (v() + iS)) % B != 0) {
            y = s();
            z = 69;
        }
        if (i2 % iT != 0) {
            int iS2 = s();
            int i3 = y;
            if ((i3 * (A + i3)) % B != 0) {
                y = 93;
                z = 34;
            }
            y = iS2;
            z = s();
        }
        return j0Var;
    }

    public final MMENetworking j() {
        MMENetworking mMENetworking = this.o;
        int i = y;
        if (((A + i) * i) % B != z) {
            int iS = s();
            y = iS;
            z = 46;
            if ((iS * (A + iS)) % B != 0) {
                y = 32;
                z = s();
            }
        }
        return mMENetworking;
    }

    public final gq0.r0 l() {
        int i = y;
        int iT = ((A + i) * i) % t();
        int i2 = y;
        if (((A + i2) * i2) % B != z) {
            y = s();
            z = s();
        }
        if (iT != z) {
            y = s();
            z = 70;
        }
        return this.s;
    }

    public final C0109 m() {
        int i = y;
        if ((i * (A + i)) % B != 0) {
            y = s();
            z = 78;
        }
        return this.q;
    }

    public final MMEWrapperSuspendable n() {
        int i = y;
        if (((A + i) * i) % B != u()) {
            y = 16;
            z = 55;
        }
        return this.t;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final p1 getG() {
        return this.g;
    }

    public final MMEControllerSuspendable p() {
        int i = y;
        if (((A + i) * i) % B != u()) {
            y = 88;
            z = 26;
        }
        if (((s() + v()) * s()) % B != z) {
            if (((s() + A) * s()) % B != u()) {
                y = s();
                z = 49;
            }
            y = s();
            z = s();
        }
        return this.r;
    }

    public final gq0.h0 q() {
        gq0.h0 h0Var = this.i;
        int i = y;
        int i2 = A;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % B != z) {
            y = 44;
            z = s();
        }
        if (i3 % t() != z) {
            int i4 = y;
            if ((i4 * (A + i4)) % B != 0) {
                y = s();
                z = 2;
            }
            y = s();
            z = 1;
        }
        return h0Var;
    }

    public final MMESuspendable r() {
        int i = y;
        if ((i * (A + i)) % B != 0) {
            y = s();
            z = 32;
        }
        MMESuspendable mMESuspendable = this.p;
        int i2 = y;
        if ((i2 * (A + i2)) % B != 0) {
            y = s();
            z = s();
        }
        int iS = s();
        if ((iS * (A + iS)) % B != 0) {
            y = s();
            z = 46;
        }
        return mMESuspendable;
    }

    public /* synthetic */ n0(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }
}
