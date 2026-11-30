package rrdmyaixwdidvtq;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.inmobile.InMobileFailedException;
import com.inmobile.MMEConstants;
import com.inmobile.MMEControllerSuspendable;
import com.inmobile.MMENetworking;
import com.inmobile.MMESuspendable;
import com.inmobile.MMEWrapperSuspendable;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jivesoftware.smackx.bookmarks.Bookmarks;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψξξψ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001dB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00101\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u00106\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010;\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010@\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010E\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010J\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\"\u0010Q\u001a\u0010\u0012\f\u0012\n P*\u0004\u0018\u00010O0O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0017\u0010T\u001a\u00020S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0014\u0010X\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0017\u0010[\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010`\u001a\u00020_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006e"}, d2 = {"Lcom/inmobile/sse/core/MMECore;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "initProviders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/api/ApiCore;", AssuranceConstants.BlobKeys.UPLOAD_PATH_API, "Lcom/inmobile/sse/core/api/ApiCore;", "getApi", "()Lcom/inmobile/sse/core/api/ApiCore;", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "Lcom/inmobile/sse/core/crypto/ICrypto;", "crypto", "Lcom/inmobile/sse/core/crypto/ICrypto;", "getCrypto", "()Lcom/inmobile/sse/core/crypto/ICrypto;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "getDataManager", "()Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/sse/core/api/EntitlementsService;", "entitlements", "Lcom/inmobile/sse/core/api/EntitlementsService;", "Lcom/inmobile/sse/core/MigrationManager;", "migrationManager", "Lcom/inmobile/sse/core/MigrationManager;", "Lcom/inmobile/sse/MMECommon;", "mmeCommon", "Lcom/inmobile/sse/MMECommon;", "getMmeCommon", "()Lcom/inmobile/sse/MMECommon;", "Lcom/inmobile/MMEControllerSuspendable;", "mmeControllerSuspendable", "Lcom/inmobile/MMEControllerSuspendable;", "getMmeControllerSuspendable", "()Lcom/inmobile/MMEControllerSuspendable;", "Lcom/inmobile/MMENetworking;", "mmeNetworking", "Lcom/inmobile/MMENetworking;", "getMmeNetworking", "()Lcom/inmobile/MMENetworking;", "Lcom/inmobile/MMESuspendable;", "mmeSuspendable", "Lcom/inmobile/MMESuspendable;", "getMmeSuspendable", "()Lcom/inmobile/MMESuspendable;", "Lcom/inmobile/sse/MMEWrapperCommon;", "mmeWrapperCommon", "Lcom/inmobile/sse/MMEWrapperCommon;", "getMmeWrapperCommon", "()Lcom/inmobile/sse/MMEWrapperCommon;", "Lcom/inmobile/MMEWrapperSuspendable;", "mmeWrapperSuspendable", "Lcom/inmobile/MMEWrapperSuspendable;", "getMmeWrapperSuspendable", "()Lcom/inmobile/MMEWrapperSuspendable;", "Lcom/inmobile/sse/networking/NetworkRequestService;", "network", "Lcom/inmobile/sse/networking/NetworkRequestService;", "getNetwork", "()Lcom/inmobile/sse/networking/NetworkRequestService;", "Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "opaqueObjectCore", "Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "getOpaqueObjectCore", "()Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "secureStores", "Ljava/util/List;", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializer", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "getSerializer", "()Lcom/inmobile/sse/serialization/JsonSerializationService;", "sharedPrefs", "Landroid/content/SharedPreferences;", "Lcom/inmobile/sse/core/InMobileStateManager;", "stateManager", "Lcom/inmobile/sse/core/InMobileStateManager;", "getStateManager", "()Lcom/inmobile/sse/core/InMobileStateManager;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", Bookmarks.ELEMENT, "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "getStorage", "()Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMMECore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECore.kt\ncom/inmobile/sse/core/MMECore\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,176:1\n11335#2:177\n11670#2,3:178\n49#3,4:181\n*S KotlinDebug\n*F\n+ 1 MMECore.kt\ncom/inmobile/sse/core/MMECore\n*L\n90#1:177\n90#1:178,3\n99#1:181,4\n*E\n"})
public final class C0584 {

    /* JADX INFO: renamed from: Р04200420РР0420Р, reason: contains not printable characters */
    private static final Set<Object> f4080042004200420;

    /* JADX INFO: renamed from: Р0420РРР0420Р, reason: contains not printable characters */
    private static Application f408104200420 = null;

    /* JADX INFO: renamed from: РР0420РР0420Р, reason: contains not printable characters */
    private static final Lazy<C0584> f408204200420;

    /* JADX INFO: renamed from: ж04360436жжжж, reason: contains not printable characters */
    public static int f408304360436 = 19;

    /* JADX INFO: renamed from: ж0436ж0436жжж, reason: contains not printable characters */
    public static int f408404360436 = 1;

    /* JADX INFO: renamed from: жж04360436жжж, reason: contains not printable characters */
    public static int f408504360436 = 2;

    /* JADX INFO: renamed from: жжж0436жжж, reason: contains not printable characters */
    public static int f40860436;

    /* JADX INFO: renamed from: ъъ044Aъ044A044A044A, reason: contains not printable characters */
    public static final C0586 f4087044A044A044A044A;

    /* JADX INFO: renamed from: Р0420042004200420РР, reason: contains not printable characters */
    private final C0579 f40880420042004200420;

    /* JADX INFO: renamed from: Р042004200420РРР, reason: contains not printable characters */
    private final C0576 f4089042004200420;

    /* JADX INFO: renamed from: Р04200420Р0420РР, reason: contains not printable characters */
    private final MMENetworking f4090042004200420;

    /* JADX INFO: renamed from: Р04200420РРРР, reason: contains not printable characters */
    private final C0720 f409104200420;

    /* JADX INFO: renamed from: Р0420Р04200420РР, reason: contains not printable characters */
    private final C0354 f4092042004200420;

    /* JADX INFO: renamed from: Р0420Р0420РРР, reason: contains not printable characters */
    private final C0536 f409304200420;

    /* JADX INFO: renamed from: Р0420РР0420РР, reason: contains not printable characters */
    private final C0492 f409404200420;

    /* JADX INFO: renamed from: Р0420РРРРР, reason: contains not printable characters */
    private final C0322 f40950420;

    /* JADX INFO: renamed from: РР042004200420РР, reason: contains not printable characters */
    private final MMEControllerSuspendable f4096042004200420;

    /* JADX INFO: renamed from: РР04200420РРР, reason: contains not printable characters */
    private final C0514 f409704200420;

    /* JADX INFO: renamed from: РР0420Р0420РР, reason: contains not printable characters */
    private final C0589 f409804200420;

    /* JADX INFO: renamed from: РР0420РРРР, reason: contains not printable characters */
    private final C0716 f40990420;

    /* JADX INFO: renamed from: РРР04200420РР, reason: contains not printable characters */
    private final MMESuspendable f410004200420;

    /* JADX INFO: renamed from: РРР0420РРР, reason: contains not printable characters */
    private final InterfaceC0540 f41010420;

    /* JADX INFO: renamed from: РРРР0420РР, reason: contains not printable characters */
    private final C0562 f41020420;

    /* JADX INFO: renamed from: РРРРР0420Р, reason: contains not printable characters */
    private final MMEWrapperSuspendable f41030420;

    /* JADX INFO: renamed from: ъ044A044Aъ044A044A044A, reason: contains not printable characters */
    private final Context f4104044A044A044A044A044A;

    /* JADX INFO: renamed from: ъ044Aъ044A044A044A044A, reason: contains not printable characters */
    private final SharedPreferences f4105044A044A044A044A044A;

    /* JADX INFO: renamed from: ъъ044A044A044A044A044A, reason: contains not printable characters */
    private final CoroutineScope f4106044A044A044A044A044A;

    /* JADX INFO: renamed from: ъъъ044A044A044A044A, reason: contains not printable characters */
    private final List<SharedPreferences> f4107044A044A044A044A;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψξξψ$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.MMECore$1", f = "MMECore.kt", i = {}, l = {167, 168}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: РРР0420Р0420Р, reason: contains not printable characters */
        public int f410904200420;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: ж04360436жж0436ж, reason: contains not printable characters */
        public static int m10629043604360436() {
            return 2;
        }

        /* JADX INFO: renamed from: ж0436жжж0436ж, reason: contains not printable characters */
        public static int m1063004360436() {
            return 42;
        }

        /* JADX INFO: renamed from: жж0436жж0436ж, reason: contains not printable characters */
        public static int m1063104360436() {
            return 1;
        }

        /* JADX INFO: renamed from: жжж0436ж0436ж, reason: contains not printable characters */
        public static int m1063204360436() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = C0584.this.new AnonymousClass1(continuation);
            int iM1063004360436 = m1063004360436();
            int iM1063104360436 = (iM1063004360436 * (m1063104360436() + iM1063004360436)) % m10629043604360436();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            if (((m1063004360436() + m1063104360436()) * m1063004360436()) % m10629043604360436() != m1063204360436() && ((m1063004360436() + m1063104360436()) * m1063004360436()) % m10629043604360436() != m1063204360436()) {
                int iM1063004360436 = ((m1063004360436() + m1063104360436()) * m1063004360436()) % m10629043604360436();
                m1063204360436();
            }
            return m1063304070407040704070407(coroutineScope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f410904200420;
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
            C0584 c0584 = C0584.this;
            this.f410904200420 = 1;
            if (C0584.m106080407040704070407(c0584, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            C0410 c0410 = C0410.f3287040E040E040E040E;
            int iM1063004360436 = m1063004360436();
            int iM1063104360436 = (iM1063004360436 * (m1063104360436() + iM1063004360436)) % m10629043604360436();
            int iM1063004360437 = ((m1063004360436() + m1063104360436()) * m1063004360436()) % m10629043604360436();
            m1063204360436();
            C0584 c0585 = C0584.this;
            this.f410904200420 = 2;
            if (c0410.m9840040004000400(c0585, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ї0407040704070407Ї0407, reason: contains not printable characters */
        public final Object m1063304070407040704070407(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(coroutineScope, continuation);
            Unit unit = Unit.INSTANCE;
            int iM1063004360436 = ((m1063004360436() + m1063104360436()) * m1063004360436()) % m10629043604360436();
            m1063204360436();
            Object objInvokeSuspend = anonymousClass1.invokeSuspend(unit);
            if (((m1063004360436() + m1063104360436()) * m1063004360436()) % m10629043604360436() != m1063204360436()) {
                int iM1063004360437 = m1063004360436();
                int iM1063104360436 = (iM1063004360437 * (m1063104360436() + iM1063004360437)) % m10629043604360436();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψξξψ$ψξψξξξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"rrdmyaixwdidvtq/ψψψψξξψ$ψξψξξξψ", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 MMECore.kt\ncom/inmobile/sse/core/MMECore\n*L\n1#1,110:1\n100#2,2:111\n*E\n"})
    public static final class C0585 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {

        /* JADX INFO: renamed from: ж043604360436жж0436, reason: contains not printable characters */
        public static int f41100436043604360436 = 2;

        /* JADX INFO: renamed from: ж0436ж0436жж0436, reason: contains not printable characters */
        public static int f4111043604360436 = 19;

        /* JADX INFO: renamed from: жж04360436жж0436, reason: contains not printable characters */
        public static int f4112043604360436 = 1;

        public C0585(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        /* JADX INFO: renamed from: жжжж0436ж0436, reason: contains not printable characters */
        public static int m1063404360436() {
            return 11;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            int i = f4111043604360436;
            int i2 = f4112043604360436;
            int i3 = i * (i + i2);
            int i4 = f41100436043604360436;
            if (i3 % i4 != 0) {
                f4111043604360436 = 94;
                if ((94 * (i2 + 94)) % i4 != 0) {
                    f4111043604360436 = m1063404360436();
                    f4112043604360436 = 10;
                }
                int iM1063404360436 = m1063404360436();
                f4112043604360436 = iM1063404360436;
                int i5 = f4111043604360436;
                if ((i5 * (iM1063404360436 + i5)) % f41100436043604360436 != 0) {
                    f4111043604360436 = 26;
                    f4112043604360436 = 19;
                }
            }
            C0724.m11341047F047F047F(C0689.f4526043E043E, exception, C0588.f41180420042004200420);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψξξψ$ψψξψξξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\u001c\u0010\u0011\u001a\u0004\u0018\u0001H\u0012\"\n\b\u0000\u0010\u0012\u0018\u0001*\u00020\u0013H\u0086\b¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/core/MMECore$Companion;", "", "()V", "application", "Landroid/app/Application;", "instance", "Lcom/inmobile/sse/core/MMECore;", "getInstance$sse_stNormalRelease", "()Lcom/inmobile/sse/core/MMECore;", "instance$delegate", "Lkotlin/Lazy;", "optionalServices", "", "initializeCore", "context", "Landroid/content/Context;", "initializeCore$sse_stNormalRelease", "locateService", "T", "Lcom/inmobile/sse/core/InMobileService;", "()Lcom/inmobile/sse/core/InMobileService;", "registerServices", "", "services", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMMECore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n800#2,11:177\n*S KotlinDebug\n*F\n+ 1 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n*L\n77#1:177,11\n*E\n"})
    public static final class C0586 {

        /* JADX INFO: renamed from: ж043604360436ж0436ж, reason: contains not printable characters */
        public static int f41130436043604360436 = 2;

        /* JADX INFO: renamed from: ж0436ж0436ж0436ж, reason: contains not printable characters */
        public static int f4114043604360436 = 47;

        /* JADX INFO: renamed from: ж0436жж04360436ж, reason: contains not printable characters */
        public static int f4115043604360436 = 1;

        /* JADX INFO: renamed from: жж0436ж04360436ж, reason: contains not printable characters */
        public static int f4116043604360436;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψξξψ$ψψξψξξψ$ψξξψξξψ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/MMECore;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C0587 extends Lambda implements Function0<C0584> {

            /* JADX INFO: renamed from: РР04200420Р0420Р, reason: contains not printable characters */
            public static final C0587 f4117042004200420 = new C0587();

            static {
                int iM106430436043604360436 = ((m106430436043604360436() + m1064204360436043604360436()) * m106430436043604360436()) % m106450436();
                m106440436043604360436();
            }

            public C0587() {
                super(0);
            }

            /* JADX INFO: renamed from: ж04360436043604360436ж, reason: contains not printable characters */
            public static int m1064204360436043604360436() {
                return 1;
            }

            /* JADX INFO: renamed from: ж0436ж043604360436ж, reason: contains not printable characters */
            public static int m106430436043604360436() {
                return 90;
            }

            /* JADX INFO: renamed from: жж0436043604360436ж, reason: contains not printable characters */
            public static int m106440436043604360436() {
                return 0;
            }

            /* JADX INFO: renamed from: жжжжжж0436, reason: contains not printable characters */
            public static int m106450436() {
                return 2;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C0584 invoke() {
                int iM106430436043604360436 = m106430436043604360436();
                int iM1064204360436043604360436 = (iM106430436043604360436 * (m1064204360436043604360436() + iM106430436043604360436)) % m106450436();
                if (((m106430436043604360436() + m1064204360436043604360436()) * m106430436043604360436()) % m106450436() != m106440436043604360436()) {
                    int iM106430436043604360437 = ((m106430436043604360436() + m1064204360436043604360436()) * m106430436043604360436()) % m106450436();
                    m106440436043604360436();
                }
                return m1064604070407();
            }

            /* JADX INFO: renamed from: ЇЇЇЇЇ04070407, reason: contains not printable characters */
            public final C0584 m1064604070407() throws InMobileFailedException {
                Application applicationM106090407040704070407;
                synchronized (C0584.f4087044A044A044A044A) {
                    applicationM106090407040704070407 = C0584.m106090407040704070407();
                }
                if (applicationM106090407040704070407 == null) {
                    throw new InMobileFailedException(MMEConstants.NOT_INITIALIZED, "initializeCore() was not called");
                }
                Context applicationContext = applicationM106090407040704070407.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
                return new C0584(applicationContext, null);
            }
        }

        private C0586() {
        }

        public /* synthetic */ C0586(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: ж04360436ж04360436ж, reason: contains not printable characters */
        public static int m106350436043604360436() {
            return 2;
        }

        /* JADX INFO: renamed from: жж04360436ж0436ж, reason: contains not printable characters */
        public static int m10636043604360436() {
            return 1;
        }

        /* JADX INFO: renamed from: жжж043604360436ж, reason: contains not printable characters */
        public static int m10637043604360436() {
            return 0;
        }

        /* JADX INFO: renamed from: жжжж04360436ж, reason: contains not printable characters */
        public static int m1063804360436() {
            return 57;
        }

        /* JADX INFO: renamed from: Ї0407ЇЇЇ04070407, reason: contains not printable characters */
        public final C0584 m10639040704070407() {
            int i = f4114043604360436;
            if ((i * (m10636043604360436() + i)) % f41130436043604360436 != 0) {
                f4114043604360436 = m1063804360436();
                f41130436043604360436 = m1063804360436();
                int i2 = f4114043604360436;
                if (((f4115043604360436 + i2) * i2) % m106350436043604360436() != f4116043604360436) {
                    f4114043604360436 = 7;
                    f4116043604360436 = m1063804360436();
                }
            }
            Lazy lazyM1060704070407040704070407 = C0584.m1060704070407040704070407();
            int iM1063804360436 = m1063804360436();
            if ((iM1063804360436 * (f4115043604360436 + iM1063804360436)) % f41130436043604360436 != 0) {
                f4114043604360436 = 7;
                f4115043604360436 = m1063804360436();
            }
            return (C0584) lazyM1060704070407040704070407.getValue();
        }

        /* JADX INFO: renamed from: ЇЇ0407ЇЇ04070407, reason: contains not printable characters */
        public final C0584 m10640040704070407(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            if (C0584.m106090407040704070407() == null) {
                synchronized (this) {
                    try {
                        if (C0584.m106090407040704070407() == null) {
                            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                            C0584.m106100407040704070407((Application) applicationContext);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return m10639040704070407();
        }

        /* JADX INFO: renamed from: ЇЇЇ0407Ї04070407, reason: contains not printable characters */
        public final void m10641040704070407(List<? extends InterfaceC0578> services) {
            Intrinsics.checkNotNullParameter(services, "services");
            int iM10636043604360436 = f4114043604360436 + m10636043604360436();
            int i = f4114043604360436;
            if ((iM10636043604360436 * i) % f41130436043604360436 != f4116043604360436) {
                if ((i * (m10636043604360436() + i)) % f41130436043604360436 != 0) {
                    f4114043604360436 = 60;
                    f4116043604360436 = 21;
                }
                if (((f4114043604360436 + m10636043604360436()) * f4114043604360436) % f41130436043604360436 != m10637043604360436()) {
                    f4114043604360436 = 73;
                    f4116043604360436 = 86;
                }
                f4114043604360436 = m1063804360436();
                f4116043604360436 = 1;
            }
            C0584.m10611040704070407().addAll(services);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψξξψ$ψψψξξξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0588 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: Р042004200420Р0420Р, reason: contains not printable characters */
        public static final C0588 f41180420042004200420;

        static {
            C0588 c0588 = new C0588();
            int iM1064804360436 = ((m1064804360436() + m1064904360436()) * m1064804360436()) % m10647043604360436();
            int iM1064804360437 = ((m1064804360436() + m1064904360436()) * m1064804360436()) % m10647043604360436();
            m1065004360436();
            m1065004360436();
            int iM1064804360438 = ((m1064804360436() + m1064904360436()) * m1064804360436()) % m10647043604360436();
            m1065004360436();
            f41180420042004200420 = c0588;
        }

        public C0588() {
            super(0);
        }

        /* JADX INFO: renamed from: ж04360436жжж0436, reason: contains not printable characters */
        public static int m10647043604360436() {
            return 2;
        }

        /* JADX INFO: renamed from: ж0436жжжж0436, reason: contains not printable characters */
        public static int m1064804360436() {
            return 83;
        }

        /* JADX INFO: renamed from: жж0436жжж0436, reason: contains not printable characters */
        public static int m1064904360436() {
            return 1;
        }

        /* JADX INFO: renamed from: жжж0436жж0436, reason: contains not printable characters */
        public static int m1065004360436() {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            int iM1064804360436 = ((m1064804360436() + m1064904360436()) * m1064804360436()) % m10647043604360436();
            m1065004360436();
            int iM1064804360437 = m1064804360436();
            int iM1064904360436 = (iM1064804360437 * (m1064904360436() + iM1064804360437)) % m10647043604360436();
            int iM1064804360438 = m1064804360436();
            int iM1064904360437 = (iM1064804360438 * (m1064904360436() + iM1064804360438)) % m10647043604360436();
            return m106510407040704070407();
        }

        /* JADX INFO: renamed from: Ї0407Ї0407Ї04070407, reason: contains not printable characters */
        public final String m106510407040704070407() {
            int iM1064804360436 = m1064804360436();
            int iM1064904360436 = m1064904360436();
            int iM1064804360437 = m1064804360436();
            int iM1064904360437 = (iM1064804360437 * (m1064904360436() + iM1064804360437)) % m10647043604360436();
            if ((iM1064804360436 * (iM1064904360436 + iM1064804360436)) % m10647043604360436() != 0) {
                int iM1064804360438 = ((m1064804360436() + m1064904360436()) * m1064804360436()) % m10647043604360436();
                m1065004360436();
            }
            return "An InMobile coroutine suffered an unhandled exception";
        }
    }

    static {
        C0586 c0586 = new C0586(null);
        int iM106160436 = f408304360436 + m106160436();
        int i = f408304360436;
        if ((iM106160436 * i) % f408504360436 != f40860436) {
            int iM106160437 = (i + m106160436()) * f408304360436;
            int i2 = f408504360436;
            if (iM106160437 % i2 != f40860436) {
                f408304360436 = 24;
                f40860436 = 23;
            }
            int i3 = f408304360436;
            if (((f408404360436 + i3) * i3) % i2 != m1061504360436()) {
                f408304360436 = 17;
                f40860436 = m10613043604360436();
            }
            f408304360436 = 31;
            f40860436 = m10613043604360436();
        }
        f4087044A044A044A044A = c0586;
        f408204200420 = LazyKt.lazy(C0586.C0587.f4117042004200420);
        f4080042004200420 = new LinkedHashSet();
    }

    private C0584(Context context) {
        this.f4104044A044A044A044A044A = context;
        EnumC0512[] enumC0512ArrValues = EnumC0512.values();
        ArrayList arrayList = new ArrayList(enumC0512ArrValues.length);
        for (EnumC0512 enumC0512 : enumC0512ArrValues) {
            arrayList.add(this.f4104044A044A044A044A044A.getSharedPreferences(enumC0512.m10272046704670467(), 0));
        }
        this.f4107044A044A044A044A = arrayList;
        SharedPreferences sharedPreferences = this.f4104044A044A044A044A044A.getSharedPreferences("1b765411-49d1-413b-b667-2950763a671a", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "appContext.getSharedPref…ontext.MODE_PRIVATE\n    )");
        this.f4105044A044A044A044A044A = sharedPreferences;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)).plus(new C0585(CoroutineExceptionHandler.INSTANCE)));
        this.f4106044A044A044A044A044A = CoroutineScope;
        C0322 c0322 = new C0322();
        this.f40950420 = c0322;
        C0716 c0716 = new C0716(CoroutineScope);
        this.f40990420 = c0716;
        C0720 c0720 = new C0720();
        this.f409104200420 = c0720;
        C0552 c0552 = new C0552();
        this.f41010420 = c0552;
        C0536 c0536 = new C0536(CoroutineScope, c0552, sharedPreferences, arrayList);
        this.f409304200420 = c0536;
        C0514 c0514 = new C0514(c0536, c0720);
        this.f409704200420 = c0514;
        C0576 c0576 = new C0576(c0536, c0720);
        this.f4089042004200420 = c0576;
        C0562 c0562 = new C0562(CoroutineScope, c0536, c0552, c0576);
        this.f41020420 = c0562;
        C0492 c0492 = new C0492(this.f4104044A044A044A044A044A, c0552, c0720, c0536, c0322, c0514, c0562);
        this.f409404200420 = c0492;
        C0589 c0589 = new C0589(c0492, c0720, c0536, c0322, c0514, c0562);
        this.f409804200420 = c0589;
        this.f4090042004200420 = new C0643(CoroutineScope, c0716);
        this.f410004200420 = new C0615(c0589, new C0641(c0716));
        C0354 c0354 = new C0354(c0716, c0589, c0720, c0536);
        this.f4092042004200420 = c0354;
        this.f4096042004200420 = new C0647(c0589, c0354);
        C0579 c0579 = new C0579(this.f4104044A044A044A044A044A, c0354);
        this.f40880420042004200420 = c0579;
        this.f41030420 = new C0573(c0579);
        C0675.f4483041E.m110860403(CoroutineScope, c0536);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    public /* synthetic */ C0584(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* JADX INFO: renamed from: Ї040704070407Ї04070407, reason: contains not printable characters */
    public static final /* synthetic */ Lazy m1060704070407040704070407() {
        Lazy<C0584> lazy = f408204200420;
        int i = f408304360436;
        if (((f408404360436 + i) * i) % f408504360436 != f40860436) {
            int iM10613043604360436 = m10613043604360436();
            f408304360436 = iM10613043604360436;
            f40860436 = 50;
            if (((f408404360436 + iM10613043604360436) * iM10613043604360436) % f408504360436 != 50) {
                f408304360436 = m10613043604360436();
                f40860436 = 46;
            }
        }
        return lazy;
    }

    /* JADX INFO: renamed from: Ї0407ЇЇ040704070407, reason: contains not printable characters */
    public static final /* synthetic */ Object m106080407040704070407(C0584 c0584, Continuation continuation) {
        int iM10613043604360436 = (m10613043604360436() + f408404360436) * m10613043604360436();
        int i = f408504360436;
        int i2 = iM10613043604360436 % i;
        int i3 = f40860436;
        if (i2 != i3) {
            int i4 = f408304360436;
            if (((f408404360436 + i4) * i4) % i != i3) {
                f408304360436 = m10613043604360436();
                f40860436 = m10613043604360436();
            }
            f408304360436 = 28;
            f40860436 = m10613043604360436();
        }
        Object objM10612042904290429 = c0584.m10612042904290429(continuation);
        int i5 = f408304360436;
        if (((f408404360436 + i5) * i5) % f408504360436 != f40860436) {
            f408304360436 = 63;
            f40860436 = m10613043604360436();
        }
        return objM10612042904290429;
    }

    /* JADX INFO: renamed from: ЇЇ04070407Ї04070407, reason: contains not printable characters */
    public static final /* synthetic */ Application m106090407040704070407() {
        Application application = f408104200420;
        if (((m10613043604360436() + f408404360436) * m10613043604360436()) % f408504360436 != f40860436) {
            f408304360436 = 14;
            int iM10613043604360436 = m10613043604360436();
            int i = f408304360436;
            if (((f408404360436 + i) * i) % f408504360436 != f40860436) {
                f408304360436 = 92;
                f40860436 = m10613043604360436();
            }
            f40860436 = iM10613043604360436;
            if (((f408304360436 + m106160436()) * f408304360436) % f408504360436 != f40860436) {
                f408304360436 = m10613043604360436();
                f40860436 = 53;
            }
        }
        return application;
    }

    /* JADX INFO: renamed from: ЇЇ0407Ї040704070407, reason: contains not printable characters */
    public static final /* synthetic */ void m106100407040704070407(Application application) {
        int i = 5;
        while (true) {
            if (((m10613043604360436() + m106160436()) * m10613043604360436()) % f408504360436 != f40860436) {
                f408304360436 = 8;
                f40860436 = 4;
            }
            try {
                i /= 0;
            } catch (Exception unused) {
                f408304360436 = m10613043604360436();
                f408104200420 = application;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: ЇЇЇЇ040704070407, reason: contains not printable characters */
    public static final /* synthetic */ Set m10611040704070407() {
        int i = f408304360436;
        if ((i * (f408404360436 + i)) % f408504360436 != 0) {
            f408304360436 = m10613043604360436();
            f40860436 = m10613043604360436();
            int i2 = f408304360436;
            if ((i2 * (f408404360436 + i2)) % f408504360436 != 0) {
                f408304360436 = 18;
                f40860436 = m10613043604360436();
            }
        }
        return f4080042004200420;
    }

    /* JADX INFO: renamed from: Щ0429Щ04290429ЩЩ, reason: contains not printable characters */
    private final Object m10612042904290429(Continuation<? super Unit> continuation) {
        int i = f408304360436;
        if (((f408404360436 + i) * i) % f408504360436 != f40860436) {
            f408304360436 = 45;
            f40860436 = m10613043604360436();
        }
        this.f40950420.m942104230423(C0444.f3438043904390439.m1000104250425(this));
        if (((f408304360436 + m106160436()) * f408304360436) % f408504360436 != f40860436) {
            f408304360436 = m10613043604360436();
            f40860436 = 12;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ж043604360436жжж, reason: contains not printable characters */
    public static int m10613043604360436() {
        return 47;
    }

    /* JADX INFO: renamed from: ж0436жж0436жж, reason: contains not printable characters */
    public static int m1061404360436() {
        return 2;
    }

    /* JADX INFO: renamed from: жж0436ж0436жж, reason: contains not printable characters */
    public static int m1061504360436() {
        return 0;
    }

    /* JADX INFO: renamed from: жжжж0436жж, reason: contains not printable characters */
    public static int m106160436() {
        return 1;
    }

    /* JADX INFO: renamed from: Ї04070407Ї040704070407, reason: contains not printable characters */
    public final C0589 m1061704070407040704070407() {
        int i = f408304360436;
        if ((i * (m106160436() + i)) % f408504360436 != 0) {
            f408304360436 = m10613043604360436();
            f40860436 = 34;
        }
        if (((f408304360436 + m106160436()) * f408304360436) % f408504360436 != f40860436) {
            f408304360436 = m10613043604360436();
            int iM10613043604360436 = m10613043604360436();
            if ((iM10613043604360436 * (m106160436() + iM10613043604360436)) % f408504360436 != 0) {
                f408304360436 = m10613043604360436();
                f40860436 = 95;
            }
            f40860436 = 27;
        }
        return this.f409804200420;
    }

    /* JADX INFO: renamed from: ЇЇ04070407040704070407, reason: contains not printable characters */
    public final C0322 m1061804070407040704070407() {
        C0322 c0322 = this.f40950420;
        int iM106160436 = f408304360436 + m106160436();
        int i = f408304360436;
        if (((f408404360436 + i) * i) % f408504360436 != f40860436) {
            f408304360436 = 92;
            f40860436 = m10613043604360436();
        }
        int i2 = iM106160436 * i;
        int i3 = f408504360436;
        if (i2 % i3 != f40860436) {
            f408304360436 = 7;
            f40860436 = 44;
            if (((f408404360436 + 7) * 7) % i3 != 44) {
                f408304360436 = 84;
                f40860436 = m10613043604360436();
            }
        }
        return c0322;
    }

    /* JADX INFO: renamed from: ЇЇЇ0407040704070407, reason: contains not printable characters */
    public final Context m106190407040704070407() {
        int i = f408304360436;
        if ((i * (m106160436() + i)) % m1061404360436() != 0) {
            f408304360436 = 63;
            f40860436 = 52;
        }
        Context context = this.f4104044A044A044A044A044A;
        int i2 = f408304360436;
        if (((f408404360436 + i2) * i2) % f408504360436 != f40860436) {
            if (((i2 + m106160436()) * f408304360436) % f408504360436 != f40860436) {
                f408304360436 = 31;
                f40860436 = 51;
            }
            f408304360436 = m10613043604360436();
            f40860436 = 56;
        }
        return context;
    }

    /* JADX INFO: renamed from: Щ04290429Щ0429ЩЩ, reason: contains not printable characters */
    public final C0562 m10620042904290429() {
        C0562 c0562 = this.f41020420;
        int i = f408304360436;
        int i2 = i * (f408404360436 + i);
        int iM1061404360436 = m1061404360436();
        int iM10613043604360436 = m10613043604360436();
        if ((iM10613043604360436 * (m106160436() + iM10613043604360436)) % f408504360436 != 0) {
            f408304360436 = m10613043604360436();
            f40860436 = 69;
        }
        if (i2 % iM1061404360436 != 0) {
            int iM10613043604360437 = m10613043604360436();
            int i3 = f408304360436;
            if ((i3 * (f408404360436 + i3)) % f408504360436 != 0) {
                f408304360436 = 93;
                f40860436 = 34;
            }
            f408304360436 = iM10613043604360437;
            f40860436 = m10613043604360436();
        }
        return c0562;
    }

    /* JADX INFO: renamed from: Щ04290429ЩЩЩЩ, reason: contains not printable characters */
    public final MMENetworking m1062104290429() {
        MMENetworking mMENetworking = this.f4090042004200420;
        int i = f408304360436;
        if (((f408404360436 + i) * i) % f408504360436 != f40860436) {
            int iM10613043604360436 = m10613043604360436();
            f408304360436 = iM10613043604360436;
            f40860436 = 46;
            if ((iM10613043604360436 * (f408404360436 + iM10613043604360436)) % f408504360436 != 0) {
                f408304360436 = 32;
                f40860436 = m10613043604360436();
            }
        }
        return mMENetworking;
    }

    /* JADX INFO: renamed from: Щ0429Щ0429ЩЩЩ, reason: contains not printable characters */
    public final C0579 m1062204290429() {
        int i = f408304360436;
        int iM1061404360436 = ((f408404360436 + i) * i) % m1061404360436();
        int i2 = f408304360436;
        if (((f408404360436 + i2) * i2) % f408504360436 != f40860436) {
            f408304360436 = m10613043604360436();
            f40860436 = m10613043604360436();
        }
        if (iM1061404360436 != f40860436) {
            f408304360436 = m10613043604360436();
            f40860436 = 70;
        }
        return this.f40880420042004200420;
    }

    /* JADX INFO: renamed from: Щ0429ЩЩЩЩЩ, reason: contains not printable characters */
    public final C0354 m106230429() {
        int i = f408304360436;
        if ((i * (f408404360436 + i)) % f408504360436 != 0) {
            f408304360436 = m10613043604360436();
            f40860436 = 78;
        }
        return this.f4092042004200420;
    }

    /* JADX INFO: renamed from: ЩЩ04290429ЩЩЩ, reason: contains not printable characters */
    public final MMEWrapperSuspendable m1062404290429() {
        int i = f408304360436;
        if (((f408404360436 + i) * i) % f408504360436 != m1061504360436()) {
            f408304360436 = 16;
            f40860436 = 55;
        }
        return this.f41030420;
    }

    /* JADX INFO: renamed from: ЩЩ0429Щ0429ЩЩ, reason: contains not printable characters and from getter */
    public final C0720 getF409104200420() {
        return this.f409104200420;
    }

    /* JADX INFO: renamed from: ЩЩ0429ЩЩЩЩ, reason: contains not printable characters */
    public final MMEControllerSuspendable m106260429() {
        int i = f408304360436;
        if (((f408404360436 + i) * i) % f408504360436 != m1061504360436()) {
            f408304360436 = 88;
            f40860436 = 26;
        }
        if (((m10613043604360436() + m106160436()) * m10613043604360436()) % f408504360436 != f40860436) {
            if (((m10613043604360436() + f408404360436) * m10613043604360436()) % f408504360436 != m1061504360436()) {
                f408304360436 = m10613043604360436();
                f40860436 = 49;
            }
            f408304360436 = m10613043604360436();
            f40860436 = m10613043604360436();
        }
        return this.f4096042004200420;
    }

    /* JADX INFO: renamed from: ЩЩЩ04290429ЩЩ, reason: contains not printable characters */
    public final C0536 m1062704290429() {
        C0536 c0536 = this.f409304200420;
        int i = f408304360436;
        int i2 = f408404360436;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % f408504360436 != f40860436) {
            f408304360436 = 44;
            f40860436 = m10613043604360436();
        }
        if (i3 % m1061404360436() != f40860436) {
            int i4 = f408304360436;
            if ((i4 * (f408404360436 + i4)) % f408504360436 != 0) {
                f408304360436 = m10613043604360436();
                f40860436 = 2;
            }
            f408304360436 = m10613043604360436();
            f40860436 = 1;
        }
        return c0536;
    }

    /* JADX INFO: renamed from: ЩЩЩ0429ЩЩЩ, reason: contains not printable characters */
    public final MMESuspendable m106280429() {
        int i = f408304360436;
        if ((i * (f408404360436 + i)) % f408504360436 != 0) {
            f408304360436 = m10613043604360436();
            f40860436 = 32;
        }
        MMESuspendable mMESuspendable = this.f410004200420;
        int i2 = f408304360436;
        if ((i2 * (f408404360436 + i2)) % f408504360436 != 0) {
            f408304360436 = m10613043604360436();
            f40860436 = m10613043604360436();
        }
        int iM10613043604360436 = m10613043604360436();
        if ((iM10613043604360436 * (f408404360436 + iM10613043604360436)) % f408504360436 != 0) {
            f408304360436 = m10613043604360436();
            f40860436 = 46;
        }
        return mMESuspendable;
    }
}
