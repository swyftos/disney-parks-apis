package rrdmyaixwdidvtq;

import com.inmobile.InMobileFailedException;
import com.inmobile.MMEConstants;
import com.inmobile.sse.models.ServerKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jivesoftware.smackx.bookmarks.Bookmarks;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u00011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011JE\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, d2 = {"Lcom/inmobile/sse/core/InMobileStateManager;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", Bookmarks.ELEMENT, "Lcom/inmobile/sse/core/crypto/ICrypto;", "crypto", "Lcom/inmobile/sse/core/MigrationManager;", "migrationManager", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/core/crypto/ICrypto;Lcom/inmobile/sse/core/MigrationManager;)V", "", "destroyLocalState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/InitParams;", "getInitParams", "()Lcom/inmobile/sse/core/InitParams;", "", "accountGuid", "Lcom/inmobile/sse/models/ServerKeys;", "serverKeys", "applicationId", "advertisingId", "", "launchRsaKeyGeneration", "initialize", "(Ljava/lang/String;Lcom/inmobile/sse/models/ServerKeys;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isInitializationComplete", "()Z", "isRegistered", "notifyRegistrationResponseReceived", "()V", "notifyServerInstructionSetReceived", "keys", "validateKeys", "(Lcom/inmobile/sse/models/ServerKeys;)V", "Lcom/inmobile/sse/core/crypto/ICrypto;", "Lcom/inmobile/sse/core/storage/StorageContainer;", "greyBox", "Lcom/inmobile/sse/core/storage/StorageContainer;", "initComplete", "Z", "Lkotlinx/coroutines/sync/Mutex;", "initializationMutex", "Lkotlinx/coroutines/sync/Mutex;", "Lcom/inmobile/sse/core/MigrationManager;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInMobileStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n107#2,10:197\n107#2,10:208\n1#3:207\n*S KotlinDebug\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager\n*L\n71#1:197,10\n157#1:208,10\n*E\n"})
public final class C0562 {

    /* JADX INFO: renamed from: Ћ040BЋ040B040B040B040B, reason: contains not printable characters */
    public static int f3983040B040B040B040B040B = 44;

    /* JADX INFO: renamed from: ЋЋ040B040B040B040B040B, reason: contains not printable characters */
    public static int f3984040B040B040B040B040B = 0;

    /* JADX INFO: renamed from: ъ044Aъ044Aъ044Aъ, reason: contains not printable characters */
    public static final C0567 f3985044A044A044A;

    /* JADX INFO: renamed from: Ѿ047EѾѾѾѾѾ, reason: contains not printable characters */
    public static int f3986047E = 1;

    /* JADX INFO: renamed from: ѾѾ047EѾѾѾѾ, reason: contains not printable characters */
    public static int f3987047E = 2;

    /* JADX INFO: renamed from: ъ044A044A044Aъ044Aъ, reason: contains not printable characters */
    private final C0536 f3988044A044A044A044A;

    /* JADX INFO: renamed from: ъ044A044Aъ044A044Aъ, reason: contains not printable characters */
    private boolean f3989044A044A044A044A;

    /* JADX INFO: renamed from: ъ044Aъъ044A044Aъ, reason: contains not printable characters */
    private final C0576 f3990044A044A044A;

    /* JADX INFO: renamed from: ъъ044A044Aъ044Aъ, reason: contains not printable characters */
    private final CoroutineScope f3991044A044A044A;

    /* JADX INFO: renamed from: ъъ044Aъ044A044Aъ, reason: contains not printable characters */
    private final Mutex f3992044A044A044A;

    /* JADX INFO: renamed from: ъъъ044A044A044Aъ, reason: contains not printable characters */
    private final InterfaceC0541 f3993044A044A044A;

    /* JADX INFO: renamed from: ъъъъ044A044Aъ, reason: contains not printable characters */
    private final InterfaceC0540 f3994044A044A;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψξξψψξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager$initialize$2$1", f = "InMobileStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0563 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ъ044A044A044A044Aъ044A, reason: contains not printable characters */
        public int f3995044A044A044A044A044A;

        public C0563(Continuation<? super C0563> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: Ѿ047E047EѾѾ047EѾ, reason: contains not printable characters */
        public static int m10518047E047E047E() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѿ047EѾ047EѾ047EѾ, reason: contains not printable characters */
        public static int m10519047E047E047E() {
            return 0;
        }

        /* JADX INFO: renamed from: ѾѾ047EѾѾ047EѾ, reason: contains not printable characters */
        public static int m10520047E047E() {
            return 48;
        }

        /* JADX INFO: renamed from: ѾѾѾ047EѾ047EѾ, reason: contains not printable characters */
        public static int m10521047E047E() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM10520047E047E = ((m10520047E047E() + m10518047E047E047E()) * m10520047E047E()) % m10521047E047E();
            m10519047E047E047E();
            C0563 c0563 = C0562.this.new C0563(continuation);
            int iM10520047E047E2 = m10520047E047E();
            int iM10518047E047E047E = m10518047E047E047E();
            int iM10520047E047E3 = m10520047E047E();
            int iM10518047E047E047E2 = (iM10520047E047E3 * (m10518047E047E047E() + iM10520047E047E3)) % m10521047E047E();
            int iM10520047E047E4 = ((iM10520047E047E2 + iM10518047E047E047E) * m10520047E047E()) % m10521047E047E();
            m10519047E047E047E();
            return c0563;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            CoroutineScope coroutineScope2 = coroutineScope;
            if (((m10520047E047E() + m10518047E047E047E()) * m10520047E047E()) % m10521047E047E() != m10519047E047E047E()) {
                int iM10520047E047E = m10520047E047E();
                int iM10518047E047E047E = (iM10520047E047E * (m10518047E047E047E() + iM10520047E047E)) % m10521047E047E();
            }
            Object objM10522040704070407 = m10522040704070407(coroutineScope2, continuation);
            int iM10520047E047E2 = ((m10520047E047E() + m10518047E047E047E()) * m10520047E047E()) % m10521047E047E();
            m10519047E047E047E();
            return objM10522040704070407;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3995044A044A044A044A044A != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0562.m10504040704070407(C0562.this).mo10430046B046B046B();
            Unit unit = Unit.INSTANCE;
            int iM10520047E047E = m10520047E047E();
            int iM10518047E047E047E = (iM10520047E047E * (m10518047E047E047E() + iM10520047E047E)) % m10521047E047E();
            int iM10520047E047E2 = m10520047E047E();
            if ((iM10520047E047E2 * (m10518047E047E047E() + iM10520047E047E2)) % m10521047E047E() != 0) {
                int iM10520047E047E3 = ((m10520047E047E() + m10518047E047E047E()) * m10520047E047E()) % m10521047E047E();
                m10519047E047E047E();
            }
            return unit;
        }

        /* JADX INFO: renamed from: Ї04070407ЇЇ0407Ї, reason: contains not printable characters */
        public final Object m10522040704070407(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM10520047E047E = m10520047E047E();
            int iM10520047E047E2 = m10520047E047E();
            int iM10518047E047E047E = (iM10520047E047E2 * (m10518047E047E047E() + iM10520047E047E2)) % m10521047E047E();
            int iM10518047E047E047E2 = ((iM10520047E047E + m10518047E047E047E()) * m10520047E047E()) % m10521047E047E();
            int iM10520047E047E3 = m10520047E047E();
            int iM10518047E047E047E3 = (iM10520047E047E3 * (m10518047E047E047E() + iM10520047E047E3)) % m10521047E047E();
            m10519047E047E047E();
            return ((C0563) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψξψψψξψ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager", f = "InMobileStateManager.kt", i = {0, 0, 1, 1}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, 159}, m = "destroyLocalState", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C0564 extends ContinuationImpl {

        /* JADX INFO: renamed from: ъ044Aъъъъ044A, reason: contains not printable characters */
        public Object f3998044A044A;

        /* JADX INFO: renamed from: ъъ044Aъъъ044A, reason: contains not printable characters */
        public /* synthetic */ Object f3999044A044A;

        /* JADX INFO: renamed from: ъъъ044Aъъ044A, reason: contains not printable characters */
        public int f4000044A044A;

        /* JADX INFO: renamed from: ъъъъъъ044A, reason: contains not printable characters */
        public Object f4001044A;

        public C0564(Continuation<? super C0564> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѿ047E047EѾ047EѾѾ, reason: contains not printable characters */
        public static int m10523047E047E047E() {
            return 16;
        }

        /* JADX INFO: renamed from: Ѿ047EѾ047E047EѾѾ, reason: contains not printable characters */
        public static int m10524047E047E047E() {
            return 2;
        }

        /* JADX INFO: renamed from: ѾѾ047E047E047EѾѾ, reason: contains not printable characters */
        public static int m10525047E047E047E() {
            return 0;
        }

        /* JADX INFO: renamed from: ѾѾѾ047E047EѾѾ, reason: contains not printable characters */
        public static int m10526047E047E() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f3999044A044A = obj;
            int iM10523047E047E047E = m10523047E047E047E();
            int iM10526047E047E = (iM10523047E047E047E * (m10526047E047E() + iM10523047E047E047E)) % m10524047E047E047E();
            this.f4000044A044A |= Integer.MIN_VALUE;
            int iM10523047E047E047E2 = ((m10523047E047E047E() + m10526047E047E()) * m10523047E047E047E()) % m10524047E047E047E();
            m10525047E047E047E();
            return C0562.this.m10515040704070407(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψψξψψξψ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager", f = "InMobileStateManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, 76}, m = "initialize", n = {"this", "accountGuid", "serverKeys", "applicationId", "advertisingId", "$this$withLock_u24default$iv", "launchRsaKeyGeneration", "this", "accountGuid", "serverKeys", "applicationId", "advertisingId", "$this$withLock_u24default$iv", "launchRsaKeyGeneration"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"})
    public static final class C0565 extends ContinuationImpl {

        /* JADX INFO: renamed from: ъ044A044A044Aъъ044A, reason: contains not printable characters */
        public Object f4002044A044A044A044A;

        /* JADX INFO: renamed from: ъ044A044Aъ044Aъ044A, reason: contains not printable characters */
        public boolean f4003044A044A044A044A;

        /* JADX INFO: renamed from: ъ044Aъ044Aъъ044A, reason: contains not printable characters */
        public Object f4005044A044A044A;

        /* JADX INFO: renamed from: ъ044Aъъ044Aъ044A, reason: contains not printable characters */
        public Object f4006044A044A044A;

        /* JADX INFO: renamed from: ъъ044A044A044Aъ044A, reason: contains not printable characters */
        public int f4007044A044A044A044A;

        /* JADX INFO: renamed from: ъъ044A044Aъъ044A, reason: contains not printable characters */
        public Object f4008044A044A044A;

        /* JADX INFO: renamed from: ъъ044Aъ044Aъ044A, reason: contains not printable characters */
        public Object f4009044A044A044A;

        /* JADX INFO: renamed from: ъъъ044A044Aъ044A, reason: contains not printable characters */
        public /* synthetic */ Object f4010044A044A044A;

        /* JADX INFO: renamed from: ъъъъ044Aъ044A, reason: contains not printable characters */
        public Object f4011044A044A;

        public C0565(Continuation<? super C0565> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѿ047E047E047E047EѾѾ, reason: contains not printable characters */
        public static int m10527047E047E047E047E() {
            return 12;
        }

        /* JADX INFO: renamed from: Ѿ047EѾѾѾ047EѾ, reason: contains not printable characters */
        public static int m10528047E047E() {
            return 2;
        }

        /* JADX INFO: renamed from: ѾѾѾѾѾ047EѾ, reason: contains not printable characters */
        public static int m10529047E() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iM10527047E047E047E047E = m10527047E047E047E047E();
            int iM10529047E = (iM10527047E047E047E047E * (m10529047E() + iM10527047E047E047E047E)) % m10528047E047E();
            this.f4010044A044A044A = obj;
            this.f4007044A044A044A044A |= Integer.MIN_VALUE;
            int iM10527047E047E047E047E2 = m10527047E047E047E047E();
            if ((iM10527047E047E047E047E2 * (m10529047E() + iM10527047E047E047E047E2)) % m10528047E047E() != 0) {
                int iM10527047E047E047E047E3 = m10527047E047E047E047E();
                int iM10529047E2 = (iM10527047E047E047E047E3 * (m10529047E() + iM10527047E047E047E047E3)) % m10528047E047E();
            }
            return C0562.this.m10514040704070407(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψψψξψξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.InMobileStateManager$initialize$2$2", f = "InMobileStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nInMobileStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager$initialize$2$2\n+ 2 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n77#2:197\n800#3,11:198\n*S KotlinDebug\n*F\n+ 1 InMobileStateManager.kt\ncom/inmobile/sse/core/InMobileStateManager$initialize$2$2\n*L\n89#1:197\n89#1:198,11\n*E\n"})
    public static final class C0566 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ъ044Aъъъ044A044A, reason: contains not printable characters */
        public int f4012044A044A044A;

        public C0566(Continuation<? super C0566> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: Ѿ047E047E047EѾ047EѾ, reason: contains not printable characters */
        public static int m10530047E047E047E047E() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѿ047EѾѾ047E047EѾ, reason: contains not printable characters */
        public static int m10531047E047E047E() {
            return 0;
        }

        /* JADX INFO: renamed from: ѾѾ047E047EѾ047EѾ, reason: contains not printable characters */
        public static int m10532047E047E047E() {
            return 92;
        }

        /* JADX INFO: renamed from: ѾѾѾѾ047E047EѾ, reason: contains not printable characters */
        public static int m10533047E047E() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0566 c0566 = new C0566(continuation);
            int iM10532047E047E047E = m10532047E047E047E();
            int iM10530047E047E047E047E = (iM10532047E047E047E * (m10530047E047E047E047E() + iM10532047E047E047E)) % m10533047E047E();
            if (((m10532047E047E047E() + m10530047E047E047E047E()) * m10532047E047E047E()) % m10533047E047E() != m10531047E047E047E()) {
                int iM10532047E047E047E2 = ((m10532047E047E047E() + m10530047E047E047E047E()) * m10532047E047E047E()) % m10533047E047E();
                m10531047E047E047E();
            }
            return c0566;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM10532047E047E047E = m10532047E047E047E();
            int iM10530047E047E047E047E = (iM10532047E047E047E * (m10530047E047E047E047E() + iM10532047E047E047E)) % m10533047E047E();
            return m1053404070407(coroutineScope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f4012044A044A044A != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0584.C0586 c0586 = C0584.f4087044A044A044A044A;
            int iM10532047E047E047E = m10532047E047E047E();
            int iM10530047E047E047E047E = (iM10532047E047E047E * (m10530047E047E047E047E() + iM10532047E047E047E)) % m10533047E047E();
            Set setM10611040704070407 = C0584.m10611040704070407();
            ArrayList arrayList = new ArrayList();
            int iM10532047E047E047E2 = m10532047E047E047E();
            if ((iM10532047E047E047E2 * (m10530047E047E047E047E() + iM10532047E047E047E2)) % m10533047E047E() != 0) {
                int iM10532047E047E047E3 = m10532047E047E047E();
                int iM10530047E047E047E047E2 = (iM10532047E047E047E3 * (m10530047E047E047E047E() + iM10532047E047E047E3)) % m10533047E047E();
            }
            for (Object obj2 : setM10611040704070407) {
                if (obj2 instanceof InterfaceC0568) {
                    arrayList.add(obj2);
                }
            }
            InterfaceC0568 interfaceC0568 = (InterfaceC0568) ((InterfaceC0578) CollectionsKt.firstOrNull((List) arrayList));
            if (interfaceC0568 != null) {
                interfaceC0568.m10536046B046B046B();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЇЇЇ0407Ї0407Ї, reason: contains not printable characters */
        public final Object m1053404070407(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C0566) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξξξξψψ$ψψψψψξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/core/InMobileStateManager$Companion;", "", "()V", "greyBoxKeyInitParams", "", "greyBoxKeyInstructionSetReceived", "greyBoxKeyRegisteredState", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0567 {
        private C0567() {
        }

        public /* synthetic */ C0567(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C0567 c0567 = new C0567(null);
        int i = f3983040B040B040B040B040B;
        int i2 = f3986047E;
        int i3 = i * (i + i2);
        int i4 = f3987047E;
        if (i3 % i4 != 0) {
            f3983040B040B040B040B040B = 2;
            f3984040B040B040B040B040B = 2;
        }
        f3985044A044A044A = c0567;
        int i5 = f3983040B040B040B040B040B;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            int iM10507047E047E = m10507047E047E();
            f3983040B040B040B040B040B = iM10507047E047E;
            f3984040B040B040B040B040B = 71;
            if (((f3986047E + iM10507047E047E) * iM10507047E047E) % f3987047E != 71) {
                f3983040B040B040B040B040B = m10507047E047E();
                f3984040B040B040B040B040B = m10507047E047E();
            }
        }
    }

    public C0562(CoroutineScope scope, C0536 storage, InterfaceC0540 crypto, C0576 migrationManager) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(crypto, "crypto");
        Intrinsics.checkNotNullParameter(migrationManager, "migrationManager");
        this.f3991044A044A044A = scope;
        this.f3988044A044A044A044A = storage;
        this.f3994044A044A = crypto;
        this.f3990044A044A044A = migrationManager;
        this.f3992044A044A044A = MutexKt.Mutex$default(false, 1, null);
        this.f3993044A044A044A = C0513.m102790467046704670467(storage);
    }

    /* JADX INFO: renamed from: Ї0407Ї0407Ї0407Ї, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC0540 m10504040704070407(C0562 c0562) {
        int i = f3983040B040B040B040B040B;
        int i2 = f3986047E;
        int i3 = (i + i2) * i;
        int i4 = f3987047E;
        if (i3 % i4 != f3984040B040B040B040B040B) {
            f3983040B040B040B040B040B = 92;
            f3984040B040B040B040B040B = 49;
        }
        int i5 = f3983040B040B040B040B040B;
        if (((i2 + i5) * i5) % i4 != f3984040B040B040B040B040B) {
            f3983040B040B040B040B040B = m10507047E047E();
            f3984040B040B040B040B040B = 44;
        }
        return c0562.f3994044A044A;
    }

    /* JADX INFO: renamed from: ЇЇ0407040704070407Ї, reason: contains not printable characters */
    private final void m105050407040704070407(ServerKeys serverKeys) throws InMobileFailedException {
        byte[] bArrM11267047F047F047F = C0709.m11267047F047F047F("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAtWAU5R4madXmWy+9j0oUvJU6g0+2e3YZHAFOoYwj55g0j9f2FIbgdKWzSu/6re7NodctM+uuDV2WPp1s9t1Z+eJnvxU6Xv0mkM4wHbD78aqw+HHPQrw2JSbbQZcUzUgjwrBgca2cyEWnxuXeGt3SJDJJGvt6t5xWYApZLxH7x+Wf51LWHSaDME1I/aMKD+UbweN/ZH8QlO1dfXDaCzfB1ZPegpoIXV1NkrYBrA5tWsqVwaI725RMo7Lxy8Fb9T7nn8Hx76/SwysNVfMIQkDcBywWPPMfetuPZCeLiVgCClrpfyzz80cHVlK4UO+XPLmYgiTiRdoAPg2qj0IPKNvqrQIDAQAB");
        byte[] bArrM11267047F047F047F2 = C0709.m11267047F047F047F(serverKeys.getSignature());
        String str = serverKeys.getSigningPubKey() + serverKeys.getEncryptionPubKey() + "\n";
        int i = f3983040B040B040B040B040B;
        if (((f3986047E + i) * i) % f3987047E != f3984040B040B040B040B040B) {
            f3983040B040B040B040B040B = 95;
            f3984040B040B040B040B040B = m10507047E047E();
        }
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        boolean zMo10432046B046B046B = this.f3994044A044A.mo10432046B046B046B(bArrM11267047F047F047F, bytes, bArrM11267047F047F047F2);
        if (!zMo10432046B046B046B) {
            byte[] bytes2 = (serverKeys.getSigningPubKey() + serverKeys.getEncryptionPubKey()).getBytes(charset);
            int i2 = f3983040B040B040B040B040B;
            if ((i2 * (f3986047E + i2)) % f3987047E != 0) {
                f3983040B040B040B040B040B = m10507047E047E();
                f3984040B040B040B040B040B = m10507047E047E();
            }
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            InterfaceC0540 interfaceC0540 = this.f3994044A044A;
            int i3 = f3983040B040B040B040B040B;
            if ((i3 * (f3986047E + i3)) % f3987047E != 0) {
                f3983040B040B040B040B040B = 23;
                f3984040B040B040B040B040B = 32;
            }
            zMo10432046B046B046B = interfaceC0540.mo10426046B046B046B046B(bArrM11267047F047F047F, bytes2, bArrM11267047F047F047F2);
        }
        if (!zMo10432046B046B046B) {
            throw new InMobileFailedException(MMEConstants.INTERNAL_ERROR, "Failed to verify the server keys");
        }
    }

    /* JADX INFO: renamed from: ЇЇЇЇ04070407Ї, reason: contains not printable characters */
    public static /* synthetic */ Object m1050604070407(C0562 c0562, String str, ServerKeys serverKeys, String str2, String str3, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        int i2 = f3983040B040B040B040B040B;
        int i3 = (f3986047E + i2) * i2;
        int i4 = f3987047E;
        if ((i2 * (m10509047E047E() + i2)) % f3987047E != 0) {
            f3983040B040B040B040B040B = m10507047E047E();
            f3984040B040B040B040B040B = m10507047E047E();
        }
        if (i3 % i4 != 0) {
            f3983040B040B040B040B040B = 71;
            f3984040B040B040B040B040B = m10507047E047E();
        }
        if ((i & 16) != 0) {
            z = true;
        }
        int i5 = f3983040B040B040B040B040B;
        if (((f3986047E + i5) * i5) % f3987047E != f3984040B040B040B040B040B) {
            f3983040B040B040B040B040B = m10507047E047E();
            f3984040B040B040B040B040B = m10507047E047E();
        }
        return c0562.m10514040704070407(str, serverKeys, str2, str3, z, continuation);
    }

    /* JADX INFO: renamed from: Ѿ047E047EѾѾѾѾ, reason: contains not printable characters */
    public static int m10507047E047E() {
        return 91;
    }

    /* JADX INFO: renamed from: Ѿ047EѾ047EѾѾѾ, reason: contains not printable characters */
    public static int m10508047E047E() {
        return 2;
    }

    /* JADX INFO: renamed from: ѾѾ047E047EѾѾѾ, reason: contains not printable characters */
    public static int m10509047E047E() {
        return 1;
    }

    /* JADX INFO: renamed from: ѾѾѾ047EѾѾѾ, reason: contains not printable characters */
    public static int m10510047E() {
        return 0;
    }

    /* JADX INFO: renamed from: Ї040704070407Ї0407Ї, reason: contains not printable characters */
    public final C0570 m105110407040704070407() throws InMobileFailedException {
        if (!this.f3989044A044A044A044A) {
            throw new InMobileFailedException(MMEConstants.NOT_INITIALIZED, "The device is not initialized");
        }
        C0570 c0570 = (C0570) C0513.m102800467046704670467(this.f3993044A044A044A, "s_initParams", C0570.f4015044A044A044A.m1055104070407());
        if (c0570 != null) {
            return c0570;
        }
        int i = f3983040B040B040B040B040B;
        int i2 = f3986047E;
        int i3 = f3987047E;
        int i4 = ((i + i2) * i) % i3;
        if (((i2 + i) * i) % i3 != f3984040B040B040B040B040B) {
            f3983040B040B040B040B040B = m10507047E047E();
            f3984040B040B040B040B040B = 1;
        }
        if (i4 != f3984040B040B040B040B040B) {
            f3983040B040B040B040B040B = m10507047E047E();
            f3984040B040B040B040B040B = m10507047E047E();
            int i5 = f3983040B040B040B040B040B;
            if (((f3986047E + i5) * i5) % m10508047E047E() != m10510047E()) {
                f3983040B040B040B040B040B = 11;
                f3984040B040B040B040B040B = 48;
            }
        }
        throw new InMobileFailedException(MMEConstants.NOT_INITIALIZED, "The device is not initialized");
    }

    /* JADX INFO: renamed from: Ї04070407Ї04070407Ї, reason: contains not printable characters */
    public final boolean m105120407040704070407() {
        Object objM7411constructorimpl;
        Boolean boolMo1043704670467 = this.f3993044A044A044A.mo1043704670467("b_registeredState");
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(boolMo1043704670467, bool);
        int i = f3983040B040B040B040B040B;
        if (((f3986047E + i) * i) % f3987047E != f3984040B040B040B040B040B) {
            f3983040B040B040B040B040B = 68;
            f3984040B040B040B040B040B = m10507047E047E();
        }
        boolean zAreEqual2 = Intrinsics.areEqual(this.f3993044A044A044A.mo1043704670467("b_instructionSetReceived"), bool);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(this.f3994044A044A.mo10429046B046B046B046B());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
        boolean zM7418isSuccessimpl = Result.m7418isSuccessimpl(objM7411constructorimpl);
        if (zAreEqual) {
            int i2 = f3983040B040B040B040B040B;
            if ((i2 * (f3986047E + i2)) % f3987047E != 0) {
                f3983040B040B040B040B040B = 7;
                f3984040B040B040B040B040B = 6;
            }
            if (zAreEqual2 && zM7418isSuccessimpl) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ї0407Ї040704070407Ї, reason: contains not printable characters */
    public final void m105130407040704070407() {
        InterfaceC0541 interfaceC0541 = this.f3993044A044A044A;
        int i = f3983040B040B040B040B040B;
        int i2 = f3986047E;
        int i3 = f3987047E;
        if (((i + i2) * i) % i3 != f3984040B040B040B040B040B) {
            if ((i * (i2 + i)) % i3 != 0) {
                f3983040B040B040B040B040B = 66;
                f3984040B040B040B040B040B = m10507047E047E();
            }
            f3983040B040B040B040B040B = 68;
            f3984040B040B040B040B040B = 1;
        }
        interfaceC0541.mo10436046704670467("b_instructionSetReceived", true);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00fc A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:16:0x0064, B:35:0x00f5, B:37:0x00fc, B:38:0x0116, B:43:0x0142, B:48:0x018f, B:52:0x01b3, B:53:0x01c0), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    /* JADX WARN: Code duplicated, block: B:45:0x017a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0185  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: Ї0407ЇЇ04070407Ї, reason: contains not printable characters */
    public final Object m10514040704070407(String str, ServerKeys serverKeys, String str2, String str3, boolean z, Continuation<? super Unit> continuation) throws Throwable {
        C0565 c0565;
        Mutex mutex;
        ServerKeys serverKeys2;
        String str4;
        String str5;
        C0562 c0562;
        boolean z2;
        String str6;
        Mutex mutex2;
        String str7;
        String str8;
        String str9;
        C0562 c0563;
        int i;
        C0570 c0570;
        InterfaceC0541 interfaceC0541;
        C0570.C0571 c0571;
        int i2;
        int i3;
        if (continuation instanceof C0565) {
            c0565 = (C0565) continuation;
            int i4 = c0565.f4007044A044A044A044A;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0565.f4007044A044A044A044A = i4 - Integer.MIN_VALUE;
            } else {
                c0565 = new C0565(continuation);
            }
        } else {
            c0565 = new C0565(continuation);
        }
        Object obj = c0565.f4010044A044A044A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c0565.f4007044A044A044A044A;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.f3992044A044A044A;
                c0565.f4005044A044A044A = this;
                c0565.f4008044A044A044A = str;
                serverKeys2 = serverKeys;
                c0565.f4002044A044A044A044A = serverKeys2;
                str4 = str2;
                c0565.f4011044A044A = str4;
                str5 = str3;
                c0565.f4006044A044A044A = str5;
                c0565.f4009044A044A044A = mutex;
                c0565.f4003044A044A044A044A = z;
                c0565.f4007044A044A044A044A = 1;
                if (mutex.lock(null, c0565) != coroutine_suspended) {
                    c0562 = this;
                    z2 = z;
                    str6 = str;
                }
                return coroutine_suspended;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((f3983040B040B040B040B040B + m10509047E047E()) * f3983040B040B040B040B040B) % f3987047E != f3984040B040B040B040B040B) {
                    f3983040B040B040B040B040B = 46;
                    f3984040B040B040B040B040B = m10507047E047E();
                }
                z2 = c0565.f4003044A044A044A044A;
                mutex2 = (Mutex) c0565.f4009044A044A044A;
                str8 = (String) c0565.f4006044A044A044A;
                str7 = (String) c0565.f4011044A044A;
                serverKeys2 = (ServerKeys) c0565.f4002044A044A044A044A;
                str9 = (String) c0565.f4008044A044A044A;
                c0563 = (C0562) c0565.f4005044A044A044A;
                try {
                    ResultKt.throwOnFailure(obj);
                    c0563.f3990044A044A044A.m105740429042904290429();
                    if (z2) {
                        BuildersKt__Builders_commonKt.launch$default(c0563.f3991044A044A044A, null, null, c0563.new C0563(null), 3, null);
                    }
                    CoroutineScope coroutineScope = c0563.f3991044A044A044A;
                    C0566 c0566 = new C0566(null);
                    i = f3983040B040B040B040B040B;
                    if (((f3986047E + i) * i) % f3987047E != f3984040B040B040B040B040B) {
                        f3983040B040B040B040B040B = 26;
                        f3984040B040B040B040B040B = 72;
                    }
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, c0566, 3, null);
                    String str10 = str9;
                    c0570 = new C0570(str10, C0709.m11267047F047F047F(serverKeys2.getEncryptionPubKey()), C0709.m11267047F047F047F(serverKeys2.getSigningPubKey()), str7, str8);
                    interfaceC0541 = c0563.f3993044A044A044A;
                    c0571 = C0570.f4015044A044A044A;
                    if (!Intrinsics.areEqual(c0570, C0513.m102800467046704670467(interfaceC0541, "s_initParams", c0571.m1055104070407()))) {
                        i2 = f3983040B040B040B040B040B;
                        if ((i2 * (f3986047E + i2)) % f3987047E != 0) {
                            f3983040B040B040B040B040B = 81;
                            f3984040B040B040B040B040B = m10507047E047E();
                        }
                        C0513.m1027804670467046704670467(c0563.f3993044A044A044A, "s_initParams", c0570, c0571.m1055104070407());
                        InterfaceC0541 interfaceC0542 = c0563.f3993044A044A044A;
                        i3 = f3983040B040B040B040B040B;
                        if (((f3986047E + i3) * i3) % f3987047E != f3984040B040B040B040B040B) {
                            f3983040B040B040B040B040B = m10507047E047E();
                            f3984040B040B040B040B040B = m10507047E047E();
                        }
                        interfaceC0542.mo10436046704670467("b_instructionSetReceived", false);
                        c0563.f3993044A044A044A.mo10436046704670467("b_registeredState", false);
                    }
                    c0563.f3989044A044A044A044A = true;
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            z2 = c0565.f4003044A044A044A044A;
            Mutex mutex3 = (Mutex) c0565.f4009044A044A044A;
            String str11 = (String) c0565.f4006044A044A044A;
            str4 = (String) c0565.f4011044A044A;
            ServerKeys serverKeys3 = (ServerKeys) c0565.f4002044A044A044A044A;
            str6 = (String) c0565.f4008044A044A044A;
            c0562 = (C0562) c0565.f4005044A044A044A;
            ResultKt.throwOnFailure(obj);
            str5 = str11;
            serverKeys2 = serverKeys3;
            mutex = mutex3;
            c0562.m105050407040704070407(serverKeys2);
            C0536 c0536 = c0562.f3988044A044A044A044A;
            int i6 = f3983040B040B040B040B040B;
            if (((f3986047E + i6) * i6) % f3987047E != f3984040B040B040B040B040B) {
                f3983040B040B040B040B040B = 83;
                f3984040B040B040B040B040B = 33;
            }
            c0565.f4005044A044A044A = c0562;
            c0565.f4008044A044A044A = str6;
            c0565.f4002044A044A044A044A = serverKeys2;
            c0565.f4011044A044A = str4;
            c0565.f4006044A044A044A = str5;
            c0565.f4009044A044A044A = mutex;
            c0565.f4003044A044A044A044A = z2;
            c0565.f4007044A044A044A044A = 2;
            if (c0536.m1039604670467046704670467(c0565) != coroutine_suspended) {
                mutex2 = mutex;
                str7 = str4;
                str8 = str5;
                str9 = str6;
                c0563 = c0562;
                c0563.f3990044A044A044A.m105740429042904290429();
                if (z2) {
                    BuildersKt__Builders_commonKt.launch$default(c0563.f3991044A044A044A, null, null, c0563.new C0563(null), 3, null);
                }
                CoroutineScope coroutineScope2 = c0563.f3991044A044A044A;
                C0566 c0567 = new C0566(null);
                i = f3983040B040B040B040B040B;
                if (((f3986047E + i) * i) % f3987047E != f3984040B040B040B040B040B) {
                    f3983040B040B040B040B040B = 26;
                    f3984040B040B040B040B040B = 72;
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, c0567, 3, null);
                String str12 = str9;
                c0570 = new C0570(str12, C0709.m11267047F047F047F(serverKeys2.getEncryptionPubKey()), C0709.m11267047F047F047F(serverKeys2.getSigningPubKey()), str7, str8);
                interfaceC0541 = c0563.f3993044A044A044A;
                c0571 = C0570.f4015044A044A044A;
                if (!Intrinsics.areEqual(c0570, C0513.m102800467046704670467(interfaceC0541, "s_initParams", c0571.m1055104070407()))) {
                    i2 = f3983040B040B040B040B040B;
                    if ((i2 * (f3986047E + i2)) % f3987047E != 0) {
                        f3983040B040B040B040B040B = 81;
                        f3984040B040B040B040B040B = m10507047E047E();
                    }
                    C0513.m1027804670467046704670467(c0563.f3993044A044A044A, "s_initParams", c0570, c0571.m1055104070407());
                    InterfaceC0541 interfaceC0543 = c0563.f3993044A044A044A;
                    i3 = f3983040B040B040B040B040B;
                    if (((f3986047E + i3) * i3) % f3987047E != f3984040B040B040B040B040B) {
                        f3983040B040B040B040B040B = m10507047E047E();
                        f3984040B040B040B040B040B = m10507047E047E();
                    }
                    interfaceC0543.mo10436046704670467("b_instructionSetReceived", false);
                    c0563.f3993044A044A044A.mo10436046704670467("b_registeredState", false);
                }
                c0563.f3989044A044A044A044A = true;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX INFO: renamed from: ЇЇ04070407Ї0407Ї, reason: contains not printable characters */
    public final Object m10515040704070407(Continuation<? super Unit> continuation) throws Throwable {
        C0564 c0564;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        C0562 c0562;
        int i;
        if (continuation instanceof C0564) {
            c0564 = (C0564) continuation;
            int i2 = c0564.f4000044A044A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0564.f4000044A044A = i2 - Integer.MIN_VALUE;
                int i3 = f3983040B040B040B040B040B;
                if ((i3 * (f3986047E + i3)) % f3987047E != 0) {
                    f3983040B040B040B040B040B = 18;
                    f3984040B040B040B040B040B = m10507047E047E();
                }
            } else {
                c0564 = new C0564(continuation);
            }
        } else {
            c0564 = new C0564(continuation);
        }
        Object obj = c0564.f3999044A044A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c0564.f4000044A044A;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.f3992044A044A044A;
                c0564.f4001044A = this;
                c0564.f3998044A044A = mutex;
                c0564.f4000044A044A = 1;
                if (mutex.lock(null, c0564) == coroutine_suspended) {
                    int i5 = f3983040B040B040B040B040B;
                    if (((f3986047E + i5) * i5) % f3987047E != f3984040B040B040B040B040B) {
                        f3983040B040B040B040B040B = m10507047E047E();
                        f3984040B040B040B040B040B = m10507047E047E();
                        return coroutine_suspended;
                    }
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c0564.f3998044A044A;
                c0562 = (C0562) c0564.f4001044A;
                try {
                    ResultKt.throwOnFailure(obj);
                    c0562.f3989044A044A044A044A = false;
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    i = f3983040B040B040B040B040B;
                    if (((f3986047E + i) * i) % f3987047E != f3984040B040B040B040B040B) {
                        f3983040B040B040B040B040B = m10507047E047E();
                        f3984040B040B040B040B040B = m10507047E047E();
                    }
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) c0564.f3998044A044A;
            C0562 c0563 = (C0562) c0564.f4001044A;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            this = c0563;
            this.f3994044A044A.mo10433046B046B();
            C0536 c0536 = this.f3988044A044A044A044A;
            c0564.f4001044A = this;
            c0564.f3998044A044A = mutex;
            c0564.f4000044A044A = 2;
            if (c0536.m103970467046704670467(c0564) != coroutine_suspended) {
                c0562 = this;
                mutex2 = mutex;
                c0562.f3989044A044A044A044A = false;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.unlock(null);
            i = f3983040B040B040B040B040B;
            if (((f3986047E + i) * i) % f3987047E != f3984040B040B040B040B040B) {
                f3983040B040B040B040B040B = m10507047E047E();
                f3984040B040B040B040B040B = m10507047E047E();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ЇЇ0407Ї04070407Ї, reason: contains not printable characters */
    public final boolean m10516040704070407() {
        boolean z = this.f3989044A044A044A044A;
        int i = f3983040B040B040B040B040B;
        if (((f3986047E + i) * i) % f3987047E != f3984040B040B040B040B040B) {
            f3983040B040B040B040B040B = m10507047E047E();
            f3984040B040B040B040B040B = 31;
        }
        return z;
    }

    /* JADX INFO: renamed from: ЇЇЇ040704070407Ї, reason: contains not printable characters */
    public final void m10517040704070407() {
        int i = f3983040B040B040B040B040B;
        if ((i * (f3986047E + i)) % f3987047E != 0) {
            f3983040B040B040B040B040B = 38;
            f3984040B040B040B040B040B = 53;
        }
        this.f3993044A044A044A.mo10436046704670467("b_registeredState", true);
    }
}
