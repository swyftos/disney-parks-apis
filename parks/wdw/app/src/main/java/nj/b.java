package nj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aE\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0011\u001a\u00020\u00012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001aG\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010!\u001a\u00020 *\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lwi/b;", "Lmj/a;", "rules", "Ljj/b;", "symmetricCryptor", "Lmj/d;", "telemetrySender", "d", "(Lwi/b;Lmj/a;Ljj/b;Lmj/d;)Lwi/b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "headers", "Lmj/e;", "type", "Lnj/d;", "c", "(Lmj/a;Ljava/util/Map;Lmj/e;Ljj/b;Lmj/d;)Lnj/d;", "aggregatedRules", "requestHeaders", "e", "(Lmj/a;Ljava/util/Map;)Ljava/util/Map;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CustomHeader;", "headerRules", ResidentOffersDataFactory.EMPTY_STRING, "anonymize", "g", "(Ljava/util/List;Ljava/util/Map;Z)Ljava/util/Map;", "data", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Ljj/b;Ljava/util/Map;)[B", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Ljava/util/Map;)J", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHeaderCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderCollector.kt\ncom/contentsquare/android/error/analysis/apierror/v2/collectors/HeaderCollectorKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1855#2:202\n1856#2:204\n1789#2,3:205\n1#3:203\n*S KotlinDebug\n*F\n+ 1 HeaderCollector.kt\ncom/contentsquare/android/error/analysis/apierror/v2/collectors/HeaderCollectorKt\n*L\n165#1:202\n165#1:204\n197#1:205,3\n*E\n"})
public final class b {
    private static final d c(mj.a aVar, Map<String, String> map, mj.e eVar, jj.b bVar, mj.d dVar) {
        f fVar = new f(bVar, g(aVar.c(false, eVar), map, true), g(aVar.c(true, eVar), map, false), e(aVar, map), eVar);
        fVar.a(dVar);
        return fVar.b();
    }

    @NotNull
    public static final wi.b d(wi.b bVar, mj.a aVar, jj.b bVar2, mj.d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "rules");
        Intrinsics.checkNotNullParameter(bVar2, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(dVar, "telemetrySender");
        d dVarC = c(aVar, bVar.s(), mj.e.REQUEST, bVar2, dVar);
        d dVarC2 = c(aVar, bVar.x(), mj.e.RESPONSE, bVar2, dVar);
        byte[] encryptedHeaders = dVarC.getEncryptedHeaders();
        Map<String, String> mapB = dVarC.b();
        return wi.b.b(bVar, 0L, null, null, 0, 0L, 0L, null, null, null, null, dVarC.c(), dVarC2.c(), encryptedHeaders, dVarC2.getEncryptedHeaders(), null, null, null, null, null, null, null, null, null, null, null, null, mapB, dVarC2.b(), 67093503, null);
    }

    private static final Map<String, String> e(mj.a aVar, Map<String, String> map) {
        Map<String, String> mapC;
        if (!aVar.getShouldCollectStandardHeaders()) {
            return MapsKt.emptyMap();
        }
        Map<String, String> mapA = (map == null || (mapC = rj.a.c(map, ij.a.a.c())) == null) ? null : rj.e.a(mapC);
        return mapA == null ? MapsKt.emptyMap() : mapA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] f(jj.b bVar, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        String string = JSONObjectInstrumentation.toString(new JSONObject(map));
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(data).toString()");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return jj.b.c(bVar, bytes, false, null, null, null, 28, null);
    }

    private static final Map<String, String> g(List<JsonConfig.ApiErrorsV2.CustomHeader> list, Map<String, String> map, boolean z) {
        Set<Map.Entry<String, String>> setEntrySet;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (JsonConfig.ApiErrorsV2.CustomHeader customHeader : list) {
            Map.Entry entry = null;
            Object obj = null;
            entry = null;
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                for (Object obj2 : setEntrySet) {
                    String str = (String) ((Map.Entry) obj2).getKey();
                    Locale locale = Locale.ROOT;
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase2 = customHeader.getHeaderName().toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                        obj = obj2;
                        break;
                    }
                }
                entry = (Map.Entry) obj;
            }
            if (entry != null) {
                String str2 = (String) entry.getKey();
                String strA = (String) entry.getValue();
                if (z) {
                    strA = rj.a.a(strA);
                }
                linkedHashMap.put(str2, strA);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(Map<String, String> map) {
        Set<String> setKeySet;
        long jA = 0;
        if (map != null && (setKeySet = map.keySet()) != null) {
            for (String str : setKeySet) {
                long jA2 = jA + ((long) rj.d.a(str));
                String str2 = map.get(str);
                jA = jA2 + ((long) (str2 != null ? rj.d.a(str2) : 0));
            }
        }
        return jA;
    }
}
