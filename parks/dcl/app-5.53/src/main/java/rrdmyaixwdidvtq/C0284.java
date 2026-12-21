package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001:\t\u001d\u001e\u001f !\"#$%B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J@\u0010\u000f\u001a\u00020\u000e2+\u0010\r\u001a'\b\u0001\u0012\b\u0012\u00060\tR\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0002\b\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0005\u001a\u00020\u000b*\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder;", "", "Landroid/content/Context;", "appContext", "", "serializeFailures", "<init>", "(Landroid/content/Context;Z)V", "Lkotlin/Function2;", "Lcom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/serialization/json/JsonObject;", "formJson", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailure;", "failures", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/util/List;)V", "Landroid/content/Context;", "Lcom/inmobile/sse/utilities/MutableMultiMap;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "constraints", "Lcom/inmobile/sse/utilities/MutableMultiMap;", "Z", "ApiLevelConstraint", "AttributeFailure", "AttributeFailureCategory", "Companion", "Constraint", "FailureGroup", "FeatureConstraint", "LogBuilderSession", "PermissionConstraint", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nLogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,367:1\n27#2,4:368\n1855#3:372\n1856#3:374\n1#4:373\n*S KotlinDebug\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder\n*L\n67#1:368,4\n81#1:372\n81#1:374\n*E\n"})
public final class C0284 {

    /* JADX INFO: renamed from: ММ041C041C041C041C041C, reason: contains not printable characters */
    private static final Json f1100041C041C041C041C041C;

    /* JADX INFO: renamed from: ММ041CМ041C041C041C, reason: contains not printable characters */
    public static final C0292 f1101041C041C041C041C = new C0292(null);

    /* JADX INFO: renamed from: Ц04260426Ц042604260426, reason: contains not printable characters */
    public static int f110204260426042604260426 = 1;

    /* JADX INFO: renamed from: Ц0426ЦЦ042604260426, reason: contains not printable characters */
    public static int f11030426042604260426 = 56;

    /* JADX INFO: renamed from: ЦЦ04260426042604260426, reason: contains not printable characters */
    public static int f110404260426042604260426 = 2;

    /* JADX INFO: renamed from: ЦЦ0426Ц042604260426, reason: contains not printable characters */
    public static int f11050426042604260426;

    /* JADX INFO: renamed from: М041C041CМ041C041C041C, reason: contains not printable characters */
    private final Context f1106041C041C041C041C041C;

    /* JADX INFO: renamed from: М041CМ041C041C041C041C, reason: contains not printable characters */
    private final InterfaceC0486<String, InterfaceC0290> f1107041C041C041C041C041C;

    /* JADX INFO: renamed from: МММ041C041C041C041C, reason: contains not printable characters */
    private final boolean f1108041C041C041C041C;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$μμμμϑμμ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$PermissionConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "", "permission", "Ljava/lang/String;", "getPermission", "()Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0285 implements InterfaceC0290 {

        /* JADX INFO: renamed from: ћ045B045Bћ045Bћћ, reason: contains not printable characters */
        public static int f1109045B045B045B = 5;

        /* JADX INFO: renamed from: ћ045Bћ045B045Bћћ, reason: contains not printable characters */
        public static int f1110045B045B045B = 1;

        /* JADX INFO: renamed from: ћћ045B045B045Bћћ, reason: contains not printable characters */
        public static int f1111045B045B045B = 2;

        /* JADX INFO: renamed from: ћћћ045B045Bћћ, reason: contains not printable characters */
        public static int f1112045B045B;

        /* JADX INFO: renamed from: ѱ0471ѱѱ0471ѱѱ, reason: contains not printable characters */
        private final String f111304710471;

        /* JADX INFO: renamed from: ћ045B045B045B045Bћћ, reason: contains not printable characters */
        public static int m2969045B045B045B045B() {
            return 57;
        }

        /* JADX INFO: renamed from: Т042204220422ТТ0422, reason: contains not printable characters */
        public final String m29700422042204220422() {
            int i = f1109045B045B045B;
            int i2 = f1110045B045B045B;
            int i3 = f1111045B045B045B;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f1112045B045B;
            if ((i * (i2 + i)) % i3 != 0) {
                f1109045B045B045B = m2969045B045B045B045B();
                f1112045B045B = m2969045B045B045B045B();
            }
            if (i4 != i5) {
                f1109045B045B045B = 26;
                f1112045B045B = m2969045B045B045B045B();
            }
            return this.f111304710471;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$μμϑμϑμμ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nLogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$serializeFailures$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1855#2,2:368\n*S KotlinDebug\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$serializeFailures$2\n*L\n92#1:368,2\n*E\n"})
    public static final class C0286 extends Lambda implements Function1<JsonArrayBuilder, Unit> {

        /* JADX INFO: renamed from: ѱ0471ѱѱѱ0471ѱ, reason: contains not printable characters */
        public final /* synthetic */ List<C0296> f111404710471;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$μμϑμϑμμ$μϑμϑϑμμ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0287 extends Lambda implements Function1<JsonObjectBuilder, Unit> {

            /* JADX INFO: renamed from: ѱѱѱ0471ѱ0471ѱ, reason: contains not printable characters */
            public final /* synthetic */ C0296 f111704710471;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0287(C0296 c0296) {
                super(1);
                this.f111704710471 = c0296;
            }

            /* JADX INFO: renamed from: ћ045B045Bћћћ045B, reason: contains not printable characters */
            public static int m2986045B045B045B() {
                return 2;
            }

            /* JADX INFO: renamed from: ћ045Bћћћћ045B, reason: contains not printable characters */
            public static int m2987045B045B() {
                return 0;
            }

            /* JADX INFO: renamed from: ћћ045Bћћћ045B, reason: contains not printable characters */
            public static int m2988045B045B() {
                return 1;
            }

            /* JADX INFO: renamed from: ћћћћћћ045B, reason: contains not printable characters */
            public static int m2989045B() {
                return 45;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iM2989045B = m2989045B() + m2988045B045B();
                int iM2989045B2 = m2989045B();
                int iM2989045B3 = ((m2989045B() + m2988045B045B()) * m2989045B()) % m2986045B045B045B();
                m2987045B045B();
                int iM2986045B045B045B = (iM2989045B * iM2989045B2) % m2986045B045B045B();
                m2987045B045B();
                m29900422042204220422((JsonObjectBuilder) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: Т04220422Т0422Т0422, reason: contains not printable characters */
            public final void m29900422042204220422(JsonObjectBuilder jsonObjectBuilder) {
                int iM2989045B = m2989045B();
                int iM2988045B045B = m2988045B045B();
                int iM2989045B2 = ((m2989045B() + m2988045B045B()) * m2989045B()) % m2986045B045B045B();
                m2987045B045B();
                int iM2989045B3 = ((iM2989045B + iM2988045B045B) * m2989045B()) % m2986045B045B045B();
                m2987045B045B();
                Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
                final C0296 c0296 = this.f111704710471;
                JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "attributes", new Function1<JsonArrayBuilder, Unit>() { // from class: rrdmyaixwdidvtq.πλπλπλλ.μμϑμϑμμ.μϑμϑϑμμ.1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: ћ045B045B045Bћћ045B, reason: contains not printable characters */
                    public static int m2991045B045B045B045B() {
                        return 2;
                    }

                    /* JADX INFO: renamed from: ћ045Bћ045Bћћ045B, reason: contains not printable characters */
                    public static int m2992045B045B045B() {
                        return 0;
                    }

                    /* JADX INFO: renamed from: ћћ045B045Bћћ045B, reason: contains not printable characters */
                    public static int m2993045B045B045B() {
                        return 1;
                    }

                    /* JADX INFO: renamed from: ћћћ045Bћћ045B, reason: contains not printable characters */
                    public static int m2994045B045B() {
                        return 98;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        int iM2994045B045B = ((m2994045B045B() + m2993045B045B045B()) * m2994045B045B()) % m2991045B045B045B045B();
                        m2992045B045B045B();
                        m2995042204220422((JsonArrayBuilder) obj);
                        int iM2994045B045B2 = ((m2994045B045B() + m2993045B045B045B()) * m2994045B045B()) % m2991045B045B045B045B();
                        m2992045B045B045B();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: ТТ0422Т0422Т0422, reason: contains not printable characters */
                    public final void m2995042204220422(JsonArrayBuilder jsonArrayBuilder) {
                        Intrinsics.checkNotNullParameter(jsonArrayBuilder, "$this$putJsonArray");
                        for (String str : CollectionsKt.sorted(c0296.m30340422())) {
                            int iM2994045B045B = ((m2994045B045B() + m2993045B045B045B()) * m2994045B045B()) % m2991045B045B045B045B();
                            m2992045B045B045B();
                            JsonElementBuildersKt.add(jsonArrayBuilder, str);
                        }
                    }
                });
                JsonElementBuildersKt.put(jsonObjectBuilder, "category", this.f111704710471.m303204220422().name());
                JsonElementBuildersKt.put(jsonObjectBuilder, "cause", this.f111704710471.m303304220422());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0286(List<C0296> list) {
            super(1);
            this.f111404710471 = list;
        }

        /* JADX INFO: renamed from: ћ045B045B045Bћ045Bћ, reason: contains not printable characters */
        public static int m2971045B045B045B045B() {
            return 2;
        }

        /* JADX INFO: renamed from: ћ045Bћ045Bћ045Bћ, reason: contains not printable characters */
        public static int m2972045B045B045B() {
            return 0;
        }

        /* JADX INFO: renamed from: ћћ045B045Bћ045Bћ, reason: contains not printable characters */
        public static int m2973045B045B045B() {
            return 1;
        }

        /* JADX INFO: renamed from: ћћћ045Bћ045Bћ, reason: contains not printable characters */
        public static int m2974045B045B() {
            return 54;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM2974045B045B = ((m2974045B045B() + m2973045B045B045B()) * m2974045B045B()) % m2971045B045B045B045B();
            m2972045B045B045B();
            m2975042204220422((JsonArrayBuilder) obj);
            Unit unit = Unit.INSTANCE;
            int iM2974045B045B2 = ((m2974045B045B() + m2973045B045B045B()) * m2974045B045B()) % m2971045B045B045B045B();
            m2972045B045B045B();
            return unit;
        }

        /* JADX INFO: renamed from: ТТТ04220422Т0422, reason: contains not printable characters */
        public final void m2975042204220422(JsonArrayBuilder jsonArrayBuilder) {
            int iM2974045B045B = ((m2974045B045B() + m2973045B045B045B()) * m2974045B045B()) % m2971045B045B045B045B();
            m2972045B045B045B();
            Intrinsics.checkNotNullParameter(jsonArrayBuilder, "$this$putJsonArray");
            List<C0296> list = this.f111404710471;
            int iM2974045B045B2 = m2974045B045B();
            int iM2973045B045B045B = (iM2974045B045B2 * (m2973045B045B045B() + iM2974045B045B2)) % m2971045B045B045B045B();
            Iterator it = CollectionsKt.sortedWith(list, ComparisonsKt.compareBy(new Function1[]{AnonymousClass1.f111504710471, new Function1<C0296, Comparable<?>>() { // from class: rrdmyaixwdidvtq.πλπλπλλ.μμϑμϑμμ.2
                static {
                    int iM2984045B045B045B = m2984045B045B045B();
                    int iM2983045B045B045B045B = (iM2984045B045B045B * (m2983045B045B045B045B() + iM2984045B045B045B)) % m2981045B045B045B045B045B();
                }

                /* JADX INFO: renamed from: ћ045B045B045B045B045Bћ, reason: contains not printable characters */
                public static int m2981045B045B045B045B045B() {
                    return 2;
                }

                /* JADX INFO: renamed from: ћ045Bћ045B045B045Bћ, reason: contains not printable characters */
                public static int m2982045B045B045B045B() {
                    return 0;
                }

                /* JADX INFO: renamed from: ћћ045B045B045B045Bћ, reason: contains not printable characters */
                public static int m2983045B045B045B045B() {
                    return 1;
                }

                /* JADX INFO: renamed from: ћћћ045B045B045Bћ, reason: contains not printable characters */
                public static int m2984045B045B045B() {
                    return 71;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    int iM2984045B045B045B = ((m2984045B045B045B() + m2983045B045B045B045B()) * m2984045B045B045B()) % m2981045B045B045B045B045B();
                    m2982045B045B045B045B();
                    return m2985042204220422((C0296) obj);
                }

                /* JADX INFO: renamed from: Т0422ТТ0422Т0422, reason: contains not printable characters */
                public final Comparable<?> m2985042204220422(C0296 c0296) {
                    Intrinsics.checkNotNullParameter(c0296, "it");
                    if (((m2984045B045B045B() + m2983045B045B045B045B()) * m2984045B045B045B()) % m2981045B045B045B045B045B() != m2982045B045B045B045B()) {
                        int iM2984045B045B045B = ((m2984045B045B045B() + m2983045B045B045B045B()) * m2984045B045B045B()) % m2981045B045B045B045B045B();
                        m2982045B045B045B045B();
                    }
                    return c0296.m303304220422();
                }
            }})).iterator();
            while (it.hasNext()) {
                JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new C0287((C0296) it.next()));
            }
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$μϑμμϑμμ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.LogBuilder", f = "LogBuilder.kt", i = {0, 0, 0, 0}, l = {69}, m = "formJson", n = {"this", "builder$iv", "$this$formJson_u24lambda_u240", "session"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class C0288 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѱ04710471ѱ0471ѱѱ, reason: contains not printable characters */
        public Object f1120047104710471;

        /* JADX INFO: renamed from: ѱ0471ѱ04710471ѱѱ, reason: contains not printable characters */
        public Object f1121047104710471;

        /* JADX INFO: renamed from: ѱѱ047104710471ѱѱ, reason: contains not printable characters */
        public /* synthetic */ Object f1122047104710471;

        /* JADX INFO: renamed from: ѱѱ0471ѱ0471ѱѱ, reason: contains not printable characters */
        public Object f112304710471;

        /* JADX INFO: renamed from: ѱѱѱ04710471ѱѱ, reason: contains not printable characters */
        public Object f112404710471;

        /* JADX INFO: renamed from: ѱѱѱѱѱ0471ѱ, reason: contains not printable characters */
        public int f11250471;

        public C0288(Continuation<? super C0288> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ћ045B045Bћћ045Bћ, reason: contains not printable characters */
        public static int m2996045B045B045B() {
            return 0;
        }

        /* JADX INFO: renamed from: ћ045Bћћћ045Bћ, reason: contains not printable characters */
        public static int m2997045B045B() {
            return 1;
        }

        /* JADX INFO: renamed from: ћћ045Bћћ045Bћ, reason: contains not printable characters */
        public static int m2998045B045B() {
            return 2;
        }

        /* JADX INFO: renamed from: ћћћћћ045Bћ, reason: contains not printable characters */
        public static int m2999045B() {
            return 51;
        }

        public final Object invokeSuspend(Object obj) {
            this.f1122047104710471 = obj;
            this.f11250471 |= Integer.MIN_VALUE;
            C0284 c0284 = C0284.this;
            int iM2999045B = ((m2999045B() + m2997045B045B()) * m2999045B()) % m2998045B045B();
            m2996045B045B045B();
            int iM2999045B2 = m2999045B();
            int iM2997045B045B = (iM2999045B2 * (m2997045B045B() + iM2999045B2)) % m2998045B045B();
            return c0284.m296804220422(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$πλλλπλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailure;", "", "attribute", "", "category", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "message", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;Ljava/lang/String;)V", "getAttribute", "()Ljava/lang/String;", "getCategory", "()Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "getMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class C0289 {

        /* JADX INFO: renamed from: І04060406І0406ІІ, reason: contains not printable characters */
        public static int f1126040604060406 = 1;

        /* JADX INFO: renamed from: І0406ІІ0406ІІ, reason: contains not printable characters */
        public static int f112704060406 = 4;

        /* JADX INFO: renamed from: ІІ0406І0406ІІ, reason: contains not printable characters */
        public static int f112804060406 = 0;

        /* JADX INFO: renamed from: ІІІ04060406ІІ, reason: contains not printable characters */
        public static int f112904060406 = 2;

        /* JADX INFO: renamed from: Ш04280428ШШШШ, reason: contains not printable characters */
        private final String f113004280428;

        /* JADX INFO: renamed from: Ш0428Ш0428ШШШ, reason: contains not printable characters */
        private final String f113104280428;

        /* JADX INFO: renamed from: ШШШ0428ШШШ, reason: contains not printable characters */
        private final EnumC0297 f11320428;

        public C0289(String str, EnumC0297 enumC0297, String str2) {
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(enumC0297, "category");
            Intrinsics.checkNotNullParameter(str2, "message");
            this.f113004280428 = str;
            this.f11320428 = enumC0297;
            this.f113104280428 = str2;
        }

        /* JADX INFO: renamed from: І0406040604060406ІІ, reason: contains not printable characters */
        public static int m30000406040604060406() {
            return 0;
        }

        /* JADX INFO: renamed from: І0406І04060406ІІ, reason: contains not printable characters */
        public static int m3001040604060406() {
            return 25;
        }

        /* JADX INFO: renamed from: ІІ040604060406ІІ, reason: contains not printable characters */
        public static int m3002040604060406() {
            return 2;
        }

        /* JADX INFO: renamed from: ІІІІІ0406І, reason: contains not printable characters */
        public static int m30030406() {
            return 1;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0289)) {
                return false;
            }
            C0289 c0289 = (C0289) other;
            if (((m3001040604060406() + m30030406()) * m3001040604060406()) % f112904060406 != m30000406040604060406()) {
                f112704060406 = m3001040604060406();
                f112804060406 = 65;
            }
            if (!Intrinsics.areEqual(this.f113004280428, c0289.f113004280428)) {
                return false;
            }
            if (this.f11320428 == c0289.f11320428) {
                return Intrinsics.areEqual(this.f113104280428, c0289.f113104280428);
            }
            int i = f112704060406;
            if ((i * (f1126040604060406 + i)) % f112904060406 != 0) {
                f112704060406 = 20;
                f112804060406 = 6;
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = (this.f113004280428.hashCode() * 31) + this.f11320428.hashCode();
            int i = f112704060406;
            int i2 = f1126040604060406;
            int i3 = f112904060406;
            int i4 = ((i + i2) * i) % i3;
            if (((i2 + i) * i) % i3 != f112804060406) {
                f112704060406 = m3001040604060406();
                f112804060406 = m3001040604060406();
            }
            if (i4 != f112804060406) {
                f112704060406 = m3001040604060406();
                f112804060406 = 8;
            }
            return (iHashCode * 31) + this.f113104280428.hashCode();
        }

        public String toString() {
            String str = this.f113004280428;
            int i = f112704060406;
            if (((f1126040604060406 + i) * i) % f112904060406 != f112804060406) {
                f112704060406 = m3001040604060406();
                f112804060406 = 88;
            }
            String str2 = "AttributeFailure(attribute=" + str + ", category=" + this.f11320428 + ", message=" + this.f113104280428 + ")";
            if (((m3001040604060406() + m30030406()) * m3001040604060406()) % m3002040604060406() != f112804060406) {
                f112704060406 = m3001040604060406();
                f112804060406 = m3001040604060406();
            }
            return str2;
        }

        /* JADX INFO: renamed from: ѧ046704670467ѧ04670467, reason: contains not printable characters */
        public final String m300404670467046704670467() {
            int i = f112704060406 + f1126040604060406;
            int iM3001040604060406 = m3001040604060406();
            if ((iM3001040604060406 * (f1126040604060406 + iM3001040604060406)) % m3002040604060406() != 0) {
                f112704060406 = m3001040604060406();
                f112804060406 = m3001040604060406();
            }
            if ((i * f112704060406) % f112904060406 != f112804060406) {
                f112704060406 = 17;
                f112804060406 = m3001040604060406();
            }
            return this.f113004280428;
        }

        /* JADX INFO: renamed from: ѧ0467ѧѧ046704670467, reason: contains not printable characters and from getter */
        public final String getF113104280428() {
            return this.f113104280428;
        }

        /* JADX INFO: renamed from: ѧѧѧѧ046704670467, reason: contains not printable characters */
        public final EnumC0297 m3006046704670467() {
            int i = f112704060406;
            if (((f1126040604060406 + i) * i) % f112904060406 != f112804060406) {
                f112704060406 = m3001040604060406();
                f112804060406 = m3001040604060406();
            }
            EnumC0297 enumC0297 = this.f11320428;
            int i2 = f112704060406;
            if ((i2 * (f1126040604060406 + i2)) % f112904060406 != 0) {
                f112704060406 = 35;
                f112804060406 = m3001040604060406();
            }
            return enumC0297;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$πλλπλλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$ApiLevelConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$FeatureConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$PermissionConstraint;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface InterfaceC0290 {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$πλπλλλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$FeatureConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "", "feature", "Ljava/lang/String;", "getFeature", "()Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0291 implements InterfaceC0290 {

        /* JADX INFO: renamed from: І04060406ІІІ0406, reason: contains not printable characters */
        public static int f1133040604060406 = 1;

        /* JADX INFO: renamed from: І0406ІІІІ0406, reason: contains not printable characters */
        public static int f113404060406 = 77;

        /* JADX INFO: renamed from: ІІ0406ІІІ0406, reason: contains not printable characters */
        public static int f113504060406 = 0;

        /* JADX INFO: renamed from: ІІІ0406ІІ0406, reason: contains not printable characters */
        public static int f113604060406 = 2;

        /* JADX INFO: renamed from: Ш0428ШШШ0428Ш, reason: contains not printable characters */
        private final String f113704280428;

        /* JADX INFO: renamed from: І0406І0406ІІ0406, reason: contains not printable characters */
        public static int m3007040604060406() {
            return 76;
        }

        /* JADX INFO: renamed from: Т042204220422ТТТ, reason: contains not printable characters */
        public final String m3008042204220422() {
            int i = f113404060406;
            int i2 = f1133040604060406;
            int i3 = f113604060406;
            if (((i + i2) * i) % i3 != f113504060406) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f113404060406 = 30;
                    f113504060406 = 39;
                }
                f113404060406 = 71;
                f113504060406 = m3007040604060406();
            }
            return this.f113704280428;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$πλππλλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$Companion;", "", "()V", "jsonPrettyPrint", "Lkotlinx/serialization/json/Json;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0292 {

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$πλππλλλ$ππλπλλλ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0293 extends Lambda implements Function1<JsonBuilder, Unit> {

            /* JADX INFO: renamed from: Ш0428Ш04280428ШШ, reason: contains not printable characters */
            public static final C0293 f1138042804280428;

            static {
                int iM3010040604060406 = ((m3010040604060406() + m3011040604060406()) * m3010040604060406()) % m30090406040604060406();
                m301204060406();
                f1138042804280428 = new C0293();
                int iM3010040604060407 = ((m3010040604060406() + m3011040604060406()) * m3010040604060406()) % m30090406040604060406();
                m301204060406();
            }

            public C0293() {
                super(1);
            }

            /* JADX INFO: renamed from: І040604060406І0406І, reason: contains not printable characters */
            public static int m30090406040604060406() {
                return 2;
            }

            /* JADX INFO: renamed from: І0406І0406І0406І, reason: contains not printable characters */
            public static int m3010040604060406() {
                return 9;
            }

            /* JADX INFO: renamed from: ІІ04060406І0406І, reason: contains not printable characters */
            public static int m3011040604060406() {
                return 1;
            }

            /* JADX INFO: renamed from: ІІІІ04060406І, reason: contains not printable characters */
            public static int m301204060406() {
                return 0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m30130467046704670467((JsonBuilder) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: ѧѧѧ0467046704670467, reason: contains not printable characters */
            public final void m30130467046704670467(JsonBuilder jsonBuilder) {
                Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
                jsonBuilder.setPrettyPrint(true);
                int iM3010040604060406 = m3010040604060406();
                int iM3011040604060406 = m3011040604060406();
                int iM3010040604060407 = m3010040604060406();
                int iM3011040604060407 = (iM3010040604060407 * (m3011040604060406() + iM3010040604060407)) % m30090406040604060406();
                int iM30090406040604060406 = (iM3010040604060406 * (iM3011040604060406 + iM3010040604060406)) % m30090406040604060406();
            }
        }

        private C0292() {
        }

        public /* synthetic */ C0292(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$ππλλλλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006Jm\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192(\b\n\u0010\u001a\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0 H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010!Jm\u0010\"\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192(\b\n\u0010\u001a\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180 H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010!J \u0010#\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\u0018\u0010#\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u001cH\u0002Jm\u0010&\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192(\b\n\u0010\u001a\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0 H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010!J#\u0010&\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010)Jm\u0010*\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192(\b\n\u0010\u001a\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0 H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010!Jm\u0010,\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192(\b\n\u0010\u001a\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060 H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010!J#\u0010,\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u0006H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010-J\"\u0010.\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00062\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0002Jo\u00100\u001a\u00020\u0011\"\u0004\b\u0000\u001012\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00182\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192&\b\n\u0010\u001a\u001a \b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002H10\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H10 H\u0082Hø\u0001\u0000¢\u0006\u0002\u0010!J\u0006\u00102\u001a\u00020\u0011R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession;", "", "jsonObjectBuilder", "Lkotlinx/serialization/json/JsonObjectBuilder;", "constraints", "Lcom/inmobile/sse/utilities/MultiMap;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "(Lcom/inmobile/sse/datacollection/LogBuilder;Lkotlinx/serialization/json/JsonObjectBuilder;Lcom/inmobile/sse/utilities/MultiMap;)V", "failures", "", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailure;", "getFailures", "()Ljava/util/List;", "setFailures", "(Ljava/util/List;)V", "attrRejection", "", "attribute", "category", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "message", "captureArray", "serializeNull", "", "", "fallback", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "Lkotlinx/serialization/json/JsonArray;", "collector", "Lkotlin/Function0;", "(Ljava/lang/String;ZLjava/util/Collection;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureBoolean", "captureFailure", "failureType", AnalyticsConstants.WEB_FLOW_ERROR, "captureNumber", "", "value", "(Ljava/lang/String;Ljava/lang/Number;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureObject", "Lkotlinx/serialization/json/JsonObject;", "captureString", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkConstraints", "additionalConstraints", "collect", "T", "logFailures", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nLogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 5 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 6 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,367:1\n131#1,35:370\n217#1,8:405\n131#1,35:413\n231#1:448\n131#1,35:449\n241#1,8:484\n131#1,35:492\n255#1:527\n131#1,35:528\n131#1,35:563\n131#1,35:598\n1855#2,2:368\n27#3,4:633\n113#4:637\n32#5:638\n80#6:639\n*S KotlinDebug\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession\n*L\n224#1:370,35\n238#1:405,8\n238#1:413,35\n238#1:448\n248#1:449,35\n262#1:484,8\n262#1:492,35\n262#1:527\n272#1:528,35\n296#1:563,35\n312#1:598,35\n171#1:368,2\n358#1:633,4\n361#1:637\n361#1:638\n361#1:639\n*E\n"})
    public final class C0294 {

        /* JADX INFO: renamed from: І040604060406ІІ0406, reason: contains not printable characters */
        public static int f11390406040604060406 = 1;

        /* JADX INFO: renamed from: ІІ04060406ІІ0406, reason: contains not printable characters */
        public static int f1140040604060406 = 69;

        /* JADX INFO: renamed from: ІІ0406І0406І0406, reason: contains not printable characters */
        public static int f1141040604060406 = 0;

        /* JADX INFO: renamed from: ІІІІ0406І0406, reason: contains not printable characters */
        public static int f114204060406 = 2;

        /* JADX INFO: renamed from: Ш04280428ШШ0428Ш, reason: contains not printable characters */
        private final InterfaceC0444<String, InterfaceC0290> f1143042804280428;

        /* JADX INFO: renamed from: Ш0428Ш0428Ш0428Ш, reason: contains not printable characters */
        public final /* synthetic */ C0284 f1144042804280428;

        /* JADX INFO: renamed from: ШШ0428ШШ0428Ш, reason: contains not printable characters */
        private final JsonObjectBuilder f114504280428;

        /* JADX INFO: renamed from: ШШШ0428Ш0428Ш, reason: contains not printable characters */
        private List<C0289> f114604280428;

        /* JADX WARN: Multi-variable type inference failed */
        public C0294(C0284 c0284, JsonObjectBuilder jsonObjectBuilder, InterfaceC0444<String, ? extends InterfaceC0290> interfaceC0444) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "jsonObjectBuilder");
            Intrinsics.checkNotNullParameter(interfaceC0444, "constraints");
            this.f1144042804280428 = c0284;
            this.f114504280428 = jsonObjectBuilder;
            this.f1143042804280428 = interfaceC0444;
            this.f114604280428 = new ArrayList();
        }

        /* JADX INFO: renamed from: І04060406І0406І0406, reason: contains not printable characters */
        public static int m30140406040604060406() {
            return 2;
        }

        /* JADX INFO: renamed from: І0406І04060406І0406, reason: contains not printable characters */
        public static int m30150406040604060406() {
            return 1;
        }

        /* JADX INFO: renamed from: І0406ІІ0406І0406, reason: contains not printable characters */
        public static int m3016040604060406() {
            return 31;
        }

        /* JADX INFO: renamed from: ІІІ04060406І0406, reason: contains not printable characters */
        public static int m3017040604060406() {
            return 0;
        }

        /* JADX INFO: renamed from: Т04220422ТТ0422Т, reason: contains not printable characters */
        private final void m3018042204220422(String str, EnumC0297 enumC0297, String str2) {
            this.f114604280428.add(new C0289(str, enumC0297, str2));
        }

        /* JADX INFO: renamed from: Т0422ТТ0422ТТ, reason: contains not printable characters */
        public static final /* synthetic */ C0289 m301904220422(C0294 c0294, String str, Collection collection) {
            if (((f1140040604060406 + m30150406040604060406()) * f1140040604060406) % m30140406040604060406() != m3017040604060406()) {
                f1140040604060406 = 56;
                f1141040604060406 = 16;
            }
            int iM3016040604060406 = m3016040604060406();
            if ((iM3016040604060406 * (f11390406040604060406 + iM3016040604060406)) % f114204060406 != 0) {
                f1140040604060406 = 57;
                f1141040604060406 = 11;
            }
            return c0294.m302004220422(str, collection);
        }

        /* JADX INFO: renamed from: Т0422ТТТТ0422, reason: contains not printable characters */
        private final C0289 m302004220422(String str, Collection<? extends InterfaceC0290> collection) throws Throwable {
            IntRange intRangeM3026046704670467;
            StringBuilder sb;
            String str2;
            Set<InterfaceC0290> setUnion = CollectionsKt.union(this.f1143042804280428.mo276804030403(str), collection);
            C0284 c0284 = this.f1144042804280428;
            for (InterfaceC0290 interfaceC0290 : setUnion) {
                if (interfaceC0290 instanceof C0295) {
                    C0295 c0295 = (C0295) interfaceC0290;
                    boolean z = false;
                    boolean z2 = c0295.m3026046704670467() != null && Build.VERSION.SDK_INT < c0295.m3026046704670467().intValue();
                    int i = f1140040604060406;
                    if ((i * (f11390406040604060406 + i)) % m30140406040604060406() != 0) {
                        f1140040604060406 = m3016040604060406();
                        f1141040604060406 = m3016040604060406();
                    }
                    if (c0295.m302704670467() != null && Build.VERSION.SDK_INT > c0295.m302704670467().intValue()) {
                        z = true;
                    }
                    if (z2 || z) {
                        if (c0295.m3026046704670467() != null && c0295.m302704670467() != null) {
                            intRangeM3026046704670467 = new IntRange(c0295.m3026046704670467().intValue(), c0295.m302704670467().intValue());
                            sb = new StringBuilder();
                            str2 = "API ";
                        } else if (c0295.m302704670467() != null) {
                            intRangeM3026046704670467 = c0295.m302704670467();
                            sb = new StringBuilder();
                            str2 = "API <= ";
                        } else {
                            intRangeM3026046704670467 = c0295.m3026046704670467();
                            sb = new StringBuilder();
                            str2 = "API >= ";
                        }
                        sb.append(str2);
                        sb.append(intRangeM3026046704670467);
                        sb.append(" required");
                        return new C0289(str, EnumC0297.f1160042804280428, sb.toString());
                    }
                } else if (interfaceC0290 instanceof C0291) {
                    try {
                        C0291 c0291 = (C0291) interfaceC0290;
                        if (!((PackageManager) Class.forName(C0237.m27820472047204720472("G2\u000b|\u0015`H',?3^q\u000e|F\u0019$\u0011cB\u0010=", (char) (C0326.m3169041504150415() ^ 1675860151), (char) (C0326.m3169041504150415() ^ 1675860184), (char) (C0325.m3165041504150415() ^ (-1960808928)))).getMethod(C0237.m277804720472047204720472("0-;\u0016&'.#(%\f\u001f+\u001d\"\u001f+", (char) (C0325.m3165041504150415() ^ (-1960808938)), (char) (C0325.m3165041504150415() ^ (-1960808924))), null).invoke(c0284.f1106041C041C041C041C041C, null)).hasSystemFeature(c0291.m3008042204220422())) {
                            return new C0289(str, EnumC0297.f116304280428, c0291.m3008042204220422());
                        }
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } else if (interfaceC0290 instanceof C0285) {
                    int i2 = f1140040604060406;
                    if (((f11390406040604060406 + i2) * i2) % f114204060406 != f1141040604060406) {
                        f1140040604060406 = 90;
                        f1141040604060406 = m3016040604060406();
                    }
                    C0285 c0285 = (C0285) interfaceC0290;
                    if (!C0441.m3749047F(c0284.f1106041C041C041C041C041C, c0285.m29700422042204220422())) {
                        return new C0289(str, EnumC0297.f116304280428, c0285.m29700422042204220422());
                    }
                } else {
                    continue;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ТТ0422Т0422ТТ, reason: contains not printable characters */
        public static final /* synthetic */ JsonObjectBuilder m302104220422(C0294 c0294) {
            int i = f1140040604060406;
            if (((f11390406040604060406 + i) * i) % f114204060406 != f1141040604060406) {
                f1140040604060406 = 31;
                f1141040604060406 = 53;
            }
            int iM3016040604060406 = m3016040604060406();
            if ((iM3016040604060406 * (f11390406040604060406 + iM3016040604060406)) % f114204060406 != 0) {
                f1140040604060406 = m3016040604060406();
                f1141040604060406 = 64;
            }
            return c0294.f114504280428;
        }

        /* JADX INFO: renamed from: ТТТ0422Т0422Т, reason: contains not printable characters */
        private final void m302204220422(String str, Throwable th) {
            String message;
            String message2;
            if ((th instanceof IllegalStateException) && (message2 = th.getMessage()) != null) {
                boolean zStartsWith$default = StringsKt.startsWith$default(message2, "No DataProvider found for", false, 2, (Object) null);
                int i = f1140040604060406;
                if (((f11390406040604060406 + i) * i) % f114204060406 != f1141040604060406) {
                    f1140040604060406 = 25;
                    f1141040604060406 = 9;
                }
                if (zStartsWith$default) {
                    m3018042204220422(str, EnumC0297.f116404280428, "This data is not using this version of the SDK");
                    return;
                } else if (((f1140040604060406 + m30150406040604060406()) * f1140040604060406) % f114204060406 != f1141040604060406) {
                    f1140040604060406 = m3016040604060406();
                    f1141040604060406 = 55;
                }
            }
            if ((th instanceof IllegalStateException) && (message = th.getMessage()) != null && StringsKt.startsWith$default(message, "DataIdentifier", false, 2, (Object) null)) {
                String message3 = th.getMessage();
                Intrinsics.checkNotNull(message3);
                if (StringsKt.contains$default(message3, "unavailable due to missing permission", false, 2, (Object) null)) {
                    String message4 = th.getMessage();
                    Intrinsics.checkNotNull(message4);
                    m3018042204220422(str, EnumC0297.f11660428, "android.permission." + StringsKt.split$default(message4, new String[]{"android.permission."}, false, 0, 6, (Object) null).get(1));
                    return;
                }
            }
            m3018042204220422(str, EnumC0297.f1161042804280428, Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName() + ": " + th.getMessage());
        }

        /* JADX INFO: renamed from: ТТТТ0422ТТ, reason: contains not printable characters */
        public static final /* synthetic */ void m30230422(C0294 c0294, String str, Throwable th) {
            int i = f1140040604060406;
            int i2 = f11390406040604060406;
            if (((i + i2) * i) % f114204060406 != f1141040604060406) {
                if ((i * (i2 + i)) % m30140406040604060406() != 0) {
                    f1140040604060406 = m3016040604060406();
                    f1141040604060406 = m3016040604060406();
                }
                f1140040604060406 = m3016040604060406();
                f1141040604060406 = m3016040604060406();
            }
            c0294.m302204220422(str, th);
        }

        /* JADX INFO: renamed from: ТТТ0422ТТ0422, reason: contains not printable characters */
        public final List<C0289> m302404220422() {
            List<C0289> list = this.f114604280428;
            int i = f1140040604060406;
            if (((f11390406040604060406 + i) * i) % f114204060406 != f1141040604060406) {
                f1140040604060406 = m3016040604060406();
                f1141040604060406 = 62;
            }
            return list;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$ππλλπλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$ApiLevelConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "minApi", "", "maxApi", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getMaxApi", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinApi", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0295 implements InterfaceC0290 {

        /* JADX INFO: renamed from: І04060406ІІІІ, reason: contains not printable characters */
        public static int f114704060406 = 54;

        /* JADX INFO: renamed from: І0406І0406ІІІ, reason: contains not printable characters */
        public static int f114804060406 = 1;

        /* JADX INFO: renamed from: ІІІ0406ІІІ, reason: contains not printable characters */
        public static int f11490406 = 0;

        /* JADX INFO: renamed from: ІІІІ0406ІІ, reason: contains not printable characters */
        public static int f11500406 = 2;

        /* JADX INFO: renamed from: Ш0428ШШШШШ, reason: contains not printable characters */
        private final Integer f11510428;

        /* JADX INFO: renamed from: ШШ0428ШШШШ, reason: contains not printable characters */
        private final Integer f11520428;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0295() {
            Integer num = null;
            this(num, num, 3, num);
        }

        public C0295(Integer num, Integer num2) {
            this.f11510428 = num;
            this.f11520428 = num2;
        }

        public /* synthetic */ C0295(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
        }

        /* JADX INFO: renamed from: І040604060406ІІІ, reason: contains not printable characters */
        public static int m3025040604060406() {
            return 8;
        }

        /* JADX INFO: renamed from: ѧ0467ѧѧѧ04670467, reason: contains not printable characters */
        public final Integer m3026046704670467() {
            int i = f114704060406;
            if ((i * (f114804060406 + i)) % f11500406 != 0) {
                f114704060406 = m3025040604060406();
                f11490406 = 98;
            }
            return this.f11510428;
        }

        /* JADX INFO: renamed from: ѧѧѧѧѧ04670467, reason: contains not printable characters */
        public final Integer m302704670467() {
            int iM3025040604060406 = m3025040604060406();
            if ((iM3025040604060406 * (f114804060406 + iM3025040604060406)) % f11500406 != 0) {
                f114704060406 = 56;
                f11490406 = 40;
            }
            return this.f11520428;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$πππλλλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$FailureGroup;", "", "category", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "cause", "", "attributes", "", "(Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;Ljava/lang/String;Ljava/util/List;)V", "getAttributes", "()Ljava/util/List;", "getCategory", "()Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "getCause", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public private static final /* data */ class C0296 {

        /* JADX INFO: renamed from: І0406І040604060406І, reason: contains not printable characters */
        public static int f11530406040604060406 = 1;

        /* JADX INFO: renamed from: І0406ІІ04060406І, reason: contains not printable characters */
        public static int f1154040604060406 = 84;

        /* JADX INFO: renamed from: ІІ0406І04060406І, reason: contains not printable characters */
        public static int f1155040604060406 = 0;

        /* JADX INFO: renamed from: ІІІ040604060406І, reason: contains not printable characters */
        public static int f1156040604060406 = 2;

        /* JADX INFO: renamed from: Ш0428042804280428ШШ, reason: contains not printable characters */
        private final String f11570428042804280428;

        /* JADX INFO: renamed from: ШШ042804280428ШШ, reason: contains not printable characters */
        private final EnumC0297 f1158042804280428;

        /* JADX INFO: renamed from: ШШШШШ0428Ш, reason: contains not printable characters */
        private final List<String> f11590428;

        public C0296(EnumC0297 enumC0297, String str, List<String> list) {
            Intrinsics.checkNotNullParameter(enumC0297, "category");
            Intrinsics.checkNotNullParameter(str, "cause");
            Intrinsics.checkNotNullParameter(list, "attributes");
            this.f1158042804280428 = enumC0297;
            this.f11570428042804280428 = str;
            this.f11590428 = list;
        }

        public /* synthetic */ C0296(EnumC0297 enumC0297, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(enumC0297, str, (i & 4) != 0 ? new ArrayList() : list);
        }

        /* JADX INFO: renamed from: І04060406040604060406І, reason: contains not printable characters */
        public static int m302804060406040604060406() {
            return 2;
        }

        /* JADX INFO: renamed from: І04060406І04060406І, reason: contains not printable characters */
        public static int m30290406040604060406() {
            return 1;
        }

        /* JADX INFO: renamed from: ІІ0406040604060406І, reason: contains not printable characters */
        public static int m30300406040604060406() {
            return 56;
        }

        /* JADX INFO: renamed from: ІІІІІІ0406, reason: contains not printable characters */
        public static int m30310406() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof C0296) {
                C0296 c0296 = (C0296) other;
                return this.f1158042804280428 == c0296.f1158042804280428 && Intrinsics.areEqual(this.f11570428042804280428, c0296.f11570428042804280428) && Intrinsics.areEqual(this.f11590428, c0296.f11590428);
            }
            int i = f1154040604060406;
            if (((f11530406040604060406 + i) * i) % m302804060406040604060406() != f1155040604060406) {
                f1154040604060406 = 68;
                f1155040604060406 = m30300406040604060406();
                int i2 = f1154040604060406;
                if ((i2 * (f11530406040604060406 + i2)) % f1156040604060406 != 0) {
                    f1154040604060406 = 82;
                    f1155040604060406 = m30300406040604060406();
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = this.f1158042804280428.hashCode() * 31;
            String str = this.f11570428042804280428;
            int i = f1154040604060406;
            if (((f11530406040604060406 + i) * i) % f1156040604060406 != f1155040604060406) {
                f1154040604060406 = 76;
                f1155040604060406 = m30300406040604060406();
            }
            int iHashCode2 = str.hashCode();
            int i2 = f1154040604060406;
            if ((i2 * (f11530406040604060406 + i2)) % f1156040604060406 != 0) {
                f1154040604060406 = m30300406040604060406();
                f1155040604060406 = 14;
            }
            return ((iHashCode + iHashCode2) * 31) + this.f11590428.hashCode();
        }

        public String toString() {
            EnumC0297 enumC0297 = this.f1158042804280428;
            String str = this.f11570428042804280428;
            List<String> list = this.f11590428;
            int i = f1154040604060406;
            if (((f11530406040604060406 + i) * i) % f1156040604060406 != m30310406()) {
                int i2 = f1154040604060406;
                if ((i2 * (f11530406040604060406 + i2)) % f1156040604060406 != 0) {
                    f1154040604060406 = m30300406040604060406();
                    f1155040604060406 = m30300406040604060406();
                }
                f1154040604060406 = 44;
                f1155040604060406 = 57;
            }
            return "FailureGroup(category=" + enumC0297 + ", cause=" + str + ", attributes=" + list + ")";
        }

        /* JADX INFO: renamed from: Т0422Т0422ТТТ, reason: contains not printable characters */
        public final EnumC0297 m303204220422() {
            EnumC0297 enumC0297 = this.f1158042804280428;
            int iM30290406040604060406 = (f1154040604060406 + m30290406040604060406()) * f1154040604060406;
            int i = f1156040604060406;
            if (iM30290406040604060406 % i != f1155040604060406) {
                f1154040604060406 = 12;
                f1155040604060406 = 24;
                if ((12 * (f11530406040604060406 + 12)) % i != 0) {
                    f1154040604060406 = m30300406040604060406();
                    f1155040604060406 = m30300406040604060406();
                }
            }
            return enumC0297;
        }

        /* JADX INFO: renamed from: ТТ04220422ТТТ, reason: contains not printable characters */
        public final String m303304220422() {
            int iM30300406040604060406 = (m30300406040604060406() + f11530406040604060406) * m30300406040604060406();
            int i = f1156040604060406;
            int i2 = f1154040604060406;
            if (((f11530406040604060406 + i2) * i2) % m302804060406040604060406() != f1155040604060406) {
                f1154040604060406 = 28;
                f1155040604060406 = 47;
            }
            if (iM30300406040604060406 % i != f1155040604060406) {
                f1154040604060406 = 10;
                f1155040604060406 = 59;
            }
            return this.f11570428042804280428;
        }

        /* JADX INFO: renamed from: ТТТ0422ТТТ, reason: contains not printable characters */
        public final List<String> m30340422() {
            int i = f1154040604060406;
            if ((i * (f11530406040604060406 + i)) % f1156040604060406 != 0) {
                f1154040604060406 = m30300406040604060406();
                f1155040604060406 = 67;
            }
            int i2 = f1154040604060406;
            if (((f11530406040604060406 + i2) * i2) % f1156040604060406 != f1155040604060406) {
                f1154040604060406 = m30300406040604060406();
                f1155040604060406 = 53;
            }
            return this.f11590428;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπλλ$ππππλλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "", "<init>", "(Ljava/lang/String;I)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum EnumC0297 {
        f116304280428,
        f1160042804280428,
        f11660428,
        f116204280428,
        f116404280428,
        f1161042804280428;

        static {
            int iM303604060406 = m303604060406();
            int iM3035040604060406 = (iM303604060406 * (m3035040604060406() + iM303604060406)) % m303804060406();
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EnumC0297[] valuesCustom() {
            int iM303604060406 = m303604060406();
            int iM3035040604060406 = (iM303604060406 * (m3035040604060406() + iM303604060406)) % m303804060406();
            int iM303604060407 = ((m303604060406() + m3035040604060406()) * m303604060406()) % m303804060406();
            m303704060406();
            return (EnumC0297[]) values().clone();
        }

        /* JADX INFO: renamed from: І04060406ІІ0406І, reason: contains not printable characters */
        public static int m3035040604060406() {
            return 1;
        }

        /* JADX INFO: renamed from: І0406ІІІ0406І, reason: contains not printable characters */
        public static int m303604060406() {
            return 70;
        }

        /* JADX INFO: renamed from: ІІ0406ІІ0406І, reason: contains not printable characters */
        public static int m303704060406() {
            return 0;
        }

        /* JADX INFO: renamed from: ІІІ0406І0406І, reason: contains not printable characters */
        public static int m303804060406() {
            return 2;
        }
    }

    static {
        int i = f11030426042604260426;
        if (((f110204260426042604260426 + i) * i) % f110404260426042604260426 != f11050426042604260426) {
            f11030426042604260426 = m296604260426042604260426();
            f11050426042604260426 = 45;
        }
        f1100041C041C041C041C041C = JsonKt.Json$default((Json) null, C0292.C0293.f1138042804280428, 1, (Object) null);
    }

    public C0284(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.f1106041C041C041C041C041C = context;
        this.f1108041C041C041C041C = z;
        this.f1107041C041C041C041C041C = C0432.m3699040304030403(new Pair[0]);
    }

    /* JADX INFO: renamed from: Т0422ТТТ04220422, reason: contains not printable characters */
    private final void m2965042204220422(JsonObjectBuilder jsonObjectBuilder, List<C0289> list) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (C0289 c0289 : list) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                C0296 c0296 = (C0296) next;
                if (c0296.m303204220422() == c0289.m3006046704670467() && Intrinsics.areEqual(c0296.m303304220422(), c0289.getF113104280428())) {
                    int i = f11030426042604260426;
                    if ((i * (f110204260426042604260426 + i)) % m29670426042604260426() == 0) {
                        break;
                    }
                    f11030426042604260426 = 24;
                    f11050426042604260426 = m296604260426042604260426();
                    break;
                }
            }
            C0296 c0297 = (C0296) next;
            if (c0297 == null) {
                C0296 c0298 = new C0296(c0289.m3006046704670467(), c0289.getF113104280428(), null, 4, null);
                arrayList.add(c0298);
                c0297 = c0298;
            }
            c0297.m30340422().add(c0289.m300404670467046704670467());
            int i2 = f11030426042604260426;
            if ((i2 * (f110204260426042604260426 + i2)) % m29670426042604260426() != 0) {
                f11030426042604260426 = 63;
                f11050426042604260426 = m296604260426042604260426();
            }
        }
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "failures", new C0286(arrayList));
    }

    /* JADX INFO: renamed from: Ц0426Ц0426042604260426, reason: contains not printable characters */
    public static int m296604260426042604260426() {
        return 79;
    }

    /* JADX INFO: renamed from: ЦЦЦ0426042604260426, reason: contains not printable characters */
    public static int m29670426042604260426() {
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    /* JADX INFO: renamed from: ТТТТТ04220422, reason: contains not printable characters */
    public final Object m296804220422(Function2<? super C0294, ? super Continuation<? super Unit>, ?> function2, Continuation<? super JsonObject> continuation) {
        C0288 c0288;
        C0294 c0294;
        JsonObjectBuilder jsonObjectBuilder;
        JsonObjectBuilder jsonObjectBuilder2;
        if (continuation instanceof C0288) {
            c0288 = (C0288) continuation;
            int i = c0288.f11250471 & Integer.MIN_VALUE;
            int i2 = f11030426042604260426;
            if (((f110204260426042604260426 + i2) * i2) % m29670426042604260426() != f11050426042604260426) {
                f11030426042604260426 = 53;
                f11050426042604260426 = m296604260426042604260426();
            }
            if (i != 0) {
                c0288.f11250471 -= Integer.MIN_VALUE;
            } else {
                c0288 = new C0288(continuation);
            }
        } else {
            c0288 = new C0288(continuation);
        }
        Object obj = c0288.f1122047104710471;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0288.f11250471;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            c0294 = new C0294(this, jsonObjectBuilder3, C0432.m36980403040304030403(this.f1107041C041C041C041C041C));
            c0288.f112304710471 = this;
            c0288.f1120047104710471 = jsonObjectBuilder3;
            c0288.f112404710471 = jsonObjectBuilder3;
            c0288.f1121047104710471 = c0294;
            c0288.f11250471 = 1;
            if (function2.invoke(c0294, c0288) == coroutine_suspended) {
                return coroutine_suspended;
            }
            jsonObjectBuilder = jsonObjectBuilder3;
            jsonObjectBuilder2 = jsonObjectBuilder;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0294 c0295 = (C0294) c0288.f1121047104710471;
            Object obj2 = c0288.f112404710471;
            int i4 = f11030426042604260426;
            if ((i4 * (f110204260426042604260426 + i4)) % f110404260426042604260426 != 0) {
                f11030426042604260426 = 3;
                f11050426042604260426 = 71;
            }
            jsonObjectBuilder = (JsonObjectBuilder) obj2;
            jsonObjectBuilder2 = (JsonObjectBuilder) c0288.f1120047104710471;
            C0284 c0284 = (C0284) c0288.f112304710471;
            ResultKt.throwOnFailure(obj);
            c0294 = c0295;
            this = c0284;
        }
        if (this.f1108041C041C041C041C) {
            this.m2965042204220422(jsonObjectBuilder, c0294.m302404220422());
        }
        return jsonObjectBuilder2.build();
    }
}
