package rrdmyaixwdidvtq;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\f\u001a\u00020\u000b2\u001b\u0010\n\u001a\u0017\u0012\b\u0012\u00060\u0007R\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder;", "", "Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "cursor", "<init>", "(Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;)V", "Lkotlin/Function1;", "Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/serialization/json/JsonObject;", "formJson", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/json/JsonObject;", "Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "getCursor", "()Lcom/inmobile/sse/datacollection/providers/DataCollectionResults;", "SnapshotFailure", "SnapshotUtilSession", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,308:1\n27#2,4:309\n*S KotlinDebug\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder\n*L\n28#1:309,4\n*E\n"})
public final class d {
    public static int b = 23;
    public static int c = 0;
    public static int d = 2;
    public static int e = 1;

    @NotNull
    private final f a;

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u0010\u001a\u00020\r\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0080\b¢\u0006\u0004\b\u000e\u0010\u000fJU\u0010\u0017\u001a\u00020\r\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0018\b\n\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0013H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016JI\u0010\u0019\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0018\u0010\u0016JK\u0010\u001b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u001a\u0010\u0016JI\u0010\u001e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u0016JK\u0010 \u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u001f\u0010\u0016JI\u0010\"\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0013H\u0000¢\u0006\u0004\b!\u0010\u0016JK\u0010%\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0013H\u0000¢\u0006\u0004\b$\u0010\u0016Jf\u0010+\u001a\u00020\r2Q\u0010*\u001aM\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(\b\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\t¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0006\u0012\u0004\u0018\u00010\u000b0&H\u0086\bø\u0001\u0000¢\u0006\u0004\b+\u0010,J-\u0010.\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b.\u0010/R(\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010:\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006;"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession;", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "jsonObjectBuilder", "<init>", "(Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder;Lkotlinx/serialization/json/JsonObjectBuilder;)V", "T", "", "attribute", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", OrionDeepLinkConstants.ID_KEY, "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "collectionResult", "", "captureFailure$sse_stNormalRelease", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lcom/inmobile/sse/datacollection/providers/CollectionResult;)V", "captureFailure", "", "serializeNull", "Lkotlin/Function1;", "fallback", "collect$sse_stNormalRelease", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/providers/DataIdentifier;ZLkotlin/jvm/functions/Function1;)V", "collect", "collectBoolean$sse_stNormalRelease", "collectBoolean", "collectBooleanNullable$sse_stNormalRelease", "collectBooleanNullable", "", "collectInt$sse_stNormalRelease", "collectInt", "collectIntNullable$sse_stNormalRelease", "collectIntNullable", "collectString$sse_stNormalRelease", "collectString", "dataId", "collectStringNullable$sse_stNormalRelease", "collectStringNullable", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "failure", "handler", "handleFailures", "(Lkotlin/jvm/functions/Function3;)V", ServicesConstants.VALUE, "putGeneric", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Ljava/lang/Object;)V", "", "Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotFailure;", "failures", "Ljava/util/List;", "getFailures", "()Ljava/util/List;", "setFailures", "(Ljava/util/List;)V", "Lkotlinx/serialization/json/JsonObjectBuilder;", "getJsonObjectBuilder", "()Lkotlinx/serialization/json/JsonObjectBuilder;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshotBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n305#1,2:311\n305#1,2:313\n305#1,2:315\n305#1,2:317\n305#1,2:319\n305#1,2:321\n305#1,2:323\n1855#2,2:309\n*S KotlinDebug\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession\n*L\n148#1:311,2\n172#1:313,2\n196#1:315,2\n220#1:317,2\n247#1:319,2\n271#1:321,2\n295#1:323,2\n57#1:309,2\n*E\n"})
    public final class a {
        public static int d = 15;
        public static int e = 0;
        public static int f = 2;
        public static int g = 1;

        @NotNull
        private final JsonObjectBuilder a;

        @NotNull
        private List<b> b;
        public final /* synthetic */ d c;

        public a(@NotNull d dVar, JsonObjectBuilder jsonObjectBuilder) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "jsonObjectBuilder");
            this.c = dVar;
            this.a = jsonObjectBuilder;
            this.b = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(String str, jq0.o<?> oVar, Object obj) {
            KType kTypeC = oVar.c();
            if (Intrinsics.areEqual(kTypeC, Reflection.nullableTypeOf(String.class))) {
                JsonElementBuildersKt.put(this.a, str, (String) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.typeOf(String.class))) {
                JsonObjectBuilder jsonObjectBuilder = this.a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                JsonElementBuildersKt.put(jsonObjectBuilder, str, (String) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.nullableTypeOf(Number.class))) {
                JsonElementBuildersKt.put(this.a, str, (Number) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.typeOf(Number.class))) {
                JsonObjectBuilder jsonObjectBuilder2 = this.a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
                JsonElementBuildersKt.put(jsonObjectBuilder2, str, (Number) obj);
                int i = d;
                if (((g + i) * i) % f != e) {
                    d = l();
                    e = 75;
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.nullableTypeOf(Integer.class))) {
                JsonElementBuildersKt.put(this.a, str, (Integer) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.typeOf(Integer.TYPE))) {
                JsonObjectBuilder jsonObjectBuilder3 = this.a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                Integer num = (Integer) obj;
                int i2 = d;
                if ((i2 * (g + i2)) % f != 0) {
                    d = 54;
                    e = 34;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, str, num);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.nullableTypeOf(Long.class))) {
                JsonElementBuildersKt.put(this.a, str, (Long) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.typeOf(Long.TYPE))) {
                JsonObjectBuilder jsonObjectBuilder4 = this.a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                JsonElementBuildersKt.put(jsonObjectBuilder4, str, (Long) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.nullableTypeOf(Float.class))) {
                JsonElementBuildersKt.put(this.a, str, (Float) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.typeOf(Float.TYPE))) {
                JsonObjectBuilder jsonObjectBuilder5 = this.a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                JsonElementBuildersKt.put(jsonObjectBuilder5, str, (Float) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.nullableTypeOf(Double.class))) {
                JsonElementBuildersKt.put(this.a, str, (Double) obj);
                return;
            }
            if (Intrinsics.areEqual(kTypeC, Reflection.typeOf(Double.TYPE))) {
                JsonObjectBuilder jsonObjectBuilder6 = this.a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
                JsonElementBuildersKt.put(jsonObjectBuilder6, str, (Double) obj);
            } else {
                if (Intrinsics.areEqual(kTypeC, Reflection.nullableTypeOf(Boolean.class))) {
                    JsonElementBuildersKt.put(this.a, str, (Boolean) obj);
                    return;
                }
                boolean zAreEqual = Intrinsics.areEqual(kTypeC, Reflection.typeOf(Boolean.TYPE));
                JsonObjectBuilder jsonObjectBuilder7 = this.a;
                if (zAreEqual) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    JsonElementBuildersKt.put(jsonObjectBuilder7, str, (Boolean) obj);
                } else {
                    Json.Default r0 = Json.Default;
                    JsonElementBuildersKt.put(jsonObjectBuilder7, str, r0.encodeToString(SerializersKt.serializer(r0.getSerializersModule(), oVar.c()), obj));
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void e(a aVar, String str, jq0.o oVar, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                int i2 = d;
                if (((g + i2) * i2) % f != e) {
                    d = l();
                    e = l();
                }
                function1 = null;
            }
            int i3 = d;
            if ((i3 * (g + i3)) % f != 0) {
                d = l();
                e = l();
            }
            aVar.a(str, oVar, z, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void f(a aVar, String str, jq0.o oVar, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                function1 = null;
            }
            if (((d + n()) * d) % m() != k()) {
                d = l();
                e = 34;
            }
            int i2 = d;
            if (((g + i2) * i2) % m() != e) {
                d = l();
                e = l();
            }
            aVar.c(str, oVar, z, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void g(a aVar, String str, jq0.o oVar, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            int i2 = i & 8;
            int i3 = d;
            int i4 = g;
            int i5 = i3 * (i3 + i4);
            int i6 = f;
            if (i5 % i6 != 0) {
                d = 41;
                e = 37;
                if ((41 * (i4 + 41)) % i6 != 0) {
                    d = 76;
                    e = l();
                }
            }
            if (i2 != 0) {
                function1 = null;
            }
            aVar.d(str, oVar, z, function1);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 91;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 1;
        }

        public final void a(@NotNull String str, @NotNull jq0.o<Integer> oVar, boolean z, @Nullable Function1<? super rrdmyaixwdidvtq.c, Integer> function1) {
            Integer num;
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(oVar, OrionDeepLinkConstants.ID_KEY);
            rrdmyaixwdidvtq.c cVarD = this.c.b().d(oVar);
            if (cVarD != null) {
                if (cVarD instanceof jq0.k) {
                    num = (Integer) ((jq0.k) cVarD).b();
                    if (num == null && !z) {
                        return;
                    }
                } else {
                    if (function1 == null) {
                        int i = d;
                        if (((g + i) * i) % m() != e) {
                            d = 57;
                            e = l();
                        }
                        List<b> listH = h();
                        b bVar = new b(str, oVar, Reflection.getOrCreateKotlinClass(Integer.class), cVarD);
                        if (((l() + g) * l()) % f != e) {
                            d = 55;
                            e = l();
                        }
                        listH.add(bVar);
                        return;
                    }
                    num = (Integer) function1.invoke(cVarD);
                    if (!z && num == null) {
                        return;
                    }
                }
                JsonElementBuildersKt.put(this.a, str, num);
            }
        }

        public final void c(@NotNull String str, @NotNull jq0.o<Boolean> oVar, boolean z, @Nullable Function1<? super rrdmyaixwdidvtq.c, Boolean> function1) {
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(oVar, OrionDeepLinkConstants.ID_KEY);
            rrdmyaixwdidvtq.c cVarD = this.c.b().d(oVar);
            if (cVarD != null) {
                if (cVarD instanceof jq0.k) {
                    JsonElementBuildersKt.put(this.a, str, (Boolean) ((jq0.k) cVarD).b());
                    return;
                }
                if (function1 == null) {
                    h().add(new b(str, oVar, Reflection.getOrCreateKotlinClass(Boolean.class), cVarD));
                    return;
                }
                Boolean bool = (Boolean) function1.invoke(cVarD);
                if (z || bool != null) {
                    JsonElementBuildersKt.put(this.a, str, bool);
                    int iL = l();
                    int i = g;
                    int i2 = iL * (iL + i);
                    int i3 = d;
                    if ((i3 * (i + i3)) % f != 0) {
                        d = l();
                        e = l();
                    }
                    if (i2 % f != 0) {
                        d = 91;
                        e = 75;
                    }
                }
            }
        }

        public final void d(@NotNull String str, @NotNull jq0.o<String> oVar, boolean z, @Nullable Function1<? super rrdmyaixwdidvtq.c, String> function1) {
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(oVar, "dataId");
            int i = d;
            if ((i * (n() + i)) % f != 0) {
                d = 65;
                e = l();
            }
            rrdmyaixwdidvtq.c cVarD = this.c.b().d(oVar);
            if (cVarD != null) {
                boolean z2 = cVarD instanceof jq0.k;
                int i2 = d;
                if (((g + i2) * i2) % f != e) {
                    d = l();
                    e = 35;
                }
                if (z2) {
                    JsonElementBuildersKt.put(this.a, str, (String) ((jq0.k) cVarD).b());
                    return;
                }
                if (function1 == null) {
                    h().add(new b(str, oVar, Reflection.getOrCreateKotlinClass(String.class), cVarD));
                    return;
                }
                String str2 = (String) function1.invoke(cVarD);
                if (z || str2 != null) {
                    JsonElementBuildersKt.put(this.a, str, str2);
                }
            }
        }

        @NotNull
        public final List<b> h() {
            int i = d;
            if (((g + i) * i) % f != e) {
                d = l();
                e = l();
            }
            List<b> list = this.b;
            int i2 = d;
            if ((i2 * (g + i2)) % f != 0) {
                d = 71;
                e = l();
            }
            return list;
        }

        public final void j(@NotNull List<b> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            int i = d;
            int i2 = g + i;
            if (((n() + i) * i) % f != 0) {
                d = l();
                e = l();
            }
            if ((i * i2) % f != 0) {
                d = 23;
                e = 94;
            }
            this.b = list;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJ\u0014\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ@\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\b\u0002\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\f\b\u0002\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0017R\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u001b¨\u0006&"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotFailure;", "", "", "attribute", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", OrionDeepLinkConstants.ID_KEY, "Lkotlin/reflect/KClass;", "kClass", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "result", "<init>", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/reflect/KClass;Lcom/inmobile/sse/datacollection/providers/CollectionResult;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "component3", "()Lkotlin/reflect/KClass;", "component4", "()Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "copy", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/reflect/KClass;Lcom/inmobile/sse/datacollection/providers/CollectionResult;)Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotFailure;", "Ljava/lang/String;", "getAttribute", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "getId", "Lkotlin/reflect/KClass;", "getKClass", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "getResult", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class b {
        public static int e = 92;
        public static int f = 0;
        public static int g = 2;
        public static int h = 1;

        @NotNull
        private final String a;

        @NotNull
        private final jq0.o<?> b;

        @NotNull
        private final KClass<?> c;

        @NotNull
        private final rrdmyaixwdidvtq.c d;

        public b(@NotNull String str, @NotNull jq0.o<?> oVar, @NotNull KClass<?> kClass, @NotNull rrdmyaixwdidvtq.c cVar) {
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(oVar, OrionDeepLinkConstants.ID_KEY);
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            Intrinsics.checkNotNullParameter(cVar, "result");
            this.a = str;
            this.b = oVar;
            this.c = kClass;
            this.d = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b a(b bVar, String str, jq0.o oVar, KClass kClass, rrdmyaixwdidvtq.c cVar, int i, Object obj) {
            int i2 = e;
            if (((h + i2) * i2) % g != f) {
                e = f();
                f = 33;
            }
            if ((i & 1) != 0) {
                str = bVar.a;
            }
            if ((i & 2) != 0) {
                oVar = bVar.b;
                int i3 = e;
                if ((i3 * (h + i3)) % g != 0) {
                    e = f();
                    f = 85;
                }
            }
            if ((i & 4) != 0) {
                kClass = bVar.c;
            }
            if ((i & 8) != 0) {
                cVar = bVar.d;
            }
            return bVar.d(str, oVar, kClass, cVar);
        }

        public static int f() {
            return 61;
        }

        public static int g() {
            return 0;
        }

        public static int h() {
            return 2;
        }

        public static int i() {
            return 1;
        }

        @NotNull
        public final String b() {
            int i = e;
            if ((i * (h + i)) % g != 0) {
                e = 12;
                f = 35;
            }
            if (((e + i()) * e) % g != f) {
                e = 83;
                f = 53;
            }
            return this.a;
        }

        @NotNull
        public final jq0.o<?> c() {
            int i = e;
            if ((i * (h + i)) % g != 0) {
                e = 59;
                f = f();
            }
            return this.b;
        }

        @NotNull
        public final b d(@NotNull String str, @NotNull jq0.o<?> oVar, @NotNull KClass<?> kClass, @NotNull rrdmyaixwdidvtq.c cVar) {
            int i = e;
            if ((i * (h + i)) % g != 0) {
                e = 75;
                f = 75;
            }
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(oVar, OrionDeepLinkConstants.ID_KEY);
            if (((f() + h) * f()) % g != f) {
                e = 39;
                f = f();
            }
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            Intrinsics.checkNotNullParameter(cVar, "result");
            return new b(str, oVar, kClass, cVar);
        }

        @NotNull
        public final rrdmyaixwdidvtq.c e() {
            int i = e;
            if (((h + i) * i) % g != g()) {
                e = 46;
                f = f();
            }
            return this.d;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            int i = e;
            int i2 = i * (h + i);
            int iH = h();
            int i3 = e;
            if (((h + i3) * i3) % g != f) {
                e = 70;
                f = 51;
            }
            if (i2 % iH != 0) {
                e = 23;
                f = 34;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d);
        }

        public int hashCode() {
            int i = e;
            if ((i * (h + i)) % g != 0) {
                e = 48;
                f = f();
            }
            int iHashCode = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
            int i2 = e;
            if (((h + i2) * i2) % g != f) {
                e = 83;
                f = 9;
            }
            return (iHashCode * 31) + this.d.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.a;
            jq0.o<?> oVar = this.b;
            KClass<?> kClass = this.c;
            if (((f() + h) * f()) % g != f) {
                e = f();
                f = 83;
            }
            return "SnapshotFailure(attribute=" + str + ", id=" + oVar + ", kClass=" + kClass + ", result=" + this.d + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshotBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$formJson$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1855#2,2:309\n*S KotlinDebug\n*F\n+ 1 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$formJson$1$1\n*L\n33#1:309,2\n*E\n"})
    public static final class c extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ a l;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function1<JsonObjectBuilder, Unit> {
            public final /* synthetic */ b l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(1);
                this.l = bVar;
            }

            public static int f() {
                return 1;
            }

            public static int g() {
                return 0;
            }

            public static int h() {
                return 37;
            }

            public static int i() {
                return 2;
            }

            public final void a(@NotNull JsonObjectBuilder jsonObjectBuilder) {
                Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
                int iH = ((h() + f()) * h()) % i();
                g();
                b bVar = this.l;
                int iH2 = h();
                int iF = (iH2 * (f() + iH2)) % i();
                JsonElementBuildersKt.put(jsonObjectBuilder, "attribute", bVar.b());
                JsonElementBuildersKt.put(jsonObjectBuilder, "cause", this.l.e().toString());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iH = ((h() + f()) * h()) % i();
                g();
                int iH2 = ((h() + f()) * h()) % i();
                g();
                a((JsonObjectBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar) {
            super(1);
            this.l = aVar;
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 79;
        }

        public static int h() {
            return 2;
        }

        public final void a(@NotNull JsonArrayBuilder jsonArrayBuilder) {
            int iG = g();
            int iF = (iG * (f() + iG)) % h();
            Intrinsics.checkNotNullParameter(jsonArrayBuilder, "$this$putJsonArray");
            a aVar = this.l;
            int iG2 = g();
            int iF2 = (iG2 * (f() + iG2)) % h();
            Iterator<T> it = aVar.h().iterator();
            while (it.hasNext()) {
                JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new a((b) it.next()));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((JsonArrayBuilder) obj);
            int iG = g();
            int iF = (iG * (f() + iG)) % h();
            return Unit.INSTANCE;
        }
    }

    public d(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "cursor");
        this.a = fVar;
    }

    public static int c() {
        return 52;
    }

    public static int d() {
        return 1;
    }

    @NotNull
    public final JsonObject a(@NotNull Function1<? super a, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        a aVar = new a(this, jsonObjectBuilder);
        int i = b;
        int i2 = e;
        int i3 = d;
        if (((i + i2) * i) % i3 != 0) {
            b = 82;
            c = 77;
        }
        if (((i + i2) * b) % i3 != c) {
            b = c();
            c = c();
        }
        function1.invoke(aVar);
        if (!aVar.h().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "failures", new c(aVar));
        }
        return jsonObjectBuilder.build();
    }

    @NotNull
    public final f b() {
        int iD = b + d();
        int i = b;
        int i2 = d;
        int i3 = (iD * i) % i2;
        int i4 = c;
        if (i3 != i4) {
            if (((e + i) * i) % i2 != i4) {
                b = c();
                c = 25;
            }
            b = 73;
            c = 31;
        }
        return this.a;
    }
}
