package rj;

import android.net.Uri;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import lj.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a!\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0007*\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "d", "(Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "patterns", "c", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/util/Map;)Ljava/util/Map;", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Ljava/lang/String;)[B", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nUrlExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UrlExtensions.kt\ncom/contentsquare/android/error/analysis/util/UrlExtensionsKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n442#2:62\n392#2:63\n483#2,7:77\n1238#3,4:64\n766#3:68\n857#3,2:69\n1271#3,2:71\n1285#3,4:73\n*S KotlinDebug\n*F\n+ 1 UrlExtensions.kt\ncom/contentsquare/android/error/analysis/util/UrlExtensionsKt\n*L\n31#1:62\n31#1:63\n46#1:77,7\n31#1:64,4\n44#1:68\n44#1:69,2\n45#1:71,2\n45#1:73,4\n*E\n"})
public final class e {
    @NotNull
    public static final Map<String, String> a(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), a.a((String) entry.getValue()));
        }
        return linkedHashMap;
    }

    @Nullable
    public static final byte[] b(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
            ArrayList arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                String str2 = (String) obj;
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Object obj2 : arrayList) {
                linkedHashMap.put(obj2, uri.getQueryParameter((String) obj2));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str3 = (String) entry.getValue();
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap2.isEmpty()) {
                return null;
            }
            String string = JSONObjectInstrumentation.toString(new JSONObject(linkedHashMap2));
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject(queryParameters).toString()");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        } catch (Throwable th2) {
            new cj.c("NetworkEventMetric").g(th2, "Exception received while parsing query parameters");
            return null;
        }
    }

    @NotNull
    public static final String c(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(list, "patterns");
        return f.a.c(str, list);
    }

    @NotNull
    public static final String d(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            URI uri = new URI(str);
            String string = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n        val uri = URI(…       ).toString()\n    }");
            return string;
        } catch (Throwable th2) {
            new cj.c(null, 1, null).g(th2, "Exception received while parsing url");
            return str;
        }
    }
}
