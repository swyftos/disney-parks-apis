package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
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
import jq0.f1;
import jq0.p1;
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
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u00017B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u0004\u0018\u00010!2\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0012J!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0&2\u0006\u0010%\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020,*\u00020)2\u0006\u0010+\u001a\u00020*H\u0082@ø\u0001\u0000¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R(\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020!0\u001f0&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MalwareDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "Landroid/content/Context;", "appContext", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializer", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "", "packagePath", "Lcom/inmobile/MalwareCategory;", "mc", "", "detectMalware", "(Ljava/lang/String;Lcom/inmobile/MalwareCategory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionLog", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/models/MalwareSigFile;", "getMalwareSigFile", "()Lcom/inmobile/sse/models/MalwareSigFile;", "getMalwareVersion", "()Ljava/lang/String;", "packageName", "Landroid/content/pm/ApplicationInfo;", "lookupApplicationInfo", "(Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", OrionDeepLinkConstants.ID_KEY, "", "provide", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scanPackage", "malwareSigFile", "", "scanPackages", "(Lcom/inmobile/sse/models/MalwareSigFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/InputStream;", "Ljava/security/MessageDigest;", "digest", "", "computeDigest", "(Ljava/io/InputStream;Ljava/security/MessageDigest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataProvided", "Ljava/util/List;", "getDataProvided", "()Ljava/util/List;", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMalwareDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,266:1\n37#2,2:267\n*S KotlinDebug\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider\n*L\n82#1:267,2\n*E\n"})
public final class r implements jq0.e {

    @NotNull
    public static final e f;

    @NotNull
    private static final Regex g;
    public static int h = 4;
    public static int i = 0;
    public static int j = 1;
    public static int k = 2;

    @NotNull
    private final Context a;

    @NotNull
    private final j b;

    @NotNull
    private final p1 c;

    @NotNull
    private final jq0.h0 d;

    @NotNull
    private final List<jq0.o<?>> e;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider", f = "MalwareDataProvider.kt", i = {0}, l = {137}, m = "scanPackages", n = {"detectedMalwareList"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public Object o;
        public /* synthetic */ Object p;
        public int r;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return r.k(r.this, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$detectMalware$2", f = "MalwareDataProvider.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Boolean>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ MalwareCategory r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, MalwareCategory malwareCategory, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = malwareCategory;
        }

        public static int k() {
            return 59;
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
        public final Object c(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Boolean> continuation) {
            int iK = ((k() + n()) * k()) % l();
            m();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            b bVar = r.this.new b(this.q, this.r, continuation);
            int iK = k();
            if ((iK * (n() + iK)) % l() != 0) {
                int iK2 = k();
                int iN = (iK2 * (n() + iK2)) % l();
            }
            return bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            Object objC = c((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iK2 = k();
            int iN2 = (iK2 * (n() + iK2)) % l();
            return objC;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            r rVar = r.this;
            String str = this.q;
            MalwareCategory malwareCategory = this.r;
            this.o = 1;
            Object objG = r.g(rVar, str, malwareCategory, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider", f = "MalwareDataProvider.kt", i = {}, l = {252}, m = "computeDigest", n = {}, s = {})
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object o;
        public int q;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public static int k() {
            return 83;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            int i = this.q | Integer.MIN_VALUE;
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            this.q = i;
            return r.i(r.this, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "result", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke", "(Lcom/inmobile/sse/datacollection/providers/CollectionResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class d extends Lambda implements Function1<rrdmyaixwdidvtq.c, Boolean> {
        public static final d l = new d();

        static {
            int iF = f();
            int iG = (iF * (g() + iF)) % h();
        }

        public d() {
            super(1);
        }

        public static int f() {
            return 98;
        }

        public static int g() {
            return 1;
        }

        public static int h() {
            return 2;
        }

        public static int i() {
            return 0;
        }

        @NotNull
        public final Boolean a(@NotNull rrdmyaixwdidvtq.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "result");
            s0.a.g("Frida detection could not be completed due to: " + cVar, new Object[0]);
            return Boolean.FALSE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            rrdmyaixwdidvtq.c cVar = (rrdmyaixwdidvtq.c) obj;
            if (((f() + g()) * f()) % h() != i()) {
                int iF = ((f() + g()) * f()) % h();
                i();
            }
            return a(cVar);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MalwareDataProvider$Companion;", "", "<init>", "()V", "", "CRIMEWARE_SIGNATURE", "Ljava/lang/String;", "MALWARE_SDK_VERSION", "Lkotlin/text/Regex;", "versionRegex", "Lkotlin/text/Regex;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e {
        private e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$scanPackages$2", f = "MalwareDataProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMalwareDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,266:1\n215#2,2:267\n*S KotlinDebug\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2\n*L\n138#1:267,2\n*E\n"})
    public static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ MalwareSigFile q;
        public final /* synthetic */ r r;
        public final /* synthetic */ gn0.a s;
        public final /* synthetic */ List<MalwareCategory> t;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$scanPackages$2$1$1", f = "MalwareDataProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nMalwareDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1855#2,2:267\n*S KotlinDebug\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2$1$1\n*L\n141#1:267,2\n*E\n"})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            public int o;
            private /* synthetic */ Object p;
            public final /* synthetic */ r q;
            public final /* synthetic */ String r;
            public final /* synthetic */ List<MalwareCategory> s;
            public final /* synthetic */ gn0.a t;
            public final /* synthetic */ List<MalwareCategory> u;

            /* JADX INFO: renamed from: rrdmyaixwdidvtq.r$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$scanPackages$2$1$1$1$1$1", f = "MalwareDataProvider.kt", i = {1}, l = {143, 272}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
            @SourceDebugExtension({"SMAP\nMalwareDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2$1$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,266:1\n107#2,10:267\n*S KotlinDebug\n*F\n+ 1 MalwareDataProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareDataProvider$scanPackages$2$1$1$1$1$1\n*L\n144#1:267,10\n*E\n"})
            public static final class C0017a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                public Object o;
                public Object p;
                public Object q;
                public int r;
                public final /* synthetic */ r s;
                public final /* synthetic */ String t;
                public final /* synthetic */ MalwareCategory u;
                public final /* synthetic */ gn0.a v;
                public final /* synthetic */ List<MalwareCategory> w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0017a(r rVar, String str, MalwareCategory malwareCategory, gn0.a aVar, List<MalwareCategory> list, Continuation<? super C0017a> continuation) {
                    super(2, continuation);
                    this.s = rVar;
                    this.t = str;
                    this.u = malwareCategory;
                    this.v = aVar;
                    this.w = list;
                }

                public static int k() {
                    return 1;
                }

                public static int l() {
                    return 0;
                }

                public static int m() {
                    return 27;
                }

                public static int n() {
                    return 2;
                }

                @Nullable
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                    int iM = ((m() + k()) * m()) % n();
                    l();
                    C0017a c0017aCreate = create(p0Var, continuation);
                    Unit unit = Unit.INSTANCE;
                    int iM2 = ((m() + k()) * m()) % n();
                    l();
                    return c0017aCreate.invokeSuspend(unit);
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    C0017a c0017a = new C0017a(this.s, this.t, this.u, this.v, this.w, continuation);
                    if (((m() + k()) * m()) % n() != l()) {
                        int iM = ((m() + k()) * m()) % n();
                        l();
                    }
                    return c0017a;
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    List<MalwareCategory> list;
                    gn0.a aVar;
                    MalwareCategory malwareCategory;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.r;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        r rVar = this.s;
                        String str = this.t;
                        MalwareCategory malwareCategory2 = this.u;
                        this.r = 1;
                        obj = r.m(rVar, str, malwareCategory2, this);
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
                        malwareCategory = (MalwareCategory) this.q;
                        list = (List) this.p;
                        aVar = (gn0.a) this.o;
                        ResultKt.throwOnFailure(obj);
                    }
                    try {
                        list.add(malwareCategory);
                        Unit unit = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    } finally {
                        aVar.u((Object) null);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        int iM = m();
                        int iK = (iM * (k() + iM)) % n();
                        gn0.a aVar2 = this.v;
                        list = this.w;
                        MalwareCategory malwareCategory3 = this.u;
                        int iM2 = m();
                        int iK2 = (iM2 * (k() + iM2)) % n();
                        this.o = aVar2;
                        this.p = list;
                        this.q = malwareCategory3;
                        this.r = 2;
                        if (aVar2.q((Object) null, this) != coroutine_suspended) {
                            aVar = aVar2;
                            malwareCategory = malwareCategory3;
                            list.add(malwareCategory);
                            Unit unit2 = Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(r rVar, String str, List<MalwareCategory> list, gn0.a aVar, List<MalwareCategory> list2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = rVar;
                this.r = str;
                this.s = list;
                this.t = aVar;
                this.u = list2;
            }

            public static int k() {
                return 0;
            }

            public static int l() {
                return 2;
            }

            public static int m() {
                return 1;
            }

            public static int n() {
                return 1;
            }

            @Nullable
            public final Object c(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                if (((m() + n()) * m()) % l() != k()) {
                    int iM = m();
                    int iN = (iM * (n() + iM)) % l();
                }
                return objInvokeSuspend;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                int iM = ((m() + n()) * m()) % l();
                k();
                a aVar = new a(this.q, this.r, this.s, this.t, this.u, continuation);
                aVar.p = obj;
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM = ((m() + n()) * m()) % l();
                k();
                int iM2 = m();
                int iN = (iM2 * (n() + iM2)) % l();
                return c((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.p;
                ApplicationInfo applicationInfoO = r.o(this.q, this.r);
                if (applicationInfoO != null && (str = applicationInfoO.publicSourceDir) != null) {
                    List<MalwareCategory> list = this.s;
                    r rVar = this.q;
                    gn0.a aVar = this.t;
                    List<MalwareCategory> list2 = this.u;
                    for (MalwareCategory malwareCategory : list) {
                        int iM = ((m() + n()) * m()) % l();
                        k();
                        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0017a(rVar, str, malwareCategory, aVar, list2, null), 3, (Object) null);
                        int iM2 = ((m() + n()) * m()) % l();
                        k();
                        String str = str;
                        rVar = rVar;
                        aVar = aVar;
                        list2 = list2;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MalwareSigFile malwareSigFile, r rVar, gn0.a aVar, List<MalwareCategory> list, Continuation<? super f> continuation) {
            super(2, continuation);
            this.q = malwareSigFile;
            this.r = rVar;
            this.s = aVar;
            this.t = list;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 36;
        }

        public static int n() {
            return 1;
        }

        @Nullable
        public final Object c(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            f fVar = new f(this.q, this.r, this.s, this.t, continuation);
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            fVar.p = obj;
            return fVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return c((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.p;
            Map malwareMap = this.q.getMalwareMap();
            r rVar = this.r;
            gn0.a aVar = this.s;
            int iM = ((m() + n()) * m()) % l();
            k();
            List<MalwareCategory> list = this.t;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            for (Map.Entry entry : malwareMap.entrySet()) {
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(rVar, (String) entry.getKey(), (List) entry.getValue(), aVar, list, null), 3, (Object) null);
                rVar = rVar;
                aVar = aVar;
                list = list;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider", f = "MalwareDataProvider.kt", i = {0, 1, 1}, l = {94, 119}, m = "getMalwareDetectionLog", n = {"this", "this", "malwareLog"}, s = {"L$0", "L$0", "L$1"})
    public static final class g extends ContinuationImpl {
        public Object o;
        public Object p;
        public /* synthetic */ Object q;
        public int s;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public static int k() {
            return 27;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            Object objE = r.e(r.this, this);
            int iK = ((k() + l()) * k()) % m();
            n();
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return objE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)[B"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider$computeDigest$2", f = "MalwareDataProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ MessageDigest p;
        public final /* synthetic */ InputStream q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MessageDigest messageDigest, InputStream inputStream, Continuation<? super h> continuation) {
            super(2, continuation);
            this.p = messageDigest;
            this.q = inputStream;
        }

        public static int k() {
            return 52;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super byte[]> continuation) {
            h hVarCreate = create(p0Var, continuation);
            int iK = k();
            int iK2 = ((k() + l()) * k()) % m();
            n();
            int iL = (iK * (l() + iK)) % m();
            return hVarCreate.invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            h hVar = new h(this.p, this.q, continuation);
            int iK2 = k();
            int iL2 = (iK2 * (l() + iK2)) % m();
            return hVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IOException {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.p.reset();
            byte[] bArr = new byte[1048576];
            int i = this.q.read(bArr);
            while (i >= 0) {
                this.p.update(bArr, 0, i);
                i = this.q.read(bArr);
                int iK2 = ((k() + l()) * k()) % m();
                n();
            }
            return this.p.digest();
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareDataProvider", f = "MalwareDataProvider.kt", i = {0, 0, 0, 1}, l = {OppErrorCodes.CART_VAL_ERR_ORDERS_DISABLED, 217}, m = "scanPackage", n = {"this", "mc", "apkFile", "mc"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class i extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public /* synthetic */ Object s;
        public int u;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public static int k() {
            return 63;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            Object objG = r.g(r.this, null, null, this);
            int iK = ((k() + l()) * k()) % m();
            n();
            return objG;
        }
    }

    static {
        e eVar = new e(null);
        int iQ = q();
        if ((iQ * (j + iQ)) % k != 0) {
            h = q();
            i = q();
            int i2 = h;
            if ((i2 * (j + i2)) % k != 0) {
                h = q();
                i = q();
            }
        }
        f = eVar;
        g = new Regex("\\.[^.]*$");
    }

    public r(@NotNull Context context, @NotNull j jVar, @NotNull p1 p1Var, @NotNull jq0.h0 h0Var) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(jVar, "dataManager");
        Intrinsics.checkNotNullParameter(p1Var, "serializer");
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        this.a = context;
        this.b = jVar;
        this.c = p1Var;
        this.d = h0Var;
        rrdmyaixwdidvtq.a aVar = rrdmyaixwdidvtq.a.a;
        this.e = CollectionsKt.listOf(new jq0.o[]{aVar.B(), aVar.l()});
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object a(InputStream inputStream, MessageDigest messageDigest, Continuation<? super byte[]> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.q = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objG = cVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objG);
            kotlinx.coroutines.l0 l0VarB = g1.b();
            h hVar = new h(messageDigest, inputStream, null);
            cVar.q = 1;
            objG = kotlinx.coroutines.i.g(l0VarB, hVar, cVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (((h + s()) * h) % k != i) {
                h = q();
                i = 91;
            }
            ResultKt.throwOnFailure(objG);
        }
        Intrinsics.checkNotNullExpressionValue(objG, "InputStream.computeDiges…digest.digest()\n        }");
        int i4 = h;
        if (((j + i4) * i4) % k != i) {
            h = q();
            i = q();
        }
        return objG;
    }

    private final String b() {
        String strN = jq0.h0.n(this.d, "mwSigListVersion", null, 2, null);
        if (strN != null) {
            return strN;
        }
        int iS = (h + s()) * h;
        int i2 = k;
        if (iS % i2 != i) {
            h = 75;
            i = 21;
        }
        int i3 = h;
        if (((j + i3) * i3) % i2 != i) {
            h = q();
            i = 68;
        }
        return "";
    }

    public static final /* synthetic */ Object e(r rVar, Continuation continuation) {
        int i2 = h;
        int iT = ((j + i2) * i2) % t();
        int i3 = i;
        if (iT != i3) {
            int i4 = h;
            if (((j + i4) * i4) % k != i3) {
                h = 30;
                i = q();
            }
            h = 31;
            i = 91;
        }
        return rVar.h(continuation);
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
    /* JADX WARN: Type inference failed for: r2v18, types: [rrdmyaixwdidvtq.r] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [rrdmyaixwdidvtq.r] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, rrdmyaixwdidvtq.r] */
    /* JADX WARN: Type inference failed for: r9v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    private final Object f(String str, MalwareCategory malwareCategory, Continuation<? super Boolean> continuation) {
        i iVar;
        ?? r12;
        Object obj;
        ?? r2;
        Object obj2;
        ?? r13;
        ?? r3;
        MalwareCategory malwareCategory2;
        int i2;
        ?? r11;
        Closeable closeable;
        Throwable th;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i3 = iVar.u;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iVar.u = i3 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objA = iVar.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = h;
        if ((i4 * (j + i4)) % t() != 0) {
            h = q();
            i = q();
        }
        ?? r4 = iVar.u;
        boolean z = false;
        try {
            try {
                try {
                    if (r4 != 0) {
                        if (r4 == 1) {
                            int i5 = h;
                            if (((j + i5) * i5) % t() != i) {
                                int i6 = h;
                                if ((i6 * (j + i6)) % k != 0) {
                                    h = q();
                                    i = 14;
                                }
                                h = q();
                                i = 93;
                            }
                            closeable = (Closeable) iVar.r;
                            str = (File) iVar.q;
                            malwareCategory = (MalwareCategory) iVar.p;
                            r4 = (r) iVar.o;
                            try {
                                ResultKt.throwOnFailure(objA);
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
                            Closeable closeable2 = (Closeable) iVar.p;
                            MalwareCategory malwareCategory3 = (MalwareCategory) iVar.o;
                            ResultKt.throwOnFailure(objA);
                            this = closeable2;
                            str = malwareCategory3;
                        }
                        String strDecodeToString = StringsKt.decodeToString((byte[]) objA);
                        CloseableKt.closeFinally((Closeable) this, (Throwable) null);
                        obj = Result.constructor-impl(strDecodeToString);
                        r11 = str;
                        if (Result.exceptionOrNull-impl(obj) != null) {
                            return Boxing.boxBoolean(false);
                        }
                        if (r11.getDexSigList$sse_stNormalRelease().contains((String) obj)) {
                            r11.setDex$sse_stNormalRelease(true);
                            z = true;
                        }
                        return Boxing.boxBoolean(z);
                    }
                    ResultKt.throwOnFailure(objA);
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
                            iVar.o = this;
                            iVar.p = malwareCategory;
                            iVar.q = file;
                            iVar.r = fileInputStream;
                            iVar.u = 1;
                            Object objA2 = a(fileInputStream, messageDigest, iVar);
                            if (objA2 != coroutine_suspended) {
                                r4 = this;
                                closeable = fileInputStream;
                                str = file;
                                objA = objA2;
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
                    String strD = f1.d((byte[]) objA);
                    CloseableKt.closeFinally(closeable, (Throwable) null);
                    obj2 = Result.constructor-impl(strD);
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
                r11 = str;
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
            iVar.o = malwareCategory2;
            iVar.p = zipFile;
            iVar.q = null;
            iVar.r = null;
            iVar.u = 2;
            objA = r3.a(inputStream, messageDigest2, iVar);
            this = zipFile;
            str = malwareCategory2;
            if (objA == coroutine_suspended) {
                i2 = h;
                if ((i2 * (s() + i2)) % k != 0) {
                    h = q();
                    i = q();
                }
                return coroutine_suspended;
            }
            String strDecodeToString2 = StringsKt.decodeToString((byte[]) objA);
            CloseableKt.closeFinally((Closeable) this, (Throwable) null);
            obj = Result.constructor-impl(strDecodeToString2);
            r11 = str;
            if (Result.exceptionOrNull-impl(obj) != null) {
                return Boxing.boxBoolean(false);
            }
            if (r11.getDexSigList$sse_stNormalRelease().contains((String) obj)) {
                r11.setDex$sse_stNormalRelease(true);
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
        iVar.o = malwareCategory2;
        iVar.p = zipFile2;
        iVar.q = null;
        iVar.r = null;
        iVar.u = 2;
        objA = r3.a(inputStream2, messageDigest3, iVar);
        this = zipFile2;
        str = malwareCategory2;
        if (objA == coroutine_suspended) {
            i2 = h;
            if ((i2 * (s() + i2)) % k != 0) {
                h = q();
                i = q();
            }
            return coroutine_suspended;
        }
        String strDecodeToString3 = StringsKt.decodeToString((byte[]) objA);
        CloseableKt.closeFinally((Closeable) this, (Throwable) null);
        obj = Result.constructor-impl(strDecodeToString3);
        r11 = str;
        if (Result.exceptionOrNull-impl(obj) != null) {
            return Boxing.boxBoolean(false);
        }
        if (r11.getDexSigList$sse_stNormalRelease().contains((String) obj)) {
            r11.setDex$sse_stNormalRelease(true);
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public static final /* synthetic */ Object g(r rVar, String str, MalwareCategory malwareCategory, Continuation continuation) {
        int i2 = h;
        if (((j + i2) * i2) % k != r()) {
            h = 83;
            i = 85;
            if (((q() + j) * q()) % k != i) {
                h = 88;
                i = q();
            }
        }
        return rVar.f(str, malwareCategory, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:57:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object h(Continuation<? super MalwareLog> continuation) throws InMobileException, InMobileFailedException {
        g gVar;
        r rVar;
        MalwareLog malwareLog;
        Object objA;
        r rVar2;
        MalwareLog malwareLog2;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.s = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objJ = gVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.s;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    this = (r) gVar.o;
                    ResultKt.throwOnFailure(objJ);
                } else {
                    if (i3 != 2) {
                        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        if (((h + s()) * h) % k == r()) {
                            throw illegalStateException;
                        }
                        h = 21;
                        i = 79;
                        throw illegalStateException;
                    }
                    malwareLog = (MalwareLog) gVar.p;
                    rVar2 = (r) gVar.o;
                    ResultKt.throwOnFailure(objJ);
                }
                if (((Boolean) ((rrdmyaixwdidvtq.f) objJ).g(rrdmyaixwdidvtq.a.a.g(), d.l)).booleanValue()) {
                    malwareLog.setTamperDetected$sse_stNormalRelease(true);
                    malwareLog.setMalwareStatus$sse_stNormalRelease("COMPROMISED");
                    malwareLog.setMalwareReasonCode$sse_stNormalRelease("TAMPER_DETECTED");
                }
                malwareLog.setSdkVersion$sse_stNormalRelease("7.0.0");
                malwareLog.setSigFileVersion$sse_stNormalRelease(rVar2.b());
                return malwareLog;
            }
            ResultKt.throwOnFailure(objJ);
            MalwareSigFile malwareSigFileL = l();
            int iQ = q();
            if ((iQ * (j + iQ)) % t() != 0) {
                h = 15;
                i = q();
            }
            if (malwareSigFileL.getMalwareMap().isEmpty()) {
                MalwareLog malwareLog3 = new MalwareLog((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
                malwareLog3.setMalwareStatus$sse_stNormalRelease("COMPROMISED");
                malwareLog3.setMalwareReasonCode$sse_stNormalRelease("COMPROMISED");
                int i4 = h;
                if (((j + i4) * i4) % k != i) {
                    h = 17;
                    i = q();
                }
                rVar = this;
                malwareLog = malwareLog3;
                j jVar = rVar.b;
                List<? extends jq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.g());
                gVar.o = rVar;
                gVar.p = malwareLog;
                gVar.s = 2;
                objA = jVar.a(listListOf, gVar);
                if (objA != coroutine_suspended) {
                    rVar2 = rVar;
                    objJ = objA;
                    if (((Boolean) ((rrdmyaixwdidvtq.f) objJ).g(rrdmyaixwdidvtq.a.a.g(), d.l)).booleanValue()) {
                        malwareLog.setTamperDetected$sse_stNormalRelease(true);
                        malwareLog.setMalwareStatus$sse_stNormalRelease("COMPROMISED");
                        malwareLog.setMalwareReasonCode$sse_stNormalRelease("TAMPER_DETECTED");
                    }
                    malwareLog.setSdkVersion$sse_stNormalRelease("7.0.0");
                    malwareLog.setSigFileVersion$sse_stNormalRelease(rVar2.b());
                    return malwareLog;
                }
            } else {
                String version = malwareSigFileL.getVersion();
                Regex regex = g;
                int i5 = h;
                if ((i5 * (j + i5)) % k != 0) {
                    h = q();
                    i = q();
                }
                String[] strArr = (String[]) regex.split(version, 0).toArray(new String[0]);
                if (StringsKt.contains$default(strArr[0], ".", false, 2, (Object) null)) {
                    version = strArr[0];
                }
                if (Double.parseDouble(version) < 3.0d) {
                    throw new InMobileFailedException("SIGFILE_OUT_OF_DATE", "Malware signature file is out of date");
                }
                gVar.o = this;
                gVar.s = 1;
                objJ = j(malwareSigFileL, gVar);
                if (objJ == coroutine_suspended) {
                }
            }
            return coroutine_suspended;
            List list = (List) objJ;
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
            rVar = this;
            malwareLog = malwareLog2;
            j jVar2 = rVar.b;
            List<? extends jq0.o<?>> listListOf2 = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.g());
            gVar.o = rVar;
            gVar.p = malwareLog;
            gVar.s = 2;
            objA = jVar2.a(listListOf2, gVar);
            if (objA != coroutine_suspended) {
                rVar2 = rVar;
                objJ = objA;
                if (((Boolean) ((rrdmyaixwdidvtq.f) objJ).g(rrdmyaixwdidvtq.a.a.g(), d.l)).booleanValue()) {
                    malwareLog.setTamperDetected$sse_stNormalRelease(true);
                    malwareLog.setMalwareStatus$sse_stNormalRelease("COMPROMISED");
                    malwareLog.setMalwareReasonCode$sse_stNormalRelease("TAMPER_DETECTED");
                }
                malwareLog.setSdkVersion$sse_stNormalRelease("7.0.0");
                malwareLog.setSigFileVersion$sse_stNormalRelease(rVar2.b());
                return malwareLog;
            }
            return coroutine_suspended;
        } catch (Exception e2) {
            t0.c(e2);
            throw new InMobileException("SIGFILE_CORRUPT", "Malware signature file is corrupt: " + e2.getMessage(), (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
        } catch (InMobileException e3) {
            throw e3;
        }
    }

    public static final /* synthetic */ Object i(r rVar, InputStream inputStream, MessageDigest messageDigest, Continuation continuation) {
        int i2 = h;
        int i3 = j;
        int i4 = (i2 + i3) * i2;
        int i5 = k;
        if ((i2 * (i3 + i2)) % i5 != 0) {
            h = 77;
            i = 45;
        }
        if (i4 % i5 != i) {
            h = 49;
            i = q();
        }
        return rVar.a(inputStream, messageDigest, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object j(MalwareSigFile malwareSigFile, Continuation<? super List<MalwareCategory>> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.r = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar.r;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) aVar.o;
            ResultKt.throwOnFailure(obj);
            return list;
        }
        ResultKt.throwOnFailure(obj);
        gn0.a aVarB = gn0.g.b(false, 1, (Object) null);
        ArrayList arrayList = new ArrayList();
        kotlinx.coroutines.l0 l0VarA = g1.a();
        f fVar = new f(malwareSigFile, this, aVarB, arrayList, null);
        aVar.o = arrayList;
        aVar.r = 1;
        if (kotlinx.coroutines.i.g(l0VarA, fVar, aVar) != coroutine_suspended) {
            return arrayList;
        }
        int i4 = h;
        int i5 = j;
        int i6 = k;
        if (((i4 + i5) * i4) % i6 != i) {
            if ((i4 * (i5 + i4)) % i6 != 0) {
                h = q();
                i = 93;
            }
            h = 7;
            i = 72;
        }
        return coroutine_suspended;
    }

    public static final /* synthetic */ Object k(r rVar, MalwareSigFile malwareSigFile, Continuation continuation) {
        Object objJ = rVar.j(malwareSigFile, continuation);
        int i2 = h;
        int i3 = j;
        int i4 = (i2 + i3) * i2;
        int i5 = k;
        if ((i2 * (i3 + i2)) % i5 != 0) {
            h = 32;
            i = 74;
        }
        if (i4 % i5 != i) {
            h = q();
            i = q();
        }
        return objJ;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final MalwareSigFile l() throws InMobileException, InMobileFailedException {
        String strS = this.d.s("mwSigList");
        if (strS != null) {
            return (MalwareSigFile) this.c.f(strS, MalwareSigFile.class);
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("MISSING_MALWARE_SIGNATURES", "Malware signature file is null or empty");
        int i2 = h;
        if (((j + i2) * i2) % k == 0) {
            throw inMobileFailedException;
        }
        if (((i2 + s()) * h) % k != i) {
            h = 75;
            i = q();
        }
        h = 90;
        i = q();
        throw inMobileFailedException;
    }

    public static final /* synthetic */ Object m(r rVar, String str, MalwareCategory malwareCategory, Continuation continuation) {
        int i2 = h;
        if ((i2 * (j + i2)) % k != 0) {
            h = 65;
            i = q();
        }
        int i3 = h;
        if (((j + i3) * i3) % t() != i) {
            h = 91;
            i = 99;
        }
        return rVar.p(str, malwareCategory, continuation);
    }

    private final ApplicationInfo n(String str) throws Throwable {
        try {
            if (Build.VERSION.SDK_INT < 33) {
                try {
                    return ((PackageManager) Class.forName(C0032.m13770472047204720472("t\u0001u\u0003~wq:nyw|lty2Fqotdvq", (char) (C0066.m143204150415() ^ (-125442716)), (char) (C0067.m14330415041504150415() ^ 326586964), (char) (C0064.m1426041504150415() ^ (-1960808926)))).getMethod(C0032.m137304720472047204720472("lk{Xbenets\\qwkrq\b", (char) (C0067.m14330415041504150415() ^ 326587087), (char) (C0067.m14330415041504150415() ^ 326586956)), null).invoke(this.a, null)).getApplicationInfo(str, 0);
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            try {
                PackageManager packageManager = (PackageManager) Class.forName(C0032.m13770472047204720472("]}v\u001c$%3\u0004Dgi\u0007\u0003\u0013,l\rPRok\u0006\u0015", (char) (C0066.m143204150415() ^ (-125442734)), (char) (C0064.m1426041504150415() ^ (-1960808748)), (char) (C0066.m143204150415() ^ (-125442641)))).getMethod(C0032.m137304720472047204720472("\u001a\u0017%\u007f\u0010\u0011\u0018\r\u0012\u000fu\t\u0015\u0007\f\t\u0015", (char) (C0066.m143204150415() ^ (-125442739)), (char) (C0067.m14330415041504150415() ^ 326586954)), null).invoke(this.a, null);
                int i2 = h;
                if ((i2 * (j + i2)) % k != 0) {
                    h = q();
                    i = q();
                }
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, PackageManager.ApplicationInfoFlags.of(0L));
                int i3 = h;
                if ((i3 * (j + i3)) % k == 0) {
                    return applicationInfo;
                }
                h = 57;
                i = q();
                return applicationInfo;
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
        return null;
    }

    public static final /* synthetic */ ApplicationInfo o(r rVar, String str) {
        int i2 = h;
        int i3 = j;
        int i4 = (i2 + i3) * i2;
        int i5 = k;
        if (i4 % i5 != i) {
            h = 23;
            i = 90;
            if (((i3 + 23) * 23) % i5 != 90) {
                h = 67;
                i = 79;
            }
        }
        return rVar.n(str);
    }

    private final Object p(String str, MalwareCategory malwareCategory, Continuation<? super Boolean> continuation) {
        boolean zContains$default = StringsKt.contains$default(str, "inmobile", false, 2, (Object) null);
        int i2 = h;
        if ((i2 * (j + i2)) % k != 0) {
            h = q();
            i = q();
        }
        if (zContains$default) {
            return Boxing.boxBoolean(true);
        }
        int i3 = h;
        if (((j + i3) * i3) % k != i) {
            h = 16;
            i = 13;
        }
        return (Intrinsics.areEqual(malwareCategory.getMalwareCategory(), "Crimeware") && malwareCategory.getSigList$sse_stNormalRelease().contains("00000000000000000000000000000000")) ? Boxing.boxBoolean(true) : kotlinx.coroutines.i.g(g1.b(), new b(str, malwareCategory, null), continuation);
    }

    public static int q() {
        return 16;
    }

    public static int r() {
        return 0;
    }

    public static int s() {
        return 1;
    }

    public static int t() {
        return 2;
    }

    @Override // jq0.e
    @NotNull
    public List<jq0.o<?>> c() {
        int i2 = h;
        if (((j + i2) * i2) % k != i) {
            h = q();
            i = 83;
        }
        List<jq0.o<?>> list = this.e;
        int i3 = h;
        if ((i3 * (j + i3)) % k != 0) {
            h = q();
            i = 33;
        }
        return list;
    }

    @Override // jq0.e
    @Nullable
    public Object d(@NotNull jq0.o<?> oVar, @NotNull Continuation<Object> continuation) {
        rrdmyaixwdidvtq.a aVar = rrdmyaixwdidvtq.a.a;
        if (Intrinsics.areEqual(oVar, aVar.B())) {
            int i2 = h;
            if (((j + i2) * i2) % k != i) {
                h = q();
                i = q();
            }
            return h(continuation);
        }
        int i3 = h;
        if (((j + i3) * i3) % t() != i) {
            h = 91;
            i = q();
        }
        if (Intrinsics.areEqual(oVar, aVar.l())) {
            return b();
        }
        return null;
    }
}
