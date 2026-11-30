package xc;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.VisitorID;
import com.adobe.marketing.mobile.internal.util.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000bJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ!\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001b¨\u0006\u001d"}, d2 = {"Lxc/j;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "Lxc/j$a;", "g", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/util/List;", "b", "c", "f", "", "d", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/lang/String;", "name", "Lcom/adobe/marketing/mobile/SharedStateResult;", "e", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)Lcom/adobe/marketing/mobile/SharedStateResult;", "sharedState", "", "h", "(Lcom/adobe/marketing/mobile/SharedStateResult;)Z", "a", "Ljava/util/List;", "REQUIRED_READY_EXTENSIONS", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMobileIdentitiesProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileIdentitiesProvider.kt\ncom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,429:1\n1549#2:430\n1620#2,3:431\n1855#2,2:434\n*S KotlinDebug\n*F\n+ 1 MobileIdentitiesProvider.kt\ncom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider\n*L\n117#1:430\n117#1:431,3\n187#1:434,2\n*E\n"})
public final class j {

    @NotNull
    public static final j a = new j();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final List<String> REQUIRED_READY_EXTENSIONS = CollectionsKt.listOf(new String[]{"com.adobe.module.analytics", "com.adobe.module.audience", "com.adobe.module.configuration", "com.adobe.module.target", "com.adobe.module.identity"});

    /* JADX INFO: renamed from: xc.j$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Lxc/j$a;", "", "", "namespace", "value", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final /* data */ class ID {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String namespace;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final String value;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final String type;

        public ID(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "namespace");
            Intrinsics.checkNotNullParameter(str2, "value");
            Intrinsics.checkNotNullParameter(str3, "type");
            this.namespace = str;
            this.value = str2;
            this.type = str3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getNamespace() {
            return this.namespace;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ID)) {
                return false;
            }
            ID id2 = (ID) other;
            return Intrinsics.areEqual(this.namespace, id2.namespace) && Intrinsics.areEqual(this.value, id2.value) && Intrinsics.areEqual(this.type, id2.type);
        }

        public int hashCode() {
            return (((this.namespace.hashCode() * 31) + this.value.hashCode()) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "ID(namespace=" + this.namespace + ", value=" + this.value + ", type=" + this.type + ')';
        }
    }

    private j() {
    }

    private final List<ID> b(Event event, ExtensionApi extensionApi) {
        SharedStateResult sharedStateResultE = e("com.adobe.module.analytics", event, extensionApi);
        ArrayList arrayList = new ArrayList();
        if (h(sharedStateResultE)) {
            String strQ = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "aid", null);
            if (strQ != null && strQ.length() > 0) {
                arrayList.add(new ID("AVID", strQ, "integrationCode"));
            }
            String strQ2 = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "vid", null);
            if (strQ2 != null && strQ2.length() > 0) {
                arrayList.add(new ID("vid", strQ2, "analytics"));
            }
        }
        return arrayList;
    }

    private final List<ID> c(Event event, ExtensionApi extensionApi) {
        SharedStateResult sharedStateResultE = e("com.adobe.module.audience", event, extensionApi);
        ArrayList arrayList = new ArrayList();
        if (h(sharedStateResultE)) {
            String strQ = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "dpuuid", null);
            if (strQ != null && strQ.length() > 0) {
                String strQ2 = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "dpid", "");
                Intrinsics.checkNotNullExpressionValue(strQ2, "dpid");
                arrayList.add(new ID(strQ2, strQ, "namespaceId"));
            }
            String strQ3 = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "uuid", null);
            if (strQ3 != null && strQ3.length() > 0) {
                arrayList.add(new ID("0", strQ3, "namespaceId"));
            }
        }
        return arrayList;
    }

    private final String d(Event event, ExtensionApi extensionApi) {
        SharedStateResult sharedStateResultE = e("com.adobe.module.configuration", event, extensionApi);
        if (h(sharedStateResultE)) {
            String strQ = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "experienceCloud.org", null);
            if (strQ != null && strQ.length() > 0) {
                return strQ;
            }
        }
        return null;
    }

    private final SharedStateResult e(String name, Event event, ExtensionApi extensionApi) {
        return extensionApi.g(name, event, false, SharedStateResolution.ANY);
    }

    private final List<ID> f(Event event, ExtensionApi extensionApi) {
        ArrayList arrayList = new ArrayList();
        SharedStateResult sharedStateResultE = e("com.adobe.module.target", event, extensionApi);
        if (h(sharedStateResultE)) {
            String strQ = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "tntid", null);
            if (strQ != null && strQ.length() > 0) {
                arrayList.add(new ID("tntid", strQ, "target"));
            }
            String strQ2 = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "thirdpartyid", null);
            if (strQ2 != null && strQ2.length() > 0) {
                arrayList.add(new ID("3rdpartyid", strQ2, "target"));
            }
        }
        return arrayList;
    }

    private final List<ID> g(Event event, ExtensionApi extensionApi) {
        ArrayList arrayList = new ArrayList();
        SharedStateResult sharedStateResultE = e("com.adobe.module.identity", event, extensionApi);
        String strQ = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "mid", null);
        if (strQ != null) {
            arrayList.add(new ID("4", strQ, "namespaceId"));
        }
        List listT = ae.b.t(Map.class, sharedStateResultE != null ? sharedStateResultE.b() : null, "visitoridslist", CollectionsKt.emptyList());
        if (listT != null) {
            List<VisitorID> listA = r.a(listT);
            Intrinsics.checkNotNullExpressionValue(listA, "convertToVisitorIds(customVisitorIDs)");
            for (VisitorID visitorID : listA) {
                String strB = visitorID.b();
                if (strB != null && strB.length() != 0) {
                    String strD = visitorID.d();
                    Intrinsics.checkNotNullExpressionValue(strD, "visitorID.idType");
                    String strB2 = visitorID.b();
                    Intrinsics.checkNotNullExpressionValue(strB2, "visitorID.id");
                    arrayList.add(new ID(strD, strB2, "integrationCode"));
                }
            }
        }
        String strQ2 = ae.b.q(sharedStateResultE != null ? sharedStateResultE.b() : null, "pushidentifier", null);
        if (strQ2 != null && strQ2.length() > 0) {
            arrayList.add(new ID("20919", strQ2, "integrationCode"));
        }
        return arrayList;
    }

    private final boolean h(SharedStateResult sharedState) {
        return (sharedState != null ? sharedState.a() : null) == SharedStateStatus.SET;
    }

    @NotNull
    public final String a(@NotNull Event event, @NotNull ExtensionApi extensionApi) {
        String string;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        ArrayList<ID> arrayList = new ArrayList();
        arrayList.addAll(b(event, extensionApi));
        arrayList.addAll(c(event, extensionApi));
        arrayList.addAll(g(event, extensionApi));
        arrayList.addAll(f(event, extensionApi));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (ID id2 : arrayList) {
            arrayList2.add(MapsKt.mapOf(new Pair[]{TuplesKt.to("namespace", id2.getNamespace()), TuplesKt.to("value", id2.getValue()), TuplesKt.to("type", id2.getType())}));
        }
        ArrayList arrayList3 = new ArrayList();
        String strD = d(event, extensionApi);
        if (strD != null) {
            arrayList3.add(MapsKt.mapOf(new Pair[]{TuplesKt.to("namespace", "imsOrgID"), TuplesKt.to("value", strD)}));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!arrayList3.isEmpty()) {
            linkedHashMap.put("companyContexts", arrayList3);
        }
        if (!arrayList2.isEmpty()) {
            linkedHashMap.put("users", CollectionsKt.listOf(MapsKt.mapOf(TuplesKt.to("userIDs", arrayList2))));
        }
        try {
            string = JSONObjectInstrumentation.toString(new JSONObject(linkedHashMap));
        } catch (JSONException unused) {
            string = JSONObjectInstrumentation.toString(new JSONObject());
        }
        Intrinsics.checkNotNullExpressionValue(string, "try {\n            JSONOb…ct().toString()\n        }");
        return string;
    }
}
