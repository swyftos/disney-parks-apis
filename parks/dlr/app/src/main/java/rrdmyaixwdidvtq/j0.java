package rrdmyaixwdidvtq;

import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.inmobile.InMobileFailedException;
import com.inmobile.sse.models.ServerKeys;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
import jq0.i1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u00011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011JE\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, d2 = {"Lcom/inmobile/sse/core/InMobileStateManager;", "", "Lkotlinx/coroutines/p0;", "scope", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/core/crypto/ICrypto;", "crypto", "Lcom/inmobile/sse/core/MigrationManager;", "migrationManager", "<init>", "(Lkotlinx/coroutines/p0;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/core/crypto/ICrypto;Lcom/inmobile/sse/core/MigrationManager;)V", "", "destroyLocalState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/InitParams;", "getInitParams", "()Lcom/inmobile/sse/core/InitParams;", "", "accountGuid", "Lcom/inmobile/sse/models/ServerKeys;", "serverKeys", "applicationId", "advertisingId", "", "launchRsaKeyGeneration", "initialize", "(Ljava/lang/String;Lcom/inmobile/sse/models/ServerKeys;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isInitializationComplete", "()Z", "isRegistered", "notifyRegistrationResponseReceived", "()V", "notifyServerInstructionSetReceived", "keys", "validateKeys", "(Lcom/inmobile/sse/models/ServerKeys;)V", "Lcom/inmobile/sse/core/crypto/ICrypto;", "Lcom/inmobile/sse/core/storage/StorageContainer;", "greyBox", "Lcom/inmobile/sse/core/storage/StorageContainer;", "initComplete", "Z", "Lgn0/a;", "initializationMutex", "Lgn0/a;", "Lcom/inmobile/sse/core/MigrationManager;", "Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInMobileStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n107#2,10:197\n107#2,10:208\n1#3:207\n*S KotlinDebug\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager\n*L\n71#1:197,10\n157#1:208,10\n*E\n"})
public final class j0 {

    @NotNull
    public static final e h;
    public static int i = 44;
    public static int j = 0;
    public static int k = 1;
    public static int l = 2;

    @NotNull
    private final kotlinx.coroutines.p0 a;

    @NotNull
    private final jq0.h0 b;

    @NotNull
    private final jq0.i0 c;

    @NotNull
    private final m0 d;

    @NotNull
    private final gn0.a e;
    private boolean f;

    @NotNull
    private final jq0.j0 g;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager$initialize$2$1", f = "InMobileStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 48;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object c(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            int iM = m();
            int iM2 = m();
            int iK = (iM2 * (k() + iM2)) % n();
            int iK2 = ((iM + k()) * m()) % n();
            int iM3 = m();
            int iK3 = (iM3 * (k() + iM3)) % n();
            l();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iM = ((m() + k()) * m()) % n();
            l();
            a aVar = j0.this.new a(continuation);
            int iM2 = m();
            int iK = k();
            int iM3 = m();
            int iK2 = (iM3 * (k() + iM3)) % n();
            int iM4 = ((iM2 + iK) * m()) % n();
            l();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) obj;
            if (((m() + k()) * m()) % n() != l()) {
                int iM = m();
                int iK = (iM * (k() + iM)) % n();
            }
            Object objC = c(p0Var, (Continuation) obj2);
            int iM2 = ((m() + k()) * m()) % n();
            l();
            return objC;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            j0.d(j0.this).j();
            Unit unit = Unit.INSTANCE;
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            int iM2 = m();
            if ((iM2 * (k() + iM2)) % n() != 0) {
                int iM3 = ((m() + k()) * m()) % n();
                l();
            }
            return unit;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager", f = "InMobileStateManager.kt", i = {0, 0, 1, 1}, l = {OppErrorCodes.CART_VAL_ERR_FULFILLMENT_TIME, 159}, m = "destroyLocalState", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class b extends ContinuationImpl {
        public Object o;
        public Object p;
        public /* synthetic */ Object q;
        public int s;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public static int k() {
            return 16;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            this.s |= Integer.MIN_VALUE;
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return j0.this.g(this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager", f = "InMobileStateManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {OppErrorCodes.CART_VAL_ERR_FULFILLMENT_TIME, 76}, m = "initialize", n = {"this", "accountGuid", "serverKeys", "applicationId", "advertisingId", "$this$withLock_u24default$iv", "launchRsaKeyGeneration", "this", "accountGuid", "serverKeys", "applicationId", "advertisingId", "$this$withLock_u24default$iv", "launchRsaKeyGeneration"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"})
    public static final class c extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public Object s;
        public Object t;
        public boolean u;
        public /* synthetic */ Object v;
        public int x;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public static int k() {
            return 12;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            this.v = obj;
            this.x |= Integer.MIN_VALUE;
            int iK2 = k();
            if ((iK2 * (m() + iK2)) % l() != 0) {
                int iK3 = k();
                int iM2 = (iK3 * (m() + iK3)) % l();
            }
            return j0.this.e(null, null, null, null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager$initialize$2$2", f = "InMobileStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nInMobileStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager$initialize$2$2\n+ 2 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n77#2:197\n800#3,11:198\n*S KotlinDebug\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager$initialize$2$2\n*L\n89#1:197\n89#1:198,11\n*E\n"})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 92;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object c(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(continuation);
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            if (((m() + k()) * m()) % n() != l()) {
                int iM2 = ((m() + k()) * m()) % n();
                l();
            }
            return dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            return c((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            n0.d dVar = n0.u;
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            Set setH = n0.h();
            ArrayList arrayList = new ArrayList();
            int iM2 = m();
            if ((iM2 * (k() + iM2)) % n() != 0) {
                int iM3 = m();
                int iK2 = (iM3 * (k() + iM3)) % n();
            }
            for (Object obj2 : setH) {
                if (obj2 instanceof jq0.o0) {
                    arrayList.add(obj2);
                }
            }
            jq0.o0 o0Var = (jq0.o0) ((jq0.q0) CollectionsKt.firstOrNull(arrayList));
            if (o0Var != null) {
                o0Var.b();
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/core/InMobileStateManager$Companion;", "", "<init>", "()V", "", "greyBoxKeyInitParams", "Ljava/lang/String;", "greyBoxKeyInstructionSetReceived", "greyBoxKeyRegisteredState", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e {
        private e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        e eVar = new e(null);
        int i2 = i;
        int i3 = k;
        int i4 = i2 * (i2 + i3);
        int i5 = l;
        if (i4 % i5 != 0) {
            i = 2;
            j = 2;
        }
        h = eVar;
        int i6 = i;
        if ((i6 * (i3 + i6)) % i5 != 0) {
            int iK = k();
            i = iK;
            j = 71;
            if (((k + iK) * iK) % l != 71) {
                i = k();
                j = k();
            }
        }
    }

    public j0(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull jq0.h0 h0Var, @NotNull jq0.i0 i0Var, @NotNull m0 m0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        Intrinsics.checkNotNullParameter(i0Var, "crypto");
        Intrinsics.checkNotNullParameter(m0Var, "migrationManager");
        this.a = p0Var;
        this.b = h0Var;
        this.c = i0Var;
        this.d = m0Var;
        this.e = gn0.g.b(false, 1, (Object) null);
        this.g = jq0.e0.f(h0Var);
    }

    public static final /* synthetic */ jq0.i0 d(j0 j0Var) {
        int i2 = i;
        int i3 = k;
        int i4 = (i2 + i3) * i2;
        int i5 = l;
        if (i4 % i5 != j) {
            i = 92;
            j = 49;
        }
        int i6 = i;
        if (((i3 + i6) * i6) % i5 != j) {
            i = k();
            j = 44;
        }
        return j0Var.c;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final void f(ServerKeys serverKeys) throws InMobileFailedException {
        byte[] bArrI = i1.i("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAtWAU5R4madXmWy+9j0oUvJU6g0+2e3YZHAFOoYwj55g0j9f2FIbgdKWzSu/6re7NodctM+uuDV2WPp1s9t1Z+eJnvxU6Xv0mkM4wHbD78aqw+HHPQrw2JSbbQZcUzUgjwrBgca2cyEWnxuXeGt3SJDJJGvt6t5xWYApZLxH7x+Wf51LWHSaDME1I/aMKD+UbweN/ZH8QlO1dfXDaCzfB1ZPegpoIXV1NkrYBrA5tWsqVwaI725RMo7Lxy8Fb9T7nn8Hx76/SwysNVfMIQkDcBywWPPMfetuPZCeLiVgCClrpfyzz80cHVlK4UO+XPLmYgiTiRdoAPg2qj0IPKNvqrQIDAQAB");
        byte[] bArrI2 = i1.i(serverKeys.getSignature());
        String str = serverKeys.getSigningPubKey() + serverKeys.getEncryptionPubKey() + "\n";
        int i2 = i;
        if (((k + i2) * i2) % l != j) {
            i = 95;
            j = k();
        }
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        boolean zM = this.c.m(bArrI, bytes, bArrI2);
        if (!zM) {
            byte[] bytes2 = (serverKeys.getSigningPubKey() + serverKeys.getEncryptionPubKey()).getBytes(charset);
            int i3 = i;
            if ((i3 * (k + i3)) % l != 0) {
                i = k();
                j = k();
            }
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            jq0.i0 i0Var = this.c;
            int i4 = i;
            if ((i4 * (k + i4)) % l != 0) {
                i = 23;
                j = 32;
            }
            zM = i0Var.e(bArrI, bytes2, bArrI2);
        }
        if (!zM) {
            throw new InMobileFailedException("INTERNAL_ERROR", "Failed to verify the server keys");
        }
    }

    public static /* synthetic */ Object j(j0 j0Var, String str, ServerKeys serverKeys, String str2, String str3, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        int i3 = i;
        int i4 = (k + i3) * i3;
        int i5 = l;
        if ((i3 * (m() + i3)) % l != 0) {
            i = k();
            j = k();
        }
        if (i4 % i5 != 0) {
            i = 71;
            j = k();
        }
        if ((i2 & 16) != 0) {
            z = true;
        }
        int i6 = i;
        if (((k + i6) * i6) % l != j) {
            i = k();
            j = k();
        }
        return j0Var.e(str, serverKeys, str2, str3, z, continuation);
    }

    public static int k() {
        return 91;
    }

    public static int l() {
        return 2;
    }

    public static int m() {
        return 1;
    }

    public static int n() {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    @NotNull
    public final l0 a() throws InMobileFailedException {
        if (!this.f) {
            throw new InMobileFailedException("SDK_NOT_INITIALIZED", "The device is not initialized");
        }
        l0 l0Var = (l0) jq0.e0.g(this.g, "s_initParams", l0.f.a());
        if (l0Var != null) {
            return l0Var;
        }
        int i2 = i;
        int i3 = k;
        int i4 = l;
        int i5 = ((i2 + i3) * i2) % i4;
        if (((i3 + i2) * i2) % i4 != j) {
            i = k();
            j = 1;
        }
        if (i5 != j) {
            i = k();
            j = k();
            int i6 = i;
            if (((k + i6) * i6) % l() != n()) {
                i = 11;
                j = 48;
            }
        }
        throw new InMobileFailedException("SDK_NOT_INITIALIZED", "The device is not initialized");
    }

    public final boolean b() {
        Object obj;
        Boolean boolB = this.g.b("b_registeredState");
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(boolB, bool);
        int i2 = i;
        if (((k + i2) * i2) % l != j) {
            i = 68;
            j = k();
        }
        boolean zAreEqual2 = Intrinsics.areEqual(this.g.b("b_instructionSetReceived"), bool);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(this.c.k());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        boolean z = Result.isSuccess-impl(obj);
        if (zAreEqual) {
            int i3 = i;
            if ((i3 * (k + i3)) % l != 0) {
                i = 7;
                j = 6;
            }
            if (zAreEqual2 && z) {
                return true;
            }
        }
        return false;
    }

    public final void c() {
        jq0.j0 j0Var = this.g;
        int i2 = i;
        int i3 = k;
        int i4 = l;
        if (((i2 + i3) * i2) % i4 != j) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                i = 66;
                j = k();
            }
            i = 68;
            j = 1;
        }
        j0Var.h("b_instructionSetReceived", true);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00fc A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:16:0x0064, B:35:0x00f5, B:37:0x00fc, B:38:0x0116, B:43:0x0142, B:48:0x018f, B:52:0x01b3, B:53:0x01c0), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    /* JADX WARN: Code duplicated, block: B:45:0x017a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0185  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object e(@NotNull String str, @NotNull ServerKeys serverKeys, @Nullable String str2, @Nullable String str3, boolean z, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        c cVar;
        gn0.a aVar;
        ServerKeys serverKeys2;
        String str4;
        String str5;
        j0 j0Var;
        boolean z2;
        String str6;
        gn0.a aVar2;
        String str7;
        String str8;
        String str9;
        j0 j0Var2;
        int i2;
        l0 l0Var;
        jq0.j0 j0Var3;
        l0.a aVar3;
        int i3;
        int i4;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i5 = cVar.x;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cVar.x = i5 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.v;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = cVar.x;
        try {
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar = this.e;
                cVar.o = this;
                cVar.p = str;
                serverKeys2 = serverKeys;
                cVar.q = serverKeys2;
                str4 = str2;
                cVar.r = str4;
                str5 = str3;
                cVar.s = str5;
                cVar.t = aVar;
                cVar.u = z;
                cVar.x = 1;
                if (aVar.q((Object) null, cVar) != coroutine_suspended) {
                    j0Var = this;
                    z2 = z;
                    str6 = str;
                }
                return coroutine_suspended;
            }
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((i + m()) * i) % l != j) {
                    i = 46;
                    j = k();
                }
                z2 = cVar.u;
                aVar2 = (gn0.a) cVar.t;
                str8 = (String) cVar.s;
                str7 = (String) cVar.r;
                serverKeys2 = (ServerKeys) cVar.q;
                str9 = (String) cVar.p;
                j0Var2 = (j0) cVar.o;
                try {
                    ResultKt.throwOnFailure(obj);
                    j0Var2.d.a();
                    if (z2) {
                        kotlinx.coroutines.i.d(j0Var2.a, (CoroutineContext) null, (kotlinx.coroutines.r0) null, j0Var2.new a(null), 3, (Object) null);
                    }
                    kotlinx.coroutines.p0 p0Var = j0Var2.a;
                    d dVar = new d(null);
                    i2 = i;
                    if (((k + i2) * i2) % l != j) {
                        i = 26;
                        j = 72;
                    }
                    kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, dVar, 3, (Object) null);
                    String str10 = str9;
                    l0Var = new l0(str10, i1.i(serverKeys2.getEncryptionPubKey()), i1.i(serverKeys2.getSigningPubKey()), str7, str8);
                    j0Var3 = j0Var2.g;
                    aVar3 = l0.f;
                    if (!Intrinsics.areEqual(l0Var, jq0.e0.g(j0Var3, "s_initParams", aVar3.a()))) {
                        i3 = i;
                        if ((i3 * (k + i3)) % l != 0) {
                            i = 81;
                            j = k();
                        }
                        jq0.e0.e(j0Var2.g, "s_initParams", l0Var, aVar3.a());
                        jq0.j0 j0Var4 = j0Var2.g;
                        i4 = i;
                        if (((k + i4) * i4) % l != j) {
                            i = k();
                            j = k();
                        }
                        j0Var4.h("b_instructionSetReceived", false);
                        j0Var2.g.h("b_registeredState", false);
                    }
                    j0Var2.f = true;
                    Unit unit = Unit.INSTANCE;
                    aVar2.u((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    aVar2.u((Object) null);
                    throw th;
                }
            }
            z2 = cVar.u;
            gn0.a aVar4 = (gn0.a) cVar.t;
            String str11 = (String) cVar.s;
            str4 = (String) cVar.r;
            ServerKeys serverKeys3 = (ServerKeys) cVar.q;
            str6 = (String) cVar.p;
            j0Var = (j0) cVar.o;
            ResultKt.throwOnFailure(obj);
            str5 = str11;
            serverKeys2 = serverKeys3;
            aVar = aVar4;
            j0Var.f(serverKeys2);
            jq0.h0 h0Var = j0Var.b;
            int i7 = i;
            if (((k + i7) * i7) % l != j) {
                i = 83;
                j = 33;
            }
            cVar.o = j0Var;
            cVar.p = str6;
            cVar.q = serverKeys2;
            cVar.r = str4;
            cVar.s = str5;
            cVar.t = aVar;
            cVar.u = z2;
            cVar.x = 2;
            if (h0Var.c(cVar) != coroutine_suspended) {
                aVar2 = aVar;
                str7 = str4;
                str8 = str5;
                str9 = str6;
                j0Var2 = j0Var;
                j0Var2.d.a();
                if (z2) {
                    kotlinx.coroutines.i.d(j0Var2.a, (CoroutineContext) null, (kotlinx.coroutines.r0) null, j0Var2.new a(null), 3, (Object) null);
                }
                kotlinx.coroutines.p0 p0Var2 = j0Var2.a;
                d dVar2 = new d(null);
                i2 = i;
                if (((k + i2) * i2) % l != j) {
                    i = 26;
                    j = 72;
                }
                kotlinx.coroutines.i.d(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, dVar2, 3, (Object) null);
                String str12 = str9;
                l0Var = new l0(str12, i1.i(serverKeys2.getEncryptionPubKey()), i1.i(serverKeys2.getSigningPubKey()), str7, str8);
                j0Var3 = j0Var2.g;
                aVar3 = l0.f;
                if (!Intrinsics.areEqual(l0Var, jq0.e0.g(j0Var3, "s_initParams", aVar3.a()))) {
                    i3 = i;
                    if ((i3 * (k + i3)) % l != 0) {
                        i = 81;
                        j = k();
                    }
                    jq0.e0.e(j0Var2.g, "s_initParams", l0Var, aVar3.a());
                    jq0.j0 j0Var5 = j0Var2.g;
                    i4 = i;
                    if (((k + i4) * i4) % l != j) {
                        i = k();
                        j = k();
                    }
                    j0Var5.h("b_instructionSetReceived", false);
                    j0Var2.g.h("b_registeredState", false);
                }
                j0Var2.f = true;
                Unit unit2 = Unit.INSTANCE;
                aVar2.u((Object) null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            aVar2.u((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Nullable
    public final Object g(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        b bVar;
        gn0.a aVar;
        Throwable th;
        gn0.a aVar2;
        j0 j0Var;
        int i2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.s = i3 - Integer.MIN_VALUE;
                int i4 = i;
                if ((i4 * (k + i4)) % l != 0) {
                    i = 18;
                    j = k();
                }
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = bVar.s;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar = this.e;
                bVar.o = this;
                bVar.p = aVar;
                bVar.s = 1;
                if (aVar.q((Object) null, bVar) == coroutine_suspended) {
                    int i6 = i;
                    if (((k + i6) * i6) % l != j) {
                        i = k();
                        j = k();
                        return coroutine_suspended;
                    }
                }
                return coroutine_suspended;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (gn0.a) bVar.p;
                j0Var = (j0) bVar.o;
                try {
                    ResultKt.throwOnFailure(obj);
                    j0Var.f = false;
                    Unit unit = Unit.INSTANCE;
                    aVar2.u((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.u((Object) null);
                    i2 = i;
                    if (((k + i2) * i2) % l != j) {
                        i = k();
                        j = k();
                    }
                    throw th;
                }
            }
            gn0.a aVar3 = (gn0.a) bVar.p;
            j0 j0Var2 = (j0) bVar.o;
            ResultKt.throwOnFailure(obj);
            aVar = aVar3;
            this = j0Var2;
            this.c.c();
            jq0.h0 h0Var = this.b;
            bVar.o = this;
            bVar.p = aVar;
            bVar.s = 2;
            if (h0Var.d(bVar) != coroutine_suspended) {
                j0Var = this;
                aVar2 = aVar;
                j0Var.f = false;
                Unit unit2 = Unit.INSTANCE;
                aVar2.u((Object) null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            gn0.a aVar4 = aVar;
            th = th3;
            aVar2 = aVar4;
            aVar2.u((Object) null);
            i2 = i;
            if (((k + i2) * i2) % l != j) {
                i = k();
                j = k();
            }
            throw th;
        }
    }

    public final boolean h() {
        boolean z = this.f;
        int i2 = i;
        if (((k + i2) * i2) % l != j) {
            i = k();
            j = 31;
        }
        return z;
    }

    public final void i() {
        int i2 = i;
        if ((i2 * (k + i2)) % l != 0) {
            i = 38;
            j = 53;
        }
        this.g.h("b_registeredState", true);
    }
}
