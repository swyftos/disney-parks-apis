package rrdmyaixwdidvtq;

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
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "<init>", "(Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMalwareInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,83:1\n50#2,4:84\n*S KotlinDebug\n*F\n+ 1 MalwareInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider\n*L\n58#1:84,4\n*E\n"})
public final class t extends gq0.d<JsonArray> {
    public static int i = 75;
    public static int j = 0;
    public static int k = 1;
    public static int l = 2;
    private final j h;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;", "result", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<rrdmyaixwdidvtq.c, MalwareLog> {
        public static final a a = new a();

        static {
            int iC = ((c() + b()) * c()) % e();
            int iC2 = ((c() + b()) * c()) % e();
            d();
            d();
        }

        public a() {
            super(1);
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 99;
        }

        public static int d() {
            return 0;
        }

        public static int e() {
            return 2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MalwareLog invoke(rrdmyaixwdidvtq.c result) {
            Intrinsics.checkNotNullParameter(result, "result");
            s0.a aVar = s0.a;
            aVar.h("Malware assessment could not be assembled due to " + result + ". Reporting device as COMPROMISED.", new Object[0]);
            gq0.j jVar = result instanceof gq0.j ? (gq0.j) result : null;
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
                        int iC = ((c() + b()) * c()) % e();
                        d();
                    }
                } else if (message.equals("SIGFILE_OUT_OF_DATE")) {
                    return new MalwareLog("COMPROMISED", "OUTDATED_SIGFILE", false, 4, (DefaultConstructorMarker) null);
                }
            }
            aVar.h("An unexpected error occurred during Malware log collection. A default log payload will be delivered. Error: " + result, new Object[0]);
            if (inMobileExceptionA != null) {
                aVar.d(inMobileExceptionA);
            }
            MalwareLog malwareLog = new MalwareLog((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
            int iC2 = ((c() + b()) * c()) % e();
            d();
            return malwareLog;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Lambda implements Function1<JsonObjectBuilder, Unit> {
        public final /* synthetic */ MalwareLog a;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMalwareInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalwareInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider$provide$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1855#2,2:84\n*S KotlinDebug\n*F\n+ 1 MalwareInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/MalwareInfoLogsProvider$provide$2$1$1\n*L\n65#1:84,2\n*E\n"})
        public static final class a extends Lambda implements Function1<JsonArrayBuilder, Unit> {
            public final /* synthetic */ MalwareLog a;

            /* JADX INFO: renamed from: rrdmyaixwdidvtq.t$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
            public static final class C0105a extends Lambda implements Function1<JsonObjectBuilder, Unit> {
                public final /* synthetic */ MalwareCategory a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0105a(MalwareCategory malwareCategory) {
                    super(1);
                    this.a = malwareCategory;
                }

                public static int b() {
                    return 1;
                }

                public static int c() {
                    return 10;
                }

                public static int d() {
                    return 0;
                }

                public static int e() {
                    return 2;
                }

                public final void a(JsonObjectBuilder addJsonObject) {
                    Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
                    if (gq0.v.a.b()) {
                        JsonElementBuildersKt.put(addJsonObject, "app_name", this.a.getName());
                    } else {
                        addJsonObject.put("app_name", JsonNull.INSTANCE);
                    }
                    JsonElementBuildersKt.put(addJsonObject, "malware_category", this.a.getMalwareCategory());
                    String malwareSubcategory = this.a.getMalwareSubcategory();
                    int iC = ((c() + b()) * c()) % e();
                    d();
                    JsonElementBuildersKt.put(addJsonObject, "malware_sub_category", malwareSubcategory);
                    boolean zIsDex$sse_stNormalRelease = this.a.isDex$sse_stNormalRelease();
                    int iC2 = ((c() + b()) * c()) % e();
                    d();
                    JsonElementBuildersKt.put(addJsonObject, "is_dex", Boolean.valueOf(zIsDex$sse_stNormalRelease));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JsonObjectBuilder jsonObjectBuilder) {
                    if (((c() + b()) * c()) % e() != d()) {
                        int iC = c();
                        int iB = (iC * (b() + iC)) % e();
                    }
                    a(jsonObjectBuilder);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MalwareLog malwareLog) {
                super(1);
                this.a = malwareLog;
            }

            public static int b() {
                return 1;
            }

            public static int c() {
                return 16;
            }

            public static int d() {
                return 0;
            }

            public static int e() {
                return 2;
            }

            public final void a(JsonArrayBuilder putJsonArray) {
                Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
                Iterator it = this.a.getMalwareListWithCategories().iterator();
                while (it.hasNext()) {
                    C0105a c0105a = new C0105a((MalwareCategory) it.next());
                    if (((c() + b()) * c()) % e() != d()) {
                        int iC = c();
                        int iB = (iC * (b() + iC)) % e();
                    }
                    JsonElementBuildersKt.addJsonObject(putJsonArray, c0105a);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
                int iC = ((c() + b()) * c()) % e();
                d();
                int iC2 = ((c() + b()) * c()) % e();
                d();
                a(jsonArrayBuilder);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MalwareLog malwareLog) {
            super(1);
            this.a = malwareLog;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 27;
        }

        public static int d() {
            return 0;
        }

        public static int e() {
            return 2;
        }

        public final void a(JsonObjectBuilder addJsonObject) {
            Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
            String malwareReasonCode = this.a.getMalwareReasonCode();
            int iC = ((c() + b()) * c()) % e();
            d();
            JsonElementBuildersKt.put(addJsonObject, "reason_code", malwareReasonCode);
            JsonElementBuildersKt.put(addJsonObject, "found_malware", this.a.getMalwareStatus());
            JsonElementBuildersKt.put(addJsonObject, "malware_sdk_version", this.a.getSdkVersion$sse_stNormalRelease());
            int iC2 = ((c() + b()) * c()) % e();
            d();
            JsonElementBuildersKt.put(addJsonObject, "sigfile_version", this.a.getSigFileVersion$sse_stNormalRelease());
            JsonElementBuildersKt.putJsonArray(addJsonObject, "package_list_with_categories", new a(this.a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonObjectBuilder jsonObjectBuilder) {
            JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder;
            if (((c() + b()) * c()) % e() != d()) {
                int iC = c();
                int iB = (iC * (b() + iC)) % e();
            }
            a(jsonObjectBuilder2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.MalwareInfoLogsProvider", f = "MalwareInfoLogsProvider.kt", i = {}, l = {30}, m = "provide", n = {}, s = {})
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object j;
        public int l;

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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            int i = this.l | IntCompanionObject.MIN_VALUE;
            int iL = l();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            int iK = ((iL + k()) * l()) % n();
            m();
            this.l = i;
            return t.this.f(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(j dataManager) {
        super(rrdmyaixwdidvtq.a.C0100a.a.e(), null, 2, null);
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.h = dataManager;
    }

    public static int i() {
        return 69;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gq0.d
    public Object f(Continuation<? super JsonArray> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.l;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                cVar.l = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            j jVar = this.h;
            List<? extends gq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.B());
            cVar.l = 1;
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
        MalwareLog malwareLog = (MalwareLog) ((f) objA).g(rrdmyaixwdidvtq.a.a.B(), a.a);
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
