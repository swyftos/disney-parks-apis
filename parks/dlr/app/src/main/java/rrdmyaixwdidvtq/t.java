package rrdmyaixwdidvtq;

import com.disney.wdpro.opp.dine.animations.OrderDetailAnimationConstantsKt;
import com.inmobile.InMobileException;
import com.inmobile.MalwareCategory;
import com.inmobile.MalwareLog;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "<init>", "(Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMalwareInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,83:1\n50#2,4:84\n*S KotlinDebug\n*F\n+ 1 MalwareInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider\n*L\n58#1:84,4\n*E\n"})
public final class t extends jq0.d<JsonArray> {
    public static int i = 75;
    public static int j = 0;
    public static int k = 1;
    public static int l = 2;

    @NotNull
    private final j h;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;", "result", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<rrdmyaixwdidvtq.c, MalwareLog> {
        public static final a l = new a();

        static {
            int iG = ((g() + f()) * g()) % i();
            int iG2 = ((g() + f()) * g()) % i();
            h();
            h();
        }

        public a() {
            super(1);
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 99;
        }

        public static int h() {
            return 0;
        }

        public static int i() {
            return 2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MalwareLog invoke(@NotNull rrdmyaixwdidvtq.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "result");
            s0.a aVar = s0.a;
            aVar.h("Malware assessment could not be assembled due to " + cVar + ". Reporting device as COMPROMISED.", new Object[0]);
            jq0.j jVar = cVar instanceof jq0.j ? (jq0.j) cVar : null;
            InMobileException inMobileExceptionA = jVar != null ? jVar.a() : null;
            String message = inMobileExceptionA != null ? inMobileExceptionA.getMessage() : null;
            if (message != null) {
                int iHashCode = message.hashCode();
                if (iHashCode != -1404001933) {
                    if (iHashCode != -1391687333) {
                        if (iHashCode == -786649826 && message.equals("MISSING_MALWARE_SIGNATURES")) {
                            return new MalwareLog("COMPROMISED", "MISSING_SIGFILE", false, 4, (DefaultConstructorMarker) null);
                        }
                    } else {
                        if (message.equals("SIGFILE_CORRUPT")) {
                            return new MalwareLog("COMPROMISED", "DECRYPTION_FAILURE", false, 4, (DefaultConstructorMarker) null);
                        }
                        int iG = ((g() + f()) * g()) % i();
                        h();
                    }
                } else if (message.equals("SIGFILE_OUT_OF_DATE")) {
                    return new MalwareLog("COMPROMISED", "OUTDATED_SIGFILE", false, 4, (DefaultConstructorMarker) null);
                }
            }
            aVar.h("An unexpected error occurred during Malware log collection. A default log payload will be delivered. Error: " + cVar, new Object[0]);
            if (inMobileExceptionA != null) {
                aVar.d(inMobileExceptionA);
            }
            MalwareLog malwareLog = new MalwareLog((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
            int iG2 = ((g() + f()) * g()) % i();
            h();
            return malwareLog;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Lambda implements Function1<JsonObjectBuilder, Unit> {
        public final /* synthetic */ MalwareLog l;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMalwareInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider$provide$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1855#2,2:84\n*S KotlinDebug\n*F\n+ 1 MalwareInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider$provide$2$1$1\n*L\n65#1:84,2\n*E\n"})
        public static final class a extends Lambda implements Function1<JsonArrayBuilder, Unit> {
            public final /* synthetic */ MalwareLog l;

            /* JADX INFO: renamed from: rrdmyaixwdidvtq.t$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
            public static final class C0018a extends Lambda implements Function1<JsonObjectBuilder, Unit> {
                public final /* synthetic */ MalwareCategory l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0018a(MalwareCategory malwareCategory) {
                    super(1);
                    this.l = malwareCategory;
                }

                public static int f() {
                    return 1;
                }

                public static int g() {
                    return 10;
                }

                public static int h() {
                    return 0;
                }

                public static int i() {
                    return 2;
                }

                public final void a(@NotNull JsonObjectBuilder jsonObjectBuilder) {
                    Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
                    if (jq0.v.a.b()) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "app_name", this.l.getName());
                    } else {
                        jsonObjectBuilder.put("app_name", JsonNull.INSTANCE);
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, "malware_category", this.l.getMalwareCategory());
                    String malwareSubcategory = this.l.getMalwareSubcategory();
                    int iG = ((g() + f()) * g()) % i();
                    h();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "malware_sub_category", malwareSubcategory);
                    boolean zIsDex$sse_stNormalRelease = this.l.isDex$sse_stNormalRelease();
                    int iG2 = ((g() + f()) * g()) % i();
                    h();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "is_dex", Boolean.valueOf(zIsDex$sse_stNormalRelease));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    if (((g() + f()) * g()) % i() != h()) {
                        int iG = g();
                        int iF = (iG * (f() + iG)) % i();
                    }
                    a((JsonObjectBuilder) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MalwareLog malwareLog) {
                super(1);
                this.l = malwareLog;
            }

            public static int f() {
                return 1;
            }

            public static int g() {
                return 16;
            }

            public static int h() {
                return 0;
            }

            public static int i() {
                return 2;
            }

            public final void a(@NotNull JsonArrayBuilder jsonArrayBuilder) {
                Intrinsics.checkNotNullParameter(jsonArrayBuilder, "$this$putJsonArray");
                Iterator it = this.l.getMalwareListWithCategories().iterator();
                while (it.hasNext()) {
                    C0018a c0018a = new C0018a((MalwareCategory) it.next());
                    if (((g() + f()) * g()) % i() != h()) {
                        int iG = g();
                        int iF = (iG * (f() + iG)) % i();
                    }
                    JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, c0018a);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iG = ((g() + f()) * g()) % i();
                h();
                int iG2 = ((g() + f()) * g()) % i();
                h();
                a((JsonArrayBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MalwareLog malwareLog) {
            super(1);
            this.l = malwareLog;
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 27;
        }

        public static int h() {
            return 0;
        }

        public static int i() {
            return 2;
        }

        public final void a(@NotNull JsonObjectBuilder jsonObjectBuilder) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
            String malwareReasonCode = this.l.getMalwareReasonCode();
            int iG = ((g() + f()) * g()) % i();
            h();
            JsonElementBuildersKt.put(jsonObjectBuilder, "reason_code", malwareReasonCode);
            JsonElementBuildersKt.put(jsonObjectBuilder, "found_malware", this.l.getMalwareStatus());
            JsonElementBuildersKt.put(jsonObjectBuilder, "malware_sdk_version", this.l.getSdkVersion$sse_stNormalRelease());
            int iG2 = ((g() + f()) * g()) % i();
            h();
            JsonElementBuildersKt.put(jsonObjectBuilder, "sigfile_version", this.l.getSigFileVersion$sse_stNormalRelease());
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "package_list_with_categories", new a(this.l));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            JsonObjectBuilder jsonObjectBuilder = (JsonObjectBuilder) obj;
            if (((g() + f()) * g()) % i() != h()) {
                int iG = g();
                int iF = (iG * (f() + iG)) % i();
            }
            a(jsonObjectBuilder);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareInfoLogsProvider", f = "MalwareInfoLogsProvider.kt", i = {}, l = {OrderDetailAnimationConstantsKt.ORDER_STATUS_TEXT_FADE_IN_DELAY}, m = "provide", n = {}, s = {})
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object o;
        public int q;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 18;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            int i = this.q | Integer.MIN_VALUE;
            int iL = l();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            int iK = ((iL + k()) * l()) % n();
            m();
            this.q = i;
            return t.this.f(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(@NotNull j jVar) {
        super(rrdmyaixwdidvtq.a.C0013a.a.e(), null, 2, null);
        Intrinsics.checkNotNullParameter(jVar, "dataManager");
        this.h = jVar;
    }

    public static int i() {
        return 69;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) {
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
        Object objA = cVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            j jVar = this.h;
            List<? extends jq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.B());
            cVar.q = 1;
            objA = jVar.a(listListOf, cVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            int i4 = i;
            if ((i4 * (k + i4)) % l != 0) {
                i = i();
                j = i();
            }
        }
        MalwareLog malwareLog = (MalwareLog) ((f) objA).g(rrdmyaixwdidvtq.a.a.B(), a.l);
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new b(malwareLog));
        int i5 = i;
        if (((k + i5) * i5) % l != j) {
            i = i();
            j = i();
        }
        return jsonArrayBuilder.build();
    }
}
