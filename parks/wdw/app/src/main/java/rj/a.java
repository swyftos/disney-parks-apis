package rj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u001a9\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\t\u001a\u0004\u0018\u00010\b*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0001*\u00020\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "standardHeadersMap", "c", "(Ljava/util/Map;[Ljava/lang/String;)Ljava/util/Map;", ResidentOffersDataFactory.EMPTY_STRING, "validCustomHeaders", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Ljava/util/Map;Ljava/util/List;)[B", "d", "([B)[B", "a", "(Ljava/lang/String;)Ljava/lang/String;", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/contentsquare/android/error/analysis/util/ExtensionsKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n515#2:63\n500#2,6:64\n515#2:71\n500#2,2:72\n502#2,4:77\n1#3:70\n1747#4,3:74\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/contentsquare/android/error/analysis/util/ExtensionsKt\n*L\n22#1:63\n22#1:64,6\n30#1:71\n30#1:72,2\n30#1:77,4\n31#1:74,3\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: rj.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/text/MatchResult;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lkotlin/text/MatchResult;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0})
    public static final class C0299a extends Lambda implements Function1<MatchResult, CharSequence> {
        public static final C0299a l = new C0299a();

        public C0299a() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(MatchResult matchResult) {
            Intrinsics.checkNotNullParameter(matchResult, "it");
            return "CS_ANONYMIZED_EMAIL";
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "header", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/contentsquare/android/error/analysis/util/ExtensionsKt$filterStandardHeaders$isStandardHeader$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,62:1\n12744#2,2:63\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/contentsquare/android/error/analysis/util/ExtensionsKt$filterStandardHeaders$isStandardHeader$1\n*L\n17#1:63,2\n*E\n"})
    public static final class b extends Lambda implements Function1<String, Boolean> {
        final /* synthetic */ String[] l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String[] strArr) {
            super(1);
            this.l = strArr;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "header");
            boolean z = false;
            for (String str2 : this.l) {
                if (StringsKt.equals(str2, str, true)) {
                    z = true;
                    break;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    @NotNull
    public static final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ij.a aVar = ij.a.a;
        return aVar.b().containsMatchIn(str) ? aVar.a().replace(str, C0299a.l) : str;
    }

    @Nullable
    public static final byte[] b(Map<String, String> map, List<String> list) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (list != null && !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.equals((String) it.next(), entry.getKey(), true)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                        break;
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        String string = JSONObjectInstrumentation.toString(new JSONObject(linkedHashMap));
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(headerFiltered).toString()");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Nullable
    public static final Map<String, String> c(Map<String, String> map, String[] strArr) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(strArr, "standardHeadersMap");
        b bVar = new b(strArr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (((Boolean) bVar.invoke(entry.getKey())).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> map2 = MapsKt.toMap(linkedHashMap);
        if (map2.isEmpty()) {
            return null;
        }
        return map2;
    }

    @NotNull
    public static final byte[] d(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length < 1048576 ? bArr.length : 1048576);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        return bArrCopyOf;
    }
}
