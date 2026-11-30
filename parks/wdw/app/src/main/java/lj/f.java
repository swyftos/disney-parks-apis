package lj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import gj.g;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013¨\u0006\u0015"}, d2 = {"Llj/f;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "pattern", "url", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Ljava/lang/String;)Ljava/util/List;", "param", "a", "(Ljava/lang/String;)Ljava/lang/String;", "patterns", "c", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "TEMPLATE_MATCHER", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUrlMasker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UrlMasker.kt\ncom/contentsquare/android/error/analysis/apierror/v1/processors/UrlMasker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1054#2:73\n1855#2,2:74\n1864#2,3:76\n1549#2:79\n1620#2,3:80\n*S KotlinDebug\n*F\n+ 1 UrlMasker.kt\ncom/contentsquare/android/error/analysis/apierror/v1/processors/UrlMasker\n*L\n16#1:73\n16#1:74,2\n45#1:76,3\n64#1:79\n64#1:80,3\n*E\n"})
public final class f {

    @NotNull
    public static final f a = new f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Regex TEMPLATE_MATCHER = new Regex("/:\\w*");

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/text/MatchResult;", "match", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lkotlin/text/MatchResult;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<MatchResult, String> {
        public static final a l = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(MatchResult matchResult) {
            Intrinsics.checkNotNullParameter(matchResult, "match");
            return matchResult.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 UrlMasker.kt\ncom/contentsquare/android/error/analysis/apierror/v1/processors/UrlMasker\n*L\n1#1,328:1\n16#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((String) t2).length()), Integer.valueOf(((String) t).length()));
        }
    }

    private f() {
    }

    private final String a(String param) {
        StringBuilder sb = new StringBuilder("CS_ANONYMIZED_");
        String strDrop = StringsKt.drop(param, 2);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = strDrop.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
        sb.append(upperCase);
        return sb.toString();
    }

    private final List<String> b(String pattern) {
        List list = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(TEMPLATE_MATCHER, pattern, 0, 2, (Object) null), a.l));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a.a((String) it.next()));
        }
        return g.l(arrayList);
    }

    private final String d(String pattern, String url) {
        List<String> listB = b(pattern);
        Regex regex = new Regex(TEMPLATE_MATCHER.replace(pattern, "/([^/?]+)"));
        int i = 0;
        MatchResult matchResultFind$default = Regex.find$default(regex, url, 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            return null;
        }
        for (Object obj : g.l(CollectionsKt.drop(matchResultFind$default.getGroups(), 1))) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MatchGroup matchGroup = (MatchGroup) obj;
            String str = (String) CollectionsKt.getOrNull(listB, i);
            if (str != null && matchGroup != null) {
                url = StringsKt.replaceRange(url, matchGroup.getRange().getFirst(), matchGroup.getRange().getLast() + 1, str).toString();
            }
            i = i2;
        }
        return url;
    }

    @NotNull
    public final String c(String url, List<String> patterns) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(patterns, "patterns");
        Iterator it = CollectionsKt.sortedWith(patterns, new b()).iterator();
        while (it.hasNext()) {
            String strD = a.d((String) it.next(), url);
            if (strD != null) {
                return strD;
            }
        }
        return url;
    }
}
