package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.MalwareCategory;
import com.inmobile.MalwareLog;
import com.inmobile.sse.models.MalwareSigFile;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u00017B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u0004\u0018\u00010!2\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0012J!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0&2\u0006\u0010%\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020,*\u00020)2\u0006\u0010+\u001a\u00020*H\u0082@ø\u0001\u0000¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R(\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020!0\u001f0&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MalwareDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "Landroid/content/Context;", "appContext", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializer", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "", "packagePath", "Lcom/inmobile/MalwareCategory;", "mc", "", "detectMalware", "(Ljava/lang/String;Lcom/inmobile/MalwareCategory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionLog", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/models/MalwareSigFile;", "getMalwareSigFile", "()Lcom/inmobile/sse/models/MalwareSigFile;", "getMalwareVersion", "()Ljava/lang/String;", "packageName", "Landroid/content/pm/ApplicationInfo;", "lookupApplicationInfo", "(Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", AnalyticsConstants.EVENT_ID, "", "provide", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scanPackage", "malwareSigFile", "", "scanPackages", "(Lcom/inmobile/sse/models/MalwareSigFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/InputStream;", "Ljava/security/MessageDigest;", "digest", "", "computeDigest", "(Ljava/io/InputStream;Ljava/security/MessageDigest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataProvided", "Ljava/util/List;", "getDataProvided", "()Ljava/util/List;", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nMalwareDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,266:1\n37#2,2:267\n*S KotlinDebug\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider\n*L\n82#1:267,2\n*E\n"})
public final class C0181 implements InterfaceC0074 {

    /* JADX INFO: renamed from: й0439043904390439й0439, reason: contains not printable characters */
    public static final C0186 f64804390439043904390439;

    /* JADX INFO: renamed from: й043904390439й04390439, reason: contains not printable characters */
    private static final Regex f64904390439043904390439;

    /* JADX INFO: renamed from: Ҁ0480048004800480ҀҀ, reason: contains not printable characters */
    public static int f6500480048004800480 = 4;

    /* JADX INFO: renamed from: Ҁ0480ҀҀҀ0480Ҁ, reason: contains not printable characters */
    public static int f65104800480 = 1;

    /* JADX INFO: renamed from: ҀҀ0480ҀҀ0480Ҁ, reason: contains not printable characters */
    public static int f65204800480 = 2;

    /* JADX INFO: renamed from: ҀҀҀҀҀ0480Ҁ, reason: contains not printable characters */
    public static int f6530480;

    /* JADX INFO: renamed from: й04390439йй04390439, reason: contains not printable characters */
    private final C0303 f6540439043904390439;

    /* JADX INFO: renamed from: й0439ййй04390439, reason: contains not printable characters */
    private final C0089 f655043904390439;

    /* JADX INFO: renamed from: йй0439йй04390439, reason: contains not printable characters */
    private final C0487 f656043904390439;

    /* JADX INFO: renamed from: ййй0439й04390439, reason: contains not printable characters */
    private final List<C0114<?>> f657043904390439;

    /* JADX INFO: renamed from: ййййй04390439, reason: contains not printable characters */
    private final Context f65804390439;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μμμμϑϑϑ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider", f = "MalwareDataProvider.kt", i = {0}, l = {137}, m = "scanPackages", n = {"detectedMalwareList"}, s = {"L$0"})
    public static final class C0182 extends ContinuationImpl {

        /* JADX INFO: renamed from: ч0447ччч0447ч, reason: contains not printable characters */
        public Object f66004470447;

        /* JADX INFO: renamed from: чч0447чч0447ч, reason: contains not printable characters */
        public /* synthetic */ Object f66104470447;

        /* JADX INFO: renamed from: ччч0447ч0447ч, reason: contains not printable characters */
        public int f66204470447;

        public C0182(Continuation<? super C0182> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f66104470447 = obj;
            this.f66204470447 |= Integer.MIN_VALUE;
            return C0181.m2537042504250425(C0181.this, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μμμϑμϑϑ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$detectMalware$2", f = "MalwareDataProvider.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0183 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: йй04390439043904390439, reason: contains not printable characters */
        public int f66304390439043904390439;

        /* JADX INFO: renamed from: ч04470447чччч, reason: contains not printable characters */
        public final /* synthetic */ MalwareCategory f66404470447;

        /* JADX INFO: renamed from: чч0447чччч, reason: contains not printable characters */
        public final /* synthetic */ String f6660447;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0183(String str, MalwareCategory malwareCategory, Continuation<? super C0183> continuation) {
            super(2, continuation);
            this.f6660447 = str;
            this.f66404470447 = malwareCategory;
        }

        /* JADX INFO: renamed from: Ҁ04800480048004800480Ҁ, reason: contains not printable characters */
        public static int m254704800480048004800480() {
            return 59;
        }

        /* JADX INFO: renamed from: Ҁ0480ҀҀҀҀ0480, reason: contains not printable characters */
        public static int m254804800480() {
            return 2;
        }

        /* JADX INFO: renamed from: ҀҀ0480ҀҀҀ0480, reason: contains not printable characters */
        public static int m254904800480() {
            return 0;
        }

        /* JADX INFO: renamed from: ҀҀҀҀҀҀ0480, reason: contains not printable characters */
        public static int m25500480() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0183 c0183 = C0181.this.new C0183(this.f6660447, this.f66404470447, continuation);
            int iM254704800480048004800480 = m254704800480048004800480();
            if ((iM254704800480048004800480 * (m25500480() + iM254704800480048004800480)) % m254804800480() != 0) {
                int iM254704800480048004800481 = m254704800480048004800480();
                int iM25500480 = (iM254704800480048004800481 * (m25500480() + iM254704800480048004800481)) % m254804800480();
            }
            return c0183;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM254704800480048004800480 = m254704800480048004800480();
            int iM25500480 = (iM254704800480048004800480 * (m25500480() + iM254704800480048004800480)) % m254804800480();
            Object objM2551042504250425 = m2551042504250425((CoroutineScope) obj, (Continuation) obj2);
            int iM254704800480048004800481 = m254704800480048004800480();
            int iM25500481 = (iM254704800480048004800481 * (m25500480() + iM254704800480048004800481)) % m254804800480();
            return objM2551042504250425;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f66304390439043904390439;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM254704800480048004800480 = m254704800480048004800480();
                int iM25500480 = (iM254704800480048004800480 * (m25500480() + iM254704800480048004800480)) % m254804800480();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0181 c0181 = C0181.this;
            String str = this.f6660447;
            MalwareCategory malwareCategory = this.f66404470447;
            this.f66304390439043904390439 = 1;
            Object objM2533042504250425 = C0181.m2533042504250425(c0181, str, malwareCategory, this);
            return objM2533042504250425 == coroutine_suspended ? coroutine_suspended : objM2533042504250425;
        }

        /* JADX INFO: renamed from: ХХХ042504250425Х, reason: contains not printable characters */
        public final Object m2551042504250425(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            int iM254704800480048004800480 = ((m254704800480048004800480() + m25500480()) * m254704800480048004800480()) % m254804800480();
            m254904800480();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μμϑμμϑϑ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider", f = "MalwareDataProvider.kt", i = {}, l = {252}, m = "computeDigest", n = {}, s = {})
    public static final class C0184 extends ContinuationImpl {

        /* JADX INFO: renamed from: йй0439й043904390439, reason: contains not printable characters */
        public int f6680439043904390439;

        /* JADX INFO: renamed from: йййй043904390439, reason: contains not printable characters */
        public /* synthetic */ Object f669043904390439;

        public C0184(Continuation<? super C0184> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ҁ048004800480Ҁ0480Ҁ, reason: contains not printable characters */
        public static int m25520480048004800480() {
            return 83;
        }

        /* JADX INFO: renamed from: Ҁ0480ҀҀ04800480Ҁ, reason: contains not printable characters */
        public static int m2553048004800480() {
            return 1;
        }

        /* JADX INFO: renamed from: ҀҀ0480Ҁ04800480Ҁ, reason: contains not printable characters */
        public static int m2554048004800480() {
            return 2;
        }

        /* JADX INFO: renamed from: ҀҀҀҀ04800480Ҁ, reason: contains not printable characters */
        public static int m255504800480() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f669043904390439 = obj;
            int i = this.f6680439043904390439 | Integer.MIN_VALUE;
            if (((m25520480048004800480() + m2553048004800480()) * m25520480048004800480()) % m2554048004800480() != m255504800480()) {
                int iM25520480048004800480 = m25520480048004800480();
                int iM2553048004800480 = (iM25520480048004800480 * (m2553048004800480() + iM25520480048004800480)) % m2554048004800480();
            }
            this.f6680439043904390439 = i;
            return C0181.m253504250425(C0181.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μμϑϑμϑϑ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "result", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke", "(Lcom/inmobile/sse/datacollection/providers/CollectionResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0185 extends Lambda implements Function1<InterfaceC0064, Boolean> {

        /* JADX INFO: renamed from: ч0447чч0447чч, reason: contains not printable characters */
        public static final C0185 f67004470447 = new C0185();

        static {
            int iM25560480048004800480 = m25560480048004800480();
            int iM2557048004800480 = (iM25560480048004800480 * (m2557048004800480() + iM25560480048004800480)) % m2558048004800480();
        }

        public C0185() {
            super(1);
        }

        /* JADX INFO: renamed from: Ҁ048004800480ҀҀ0480, reason: contains not printable characters */
        public static int m25560480048004800480() {
            return 98;
        }

        /* JADX INFO: renamed from: Ҁ0480ҀҀ0480Ҁ0480, reason: contains not printable characters */
        public static int m2557048004800480() {
            return 1;
        }

        /* JADX INFO: renamed from: ҀҀ0480Ҁ0480Ҁ0480, reason: contains not printable characters */
        public static int m2558048004800480() {
            return 2;
        }

        /* JADX INFO: renamed from: ҀҀҀҀ0480Ҁ0480, reason: contains not printable characters */
        public static int m255904800480() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            InterfaceC0064 interfaceC0064 = (InterfaceC0064) obj;
            if (((m25560480048004800480() + m2557048004800480()) * m25560480048004800480()) % m2558048004800480() != m255904800480()) {
                int iM25560480048004800480 = ((m25560480048004800480() + m2557048004800480()) * m25560480048004800480()) % m2558048004800480();
                m255904800480();
            }
            return m25600425042504250425(interfaceC0064);
        }

        /* JADX INFO: renamed from: Х0425Х042504250425Х, reason: contains not printable characters */
        public final Boolean m25600425042504250425(InterfaceC0064 interfaceC0064) {
            Intrinsics.checkNotNullParameter(interfaceC0064, "result");
            C0456.f1863043E043E.m3806047F047F047F("Frida detection could not be completed due to: " + interfaceC0064, new Object[0]);
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μϑμμμϑϑ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MalwareDataProvider$Companion;", "", "()V", "CRIMEWARE_SIGNATURE", "", "MALWARE_SDK_VERSION", "versionRegex", "Lkotlin/text/Regex;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0186 {
        private C0186() {
        }

        public /* synthetic */ C0186(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μϑμμϑϑϑ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$scanPackages$2", f = "MalwareDataProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMalwareDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,266:1\n215#2,2:267\n*S KotlinDebug\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2\n*L\n138#1:267,2\n*E\n"})
    public static final class C0187 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ч044704470447ч0447ч, reason: contains not printable characters */
        public final /* synthetic */ MalwareSigFile f6710447044704470447;

        /* JADX INFO: renamed from: ч0447ч0447ч0447ч, reason: contains not printable characters */
        public int f672044704470447;

        /* JADX INFO: renamed from: ч0447чч04470447ч, reason: contains not printable characters */
        public final /* synthetic */ Mutex f673044704470447;

        /* JADX INFO: renamed from: чч04470447ч0447ч, reason: contains not printable characters */
        private /* synthetic */ Object f674044704470447;

        /* JADX INFO: renamed from: чч0447ч04470447ч, reason: contains not printable characters */
        public final /* synthetic */ List<MalwareCategory> f675044704470447;

        /* JADX INFO: renamed from: чччч04470447ч, reason: contains not printable characters */
        public final /* synthetic */ C0181 f67604470447;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μϑμμϑϑϑ$μμϑμϑϑϑ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$scanPackages$2$1$1", f = "MalwareDataProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nMalwareDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1855#2,2:267\n*S KotlinDebug\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2$1$1\n*L\n141#1:267,2\n*E\n"})
        public static final class C0188 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: ч04470447044704470447ч, reason: contains not printable characters */
            public final /* synthetic */ List<MalwareCategory> f67704470447044704470447;

            /* JADX INFO: renamed from: ч04470447ч04470447ч, reason: contains not printable characters */
            public int f6780447044704470447;

            /* JADX INFO: renamed from: ч0447ч044704470447ч, reason: contains not printable characters */
            public final /* synthetic */ C0181 f6790447044704470447;

            /* JADX INFO: renamed from: ч0447чччч0447, reason: contains not printable characters */
            public final /* synthetic */ List<MalwareCategory> f68004470447;

            /* JADX INFO: renamed from: чч0447044704470447ч, reason: contains not printable characters */
            public final /* synthetic */ String f6810447044704470447;

            /* JADX INFO: renamed from: ччч044704470447ч, reason: contains not printable characters */
            private /* synthetic */ Object f682044704470447;

            /* JADX INFO: renamed from: чччччч0447, reason: contains not printable characters */
            public final /* synthetic */ Mutex f6830447;

            /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μϑμμϑϑϑ$μμϑμϑϑϑ$μϑϑμϑϑϑ, reason: contains not printable characters */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$scanPackages$2$1$1$1$1$1", f = "MalwareDataProvider.kt", i = {1}, l = {143, 272}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
            @SourceDebugExtension({"SMAP\nMalwareDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2$1$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,266:1\n107#2,10:267\n*S KotlinDebug\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2$1$1$1$1$1\n*L\n144#1:267,10\n*E\n"})
            public static final class C0189 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: ч044704470447чч0447, reason: contains not printable characters */
                public final /* synthetic */ String f6840447044704470447;

                /* JADX INFO: renamed from: ч04470447ччч0447, reason: contains not printable characters */
                public Object f685044704470447;

                /* JADX INFO: renamed from: ч0447ч0447чч0447, reason: contains not printable characters */
                public int f686044704470447;

                /* JADX INFO: renamed from: ч0447чч0447ч0447, reason: contains not printable characters */
                public final /* synthetic */ Mutex f687044704470447;

                /* JADX INFO: renamed from: чч04470447чч0447, reason: contains not printable characters */
                public final /* synthetic */ C0181 f688044704470447;

                /* JADX INFO: renamed from: чч0447ч0447ч0447, reason: contains not printable characters */
                public final /* synthetic */ List<MalwareCategory> f689044704470447;

                /* JADX INFO: renamed from: чч0447ччч0447, reason: contains not printable characters */
                public Object f69004470447;

                /* JADX INFO: renamed from: ччч0447чч0447, reason: contains not printable characters */
                public Object f69104470447;

                /* JADX INFO: renamed from: чччч0447ч0447, reason: contains not printable characters */
                public final /* synthetic */ MalwareCategory f69204470447;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0189(C0181 c0181, String str, MalwareCategory malwareCategory, Mutex mutex, List<MalwareCategory> list, Continuation<? super C0189> continuation) {
                    super(2, continuation);
                    this.f688044704470447 = c0181;
                    this.f6840447044704470447 = str;
                    this.f69204470447 = malwareCategory;
                    this.f687044704470447 = mutex;
                    this.f689044704470447 = list;
                }

                /* JADX INFO: renamed from: Ҁ04800480Ҁ048004800480, reason: contains not printable characters */
                public static int m257104800480048004800480() {
                    return 1;
                }

                /* JADX INFO: renamed from: Ҁ0480Ҁ0480048004800480, reason: contains not printable characters */
                public static int m257204800480048004800480() {
                    return 0;
                }

                /* JADX INFO: renamed from: ҀҀ0480Ҁ048004800480, reason: contains not printable characters */
                public static int m25730480048004800480() {
                    return 27;
                }

                /* JADX INFO: renamed from: ҀҀҀ0480048004800480, reason: contains not printable characters */
                public static int m25740480048004800480() {
                    return 2;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0189 c0189 = new C0189(this.f688044704470447, this.f6840447044704470447, this.f69204470447, this.f687044704470447, this.f689044704470447, continuation);
                    if (((m25730480048004800480() + m257104800480048004800480()) * m25730480048004800480()) % m25740480048004800480() != m257204800480048004800480()) {
                        int iM25730480048004800480 = ((m25730480048004800480() + m257104800480048004800480()) * m25730480048004800480()) % m25740480048004800480();
                        m257204800480048004800480();
                    }
                    return c0189;
                }

                public final Object invokeSuspend(Object obj) {
                    List<MalwareCategory> list;
                    Mutex mutex;
                    MalwareCategory malwareCategory;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.f686044704470447;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        C0181 c0181 = this.f688044704470447;
                        String str = this.f6840447044704470447;
                        MalwareCategory malwareCategory2 = this.f69204470447;
                        this.f686044704470447 = 1;
                        obj = C0181.m253904250425(c0181, str, malwareCategory2, this);
                        if (obj != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        malwareCategory = (MalwareCategory) this.f69104470447;
                        list = (List) this.f685044704470447;
                        mutex = (Mutex) this.f69004470447;
                        ResultKt.throwOnFailure(obj);
                    }
                    try {
                        list.add(malwareCategory);
                        Unit unit = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    } finally {
                        mutex.unlock((Object) null);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        int iM25730480048004800480 = m25730480048004800480();
                        int iM257104800480048004800480 = (iM25730480048004800480 * (m257104800480048004800480() + iM25730480048004800480)) % m25740480048004800480();
                        Mutex mutex2 = this.f687044704470447;
                        list = this.f689044704470447;
                        MalwareCategory malwareCategory3 = this.f69204470447;
                        int iM25730480048004800481 = m25730480048004800480();
                        int iM257104800480048004800481 = (iM25730480048004800481 * (m257104800480048004800480() + iM25730480048004800481)) % m25740480048004800480();
                        this.f69004470447 = mutex2;
                        this.f685044704470447 = list;
                        this.f69104470447 = malwareCategory3;
                        this.f686044704470447 = 2;
                        if (mutex2.lock((Object) null, this) != coroutine_suspended) {
                            mutex = mutex2;
                            malwareCategory = malwareCategory3;
                            list.add(malwareCategory);
                            Unit unit2 = Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: ХХ0425042504250425Х, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int iM25730480048004800480 = ((m25730480048004800480() + m257104800480048004800480()) * m25730480048004800480()) % m25740480048004800480();
                    m257204800480048004800480();
                    C0189 c0189Create = create(coroutineScope, continuation);
                    Unit unit = Unit.INSTANCE;
                    int iM25730480048004800481 = ((m25730480048004800480() + m257104800480048004800480()) * m25730480048004800480()) % m25740480048004800480();
                    m257204800480048004800480();
                    return c0189Create.invokeSuspend(unit);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0188(C0181 c0181, String str, List<MalwareCategory> list, Mutex mutex, List<MalwareCategory> list2, Continuation<? super C0188> continuation) {
                super(2, continuation);
                this.f6790447044704470447 = c0181;
                this.f6810447044704470447 = str;
                this.f67704470447044704470447 = list;
                this.f6830447 = mutex;
                this.f68004470447 = list2;
            }

            /* JADX INFO: renamed from: Ҁ048004800480Ҁ04800480, reason: contains not printable characters */
            public static int m256604800480048004800480() {
                return 0;
            }

            /* JADX INFO: renamed from: Ҁ0480ҀҀ048004800480, reason: contains not printable characters */
            public static int m25670480048004800480() {
                return 2;
            }

            /* JADX INFO: renamed from: ҀҀ04800480Ҁ04800480, reason: contains not printable characters */
            public static int m25680480048004800480() {
                return 1;
            }

            /* JADX INFO: renamed from: ҀҀҀҀ048004800480, reason: contains not printable characters */
            public static int m2569048004800480() {
                return 1;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                int iM25680480048004800480 = ((m25680480048004800480() + m2569048004800480()) * m25680480048004800480()) % m25670480048004800480();
                m256604800480048004800480();
                C0188 c0188 = new C0188(this.f6790447044704470447, this.f6810447044704470447, this.f67704470447044704470447, this.f6830447, this.f68004470447, continuation);
                c0188.f682044704470447 = obj;
                return c0188;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM25680480048004800480 = ((m25680480048004800480() + m2569048004800480()) * m25680480048004800480()) % m25670480048004800480();
                m256604800480048004800480();
                int iM25680480048004800481 = m25680480048004800480();
                int iM2569048004800480 = (iM25680480048004800481 * (m2569048004800480() + iM25680480048004800481)) % m25670480048004800480();
                return m257004250425042504250425((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f6780447044704470447 != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f682044704470447;
                ApplicationInfo applicationInfoM254104250425 = C0181.m254104250425(this.f6790447044704470447, this.f6810447044704470447);
                if (applicationInfoM254104250425 != null && (str = applicationInfoM254104250425.publicSourceDir) != null) {
                    List<MalwareCategory> list = this.f67704470447044704470447;
                    C0181 c0181 = this.f6790447044704470447;
                    Mutex mutex = this.f6830447;
                    List<MalwareCategory> list2 = this.f68004470447;
                    for (MalwareCategory malwareCategory : list) {
                        int iM25680480048004800480 = ((m25680480048004800480() + m2569048004800480()) * m25680480048004800480()) % m25670480048004800480();
                        m256604800480048004800480();
                        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C0189(c0181, str, malwareCategory, mutex, list2, null), 3, (Object) null);
                        int iM25680480048004800481 = ((m25680480048004800480() + m2569048004800480()) * m25680480048004800480()) % m25670480048004800480();
                        m256604800480048004800480();
                        String str = str;
                        c0181 = c0181;
                        mutex = mutex;
                        list2 = list2;
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: Х04250425042504250425Х, reason: contains not printable characters */
            public final Object m257004250425042504250425(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                Object objInvokeSuspend = create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                if (((m25680480048004800480() + m2569048004800480()) * m25680480048004800480()) % m25670480048004800480() != m256604800480048004800480()) {
                    int iM25680480048004800480 = m25680480048004800480();
                    int iM2569048004800480 = (iM25680480048004800480 * (m2569048004800480() + iM25680480048004800480)) % m25670480048004800480();
                }
                return objInvokeSuspend;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0187(MalwareSigFile malwareSigFile, C0181 c0181, Mutex mutex, List<MalwareCategory> list, Continuation<? super C0187> continuation) {
            super(2, continuation);
            this.f6710447044704470447 = malwareSigFile;
            this.f67604470447 = c0181;
            this.f673044704470447 = mutex;
            this.f675044704470447 = list;
        }

        /* JADX INFO: renamed from: Ҁ04800480ҀҀ04800480, reason: contains not printable characters */
        public static int m25610480048004800480() {
            return 0;
        }

        /* JADX INFO: renamed from: Ҁ0480Ҁ0480Ҁ04800480, reason: contains not printable characters */
        public static int m25620480048004800480() {
            return 2;
        }

        /* JADX INFO: renamed from: ҀҀ0480ҀҀ04800480, reason: contains not printable characters */
        public static int m2563048004800480() {
            return 36;
        }

        /* JADX INFO: renamed from: ҀҀҀ0480Ҁ04800480, reason: contains not printable characters */
        public static int m2564048004800480() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0187 c0187 = new C0187(this.f6710447044704470447, this.f67604470447, this.f673044704470447, this.f675044704470447, continuation);
            int iM2563048004800480 = ((m2563048004800480() + m2564048004800480()) * m2563048004800480()) % m25620480048004800480();
            m25610480048004800480();
            int iM2563048004800481 = ((m2563048004800480() + m2564048004800480()) * m2563048004800480()) % m25620480048004800480();
            m25610480048004800480();
            c0187.f674044704470447 = obj;
            return c0187;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM2563048004800480 = m2563048004800480();
            int iM2564048004800480 = (iM2563048004800480 * (m2564048004800480() + iM2563048004800480)) % m25620480048004800480();
            int iM2563048004800481 = ((m2563048004800480() + m2564048004800480()) * m2563048004800480()) % m25620480048004800480();
            m25610480048004800480();
            return m25650425((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f672044704470447 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f674044704470447;
            Map malwareMap = this.f6710447044704470447.getMalwareMap();
            C0181 c0181 = this.f67604470447;
            Mutex mutex = this.f673044704470447;
            int iM2563048004800480 = ((m2563048004800480() + m2564048004800480()) * m2563048004800480()) % m25620480048004800480();
            m25610480048004800480();
            List<MalwareCategory> list = this.f675044704470447;
            int iM2563048004800481 = ((m2563048004800480() + m2564048004800480()) * m2563048004800480()) % m25620480048004800480();
            m25610480048004800480();
            for (Map.Entry entry : malwareMap.entrySet()) {
                BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C0188(c0181, (String) entry.getKey(), (List) entry.getValue(), mutex, list, null), 3, (Object) null);
                c0181 = c0181;
                mutex = mutex;
                list = list;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ХХХХХХ0425, reason: contains not printable characters */
        public final Object m25650425(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM2563048004800480 = ((m2563048004800480() + m2564048004800480()) * m2563048004800480()) % m25620480048004800480();
            m25610480048004800480();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μϑμϑμϑϑ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider", f = "MalwareDataProvider.kt", i = {0, 1, 1}, l = {94, 119}, m = "getMalwareDetectionLog", n = {"this", "this", "malwareLog"}, s = {"L$0", "L$0", "L$1"})
    public static final class C0190 extends ContinuationImpl {

        /* JADX INFO: renamed from: ч0447ч0447ччч, reason: contains not printable characters */
        public Object f69404470447;

        /* JADX INFO: renamed from: чч04470447ччч, reason: contains not printable characters */
        public /* synthetic */ Object f69504470447;

        /* JADX INFO: renamed from: ччч0447ччч, reason: contains not printable characters */
        public Object f6960447;

        /* JADX INFO: renamed from: чччч0447чч, reason: contains not printable characters */
        public int f6970447;

        public C0190(Continuation<? super C0190> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ҁ04800480ҀҀҀ0480, reason: contains not printable characters */
        public static int m2576048004800480() {
            return 27;
        }

        /* JADX INFO: renamed from: Ҁ0480Ҁ0480ҀҀ0480, reason: contains not printable characters */
        public static int m2577048004800480() {
            return 1;
        }

        /* JADX INFO: renamed from: ҀҀ04800480ҀҀ0480, reason: contains not printable characters */
        public static int m2578048004800480() {
            return 2;
        }

        /* JADX INFO: renamed from: ҀҀҀ0480ҀҀ0480, reason: contains not printable characters */
        public static int m257904800480() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f69504470447 = obj;
            this.f6970447 |= Integer.MIN_VALUE;
            Object objM2531042504250425 = C0181.m2531042504250425(C0181.this, this);
            int iM2576048004800480 = ((m2576048004800480() + m2577048004800480()) * m2576048004800480()) % m2578048004800480();
            m257904800480();
            int iM2576048004800481 = ((m2576048004800480() + m2577048004800480()) * m2576048004800480()) % m2578048004800480();
            m257904800480();
            return objM2531042504250425;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μϑϑμμϑϑ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$computeDigest$2", f = "MalwareDataProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: й04390439й043904390439, reason: contains not printable characters */
        public int f69804390439043904390439;

        /* JADX INFO: renamed from: й0439й0439043904390439, reason: contains not printable characters */
        public final /* synthetic */ InputStream f69904390439043904390439;

        /* JADX INFO: renamed from: ййй0439043904390439, reason: contains not printable characters */
        public final /* synthetic */ MessageDigest f7000439043904390439;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0191(MessageDigest messageDigest, InputStream inputStream, Continuation<? super C0191> continuation) {
            super(2, continuation);
            this.f7000439043904390439 = messageDigest;
            this.f69904390439043904390439 = inputStream;
        }

        /* JADX INFO: renamed from: Ҁ04800480Ҁ04800480Ҁ, reason: contains not printable characters */
        public static int m25800480048004800480() {
            return 52;
        }

        /* JADX INFO: renamed from: Ҁ0480Ҁ048004800480Ҁ, reason: contains not printable characters */
        public static int m25810480048004800480() {
            return 1;
        }

        /* JADX INFO: renamed from: ҀҀ0480048004800480Ҁ, reason: contains not printable characters */
        public static int m25820480048004800480() {
            return 2;
        }

        /* JADX INFO: renamed from: ҀҀҀ048004800480Ҁ, reason: contains not printable characters */
        public static int m2583048004800480() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM25800480048004800480 = m25800480048004800480();
            int iM25810480048004800480 = (iM25800480048004800480 * (m25810480048004800480() + iM25800480048004800480)) % m25820480048004800480();
            C0191 c0191 = new C0191(this.f7000439043904390439, this.f69904390439043904390439, continuation);
            int iM25800480048004800481 = m25800480048004800480();
            int iM25810480048004800481 = (iM25800480048004800481 * (m25810480048004800480() + iM25800480048004800481)) % m25820480048004800480();
            return c0191;
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            int iM25800480048004800480 = m25800480048004800480();
            int iM25810480048004800480 = (iM25800480048004800480 * (m25810480048004800480() + iM25800480048004800480)) % m25820480048004800480();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f69804390439043904390439 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f7000439043904390439.reset();
            byte[] bArr = new byte[1048576];
            int i = this.f69904390439043904390439.read(bArr);
            while (i >= 0) {
                this.f7000439043904390439.update(bArr, 0, i);
                i = this.f69904390439043904390439.read(bArr);
                int iM25800480048004800481 = ((m25800480048004800480() + m25810480048004800480()) * m25800480048004800480()) % m25820480048004800480();
                m2583048004800480();
            }
            return this.f7000439043904390439.digest();
        }

        /* JADX INFO: renamed from: Х04250425Х04250425Х, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            C0191 c0191Create = create(coroutineScope, continuation);
            int iM25800480048004800480 = m25800480048004800480();
            int iM25800480048004800481 = ((m25800480048004800480() + m25810480048004800480()) * m25800480048004800480()) % m25820480048004800480();
            m2583048004800480();
            int iM25810480048004800480 = (iM25800480048004800480 * (m25810480048004800480() + iM25800480048004800480)) % m25820480048004800480();
            return c0191Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμμϑϑ$μϑϑϑμϑϑ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider", f = "MalwareDataProvider.kt", i = {0, 0, 0, 1}, l = {201, 217}, m = "scanPackage", n = {"this", "mc", "apkFile", "mc"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class C0192 extends ContinuationImpl {

        /* JADX INFO: renamed from: ч04470447ч0447чч, reason: contains not printable characters */
        public Object f702044704470447;

        /* JADX INFO: renamed from: ч0447ч04470447чч, reason: contains not printable characters */
        public Object f703044704470447;

        /* JADX INFO: renamed from: чч044704470447чч, reason: contains not printable characters */
        public /* synthetic */ Object f704044704470447;

        /* JADX INFO: renamed from: чч0447ч0447чч, reason: contains not printable characters */
        public Object f70504470447;

        /* JADX INFO: renamed from: ччч04470447чч, reason: contains not printable characters */
        public Object f70604470447;

        /* JADX INFO: renamed from: ччччч0447ч, reason: contains not printable characters */
        public int f7070447;

        public C0192(Continuation<? super C0192> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ҁ04800480Ҁ0480Ҁ0480, reason: contains not printable characters */
        public static int m25850480048004800480() {
            return 63;
        }

        /* JADX INFO: renamed from: Ҁ0480Ҁ04800480Ҁ0480, reason: contains not printable characters */
        public static int m25860480048004800480() {
            return 1;
        }

        /* JADX INFO: renamed from: ҀҀ048004800480Ҁ0480, reason: contains not printable characters */
        public static int m25870480048004800480() {
            return 2;
        }

        /* JADX INFO: renamed from: ҀҀҀ04800480Ҁ0480, reason: contains not printable characters */
        public static int m2588048004800480() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f704044704470447 = obj;
            this.f7070447 |= Integer.MIN_VALUE;
            Object objM2533042504250425 = C0181.m2533042504250425(C0181.this, null, null, this);
            int iM25850480048004800480 = ((m25850480048004800480() + m25860480048004800480()) * m25850480048004800480()) % m25870480048004800480();
            m2588048004800480();
            return objM2533042504250425;
        }
    }

    static {
        C0186 c0186 = new C0186(null);
        int iM2543048004800480 = m2543048004800480();
        if ((iM2543048004800480 * (f65104800480 + iM2543048004800480)) % f65204800480 != 0) {
            f6500480048004800480 = m2543048004800480();
            f6530480 = m2543048004800480();
            int i = f6500480048004800480;
            if ((i * (f65104800480 + i)) % f65204800480 != 0) {
                f6500480048004800480 = m2543048004800480();
                f6530480 = m2543048004800480();
            }
        }
        f64804390439043904390439 = c0186;
        f64904390439043904390439 = new Regex("\\.[^.]*$");
    }

    public C0181(Context context, C0089 c0089, C0487 c0487, C0303 c0303) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(c0089, "dataManager");
        Intrinsics.checkNotNullParameter(c0487, "serializer");
        Intrinsics.checkNotNullParameter(c0303, "storage");
        this.f65804390439 = context;
        this.f655043904390439 = c0089;
        this.f656043904390439 = c0487;
        this.f6540439043904390439 = c0303;
        C0058 c0058 = C0058.f80453045304530453;
        this.f657043904390439 = CollectionsKt.listOf(new C0114[]{c0058.m19200423(), c0058.m190404230423()});
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Х042504250425ХХ0425, reason: contains not printable characters */
    private final Object m25290425042504250425(InputStream inputStream, MessageDigest messageDigest, Continuation<? super byte[]> continuation) {
        C0184 c0184;
        if (continuation instanceof C0184) {
            c0184 = (C0184) continuation;
            int i = c0184.f6680439043904390439;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0184.f6680439043904390439 = i - Integer.MIN_VALUE;
            } else {
                c0184 = new C0184(continuation);
            }
        } else {
            c0184 = new C0184(continuation);
        }
        Object objWithContext = c0184.f669043904390439;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0184.f6680439043904390439;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io = Dispatchers.getIO();
            C0191 c0191 = new C0191(messageDigest, inputStream, null);
            c0184.f6680439043904390439 = 1;
            objWithContext = BuildersKt.withContext(io, c0191, c0184);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (((f6500480048004800480 + m2545048004800480()) * f6500480048004800480) % f65204800480 != f6530480) {
                f6500480048004800480 = m2543048004800480();
                f6530480 = 91;
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "InputStream.computeDiges…digest.digest()\n        }");
        int i3 = f6500480048004800480;
        if (((f65104800480 + i3) * i3) % f65204800480 != f6530480) {
            f6500480048004800480 = m2543048004800480();
            f6530480 = m2543048004800480();
        }
        return objWithContext;
    }

    /* JADX INFO: renamed from: Х04250425Х0425Х0425, reason: contains not printable characters */
    private final String m25300425042504250425() {
        String strM3059046704670467 = C0303.m3059046704670467(this.f6540439043904390439, "mwSigListVersion", null, 2, null);
        if (strM3059046704670467 != null) {
            return strM3059046704670467;
        }
        int iM2545048004800480 = (f6500480048004800480 + m2545048004800480()) * f6500480048004800480;
        int i = f65204800480;
        if (iM2545048004800480 % i != f6530480) {
            f6500480048004800480 = 75;
            f6530480 = 21;
        }
        int i2 = f6500480048004800480;
        if (((f65104800480 + i2) * i2) % i != f6530480) {
            f6500480048004800480 = m2543048004800480();
            f6530480 = 68;
        }
        return "";
    }

    /* JADX INFO: renamed from: Х04250425ХХХ0425, reason: contains not printable characters */
    public static final /* synthetic */ Object m2531042504250425(C0181 c0181, Continuation continuation) {
        int i = f6500480048004800480;
        int iM254604800480 = ((f65104800480 + i) * i) % m254604800480();
        int i2 = f6530480;
        if (iM254604800480 != i2) {
            int i3 = f6500480048004800480;
            if (((f65104800480 + i3) * i3) % f65204800480 != i2) {
                f6500480048004800480 = 30;
                f6530480 = m2543048004800480();
            }
            f6500480048004800480 = 31;
            f6530480 = 91;
        }
        return c0181.m2534042504250425(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x010e  */
    /* JADX WARN: Code duplicated, block: B:61:0x011a  */
    /* JADX WARN: Code duplicated, block: B:63:0x011f A[Catch: all -> 0x0176, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0176, blocks: (B:71:0x016e, B:77:0x017a, B:78:0x017d, B:63:0x011f, B:16:0x004b, B:70:0x0168, B:64:0x0124, B:75:0x0178), top: B:91:0x003d, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x014e  */
    /* JADX WARN: Code duplicated, block: B:68:0x015b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x018e  */
    /* JADX WARN: Code duplicated, block: B:84:0x019a  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v25, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.inmobile.MalwareCategory] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18, types: [rrdmyaixwdidvtq.μμμμμϑϑ] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [rrdmyaixwdidvtq.μμμμμϑϑ] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, rrdmyaixwdidvtq.μμμμμϑϑ] */
    /* JADX WARN: Type inference failed for: r9v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX INFO: renamed from: Х0425Х04250425Х0425, reason: contains not printable characters */
    private final Object m25320425042504250425(String str, MalwareCategory malwareCategory, Continuation<? super Boolean> continuation) {
        C0192 c0192;
        ?? r12;
        Object obj;
        ?? r2;
        Object obj2;
        ?? r13;
        ?? r3;
        MalwareCategory malwareCategory2;
        int i;
        ?? r10;
        Closeable closeable;
        Throwable th;
        if (continuation instanceof C0192) {
            c0192 = (C0192) continuation;
            int i2 = c0192.f7070447;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0192.f7070447 = i2 - Integer.MIN_VALUE;
            } else {
                c0192 = new C0192(continuation);
            }
        } else {
            c0192 = new C0192(continuation);
        }
        Object objM25290425042504250425 = c0192.f704044704470447;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = f6500480048004800480;
        if ((i3 * (f65104800480 + i3)) % m254604800480() != 0) {
            f6500480048004800480 = m2543048004800480();
            f6530480 = m2543048004800480();
        }
        ?? r4 = c0192.f7070447;
        boolean z = false;
        try {
            try {
                try {
                    if (r4 != 0) {
                        if (r4 == 1) {
                            int i4 = f6500480048004800480;
                            if (((f65104800480 + i4) * i4) % m254604800480() != f6530480) {
                                int i5 = f6500480048004800480;
                                if ((i5 * (f65104800480 + i5)) % f65204800480 != 0) {
                                    f6500480048004800480 = m2543048004800480();
                                    f6530480 = 14;
                                }
                                f6500480048004800480 = m2543048004800480();
                                f6530480 = 93;
                            }
                            closeable = (Closeable) c0192.f703044704470447;
                            str = (File) c0192.f70604470447;
                            malwareCategory = (MalwareCategory) c0192.f702044704470447;
                            r4 = (C0181) c0192.f70504470447;
                            try {
                                ResultKt.throwOnFailure(objM25290425042504250425);
                                r4 = r4;
                                str = str;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(closeable, th);
                                    throw th3;
                                }
                            }
                        } else {
                            if (r4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Closeable closeable2 = (Closeable) c0192.f702044704470447;
                            MalwareCategory malwareCategory3 = (MalwareCategory) c0192.f70504470447;
                            ResultKt.throwOnFailure(objM25290425042504250425);
                            this = closeable2;
                            str = malwareCategory3;
                        }
                        String strDecodeToString = StringsKt.decodeToString((byte[]) objM25290425042504250425);
                        CloseableKt.closeFinally((Closeable) this, (Throwable) null);
                        obj = Result.constructor-impl(strDecodeToString);
                        r10 = str;
                        if (Result.exceptionOrNull-impl(obj) != null) {
                            return Boxing.boxBoolean(false);
                        }
                        if (r10.getDexSigList$sse_stNormalRelease().contains((String) obj)) {
                            r10.setDex$sse_stNormalRelease(true);
                            z = true;
                        }
                        return Boxing.boxBoolean(z);
                    }
                    ResultKt.throwOnFailure(objM25290425042504250425);
                    File file = new File((String) str);
                    if (!file.isFile()) {
                        return Boxing.boxBoolean(false);
                    }
                    try {
                        Result.Companion companion = Result.Companion;
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(\"MD5\")");
                            c0192.f70504470447 = this;
                            c0192.f702044704470447 = malwareCategory;
                            c0192.f70604470447 = file;
                            c0192.f703044704470447 = fileInputStream;
                            c0192.f7070447 = 1;
                            Object objM25290425042504250426 = m25290425042504250425(fileInputStream, messageDigest, c0192);
                            if (objM25290425042504250426 != coroutine_suspended) {
                                r4 = this;
                                closeable = fileInputStream;
                                str = file;
                                objM25290425042504250425 = objM25290425042504250426;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th4) {
                            r4 = this;
                            closeable = fileInputStream;
                            str = file;
                            th = th4;
                            throw th;
                        }
                    } catch (Throwable th5) {
                        r2 = this;
                        th = th5;
                        r12 = file;
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        r3 = r2;
                        r13 = r12;
                    }
                    String strM3787043B043B043B043B = C0452.m3787043B043B043B043B((byte[]) objM25290425042504250425);
                    CloseableKt.closeFinally(closeable, (Throwable) null);
                    obj2 = Result.constructor-impl(strM3787043B043B043B043B);
                    r13 = str;
                    r3 = r4;
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        CloseableKt.closeFinally((Closeable) this, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th8));
                r10 = str;
            }
        } catch (Throwable th9) {
            th = th9;
            r12 = str;
            r2 = r4;
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            r3 = r2;
            r13 = r12;
            malwareCategory2 = malwareCategory;
            if (Result.exceptionOrNull-impl(obj2) == null) {
                return Boxing.boxBoolean(false);
            }
            if (malwareCategory2.getSigList$sse_stNormalRelease().contains((String) obj2)) {
                return Boxing.boxBoolean(true);
            }
            ZipFile zipFile = new ZipFile((File) r13);
            InputStream inputStream = zipFile.getInputStream(zipFile.getEntry("classes.dex"));
            Intrinsics.checkNotNullExpressionValue(inputStream, "it.getInputStream(it.getEntry(\"classes.dex\"))");
            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
            Intrinsics.checkNotNullExpressionValue(messageDigest2, "getInstance(\"SHA-256\")");
            c0192.f70504470447 = malwareCategory2;
            c0192.f702044704470447 = zipFile;
            c0192.f70604470447 = null;
            c0192.f703044704470447 = null;
            c0192.f7070447 = 2;
            objM25290425042504250425 = r3.m25290425042504250425(inputStream, messageDigest2, c0192);
            this = zipFile;
            str = malwareCategory2;
            if (objM25290425042504250425 == coroutine_suspended) {
                i = f6500480048004800480;
                if ((i * (m2545048004800480() + i)) % f65204800480 != 0) {
                    f6500480048004800480 = m2543048004800480();
                    f6530480 = m2543048004800480();
                }
                return coroutine_suspended;
            }
            String strDecodeToString2 = StringsKt.decodeToString((byte[]) objM25290425042504250425);
            CloseableKt.closeFinally((Closeable) this, (Throwable) null);
            obj = Result.constructor-impl(strDecodeToString2);
            r10 = str;
            if (Result.exceptionOrNull-impl(obj) != null) {
                return Boxing.boxBoolean(false);
            }
            if (r10.getDexSigList$sse_stNormalRelease().contains((String) obj)) {
                r10.setDex$sse_stNormalRelease(true);
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
        malwareCategory2 = malwareCategory;
        if (Result.exceptionOrNull-impl(obj2) == null) {
            return Boxing.boxBoolean(false);
        }
        if (malwareCategory2.getSigList$sse_stNormalRelease().contains((String) obj2)) {
            return Boxing.boxBoolean(true);
        }
        ZipFile zipFile2 = new ZipFile((File) r13);
        InputStream inputStream2 = zipFile2.getInputStream(zipFile2.getEntry("classes.dex"));
        Intrinsics.checkNotNullExpressionValue(inputStream2, "it.getInputStream(it.getEntry(\"classes.dex\"))");
        MessageDigest messageDigest3 = MessageDigest.getInstance("SHA-256");
        Intrinsics.checkNotNullExpressionValue(messageDigest3, "getInstance(\"SHA-256\")");
        c0192.f70504470447 = malwareCategory2;
        c0192.f702044704470447 = zipFile2;
        c0192.f70604470447 = null;
        c0192.f703044704470447 = null;
        c0192.f7070447 = 2;
        objM25290425042504250425 = r3.m25290425042504250425(inputStream2, messageDigest3, c0192);
        this = zipFile2;
        str = malwareCategory2;
        if (objM25290425042504250425 == coroutine_suspended) {
            i = f6500480048004800480;
            if ((i * (m2545048004800480() + i)) % f65204800480 != 0) {
                f6500480048004800480 = m2543048004800480();
                f6530480 = m2543048004800480();
            }
            return coroutine_suspended;
        }
        String strDecodeToString3 = StringsKt.decodeToString((byte[]) objM25290425042504250425);
        CloseableKt.closeFinally((Closeable) this, (Throwable) null);
        obj = Result.constructor-impl(strDecodeToString3);
        r10 = str;
        if (Result.exceptionOrNull-impl(obj) != null) {
            return Boxing.boxBoolean(false);
        }
        if (r10.getDexSigList$sse_stNormalRelease().contains((String) obj)) {
            r10.setDex$sse_stNormalRelease(true);
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: renamed from: Х0425Х0425ХХ0425, reason: contains not printable characters */
    public static final /* synthetic */ Object m2533042504250425(C0181 c0181, String str, MalwareCategory malwareCategory, Continuation continuation) {
        int i = f6500480048004800480;
        if (((f65104800480 + i) * i) % f65204800480 != m2544048004800480()) {
            f6500480048004800480 = 83;
            f6530480 = 85;
            if (((m2543048004800480() + f65104800480) * m2543048004800480()) % f65204800480 != f6530480) {
                f6500480048004800480 = 88;
                f6530480 = m2543048004800480();
            }
        }
        return c0181.m25320425042504250425(str, malwareCategory, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:57:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Х0425ХХ0425Х0425, reason: contains not printable characters */
    private final Object m2534042504250425(Continuation<? super MalwareLog> continuation) throws InMobileException, InMobileFailedException {
        C0190 c0190;
        C0181 c0181;
        MalwareLog malwareLog;
        Object objM209004230423042304230423;
        C0181 c0182;
        MalwareLog malwareLog2;
        if (continuation instanceof C0190) {
            c0190 = (C0190) continuation;
            int i = c0190.f6970447;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0190.f6970447 = i - Integer.MIN_VALUE;
            } else {
                c0190 = new C0190(continuation);
            }
        } else {
            c0190 = new C0190(continuation);
        }
        Object objM25360425042504250425 = c0190.f69504470447;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0190.f6970447;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    this = (C0181) c0190.f6960447;
                    ResultKt.throwOnFailure(objM25360425042504250425);
                } else {
                    if (i2 != 2) {
                        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        if (((f6500480048004800480 + m2545048004800480()) * f6500480048004800480) % f65204800480 == m2544048004800480()) {
                            throw illegalStateException;
                        }
                        f6500480048004800480 = 21;
                        f6530480 = 79;
                        throw illegalStateException;
                    }
                    malwareLog = (MalwareLog) c0190.f69404470447;
                    c0182 = (C0181) c0190.f6960447;
                    ResultKt.throwOnFailure(objM25360425042504250425);
                }
                if (((Boolean) ((C0076) objM25360425042504250425).m203404540454(C0058.f80453045304530453.m189904230423(), C0185.f67004470447)).booleanValue()) {
                    malwareLog.setTamperDetected$sse_stNormalRelease(true);
                    malwareLog.setMalwareStatus$sse_stNormalRelease("COMPROMISED");
                    malwareLog.setMalwareReasonCode$sse_stNormalRelease("TAMPER_DETECTED");
                }
                malwareLog.setSdkVersion$sse_stNormalRelease("7.0.0");
                malwareLog.setSigFileVersion$sse_stNormalRelease(c0182.m25300425042504250425());
                return malwareLog;
            }
            ResultKt.throwOnFailure(objM25360425042504250425);
            MalwareSigFile malwareSigFileM2538042504250425 = m2538042504250425();
            int iM2543048004800480 = m2543048004800480();
            if ((iM2543048004800480 * (f65104800480 + iM2543048004800480)) % m254604800480() != 0) {
                f6500480048004800480 = 15;
                f6530480 = m2543048004800480();
            }
            if (malwareSigFileM2538042504250425.getMalwareMap().isEmpty()) {
                MalwareLog malwareLog3 = new MalwareLog((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
                malwareLog3.setMalwareStatus$sse_stNormalRelease("COMPROMISED");
                malwareLog3.setMalwareReasonCode$sse_stNormalRelease("COMPROMISED");
                int i3 = f6500480048004800480;
                if (((f65104800480 + i3) * i3) % f65204800480 != f6530480) {
                    f6500480048004800480 = 17;
                    f6530480 = m2543048004800480();
                }
                c0181 = this;
                malwareLog = malwareLog3;
                C0089 c0089 = c0181.f655043904390439;
                List<? extends C0114<?>> listListOf = CollectionsKt.listOf(C0058.f80453045304530453.m189904230423());
                c0190.f6960447 = c0181;
                c0190.f69404470447 = malwareLog;
                c0190.f6970447 = 2;
                objM209004230423042304230423 = c0089.m209004230423042304230423(listListOf, c0190);
                if (objM209004230423042304230423 != coroutine_suspended) {
                    c0182 = c0181;
                    objM25360425042504250425 = objM209004230423042304230423;
                    if (((Boolean) ((C0076) objM25360425042504250425).m203404540454(C0058.f80453045304530453.m189904230423(), C0185.f67004470447)).booleanValue()) {
                        malwareLog.setTamperDetected$sse_stNormalRelease(true);
                        malwareLog.setMalwareStatus$sse_stNormalRelease("COMPROMISED");
                        malwareLog.setMalwareReasonCode$sse_stNormalRelease("TAMPER_DETECTED");
                    }
                    malwareLog.setSdkVersion$sse_stNormalRelease("7.0.0");
                    malwareLog.setSigFileVersion$sse_stNormalRelease(c0182.m25300425042504250425());
                    return malwareLog;
                }
            } else {
                String version = malwareSigFileM2538042504250425.getVersion();
                Regex regex = f64904390439043904390439;
                int i4 = f6500480048004800480;
                if ((i4 * (f65104800480 + i4)) % f65204800480 != 0) {
                    f6500480048004800480 = m2543048004800480();
                    f6530480 = m2543048004800480();
                }
                String[] strArr = (String[]) regex.split(version, 0).toArray(new String[0]);
                if (StringsKt.contains$default(strArr[0], ".", false, 2, (Object) null)) {
                    version = strArr[0];
                }
                if (Double.parseDouble(version) < 3.0d) {
                    throw new InMobileFailedException("SIGFILE_OUT_OF_DATE", "Malware signature file is out of date");
                }
                c0190.f6960447 = this;
                c0190.f6970447 = 1;
                objM25360425042504250425 = m25360425042504250425(malwareSigFileM2538042504250425, c0190);
                if (objM25360425042504250425 == coroutine_suspended) {
                }
            }
            return coroutine_suspended;
            List list = (List) objM25360425042504250425;
            if (list.isEmpty()) {
                malwareLog2 = new MalwareLog((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
                malwareLog2.setMalwareStatus$sse_stNormalRelease("NO_MALWARE_FOUND");
                malwareLog2.setMalwareReasonCode$sse_stNormalRelease("NO_ERROR");
            } else {
                malwareLog2 = new MalwareLog((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
                malwareLog2.setMalwareStatus$sse_stNormalRelease("MALWARE_FOUND");
                malwareLog2.setMalwareReasonCode$sse_stNormalRelease("NO_ERROR");
                malwareLog2.setMalwareListWithCategories$sse_stNormalRelease(list);
            }
            c0181 = this;
            malwareLog = malwareLog2;
            C0089 c00810 = c0181.f655043904390439;
            List<? extends C0114<?>> listListOf2 = CollectionsKt.listOf(C0058.f80453045304530453.m189904230423());
            c0190.f6960447 = c0181;
            c0190.f69404470447 = malwareLog;
            c0190.f6970447 = 2;
            objM209004230423042304230423 = c00810.m209004230423042304230423(listListOf2, c0190);
            if (objM209004230423042304230423 != coroutine_suspended) {
                c0182 = c0181;
                objM25360425042504250425 = objM209004230423042304230423;
                if (((Boolean) ((C0076) objM25360425042504250425).m203404540454(C0058.f80453045304530453.m189904230423(), C0185.f67004470447)).booleanValue()) {
                    malwareLog.setTamperDetected$sse_stNormalRelease(true);
                    malwareLog.setMalwareStatus$sse_stNormalRelease("COMPROMISED");
                    malwareLog.setMalwareReasonCode$sse_stNormalRelease("TAMPER_DETECTED");
                }
                malwareLog.setSdkVersion$sse_stNormalRelease("7.0.0");
                malwareLog.setSigFileVersion$sse_stNormalRelease(c0182.m25300425042504250425());
                return malwareLog;
            }
            return coroutine_suspended;
        } catch (Exception e) {
            C0458.m3817047F047F047F(e);
            throw new InMobileException("SIGFILE_CORRUPT", "Malware signature file is corrupt: " + e.getMessage(), (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
        } catch (InMobileException e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: Х0425ХХХХ0425, reason: contains not printable characters */
    public static final /* synthetic */ Object m253504250425(C0181 c0181, InputStream inputStream, MessageDigest messageDigest, Continuation continuation) {
        int i = f6500480048004800480;
        int i2 = f65104800480;
        int i3 = (i + i2) * i;
        int i4 = f65204800480;
        if ((i * (i2 + i)) % i4 != 0) {
            f6500480048004800480 = 77;
            f6530480 = 45;
        }
        if (i3 % i4 != f6530480) {
            f6500480048004800480 = 49;
            f6530480 = m2543048004800480();
        }
        return c0181.m25290425042504250425(inputStream, messageDigest, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ХХ042504250425Х0425, reason: contains not printable characters */
    private final Object m25360425042504250425(MalwareSigFile malwareSigFile, Continuation<? super List<MalwareCategory>> continuation) {
        C0182 c0182;
        if (continuation instanceof C0182) {
            c0182 = (C0182) continuation;
            int i = c0182.f66204470447;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0182.f66204470447 = i - Integer.MIN_VALUE;
            } else {
                c0182 = new C0182(continuation);
            }
        } else {
            c0182 = new C0182(continuation);
        }
        Object obj = c0182.f66104470447;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0182.f66204470447;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) c0182.f66004470447;
            ResultKt.throwOnFailure(obj);
            return list;
        }
        ResultKt.throwOnFailure(obj);
        Mutex mutexMutex$default = MutexKt.Mutex$default(false, 1, (Object) null);
        ArrayList arrayList = new ArrayList();
        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
        C0187 c0187 = new C0187(malwareSigFile, this, mutexMutex$default, arrayList, null);
        c0182.f66004470447 = arrayList;
        c0182.f66204470447 = 1;
        if (BuildersKt.withContext(coroutineDispatcher, c0187, c0182) != coroutine_suspended) {
            return arrayList;
        }
        int i3 = f6500480048004800480;
        int i4 = f65104800480;
        int i5 = f65204800480;
        if (((i3 + i4) * i3) % i5 != f6530480) {
            if ((i3 * (i4 + i3)) % i5 != 0) {
                f6500480048004800480 = m2543048004800480();
                f6530480 = 93;
            }
            f6500480048004800480 = 7;
            f6530480 = 72;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: ХХ04250425ХХ0425, reason: contains not printable characters */
    public static final /* synthetic */ Object m2537042504250425(C0181 c0181, MalwareSigFile malwareSigFile, Continuation continuation) {
        Object objM25360425042504250425 = c0181.m25360425042504250425(malwareSigFile, continuation);
        int i = f6500480048004800480;
        int i2 = f65104800480;
        int i3 = (i + i2) * i;
        int i4 = f65204800480;
        if ((i * (i2 + i)) % i4 != 0) {
            f6500480048004800480 = 32;
            f6530480 = 74;
        }
        if (i3 % i4 != f6530480) {
            f6500480048004800480 = m2543048004800480();
            f6530480 = m2543048004800480();
        }
        return objM25360425042504250425;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ХХ0425Х0425Х0425, reason: contains not printable characters */
    private final MalwareSigFile m2538042504250425() throws InMobileException, InMobileFailedException {
        String strM3077046704670467 = this.f6540439043904390439.m3077046704670467("mwSigList");
        if (strM3077046704670467 != null) {
            return (MalwareSigFile) this.f656043904390439.m4001042404240424(strM3077046704670467, MalwareSigFile.class);
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("MISSING_MALWARE_SIGNATURES", "Malware signature file is null or empty");
        int i = f6500480048004800480;
        if (((f65104800480 + i) * i) % f65204800480 == 0) {
            throw inMobileFailedException;
        }
        if (((i + m2545048004800480()) * f6500480048004800480) % f65204800480 != f6530480) {
            f6500480048004800480 = 75;
            f6530480 = m2543048004800480();
        }
        f6500480048004800480 = 90;
        f6530480 = m2543048004800480();
        throw inMobileFailedException;
    }

    /* JADX INFO: renamed from: ХХ0425ХХХ0425, reason: contains not printable characters */
    public static final /* synthetic */ Object m253904250425(C0181 c0181, String str, MalwareCategory malwareCategory, Continuation continuation) {
        int i = f6500480048004800480;
        if ((i * (f65104800480 + i)) % f65204800480 != 0) {
            f6500480048004800480 = 65;
            f6530480 = m2543048004800480();
        }
        int i2 = f6500480048004800480;
        if (((f65104800480 + i2) * i2) % m254604800480() != f6530480) {
            f6500480048004800480 = 91;
            f6530480 = 99;
        }
        return c0181.m254204250425(str, malwareCategory, continuation);
    }

    /* JADX INFO: renamed from: ХХХ04250425Х0425, reason: contains not printable characters */
    private final ApplicationInfo m2540042504250425(String str) throws Throwable {
        try {
            try {
                PackageManager packageManager = (PackageManager) Class.forName(C0237.m27820472047204720472("]}v\u001c$%3\u0004Dgi\u0007\u0003\u0013,l\rPRok\u0006\u0015", (char) (C0327.m317104150415() ^ (-125442734)), (char) (C0325.m3165041504150415() ^ (-1960808748)), (char) (C0327.m317104150415() ^ (-125442641)))).getMethod(C0237.m277804720472047204720472("\u001a\u0017%\u007f\u0010\u0011\u0018\r\u0012\u000fu\t\u0015\u0007\f\t\u0015", (char) (C0327.m317104150415() ^ (-125442739)), (char) (C0328.m31720415041504150415() ^ 326586954)), null).invoke(this.f65804390439, null);
                int i = f6500480048004800480;
                if ((i * (f65104800480 + i)) % f65204800480 != 0) {
                    f6500480048004800480 = m2543048004800480();
                    f6530480 = m2543048004800480();
                }
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, PackageManager.ApplicationInfoFlags.of(0L));
                int i2 = f6500480048004800480;
                if ((i2 * (f65104800480 + i2)) % f65204800480 != 0) {
                    f6500480048004800480 = 57;
                    f6530480 = m2543048004800480();
                }
                return applicationInfo;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ХХХ0425ХХ0425, reason: contains not printable characters */
    public static final /* synthetic */ ApplicationInfo m254104250425(C0181 c0181, String str) {
        int i = f6500480048004800480;
        int i2 = f65104800480;
        int i3 = (i + i2) * i;
        int i4 = f65204800480;
        if (i3 % i4 != f6530480) {
            f6500480048004800480 = 23;
            f6530480 = 90;
            if (((i2 + 23) * 23) % i4 != 90) {
                f6500480048004800480 = 67;
                f6530480 = 79;
            }
        }
        return c0181.m2540042504250425(str);
    }

    /* JADX INFO: renamed from: ХХХХ0425Х0425, reason: contains not printable characters */
    private final Object m254204250425(String str, MalwareCategory malwareCategory, Continuation<? super Boolean> continuation) {
        boolean zContains$default = StringsKt.contains$default(str, "inmobile", false, 2, (Object) null);
        int i = f6500480048004800480;
        if ((i * (f65104800480 + i)) % f65204800480 != 0) {
            f6500480048004800480 = m2543048004800480();
            f6530480 = m2543048004800480();
        }
        if (zContains$default) {
            return Boxing.boxBoolean(true);
        }
        int i2 = f6500480048004800480;
        if (((f65104800480 + i2) * i2) % f65204800480 != f6530480) {
            f6500480048004800480 = 16;
            f6530480 = 13;
        }
        return (Intrinsics.areEqual(malwareCategory.getMalwareCategory(), "Crimeware") && malwareCategory.getSigList$sse_stNormalRelease().contains("00000000000000000000000000000000")) ? Boxing.boxBoolean(true) : BuildersKt.withContext(Dispatchers.getIO(), new C0183(str, malwareCategory, null), continuation);
    }

    /* JADX INFO: renamed from: Ҁ04800480ҀҀ0480Ҁ, reason: contains not printable characters */
    public static int m2543048004800480() {
        return 16;
    }

    /* JADX INFO: renamed from: Ҁ0480Ҁ0480Ҁ0480Ҁ, reason: contains not printable characters */
    public static int m2544048004800480() {
        return 0;
    }

    /* JADX INFO: renamed from: ҀҀ04800480Ҁ0480Ҁ, reason: contains not printable characters */
    public static int m2545048004800480() {
        return 1;
    }

    /* JADX INFO: renamed from: ҀҀҀ0480Ҁ0480Ҁ, reason: contains not printable characters */
    public static int m254604800480() {
        return 2;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0074
    /* JADX INFO: renamed from: Х042504250425ХХХ */
    public Object mo2021042504250425(C0114<?> c0114, Continuation<Object> continuation) {
        C0058 c0058 = C0058.f80453045304530453;
        if (Intrinsics.areEqual(c0114, c0058.m19200423())) {
            int i = f6500480048004800480;
            if (((f65104800480 + i) * i) % f65204800480 != f6530480) {
                f6500480048004800480 = m2543048004800480();
                f6530480 = m2543048004800480();
            }
            return m2534042504250425(continuation);
        }
        int i2 = f6500480048004800480;
        if (((f65104800480 + i2) * i2) % m254604800480() != f6530480) {
            f6500480048004800480 = 91;
            f6530480 = m2543048004800480();
        }
        if (Intrinsics.areEqual(c0114, c0058.m190404230423())) {
            return m25300425042504250425();
        }
        return null;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0074
    /* JADX INFO: renamed from: ХХ04250425ХХХ */
    public List<C0114<?>> mo202204250425() {
        int i = f6500480048004800480;
        if (((f65104800480 + i) * i) % f65204800480 != f6530480) {
            f6500480048004800480 = m2543048004800480();
            f6530480 = 83;
        }
        List<C0114<?>> list = this.f657043904390439;
        int i2 = f6500480048004800480;
        if ((i2 * (f65104800480 + i2)) % f65204800480 != 0) {
            f6500480048004800480 = m2543048004800480();
            f6530480 = 33;
        }
        return list;
    }
}
