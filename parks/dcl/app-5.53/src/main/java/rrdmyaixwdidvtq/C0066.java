package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰνΰνν, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J#\u0010\u0007\u001a\u00020\b2\u001b\u0010\t\u001a\u0017\u0012\b\u0012\u00060\u000bR\u00020\u0000\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder;", "", "cursor", "Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "(Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;)V", "getCursor", "()Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "formJson", "Lkotlinx/serialization/json/JsonObject;", "block", "Lkotlin/Function1;", "Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession;", "", "Lkotlin/ExtensionFunctionType;", "SnapshotFailure", "SnapshotUtilSession", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nSnapshotBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,308:1\n27#2,4:309\n*S KotlinDebug\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder\n*L\n28#1:309,4\n*E\n"})
public final class C0066 {

    /* JADX INFO: renamed from: Ѫ046A046AѪ046A046AѪ, reason: contains not printable characters */
    public static int f103046A046A046A046A = 2;

    /* JADX INFO: renamed from: Ѫ046AѪѪ046A046AѪ, reason: contains not printable characters */
    public static int f104046A046A046A = 0;

    /* JADX INFO: renamed from: ѪѪѪ046A046A046AѪ, reason: contains not printable characters */
    public static int f105046A046A046A = 1;

    /* JADX INFO: renamed from: ѪѪѪѪ046A046AѪ, reason: contains not printable characters */
    public static int f106046A046A = 23;

    /* JADX INFO: renamed from: С042104210421С04210421, reason: contains not printable characters */
    private final C0076 f10704210421042104210421;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰνΰνν$ΰΰννΰνν, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J4\u0010\u000e\u001a\u00020\u000f\"\u0006\b\u0000\u0010\u0010\u0018\u00012\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0080\b¢\u0006\u0002\b\u0017JS\u0010\u0018\u001a\u00020\u000f\"\u0006\b\u0000\u0010\u0010\u0018\u00012\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0018\b\n\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u0001H\u0010\u0018\u00010\u001cH\u0080\bø\u0001\u0000¢\u0006\u0002\b\u001dJG\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0018\b\u0002\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001cH\u0000¢\u0006\u0002\b\u001fJI\u0010 \u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0018\b\u0002\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001cH\u0000¢\u0006\u0002\b!JG\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020#0\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0018\b\u0002\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u001cH\u0000¢\u0006\u0002\b$JI\u0010%\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0018\b\u0002\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u001cH\u0000¢\u0006\u0002\b&JG\u0010'\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0018\b\u0002\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u001cH\u0000¢\u0006\u0002\b(JI\u0010)\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0018\b\u0002\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u001cH\u0000¢\u0006\u0002\b+J_\u0010,\u001a\u00020\u000f2Q\u0010-\u001aM\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\u0011\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0014¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u00010\u00160.H\u0086\bø\u0001\u0000J&\u00102\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u00103\u001a\u0004\u0018\u00010\u0001H\u0002R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession;", "", "jsonObjectBuilder", "Lkotlinx/serialization/json/JsonObjectBuilder;", "(Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder;Lkotlinx/serialization/json/JsonObjectBuilder;)V", "failures", "", "Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotFailure;", "getFailures", "()Ljava/util/List;", "setFailures", "(Ljava/util/List;)V", "getJsonObjectBuilder", "()Lkotlinx/serialization/json/JsonObjectBuilder;", "captureFailure", "", "T", "attribute", "", AnalyticsConstants.EVENT_ID, "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "collectionResult", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "captureFailure$sse_stNormalRelease", "collect", "serializeNull", "", "fallback", "Lkotlin/Function1;", "collect$sse_stNormalRelease", "collectBoolean", "collectBoolean$sse_stNormalRelease", "collectBooleanNullable", "collectBooleanNullable$sse_stNormalRelease", "collectInt", "", "collectInt$sse_stNormalRelease", "collectIntNullable", "collectIntNullable$sse_stNormalRelease", "collectString", "collectString$sse_stNormalRelease", "collectStringNullable", "dataId", "collectStringNullable$sse_stNormalRelease", "handleFailures", "handler", "Lkotlin/Function3;", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "failure", "putGeneric", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nSnapshotBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n305#1,2:311\n305#1,2:313\n305#1,2:315\n305#1,2:317\n305#1,2:319\n305#1,2:321\n305#1,2:323\n1855#2,2:309\n*S KotlinDebug\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession\n*L\n148#1:311,2\n172#1:313,2\n196#1:315,2\n220#1:317,2\n247#1:319,2\n271#1:321,2\n295#1:323,2\n57#1:309,2\n*E\n"})
    public final class C0067 {

        /* JADX INFO: renamed from: Ѫ046A046A046AѪѪ046A, reason: contains not printable characters */
        public static int f108046A046A046A046A = 0;

        /* JADX INFO: renamed from: Ѫ046A046AѪ046AѪ046A, reason: contains not printable characters */
        public static int f109046A046A046A046A = 1;

        /* JADX INFO: renamed from: Ѫ046AѪѪ046AѪ046A, reason: contains not printable characters */
        public static int f110046A046A046A = 2;

        /* JADX INFO: renamed from: ѪѪ046A046AѪѪ046A, reason: contains not printable characters */
        public static int f111046A046A046A = 15;

        /* JADX INFO: renamed from: С0421С0421042104210421, reason: contains not printable characters */
        private List<C0068> f11204210421042104210421;

        /* JADX INFO: renamed from: СС04210421042104210421, reason: contains not printable characters */
        public final /* synthetic */ C0066 f11304210421042104210421;

        /* JADX INFO: renamed from: ССС0421042104210421, reason: contains not printable characters */
        private final JsonObjectBuilder f1140421042104210421;

        public C0067(C0066 c0066, JsonObjectBuilder jsonObjectBuilder) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "jsonObjectBuilder");
            this.f11304210421042104210421 = c0066;
            this.f1140421042104210421 = jsonObjectBuilder;
            this.f11204210421042104210421 = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: л043B043B043Bл043Bл, reason: contains not printable characters */
        public final void m1979043B043B043B043B(String str, C0114<?> c0114, Object obj) {
            KType kTypeM21720454045404540454 = c0114.m21720454045404540454();
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.nullableTypeOf(String.class))) {
                JsonElementBuildersKt.put(this.f1140421042104210421, str, (String) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.typeOf(String.class))) {
                JsonObjectBuilder jsonObjectBuilder = this.f1140421042104210421;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                JsonElementBuildersKt.put(jsonObjectBuilder, str, (String) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.nullableTypeOf(Number.class))) {
                JsonElementBuildersKt.put(this.f1140421042104210421, str, (Number) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.typeOf(Number.class))) {
                JsonObjectBuilder jsonObjectBuilder2 = this.f1140421042104210421;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
                JsonElementBuildersKt.put(jsonObjectBuilder2, str, (Number) obj);
                int i = f111046A046A046A;
                if (((f109046A046A046A046A + i) * i) % f110046A046A046A != f108046A046A046A046A) {
                    f111046A046A046A = m1985046A046A046A();
                    f108046A046A046A046A = 75;
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.nullableTypeOf(Integer.class))) {
                JsonElementBuildersKt.put(this.f1140421042104210421, str, (Integer) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.typeOf(Integer.TYPE))) {
                JsonObjectBuilder jsonObjectBuilder3 = this.f1140421042104210421;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                Integer num = (Integer) obj;
                int i2 = f111046A046A046A;
                if ((i2 * (f109046A046A046A046A + i2)) % f110046A046A046A != 0) {
                    f111046A046A046A = 54;
                    f108046A046A046A046A = 34;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, str, num);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.nullableTypeOf(Long.class))) {
                JsonElementBuildersKt.put(this.f1140421042104210421, str, (Long) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.typeOf(Long.TYPE))) {
                JsonObjectBuilder jsonObjectBuilder4 = this.f1140421042104210421;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                JsonElementBuildersKt.put(jsonObjectBuilder4, str, (Long) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.nullableTypeOf(Float.class))) {
                JsonElementBuildersKt.put(this.f1140421042104210421, str, (Float) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.typeOf(Float.TYPE))) {
                JsonObjectBuilder jsonObjectBuilder5 = this.f1140421042104210421;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                JsonElementBuildersKt.put(jsonObjectBuilder5, str, (Float) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.nullableTypeOf(Double.class))) {
                JsonElementBuildersKt.put(this.f1140421042104210421, str, (Double) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.typeOf(Double.TYPE))) {
                JsonObjectBuilder jsonObjectBuilder6 = this.f1140421042104210421;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
                JsonElementBuildersKt.put(jsonObjectBuilder6, str, (Double) obj);
            } else {
                if (Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.nullableTypeOf(Boolean.class))) {
                    JsonElementBuildersKt.put(this.f1140421042104210421, str, (Boolean) obj);
                    return;
                }
                boolean zAreEqual = Intrinsics.areEqual(kTypeM21720454045404540454, Reflection.typeOf(Boolean.TYPE));
                JsonObjectBuilder jsonObjectBuilder7 = this.f1140421042104210421;
                if (zAreEqual) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    JsonElementBuildersKt.put(jsonObjectBuilder7, str, (Boolean) obj);
                } else {
                    Json.Default r0 = Json.Default;
                    JsonElementBuildersKt.put(jsonObjectBuilder7, str, r0.encodeToString(SerializersKt.serializer(r0.getSerializersModule(), c0114.m21720454045404540454()), obj));
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: лл043B043B043Bлл, reason: contains not printable characters */
        public static /* synthetic */ void m1980043B043B043B(C0067 c0067, String str, C0114 c0114, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                int i2 = f111046A046A046A;
                if (((f109046A046A046A046A + i2) * i2) % f110046A046A046A != f108046A046A046A046A) {
                    f111046A046A046A = m1985046A046A046A();
                    f108046A046A046A046A = m1985046A046A046A();
                }
                function1 = null;
            }
            int i3 = f111046A046A046A;
            if ((i3 * (f109046A046A046A046A + i3)) % f110046A046A046A != 0) {
                f111046A046A046A = m1985046A046A046A();
                f108046A046A046A046A = m1985046A046A046A();
            }
            c0067.m1988043B043B043B043B(str, c0114, z, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: лл043Bл043Bлл, reason: contains not printable characters */
        public static /* synthetic */ void m1981043B043B(C0067 c0067, String str, C0114 c0114, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                function1 = null;
            }
            if (((f111046A046A046A + m1987046A046A()) * f111046A046A046A) % m1986046A046A046A() != m1984046A046A046A046A()) {
                f111046A046A046A = m1985046A046A046A();
                f108046A046A046A046A = 34;
            }
            int i2 = f111046A046A046A;
            if (((f109046A046A046A046A + i2) * i2) % m1986046A046A046A() != f108046A046A046A046A) {
                f111046A046A046A = m1985046A046A046A();
                f108046A046A046A046A = m1985046A046A046A();
            }
            c0067.m1989043B043B043B(str, c0114, z, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: лл043Bлл043Bл, reason: contains not printable characters */
        public static /* synthetic */ void m1982043B043B(C0067 c0067, String str, C0114 c0114, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            int i2 = i & 8;
            int i3 = f111046A046A046A;
            int i4 = f109046A046A046A046A;
            int i5 = i3 * (i3 + i4);
            int i6 = f110046A046A046A;
            if (i5 % i6 != 0) {
                f111046A046A046A = 41;
                f108046A046A046A046A = 37;
                if ((41 * (i4 + 41)) % i6 != 0) {
                    f111046A046A046A = 76;
                    f108046A046A046A046A = m1985046A046A046A();
                }
            }
            if (i2 != 0) {
                function1 = null;
            }
            c0067.m1990043B043B043B(str, c0114, z, function1);
        }

        /* JADX INFO: renamed from: Ѫ046AѪ046A046AѪ046A, reason: contains not printable characters */
        public static int m1984046A046A046A046A() {
            return 0;
        }

        /* JADX INFO: renamed from: ѪѪ046AѪ046AѪ046A, reason: contains not printable characters */
        public static int m1985046A046A046A() {
            return 91;
        }

        /* JADX INFO: renamed from: ѪѪѪ046A046AѪ046A, reason: contains not printable characters */
        public static int m1986046A046A046A() {
            return 2;
        }

        /* JADX INFO: renamed from: ѪѪѪѪ046AѪ046A, reason: contains not printable characters */
        public static int m1987046A046A() {
            return 1;
        }

        /* JADX INFO: renamed from: л043B043B043B043Bлл, reason: contains not printable characters */
        public final void m1988043B043B043B043B(String str, C0114<Integer> c0114, boolean z, Function1<? super InterfaceC0064, Integer> function1) {
            Integer num;
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(c0114, AnalyticsConstants.EVENT_ID);
            InterfaceC0064 interfaceC0064M20310454045404540454 = this.f11304210421042104210421.m1978043B043B043B().m20310454045404540454(c0114);
            if (interfaceC0064M20310454045404540454 != null) {
                if (interfaceC0064M20310454045404540454 instanceof C0096) {
                    num = (Integer) ((C0096) interfaceC0064M20310454045404540454).m21180454();
                    if (num == null && !z) {
                        return;
                    }
                } else {
                    if (function1 == null) {
                        int i = f111046A046A046A;
                        if (((f109046A046A046A046A + i) * i) % m1986046A046A046A() != f108046A046A046A046A) {
                            f111046A046A046A = 57;
                            f108046A046A046A046A = m1985046A046A046A();
                        }
                        List<C0068> listM1991043B043B = m1991043B043B();
                        C0068 c0068 = new C0068(str, c0114, Reflection.getOrCreateKotlinClass(Integer.class), interfaceC0064M20310454045404540454);
                        if (((m1985046A046A046A() + f109046A046A046A046A) * m1985046A046A046A()) % f110046A046A046A != f108046A046A046A046A) {
                            f111046A046A046A = 55;
                            f108046A046A046A046A = m1985046A046A046A();
                        }
                        listM1991043B043B.add(c0068);
                        return;
                    }
                    num = (Integer) function1.invoke(interfaceC0064M20310454045404540454);
                    if (!z && num == null) {
                        return;
                    }
                }
                JsonElementBuildersKt.put(this.f1140421042104210421, str, num);
            }
        }

        /* JADX INFO: renamed from: л043B043Bл043Bлл, reason: contains not printable characters */
        public final void m1989043B043B043B(String str, C0114<Boolean> c0114, boolean z, Function1<? super InterfaceC0064, Boolean> function1) {
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(c0114, AnalyticsConstants.EVENT_ID);
            InterfaceC0064 interfaceC0064M20310454045404540454 = this.f11304210421042104210421.m1978043B043B043B().m20310454045404540454(c0114);
            if (interfaceC0064M20310454045404540454 != null) {
                if (interfaceC0064M20310454045404540454 instanceof C0096) {
                    JsonElementBuildersKt.put(this.f1140421042104210421, str, (Boolean) ((C0096) interfaceC0064M20310454045404540454).m21180454());
                    return;
                }
                if (function1 == null) {
                    m1991043B043B().add(new C0068(str, c0114, Reflection.getOrCreateKotlinClass(Boolean.class), interfaceC0064M20310454045404540454));
                    return;
                }
                Boolean bool = (Boolean) function1.invoke(interfaceC0064M20310454045404540454);
                if (z || bool != null) {
                    JsonElementBuildersKt.put(this.f1140421042104210421, str, bool);
                    int iM1985046A046A046A = m1985046A046A046A();
                    int i = f109046A046A046A046A;
                    int i2 = iM1985046A046A046A * (iM1985046A046A046A + i);
                    int i3 = f111046A046A046A;
                    if ((i3 * (i + i3)) % f110046A046A046A != 0) {
                        f111046A046A046A = m1985046A046A046A();
                        f108046A046A046A046A = m1985046A046A046A();
                    }
                    if (i2 % f110046A046A046A != 0) {
                        f111046A046A046A = 91;
                        f108046A046A046A046A = 75;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: л043B043Bлл043Bл, reason: contains not printable characters */
        public final void m1990043B043B043B(String str, C0114<String> c0114, boolean z, Function1<? super InterfaceC0064, String> function1) {
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(c0114, "dataId");
            int i = f111046A046A046A;
            if ((i * (m1987046A046A() + i)) % f110046A046A046A != 0) {
                f111046A046A046A = 65;
                f108046A046A046A046A = m1985046A046A046A();
            }
            InterfaceC0064 interfaceC0064M20310454045404540454 = this.f11304210421042104210421.m1978043B043B043B().m20310454045404540454(c0114);
            if (interfaceC0064M20310454045404540454 != null) {
                boolean z2 = interfaceC0064M20310454045404540454 instanceof C0096;
                int i2 = f111046A046A046A;
                if (((f109046A046A046A046A + i2) * i2) % f110046A046A046A != f108046A046A046A046A) {
                    f111046A046A046A = m1985046A046A046A();
                    f108046A046A046A046A = 35;
                }
                if (z2) {
                    JsonElementBuildersKt.put(this.f1140421042104210421, str, (String) ((C0096) interfaceC0064M20310454045404540454).m21180454());
                    return;
                }
                if (function1 == null) {
                    m1991043B043B().add(new C0068(str, c0114, Reflection.getOrCreateKotlinClass(String.class), interfaceC0064M20310454045404540454));
                    return;
                }
                String str2 = (String) function1.invoke(interfaceC0064M20310454045404540454);
                if (z || str2 != null) {
                    JsonElementBuildersKt.put(this.f1140421042104210421, str, str2);
                }
            }
        }

        /* JADX INFO: renamed from: ллл043Bл043Bл, reason: contains not printable characters */
        public final List<C0068> m1991043B043B() {
            int i = f111046A046A046A;
            if (((f109046A046A046A046A + i) * i) % f110046A046A046A != f108046A046A046A046A) {
                f111046A046A046A = m1985046A046A046A();
                f108046A046A046A046A = m1985046A046A046A();
            }
            List<C0068> list = this.f11204210421042104210421;
            int i2 = f111046A046A046A;
            if ((i2 * (f109046A046A046A046A + i2)) % f110046A046A046A != 0) {
                f111046A046A046A = 71;
                f108046A046A046A046A = m1985046A046A046A();
            }
            return list;
        }

        /* JADX INFO: renamed from: лллл043B043Bл, reason: contains not printable characters */
        public final void m1992043B043B(List<C0068> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            int i = f111046A046A046A;
            int i2 = f109046A046A046A046A + i;
            if (((m1987046A046A() + i) * i) % f110046A046A046A != 0) {
                f111046A046A046A = m1985046A046A046A();
                f108046A046A046A046A = m1985046A046A046A();
            }
            if ((i * i2) % f110046A046A046A != 0) {
                f111046A046A046A = 23;
                f108046A046A046A046A = 94;
            }
            this.f11204210421042104210421 = list;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰνΰνν$ΰνΰνΰνν, reason: contains not printable characters */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0005HÆ\u0003J\r\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\f\b\u0002\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotFailure;", "", "attribute", "", AnalyticsConstants.EVENT_ID, "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "kClass", "Lkotlin/reflect/KClass;", "result", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/reflect/KClass;Lcom/inmobile/sse/datacollection/providers/CollectionResult;)V", "getAttribute", "()Ljava/lang/String;", "getId", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "getKClass", "()Lkotlin/reflect/KClass;", "getResult", "()Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class C0068 {

        /* JADX INFO: renamed from: Ѫ046A046A046A046A046AѪ, reason: contains not printable characters */
        public static int f115046A046A046A046A046A = 0;

        /* JADX INFO: renamed from: Ѫ046AѪѪѪѪ046A, reason: contains not printable characters */
        public static int f116046A046A = 2;

        /* JADX INFO: renamed from: ѪѪ046A046A046A046AѪ, reason: contains not printable characters */
        public static int f117046A046A046A046A = 92;

        /* JADX INFO: renamed from: ѪѪ046AѪѪѪ046A, reason: contains not printable characters */
        public static int f118046A046A = 1;

        /* JADX INFO: renamed from: С04210421С042104210421, reason: contains not printable characters */
        private final InterfaceC0064 f11904210421042104210421;

        /* JADX INFO: renamed from: С0421СС042104210421, reason: contains not printable characters */
        private final C0114<?> f1200421042104210421;

        /* JADX INFO: renamed from: СС0421С042104210421, reason: contains not printable characters */
        private final KClass<?> f1210421042104210421;

        /* JADX INFO: renamed from: СССС042104210421, reason: contains not printable characters */
        private final String f122042104210421;

        public C0068(String str, C0114<?> c0114, KClass<?> kClass, InterfaceC0064 interfaceC0064) {
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(c0114, AnalyticsConstants.EVENT_ID);
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            Intrinsics.checkNotNullParameter(interfaceC0064, "result");
            this.f122042104210421 = str;
            this.f1200421042104210421 = c0114;
            this.f1210421042104210421 = kClass;
            this.f11904210421042104210421 = interfaceC0064;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: У04230423У042304230423, reason: contains not printable characters */
        public static /* synthetic */ C0068 m199304230423042304230423(C0068 c0068, String str, C0114 c0114, KClass kClass, InterfaceC0064 interfaceC0064, int i, Object obj) {
            int i2 = f117046A046A046A046A;
            if (((f118046A046A + i2) * i2) % f116046A046A != f115046A046A046A046A046A) {
                f117046A046A046A046A = m1994046A046A046A();
                f115046A046A046A046A046A = 33;
            }
            if ((i & 1) != 0) {
                str = c0068.f122042104210421;
            }
            if ((i & 2) != 0) {
                c0114 = c0068.f1200421042104210421;
                int i3 = f117046A046A046A046A;
                if ((i3 * (f118046A046A + i3)) % f116046A046A != 0) {
                    f117046A046A046A046A = m1994046A046A046A();
                    f115046A046A046A046A046A = 85;
                }
            }
            if ((i & 4) != 0) {
                kClass = c0068.f1210421042104210421;
            }
            if ((i & 8) != 0) {
                interfaceC0064 = c0068.f11904210421042104210421;
            }
            return c0068.m20000423042304230423(str, c0114, kClass, interfaceC0064);
        }

        /* JADX INFO: renamed from: Ѫ046A046AѪѪѪ046A, reason: contains not printable characters */
        public static int m1994046A046A046A() {
            return 61;
        }

        /* JADX INFO: renamed from: Ѫ046AѪ046AѪѪ046A, reason: contains not printable characters */
        public static int m1995046A046A046A() {
            return 0;
        }

        /* JADX INFO: renamed from: ѪѪѪ046AѪѪ046A, reason: contains not printable characters */
        public static int m1996046A046A() {
            return 2;
        }

        /* JADX INFO: renamed from: ѪѪѪѪѪѪ046A, reason: contains not printable characters */
        public static int m1997046A() {
            return 1;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0068)) {
                return false;
            }
            int i = f117046A046A046A046A;
            int i2 = i * (f118046A046A + i);
            int iM1996046A046A = m1996046A046A();
            int i3 = f117046A046A046A046A;
            if (((f118046A046A + i3) * i3) % f116046A046A != f115046A046A046A046A046A) {
                f117046A046A046A046A = 70;
                f115046A046A046A046A046A = 51;
            }
            if (i2 % iM1996046A046A != 0) {
                f117046A046A046A046A = 23;
                f115046A046A046A046A046A = 34;
            }
            C0068 c0068 = (C0068) other;
            return Intrinsics.areEqual(this.f122042104210421, c0068.f122042104210421) && Intrinsics.areEqual(this.f1200421042104210421, c0068.f1200421042104210421) && Intrinsics.areEqual(this.f1210421042104210421, c0068.f1210421042104210421) && Intrinsics.areEqual(this.f11904210421042104210421, c0068.f11904210421042104210421);
        }

        public int hashCode() {
            int i = f117046A046A046A046A;
            if ((i * (f118046A046A + i)) % f116046A046A != 0) {
                f117046A046A046A046A = 48;
                f115046A046A046A046A046A = m1994046A046A046A();
            }
            int iHashCode = (((this.f122042104210421.hashCode() * 31) + this.f1200421042104210421.hashCode()) * 31) + this.f1210421042104210421.hashCode();
            int i2 = f117046A046A046A046A;
            if (((f118046A046A + i2) * i2) % f116046A046A != f115046A046A046A046A046A) {
                f117046A046A046A046A = 83;
                f115046A046A046A046A046A = 9;
            }
            return (iHashCode * 31) + this.f11904210421042104210421.hashCode();
        }

        public String toString() {
            String str = this.f122042104210421;
            C0114<?> c0114 = this.f1200421042104210421;
            KClass<?> kClass = this.f1210421042104210421;
            if (((m1994046A046A046A() + f118046A046A) * m1994046A046A046A()) % f116046A046A != f115046A046A046A046A046A) {
                f117046A046A046A046A = m1994046A046A046A();
                f115046A046A046A046A046A = 83;
            }
            return "SnapshotFailure(attribute=" + str + ", id=" + c0114 + ", kClass=" + kClass + ", result=" + this.f11904210421042104210421 + ")";
        }

        /* JADX INFO: renamed from: У0423У0423042304230423, reason: contains not printable characters */
        public final String m199804230423042304230423() {
            int i = f117046A046A046A046A;
            if ((i * (f118046A046A + i)) % f116046A046A != 0) {
                f117046A046A046A046A = 12;
                f115046A046A046A046A046A = 35;
            }
            if (((f117046A046A046A046A + m1997046A()) * f117046A046A046A046A) % f116046A046A != f115046A046A046A046A046A) {
                f117046A046A046A046A = 83;
                f115046A046A046A046A046A = 53;
            }
            return this.f122042104210421;
        }

        /* JADX INFO: renamed from: УУ04230423042304230423, reason: contains not printable characters */
        public final C0114<?> m199904230423042304230423() {
            int i = f117046A046A046A046A;
            if ((i * (f118046A046A + i)) % f116046A046A != 0) {
                f117046A046A046A046A = 59;
                f115046A046A046A046A046A = m1994046A046A046A();
            }
            return this.f1200421042104210421;
        }

        /* JADX INFO: renamed from: УУУ0423042304230423, reason: contains not printable characters */
        public final C0068 m20000423042304230423(String str, C0114<?> c0114, KClass<?> kClass, InterfaceC0064 interfaceC0064) {
            int i = f117046A046A046A046A;
            if ((i * (f118046A046A + i)) % f116046A046A != 0) {
                f117046A046A046A046A = 75;
                f115046A046A046A046A046A = 75;
            }
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(c0114, AnalyticsConstants.EVENT_ID);
            if (((m1994046A046A046A() + f118046A046A) * m1994046A046A046A()) % f116046A046A != f115046A046A046A046A046A) {
                f117046A046A046A046A = 39;
                f115046A046A046A046A046A = m1994046A046A046A();
            }
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            Intrinsics.checkNotNullParameter(interfaceC0064, "result");
            return new C0068(str, c0114, kClass, interfaceC0064);
        }

        /* JADX INFO: renamed from: лл043Bлллл, reason: contains not printable characters */
        public final InterfaceC0064 m2001043B() {
            int i = f117046A046A046A046A;
            if (((f118046A046A + i) * i) % f116046A046A != m1995046A046A046A()) {
                f117046A046A046A046A = 46;
                f115046A046A046A046A046A = m1994046A046A046A();
            }
            return this.f11904210421042104210421;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰνΰνν$ΰνννΰνν, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nSnapshotBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$formJson$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1855#2,2:309\n*S KotlinDebug\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$formJson$1$1\n*L\n33#1:309,2\n*E\n"})
    public static final class C0069 extends Lambda implements Function1<JsonArrayBuilder, Unit> {

        /* JADX INFO: renamed from: о043Eооооо, reason: contains not printable characters */
        public final /* synthetic */ C0067 f123043E;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰνΰνν$ΰνννΰνν$ΰΰΰΰννν, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0070 extends Lambda implements Function1<JsonObjectBuilder, Unit> {

            /* JADX INFO: renamed from: оо043Eоооо, reason: contains not printable characters */
            public final /* synthetic */ C0068 f124043E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0070(C0068 c0068) {
                super(1);
                this.f124043E = c0068;
            }

            /* JADX INFO: renamed from: Ѫ046A046AѪѪ046A046A, reason: contains not printable characters */
            public static int m2006046A046A046A046A() {
                return 1;
            }

            /* JADX INFO: renamed from: Ѫ046AѪ046AѪ046A046A, reason: contains not printable characters */
            public static int m2007046A046A046A046A() {
                return 0;
            }

            /* JADX INFO: renamed from: ѪѪ046AѪѪ046A046A, reason: contains not printable characters */
            public static int m2008046A046A046A() {
                return 37;
            }

            /* JADX INFO: renamed from: ѪѪѪ046AѪ046A046A, reason: contains not printable characters */
            public static int m2009046A046A046A() {
                return 2;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iM2008046A046A046A = ((m2008046A046A046A() + m2006046A046A046A046A()) * m2008046A046A046A()) % m2009046A046A046A();
                m2007046A046A046A046A();
                int iM2008046A046A046A2 = ((m2008046A046A046A() + m2006046A046A046A046A()) * m2008046A046A046A()) % m2009046A046A046A();
                m2007046A046A046A046A();
                m2010043B043B043B((JsonObjectBuilder) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: л043Bлл043B043Bл, reason: contains not printable characters */
            public final void m2010043B043B043B(JsonObjectBuilder jsonObjectBuilder) {
                Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
                int iM2008046A046A046A = ((m2008046A046A046A() + m2006046A046A046A046A()) * m2008046A046A046A()) % m2009046A046A046A();
                m2007046A046A046A046A();
                C0068 c0068 = this.f124043E;
                int iM2008046A046A046A2 = m2008046A046A046A();
                int iM2006046A046A046A046A = (iM2008046A046A046A2 * (m2006046A046A046A046A() + iM2008046A046A046A2)) % m2009046A046A046A();
                JsonElementBuildersKt.put(jsonObjectBuilder, "attribute", c0068.m199804230423042304230423());
                JsonElementBuildersKt.put(jsonObjectBuilder, "cause", this.f124043E.m2001043B().toString());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0069(C0067 c0067) {
            super(1);
            this.f123043E = c0067;
        }

        /* JADX INFO: renamed from: Ѫ046A046A046A046AѪ046A, reason: contains not printable characters */
        public static int m2002046A046A046A046A046A() {
            return 1;
        }

        /* JADX INFO: renamed from: ѪѪ046A046A046AѪ046A, reason: contains not printable characters */
        public static int m2003046A046A046A046A() {
            return 79;
        }

        /* JADX INFO: renamed from: ѪѪѪѪѪ046A046A, reason: contains not printable characters */
        public static int m2004046A046A() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m2005043B043B043B((JsonArrayBuilder) obj);
            int iM2003046A046A046A046A = m2003046A046A046A046A();
            int iM2002046A046A046A046A046A = (iM2003046A046A046A046A * (m2002046A046A046A046A046A() + iM2003046A046A046A046A)) % m2004046A046A();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: лл043Bл043B043Bл, reason: contains not printable characters */
        public final void m2005043B043B043B(JsonArrayBuilder jsonArrayBuilder) {
            int iM2003046A046A046A046A = m2003046A046A046A046A();
            int iM2002046A046A046A046A046A = (iM2003046A046A046A046A * (m2002046A046A046A046A046A() + iM2003046A046A046A046A)) % m2004046A046A();
            Intrinsics.checkNotNullParameter(jsonArrayBuilder, "$this$putJsonArray");
            C0067 c0067 = this.f123043E;
            int iM2003046A046A046A046A2 = m2003046A046A046A046A();
            int iM2002046A046A046A046A046A2 = (iM2003046A046A046A046A2 * (m2002046A046A046A046A046A() + iM2003046A046A046A046A2)) % m2004046A046A();
            Iterator<T> it = c0067.m1991043B043B().iterator();
            while (it.hasNext()) {
                JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new C0070((C0068) it.next()));
            }
        }
    }

    public C0066(C0076 c0076) {
        Intrinsics.checkNotNullParameter(c0076, "cursor");
        this.f10704210421042104210421 = c0076;
    }

    /* JADX INFO: renamed from: Ѫ046AѪ046A046A046AѪ, reason: contains not printable characters */
    public static int m1975046A046A046A046A() {
        return 52;
    }

    /* JADX INFO: renamed from: ѪѪ046AѪ046A046AѪ, reason: contains not printable characters */
    public static int m1976046A046A046A() {
        return 1;
    }

    /* JADX INFO: renamed from: л043B043Bл043B043Bл, reason: contains not printable characters */
    public final JsonObject m1977043B043B043B043B(Function1<? super C0067, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        C0067 c0067 = new C0067(this, jsonObjectBuilder);
        int i = f106046A046A;
        int i2 = f105046A046A046A;
        int i3 = f103046A046A046A046A;
        if (((i + i2) * i) % i3 != 0) {
            f106046A046A = 82;
            f104046A046A046A = 77;
        }
        if (((i + i2) * f106046A046A) % i3 != f104046A046A046A) {
            f106046A046A = m1975046A046A046A046A();
            f104046A046A046A = m1975046A046A046A046A();
        }
        function1.invoke(c0067);
        if (!c0067.m1991043B043B().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "failures", new C0069(c0067));
        }
        return jsonObjectBuilder.build();
    }

    /* JADX INFO: renamed from: ллл043B043B043Bл, reason: contains not printable characters */
    public final C0076 m1978043B043B043B() {
        int iM1976046A046A046A = f106046A046A + m1976046A046A046A();
        int i = f106046A046A;
        int i2 = f103046A046A046A046A;
        int i3 = (iM1976046A046A046A * i) % i2;
        int i4 = f104046A046A046A;
        if (i3 != i4) {
            if (((f105046A046A046A + i) * i) % i2 != i4) {
                f106046A046A = m1975046A046A046A046A();
                f104046A046A046A = 25;
            }
            f106046A046A = 73;
            f104046A046A046A = 31;
        }
        return this.f10704210421042104210421;
    }
}
