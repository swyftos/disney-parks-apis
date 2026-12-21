package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.inmobile.InMobileFailedException;
import com.inmobile.sse.models.ServerKeys;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u00011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011JE\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, d2 = {"Lcom/inmobile/sse/core/InMobileStateManager;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/core/crypto/ICrypto;", "crypto", "Lcom/inmobile/sse/core/MigrationManager;", "migrationManager", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/core/crypto/ICrypto;Lcom/inmobile/sse/core/MigrationManager;)V", "", "destroyLocalState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/InitParams;", "getInitParams", "()Lcom/inmobile/sse/core/InitParams;", "", "accountGuid", "Lcom/inmobile/sse/models/ServerKeys;", "serverKeys", "applicationId", "advertisingId", "", "launchRsaKeyGeneration", "initialize", "(Ljava/lang/String;Lcom/inmobile/sse/models/ServerKeys;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isInitializationComplete", "()Z", "isRegistered", "notifyRegistrationResponseReceived", "()V", "notifyServerInstructionSetReceived", "keys", "validateKeys", "(Lcom/inmobile/sse/models/ServerKeys;)V", "Lcom/inmobile/sse/core/crypto/ICrypto;", "Lcom/inmobile/sse/core/storage/StorageContainer;", "greyBox", "Lcom/inmobile/sse/core/storage/StorageContainer;", "initComplete", "Z", "Lkotlinx/coroutines/sync/Mutex;", "initializationMutex", "Lkotlinx/coroutines/sync/Mutex;", "Lcom/inmobile/sse/core/MigrationManager;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nInMobileStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n107#2,10:197\n107#2,10:208\n1#3:207\n*S KotlinDebug\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager\n*L\n71#1:197,10\n157#1:208,10\n*E\n"})
public final class C0329 {

    /* JADX INFO: renamed from: Ћ040BЋ040B040B040B040B, reason: contains not printable characters */
    public static int f1320040B040B040B040B040B = 44;

    /* JADX INFO: renamed from: ЋЋ040B040B040B040B040B, reason: contains not printable characters */
    public static int f1321040B040B040B040B040B = 0;

    /* JADX INFO: renamed from: ъ044Aъ044Aъ044Aъ, reason: contains not printable characters */
    public static final C0334 f1322044A044A044A;

    /* JADX INFO: renamed from: Ѿ047EѾѾѾѾѾ, reason: contains not printable characters */
    public static int f1323047E = 1;

    /* JADX INFO: renamed from: ѾѾ047EѾѾѾѾ, reason: contains not printable characters */
    public static int f1324047E = 2;

    /* JADX INFO: renamed from: ъ044A044A044Aъ044Aъ, reason: contains not printable characters */
    private final C0303 f1325044A044A044A044A;

    /* JADX INFO: renamed from: ъ044A044Aъ044A044Aъ, reason: contains not printable characters */
    private boolean f1326044A044A044A044A;

    /* JADX INFO: renamed from: ъ044Aъъ044A044Aъ, reason: contains not printable characters */
    private final C0343 f1327044A044A044A;

    /* JADX INFO: renamed from: ъъ044A044Aъ044Aъ, reason: contains not printable characters */
    private final CoroutineScope f1328044A044A044A;

    /* JADX INFO: renamed from: ъъ044Aъ044A044Aъ, reason: contains not printable characters */
    private final Mutex f1329044A044A044A;

    /* JADX INFO: renamed from: ъъъ044A044A044Aъ, reason: contains not printable characters */
    private final InterfaceC0308 f1330044A044A044A;

    /* JADX INFO: renamed from: ъъъъ044A044Aъ, reason: contains not printable characters */
    private final InterfaceC0307 f1331044A044A;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψξξψψξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager$initialize$2$1", f = "InMobileStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0330 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ъ044A044A044A044Aъ044A, reason: contains not printable characters */
        public int f1332044A044A044A044A044A;

        public C0330(Continuation<? super C0330> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: Ѿ047E047EѾѾ047EѾ, reason: contains not printable characters */
        public static int m3188047E047E047E() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѿ047EѾ047EѾ047EѾ, reason: contains not printable characters */
        public static int m3189047E047E047E() {
            return 0;
        }

        /* JADX INFO: renamed from: ѾѾ047EѾѾ047EѾ, reason: contains not printable characters */
        public static int m3190047E047E() {
            return 48;
        }

        /* JADX INFO: renamed from: ѾѾѾ047EѾ047EѾ, reason: contains not printable characters */
        public static int m3191047E047E() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM3190047E047E = ((m3190047E047E() + m3188047E047E047E()) * m3190047E047E()) % m3191047E047E();
            m3189047E047E047E();
            C0330 c0330 = C0329.this.new C0330(continuation);
            int iM3190047E047E2 = m3190047E047E();
            int iM3188047E047E047E = m3188047E047E047E();
            int iM3190047E047E3 = m3190047E047E();
            int iM3188047E047E047E2 = (iM3190047E047E3 * (m3188047E047E047E() + iM3190047E047E3)) % m3191047E047E();
            int iM3190047E047E4 = ((iM3190047E047E2 + iM3188047E047E047E) * m3190047E047E()) % m3191047E047E();
            m3189047E047E047E();
            return c0330;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            if (((m3190047E047E() + m3188047E047E047E()) * m3190047E047E()) % m3191047E047E() != m3189047E047E047E()) {
                int iM3190047E047E = m3190047E047E();
                int iM3188047E047E047E = (iM3190047E047E * (m3188047E047E047E() + iM3190047E047E)) % m3191047E047E();
            }
            Object objM3192040704070407 = m3192040704070407(coroutineScope, (Continuation) obj2);
            int iM3190047E047E2 = ((m3190047E047E() + m3188047E047E047E()) * m3190047E047E()) % m3191047E047E();
            m3189047E047E047E();
            return objM3192040704070407;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1332044A044A044A044A044A != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0329.m3174040704070407(C0329.this).mo3100046B046B046B();
            Unit unit = Unit.INSTANCE;
            int iM3190047E047E = m3190047E047E();
            int iM3188047E047E047E = (iM3190047E047E * (m3188047E047E047E() + iM3190047E047E)) % m3191047E047E();
            int iM3190047E047E2 = m3190047E047E();
            if ((iM3190047E047E2 * (m3188047E047E047E() + iM3190047E047E2)) % m3191047E047E() != 0) {
                int iM3190047E047E3 = ((m3190047E047E() + m3188047E047E047E()) * m3190047E047E()) % m3191047E047E();
                m3189047E047E047E();
            }
            return unit;
        }

        /* JADX INFO: renamed from: Ї04070407ЇЇ0407Ї, reason: contains not printable characters */
        public final Object m3192040704070407(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM3190047E047E = m3190047E047E();
            int iM3190047E047E2 = m3190047E047E();
            int iM3188047E047E047E = (iM3190047E047E2 * (m3188047E047E047E() + iM3190047E047E2)) % m3191047E047E();
            int iM3188047E047E047E2 = ((iM3190047E047E + m3188047E047E047E()) * m3190047E047E()) % m3191047E047E();
            int iM3190047E047E3 = m3190047E047E();
            int iM3188047E047E047E3 = (iM3190047E047E3 * (m3188047E047E047E() + iM3190047E047E3)) % m3191047E047E();
            m3189047E047E047E();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψξψψψξψ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager", f = "InMobileStateManager.kt", i = {0, 0, 1, 1}, l = {202, 159}, m = "destroyLocalState", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C0331 extends ContinuationImpl {

        /* JADX INFO: renamed from: ъ044Aъъъъ044A, reason: contains not printable characters */
        public Object f1335044A044A;

        /* JADX INFO: renamed from: ъъ044Aъъъ044A, reason: contains not printable characters */
        public /* synthetic */ Object f1336044A044A;

        /* JADX INFO: renamed from: ъъъ044Aъъ044A, reason: contains not printable characters */
        public int f1337044A044A;

        /* JADX INFO: renamed from: ъъъъъъ044A, reason: contains not printable characters */
        public Object f1338044A;

        public C0331(Continuation<? super C0331> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѿ047E047EѾ047EѾѾ, reason: contains not printable characters */
        public static int m3193047E047E047E() {
            return 16;
        }

        /* JADX INFO: renamed from: Ѿ047EѾ047E047EѾѾ, reason: contains not printable characters */
        public static int m3194047E047E047E() {
            return 2;
        }

        /* JADX INFO: renamed from: ѾѾ047E047E047EѾѾ, reason: contains not printable characters */
        public static int m3195047E047E047E() {
            return 0;
        }

        /* JADX INFO: renamed from: ѾѾѾ047E047EѾѾ, reason: contains not printable characters */
        public static int m3196047E047E() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            this.f1336044A044A = obj;
            int iM3193047E047E047E = m3193047E047E047E();
            int iM3196047E047E = (iM3193047E047E047E * (m3196047E047E() + iM3193047E047E047E)) % m3194047E047E047E();
            this.f1337044A044A |= Integer.MIN_VALUE;
            int iM3193047E047E047E2 = ((m3193047E047E047E() + m3196047E047E()) * m3193047E047E047E()) % m3194047E047E047E();
            m3195047E047E047E();
            return C0329.this.m3185040704070407(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψψξψψξψ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager", f = "InMobileStateManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {202, 76}, m = "initialize", n = {"this", "accountGuid", "serverKeys", "applicationId", "advertisingId", "$this$withLock_u24default$iv", "launchRsaKeyGeneration", "this", "accountGuid", "serverKeys", "applicationId", "advertisingId", "$this$withLock_u24default$iv", "launchRsaKeyGeneration"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"})
    public static final class C0332 extends ContinuationImpl {

        /* JADX INFO: renamed from: ъ044A044A044Aъъ044A, reason: contains not printable characters */
        public Object f1339044A044A044A044A;

        /* JADX INFO: renamed from: ъ044A044Aъ044Aъ044A, reason: contains not printable characters */
        public boolean f1340044A044A044A044A;

        /* JADX INFO: renamed from: ъ044Aъ044Aъъ044A, reason: contains not printable characters */
        public Object f1342044A044A044A;

        /* JADX INFO: renamed from: ъ044Aъъ044Aъ044A, reason: contains not printable characters */
        public Object f1343044A044A044A;

        /* JADX INFO: renamed from: ъъ044A044A044Aъ044A, reason: contains not printable characters */
        public int f1344044A044A044A044A;

        /* JADX INFO: renamed from: ъъ044A044Aъъ044A, reason: contains not printable characters */
        public Object f1345044A044A044A;

        /* JADX INFO: renamed from: ъъ044Aъ044Aъ044A, reason: contains not printable characters */
        public Object f1346044A044A044A;

        /* JADX INFO: renamed from: ъъъ044A044Aъ044A, reason: contains not printable characters */
        public /* synthetic */ Object f1347044A044A044A;

        /* JADX INFO: renamed from: ъъъъ044Aъ044A, reason: contains not printable characters */
        public Object f1348044A044A;

        public C0332(Continuation<? super C0332> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѿ047E047E047E047EѾѾ, reason: contains not printable characters */
        public static int m3197047E047E047E047E() {
            return 12;
        }

        /* JADX INFO: renamed from: Ѿ047EѾѾѾ047EѾ, reason: contains not printable characters */
        public static int m3198047E047E() {
            return 2;
        }

        /* JADX INFO: renamed from: ѾѾѾѾѾ047EѾ, reason: contains not printable characters */
        public static int m3199047E() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            int iM3197047E047E047E047E = m3197047E047E047E047E();
            int iM3199047E = (iM3197047E047E047E047E * (m3199047E() + iM3197047E047E047E047E)) % m3198047E047E();
            this.f1347044A044A044A = obj;
            this.f1344044A044A044A044A |= Integer.MIN_VALUE;
            int iM3197047E047E047E047E2 = m3197047E047E047E047E();
            if ((iM3197047E047E047E047E2 * (m3199047E() + iM3197047E047E047E047E2)) % m3198047E047E() != 0) {
                int iM3197047E047E047E047E3 = m3197047E047E047E047E();
                int iM3199047E2 = (iM3197047E047E047E047E3 * (m3199047E() + iM3197047E047E047E047E3)) % m3198047E047E();
            }
            return C0329.this.m3184040704070407(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψψψξψξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager$initialize$2$2", f = "InMobileStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nInMobileStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager$initialize$2$2\n+ 2 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n77#2:197\n800#3,11:198\n*S KotlinDebug\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager$initialize$2$2\n*L\n89#1:197\n89#1:198,11\n*E\n"})
    public static final class C0333 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ъ044Aъъъ044A044A, reason: contains not printable characters */
        public int f1349044A044A044A;

        public C0333(Continuation<? super C0333> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: Ѿ047E047E047EѾ047EѾ, reason: contains not printable characters */
        public static int m3200047E047E047E047E() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѿ047EѾѾ047E047EѾ, reason: contains not printable characters */
        public static int m3201047E047E047E() {
            return 0;
        }

        /* JADX INFO: renamed from: ѾѾ047E047EѾ047EѾ, reason: contains not printable characters */
        public static int m3202047E047E047E() {
            return 92;
        }

        /* JADX INFO: renamed from: ѾѾѾѾ047E047EѾ, reason: contains not printable characters */
        public static int m3203047E047E() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0333 c0333 = new C0333(continuation);
            int iM3202047E047E047E = m3202047E047E047E();
            int iM3200047E047E047E047E = (iM3202047E047E047E * (m3200047E047E047E047E() + iM3202047E047E047E)) % m3203047E047E();
            if (((m3202047E047E047E() + m3200047E047E047E047E()) * m3202047E047E047E()) % m3203047E047E() != m3201047E047E047E()) {
                int iM3202047E047E047E2 = ((m3202047E047E047E() + m3200047E047E047E047E()) * m3202047E047E047E()) % m3203047E047E();
                m3201047E047E047E();
            }
            return c0333;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM3202047E047E047E = m3202047E047E047E();
            int iM3200047E047E047E047E = (iM3202047E047E047E * (m3200047E047E047E047E() + iM3202047E047E047E)) % m3203047E047E();
            return m320404070407((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1349044A044A044A != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0351.C0353 c0353 = C0351.f1424044A044A044A044A;
            int iM3202047E047E047E = m3202047E047E047E();
            int iM3200047E047E047E047E = (iM3202047E047E047E * (m3200047E047E047E047E() + iM3202047E047E047E)) % m3203047E047E();
            Set setM3281040704070407 = C0351.m3281040704070407();
            ArrayList arrayList = new ArrayList();
            int iM3202047E047E047E2 = m3202047E047E047E();
            if ((iM3202047E047E047E2 * (m3200047E047E047E047E() + iM3202047E047E047E2)) % m3203047E047E() != 0) {
                int iM3202047E047E047E3 = m3202047E047E047E();
                int iM3200047E047E047E047E2 = (iM3202047E047E047E3 * (m3200047E047E047E047E() + iM3202047E047E047E3)) % m3203047E047E();
            }
            for (Object obj2 : setM3281040704070407) {
                if (obj2 instanceof InterfaceC0335) {
                    arrayList.add(obj2);
                }
            }
            InterfaceC0335 interfaceC0335 = (InterfaceC0335) ((InterfaceC0345) CollectionsKt.firstOrNull(arrayList));
            if (interfaceC0335 != null) {
                interfaceC0335.m3206046B046B046B();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЇЇЇ0407Ї0407Ї, reason: contains not printable characters */
        public final Object m320404070407(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψψψψψξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/core/InMobileStateManager$Companion;", "", "()V", "greyBoxKeyInitParams", "", "greyBoxKeyInstructionSetReceived", "greyBoxKeyRegisteredState", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0334 {
        private C0334() {
        }

        public /* synthetic */ C0334(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C0334 c0334 = new C0334(null);
        int i = f1320040B040B040B040B040B;
        int i2 = f1323047E;
        int i3 = i * (i + i2);
        int i4 = f1324047E;
        if (i3 % i4 != 0) {
            f1320040B040B040B040B040B = 2;
            f1321040B040B040B040B040B = 2;
        }
        f1322044A044A044A = c0334;
        int i5 = f1320040B040B040B040B040B;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            int iM3177047E047E = m3177047E047E();
            f1320040B040B040B040B040B = iM3177047E047E;
            f1321040B040B040B040B040B = 71;
            if (((f1323047E + iM3177047E047E) * iM3177047E047E) % f1324047E != 71) {
                f1320040B040B040B040B040B = m3177047E047E();
                f1321040B040B040B040B040B = m3177047E047E();
            }
        }
    }

    public C0329(CoroutineScope coroutineScope, C0303 c0303, InterfaceC0307 interfaceC0307, C0343 c0343) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(c0303, "storage");
        Intrinsics.checkNotNullParameter(interfaceC0307, "crypto");
        Intrinsics.checkNotNullParameter(c0343, "migrationManager");
        this.f1328044A044A044A = coroutineScope;
        this.f1325044A044A044A044A = c0303;
        this.f1331044A044A = interfaceC0307;
        this.f1327044A044A044A = c0343;
        this.f1329044A044A044A = MutexKt.Mutex$default(false, 1, (Object) null);
        this.f1330044A044A044A = C0280.m29490467046704670467(c0303);
    }

    /* JADX INFO: renamed from: Ї0407Ї0407Ї0407Ї, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC0307 m3174040704070407(C0329 c0329) {
        int i = f1320040B040B040B040B040B;
        int i2 = f1323047E;
        int i3 = (i + i2) * i;
        int i4 = f1324047E;
        if (i3 % i4 != f1321040B040B040B040B040B) {
            f1320040B040B040B040B040B = 92;
            f1321040B040B040B040B040B = 49;
        }
        int i5 = f1320040B040B040B040B040B;
        if (((i2 + i5) * i5) % i4 != f1321040B040B040B040B040B) {
            f1320040B040B040B040B040B = m3177047E047E();
            f1321040B040B040B040B040B = 44;
        }
        return c0329.f1331044A044A;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЇЇ0407040704070407Ї, reason: contains not printable characters */
    private final void m31750407040704070407(ServerKeys serverKeys) throws InMobileFailedException {
        byte[] bArrM3937047F047F047F = C0476.m3937047F047F047F("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAtWAU5R4madXmWy+9j0oUvJU6g0+2e3YZHAFOoYwj55g0j9f2FIbgdKWzSu/6re7NodctM+uuDV2WPp1s9t1Z+eJnvxU6Xv0mkM4wHbD78aqw+HHPQrw2JSbbQZcUzUgjwrBgca2cyEWnxuXeGt3SJDJJGvt6t5xWYApZLxH7x+Wf51LWHSaDME1I/aMKD+UbweN/ZH8QlO1dfXDaCzfB1ZPegpoIXV1NkrYBrA5tWsqVwaI725RMo7Lxy8Fb9T7nn8Hx76/SwysNVfMIQkDcBywWPPMfetuPZCeLiVgCClrpfyzz80cHVlK4UO+XPLmYgiTiRdoAPg2qj0IPKNvqrQIDAQAB");
        byte[] bArrM3937047F047F047F2 = C0476.m3937047F047F047F(serverKeys.getSignature());
        String str = serverKeys.getSigningPubKey() + serverKeys.getEncryptionPubKey() + "\n";
        int i = f1320040B040B040B040B040B;
        if (((f1323047E + i) * i) % f1324047E != f1321040B040B040B040B040B) {
            f1320040B040B040B040B040B = 95;
            f1321040B040B040B040B040B = m3177047E047E();
        }
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        boolean zMo3102046B046B046B = this.f1331044A044A.mo3102046B046B046B(bArrM3937047F047F047F, bytes, bArrM3937047F047F047F2);
        if (!zMo3102046B046B046B) {
            byte[] bytes2 = (serverKeys.getSigningPubKey() + serverKeys.getEncryptionPubKey()).getBytes(charset);
            int i2 = f1320040B040B040B040B040B;
            if ((i2 * (f1323047E + i2)) % f1324047E != 0) {
                f1320040B040B040B040B040B = m3177047E047E();
                f1321040B040B040B040B040B = m3177047E047E();
            }
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            InterfaceC0307 interfaceC0307 = this.f1331044A044A;
            int i3 = f1320040B040B040B040B040B;
            if ((i3 * (f1323047E + i3)) % f1324047E != 0) {
                f1320040B040B040B040B040B = 23;
                f1321040B040B040B040B040B = 32;
            }
            zMo3102046B046B046B = interfaceC0307.mo3096046B046B046B046B(bArrM3937047F047F047F, bytes2, bArrM3937047F047F047F2);
        }
        if (!zMo3102046B046B046B) {
            throw new InMobileFailedException("INTERNAL_ERROR", "Failed to verify the server keys");
        }
    }

    /* JADX INFO: renamed from: ЇЇЇЇ04070407Ї, reason: contains not printable characters */
    public static /* synthetic */ Object m317604070407(C0329 c0329, String str, ServerKeys serverKeys, String str2, String str3, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        int i2 = f1320040B040B040B040B040B;
        int i3 = (f1323047E + i2) * i2;
        int i4 = f1324047E;
        if ((i2 * (m3179047E047E() + i2)) % f1324047E != 0) {
            f1320040B040B040B040B040B = m3177047E047E();
            f1321040B040B040B040B040B = m3177047E047E();
        }
        if (i3 % i4 != 0) {
            f1320040B040B040B040B040B = 71;
            f1321040B040B040B040B040B = m3177047E047E();
        }
        if ((i & 16) != 0) {
            z = true;
        }
        int i5 = f1320040B040B040B040B040B;
        if (((f1323047E + i5) * i5) % f1324047E != f1321040B040B040B040B040B) {
            f1320040B040B040B040B040B = m3177047E047E();
            f1321040B040B040B040B040B = m3177047E047E();
        }
        return c0329.m3184040704070407(str, serverKeys, str2, str3, z, continuation);
    }

    /* JADX INFO: renamed from: Ѿ047E047EѾѾѾѾ, reason: contains not printable characters */
    public static int m3177047E047E() {
        return 91;
    }

    /* JADX INFO: renamed from: Ѿ047EѾ047EѾѾѾ, reason: contains not printable characters */
    public static int m3178047E047E() {
        return 2;
    }

    /* JADX INFO: renamed from: ѾѾ047E047EѾѾѾ, reason: contains not printable characters */
    public static int m3179047E047E() {
        return 1;
    }

    /* JADX INFO: renamed from: ѾѾѾ047EѾѾѾ, reason: contains not printable characters */
    public static int m3180047E() {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: Ї040704070407Ї0407Ї, reason: contains not printable characters */
    public final C0337 m31810407040704070407() throws InMobileFailedException {
        if (!this.f1326044A044A044A044A) {
            throw new InMobileFailedException("SDK_NOT_INITIALIZED", "The device is not initialized");
        }
        C0337 c0337 = (C0337) C0280.m29500467046704670467(this.f1330044A044A044A, "s_initParams", C0337.f1352044A044A044A.m322104070407());
        if (c0337 != null) {
            return c0337;
        }
        int i = f1320040B040B040B040B040B;
        int i2 = f1323047E;
        int i3 = f1324047E;
        int i4 = ((i + i2) * i) % i3;
        if (((i2 + i) * i) % i3 != f1321040B040B040B040B040B) {
            f1320040B040B040B040B040B = m3177047E047E();
            f1321040B040B040B040B040B = 1;
        }
        if (i4 != f1321040B040B040B040B040B) {
            f1320040B040B040B040B040B = m3177047E047E();
            f1321040B040B040B040B040B = m3177047E047E();
            int i5 = f1320040B040B040B040B040B;
            if (((f1323047E + i5) * i5) % m3178047E047E() != m3180047E()) {
                f1320040B040B040B040B040B = 11;
                f1321040B040B040B040B040B = 48;
            }
        }
        throw new InMobileFailedException("SDK_NOT_INITIALIZED", "The device is not initialized");
    }

    /* JADX INFO: renamed from: Ї04070407Ї04070407Ї, reason: contains not printable characters */
    public final boolean m31820407040704070407() {
        Object obj;
        Boolean boolMo310704670467 = this.f1330044A044A044A.mo310704670467("b_registeredState");
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(boolMo310704670467, bool);
        int i = f1320040B040B040B040B040B;
        if (((f1323047E + i) * i) % f1324047E != f1321040B040B040B040B040B) {
            f1320040B040B040B040B040B = 68;
            f1321040B040B040B040B040B = m3177047E047E();
        }
        boolean zAreEqual2 = Intrinsics.areEqual(this.f1330044A044A044A.mo310704670467("b_instructionSetReceived"), bool);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(this.f1331044A044A.mo3099046B046B046B046B());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        boolean z = Result.isSuccess-impl(obj);
        if (zAreEqual) {
            int i2 = f1320040B040B040B040B040B;
            if ((i2 * (f1323047E + i2)) % f1324047E != 0) {
                f1320040B040B040B040B040B = 7;
                f1321040B040B040B040B040B = 6;
            }
            if (zAreEqual2 && z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ї0407Ї040704070407Ї, reason: contains not printable characters */
    public final void m31830407040704070407() {
        InterfaceC0308 interfaceC0308 = this.f1330044A044A044A;
        int i = f1320040B040B040B040B040B;
        int i2 = f1323047E;
        int i3 = f1324047E;
        if (((i + i2) * i) % i3 != f1321040B040B040B040B040B) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1320040B040B040B040B040B = 66;
                f1321040B040B040B040B040B = m3177047E047E();
            }
            f1320040B040B040B040B040B = 68;
            f1321040B040B040B040B040B = 1;
        }
        interfaceC0308.mo3106046704670467("b_instructionSetReceived", true);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00fc A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:16:0x0064, B:35:0x00f5, B:37:0x00fc, B:38:0x0116, B:43:0x0142, B:48:0x018f, B:52:0x01b3, B:53:0x01c0), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    /* JADX WARN: Code duplicated, block: B:45:0x017a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0185  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: Ї0407ЇЇ04070407Ї, reason: contains not printable characters */
    public final Object m3184040704070407(String str, ServerKeys serverKeys, String str2, String str3, boolean z, Continuation<? super Unit> continuation) throws Throwable {
        C0332 c0332;
        Mutex mutex;
        ServerKeys serverKeys2;
        String str4;
        String str5;
        C0329 c0329;
        boolean z2;
        String str6;
        Mutex mutex2;
        String str7;
        String str8;
        String str9;
        C0329 c03210;
        int i;
        C0337 c0337;
        InterfaceC0308 interfaceC0308;
        C0337.C0338 c0338;
        int i2;
        int i3;
        if (continuation instanceof C0332) {
            c0332 = (C0332) continuation;
            int i4 = c0332.f1344044A044A044A044A;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0332.f1344044A044A044A044A = i4 - Integer.MIN_VALUE;
            } else {
                c0332 = new C0332(continuation);
            }
        } else {
            c0332 = new C0332(continuation);
        }
        Object obj = c0332.f1347044A044A044A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c0332.f1344044A044A044A044A;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.f1329044A044A044A;
                c0332.f1342044A044A044A = this;
                c0332.f1345044A044A044A = str;
                serverKeys2 = serverKeys;
                c0332.f1339044A044A044A044A = serverKeys2;
                str4 = str2;
                c0332.f1348044A044A = str4;
                str5 = str3;
                c0332.f1343044A044A044A = str5;
                c0332.f1346044A044A044A = mutex;
                c0332.f1340044A044A044A044A = z;
                c0332.f1344044A044A044A044A = 1;
                if (mutex.lock((Object) null, c0332) != coroutine_suspended) {
                    c0329 = this;
                    z2 = z;
                    str6 = str;
                }
                return coroutine_suspended;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((f1320040B040B040B040B040B + m3179047E047E()) * f1320040B040B040B040B040B) % f1324047E != f1321040B040B040B040B040B) {
                    f1320040B040B040B040B040B = 46;
                    f1321040B040B040B040B040B = m3177047E047E();
                }
                z2 = c0332.f1340044A044A044A044A;
                mutex2 = (Mutex) c0332.f1346044A044A044A;
                str8 = (String) c0332.f1343044A044A044A;
                str7 = (String) c0332.f1348044A044A;
                serverKeys2 = (ServerKeys) c0332.f1339044A044A044A044A;
                str9 = (String) c0332.f1345044A044A044A;
                c03210 = (C0329) c0332.f1342044A044A044A;
                try {
                    ResultKt.throwOnFailure(obj);
                    c03210.f1327044A044A044A.m32440429042904290429();
                    if (z2) {
                        BuildersKt.launch$default(c03210.f1328044A044A044A, (CoroutineContext) null, (CoroutineStart) null, c03210.new C0330(null), 3, (Object) null);
                    }
                    CoroutineScope coroutineScope = c03210.f1328044A044A044A;
                    C0333 c0333 = new C0333(null);
                    i = f1320040B040B040B040B040B;
                    if (((f1323047E + i) * i) % f1324047E != f1321040B040B040B040B040B) {
                        f1320040B040B040B040B040B = 26;
                        f1321040B040B040B040B040B = 72;
                    }
                    BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, c0333, 3, (Object) null);
                    String str10 = str9;
                    c0337 = new C0337(str10, C0476.m3937047F047F047F(serverKeys2.getEncryptionPubKey()), C0476.m3937047F047F047F(serverKeys2.getSigningPubKey()), str7, str8);
                    interfaceC0308 = c03210.f1330044A044A044A;
                    c0338 = C0337.f1352044A044A044A;
                    if (!Intrinsics.areEqual(c0337, C0280.m29500467046704670467(interfaceC0308, "s_initParams", c0338.m322104070407()))) {
                        i2 = f1320040B040B040B040B040B;
                        if ((i2 * (f1323047E + i2)) % f1324047E != 0) {
                            f1320040B040B040B040B040B = 81;
                            f1321040B040B040B040B040B = m3177047E047E();
                        }
                        C0280.m294804670467046704670467(c03210.f1330044A044A044A, "s_initParams", c0337, c0338.m322104070407());
                        InterfaceC0308 interfaceC0309 = c03210.f1330044A044A044A;
                        i3 = f1320040B040B040B040B040B;
                        if (((f1323047E + i3) * i3) % f1324047E != f1321040B040B040B040B040B) {
                            f1320040B040B040B040B040B = m3177047E047E();
                            f1321040B040B040B040B040B = m3177047E047E();
                        }
                        interfaceC0309.mo3106046704670467("b_instructionSetReceived", false);
                        c03210.f1330044A044A044A.mo3106046704670467("b_registeredState", false);
                    }
                    c03210.f1326044A044A044A044A = true;
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            }
            z2 = c0332.f1340044A044A044A044A;
            Mutex mutex3 = (Mutex) c0332.f1346044A044A044A;
            String str11 = (String) c0332.f1343044A044A044A;
            str4 = (String) c0332.f1348044A044A;
            ServerKeys serverKeys3 = (ServerKeys) c0332.f1339044A044A044A044A;
            str6 = (String) c0332.f1345044A044A044A;
            c0329 = (C0329) c0332.f1342044A044A044A;
            ResultKt.throwOnFailure(obj);
            str5 = str11;
            serverKeys2 = serverKeys3;
            mutex = mutex3;
            c0329.m31750407040704070407(serverKeys2);
            C0303 c0303 = c0329.f1325044A044A044A044A;
            int i6 = f1320040B040B040B040B040B;
            if (((f1323047E + i6) * i6) % f1324047E != f1321040B040B040B040B040B) {
                f1320040B040B040B040B040B = 83;
                f1321040B040B040B040B040B = 33;
            }
            c0332.f1342044A044A044A = c0329;
            c0332.f1345044A044A044A = str6;
            c0332.f1339044A044A044A044A = serverKeys2;
            c0332.f1348044A044A = str4;
            c0332.f1343044A044A044A = str5;
            c0332.f1346044A044A044A = mutex;
            c0332.f1340044A044A044A044A = z2;
            c0332.f1344044A044A044A044A = 2;
            if (c0303.m306604670467046704670467(c0332) != coroutine_suspended) {
                mutex2 = mutex;
                str7 = str4;
                str8 = str5;
                str9 = str6;
                c03210 = c0329;
                c03210.f1327044A044A044A.m32440429042904290429();
                if (z2) {
                    BuildersKt.launch$default(c03210.f1328044A044A044A, (CoroutineContext) null, (CoroutineStart) null, c03210.new C0330(null), 3, (Object) null);
                }
                CoroutineScope coroutineScope2 = c03210.f1328044A044A044A;
                C0333 c0334 = new C0333(null);
                i = f1320040B040B040B040B040B;
                if (((f1323047E + i) * i) % f1324047E != f1321040B040B040B040B040B) {
                    f1320040B040B040B040B040B = 26;
                    f1321040B040B040B040B040B = 72;
                }
                BuildersKt.launch$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, c0334, 3, (Object) null);
                String str12 = str9;
                c0337 = new C0337(str12, C0476.m3937047F047F047F(serverKeys2.getEncryptionPubKey()), C0476.m3937047F047F047F(serverKeys2.getSigningPubKey()), str7, str8);
                interfaceC0308 = c03210.f1330044A044A044A;
                c0338 = C0337.f1352044A044A044A;
                if (!Intrinsics.areEqual(c0337, C0280.m29500467046704670467(interfaceC0308, "s_initParams", c0338.m322104070407()))) {
                    i2 = f1320040B040B040B040B040B;
                    if ((i2 * (f1323047E + i2)) % f1324047E != 0) {
                        f1320040B040B040B040B040B = 81;
                        f1321040B040B040B040B040B = m3177047E047E();
                    }
                    C0280.m294804670467046704670467(c03210.f1330044A044A044A, "s_initParams", c0337, c0338.m322104070407());
                    InterfaceC0308 interfaceC03010 = c03210.f1330044A044A044A;
                    i3 = f1320040B040B040B040B040B;
                    if (((f1323047E + i3) * i3) % f1324047E != f1321040B040B040B040B040B) {
                        f1320040B040B040B040B040B = m3177047E047E();
                        f1321040B040B040B040B040B = m3177047E047E();
                    }
                    interfaceC03010.mo3106046704670467("b_instructionSetReceived", false);
                    c03210.f1330044A044A044A.mo3106046704670467("b_registeredState", false);
                }
                c03210.f1326044A044A044A044A = true;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock((Object) null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX INFO: renamed from: ЇЇ04070407Ї0407Ї, reason: contains not printable characters */
    public final Object m3185040704070407(Continuation<? super Unit> continuation) throws Throwable {
        C0331 c0331;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        C0329 c0329;
        int i;
        if (continuation instanceof C0331) {
            c0331 = (C0331) continuation;
            int i2 = c0331.f1337044A044A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0331.f1337044A044A = i2 - Integer.MIN_VALUE;
                int i3 = f1320040B040B040B040B040B;
                if ((i3 * (f1323047E + i3)) % f1324047E != 0) {
                    f1320040B040B040B040B040B = 18;
                    f1321040B040B040B040B040B = m3177047E047E();
                }
            } else {
                c0331 = new C0331(continuation);
            }
        } else {
            c0331 = new C0331(continuation);
        }
        Object obj = c0331.f1336044A044A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c0331.f1337044A044A;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.f1329044A044A044A;
                c0331.f1338044A = this;
                c0331.f1335044A044A = mutex;
                c0331.f1337044A044A = 1;
                if (mutex.lock((Object) null, c0331) == coroutine_suspended) {
                    int i5 = f1320040B040B040B040B040B;
                    if (((f1323047E + i5) * i5) % f1324047E != f1321040B040B040B040B040B) {
                        f1320040B040B040B040B040B = m3177047E047E();
                        f1321040B040B040B040B040B = m3177047E047E();
                        return coroutine_suspended;
                    }
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c0331.f1335044A044A;
                c0329 = (C0329) c0331.f1338044A;
                try {
                    ResultKt.throwOnFailure(obj);
                    c0329.f1326044A044A044A044A = false;
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock((Object) null);
                    i = f1320040B040B040B040B040B;
                    if (((f1323047E + i) * i) % f1324047E != f1321040B040B040B040B040B) {
                        f1320040B040B040B040B040B = m3177047E047E();
                        f1321040B040B040B040B040B = m3177047E047E();
                    }
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) c0331.f1335044A044A;
            C0329 c03210 = (C0329) c0331.f1338044A;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            this = c03210;
            this.f1331044A044A.mo3103046B046B();
            C0303 c0303 = this.f1325044A044A044A044A;
            c0331.f1338044A = this;
            c0331.f1335044A044A = mutex;
            c0331.f1337044A044A = 2;
            if (c0303.m30670467046704670467(c0331) != coroutine_suspended) {
                c0329 = this;
                mutex2 = mutex;
                c0329.f1326044A044A044A044A = false;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock((Object) null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.unlock((Object) null);
            i = f1320040B040B040B040B040B;
            if (((f1323047E + i) * i) % f1324047E != f1321040B040B040B040B040B) {
                f1320040B040B040B040B040B = m3177047E047E();
                f1321040B040B040B040B040B = m3177047E047E();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ЇЇ0407Ї04070407Ї, reason: contains not printable characters */
    public final boolean m3186040704070407() {
        boolean z = this.f1326044A044A044A044A;
        int i = f1320040B040B040B040B040B;
        if (((f1323047E + i) * i) % f1324047E != f1321040B040B040B040B040B) {
            f1320040B040B040B040B040B = m3177047E047E();
            f1321040B040B040B040B040B = 31;
        }
        return z;
    }

    /* JADX INFO: renamed from: ЇЇЇ040704070407Ї, reason: contains not printable characters */
    public final void m3187040704070407() {
        int i = f1320040B040B040B040B040B;
        if ((i * (f1323047E + i)) % f1324047E != 0) {
            f1320040B040B040B040B040B = 38;
            f1321040B040B040B040B040B = 53;
        }
        this.f1330044A044A044A.mo3106046704670467("b_registeredState", true);
    }
}
