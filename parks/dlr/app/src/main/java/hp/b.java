package hp;

import com.disney.wdpro.friendsservices.utils.Constants;
import in0.g;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J]\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b2\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010!\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u001eJ\u0013\u0010\"\u001a\u00020\u0007*\u00020\u0007H\u0000¢\u0006\u0004\b\"\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#¨\u0006$"}, d2 = {"Lhp/b;", StringUtils.EMPTY, "Ljp/c;", "parkContextService", "<init>", "(Ljp/c;)V", "Ljava/util/HashMap;", StringUtils.EMPTY, "Lkotlin/collections/HashMap;", "values", StringUtils.EMPTY, "exceptionKeys", "g", "(Ljava/util/HashMap;Ljava/util/Set;)Ljava/util/HashMap;", StringUtils.EMPTY, "Lhp/a;", "modules", "c", "([Lhp/a;)Ljava/lang/String;", StringUtils.EMPTY, "index", "impressionModule", "a", "(ILhp/a;)Ljava/lang/String;", "Lin0/g;", "time", "b", "(Lin0/g;)Ljava/lang/String;", "oneSourceId", "h", "(Ljava/lang/String;)Ljava/lang/String;", "value", "e", "f", "d", "Ljp/c;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/wdpro/fnb/commons/analytics/dinecheckin/AnalyticsUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,81:1\n216#2,2:82\n11651#3:84\n11762#3,4:85\n*S KotlinDebug\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/wdpro/fnb/commons/analytics/dinecheckin/AnalyticsUtils\n*L\n21#1:82,2\n39#1:84\n39#1:85,4\n*E\n"})
public final class b {
    public static final int $stable = 8;

    @NotNull
    private final jp.c parkContextService;

    @Inject
    public b(@NotNull jp.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "parkContextService");
        this.parkContextService = cVar;
    }

    @NotNull
    public final String a(int index, @NotNull AnalyticsImpressionModule impressionModule) {
        Intrinsics.checkNotNullParameter(impressionModule, "impressionModule");
        return (index + 1) + ":" + f(impressionModule.getHeaderSection()) + ":" + f(impressionModule.getRestaurantName()) + ":All";
    }

    @NotNull
    public final String b(@NotNull g time) {
        Intrinsics.checkNotNullParameter(time, "time");
        String str = DateTimeFormatter.ofPattern("YYYY-MM-dd").format(in0.a.a(time).atZone(in0.a.b(this.parkContextService.timeZone())));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String c(@NotNull AnalyticsImpressionModule[] modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        ArrayList arrayList = new ArrayList(modules.length);
        int length = modules.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(a(i2, modules[i]));
            i++;
            i2++;
        }
        return CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final String d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("\\s").replace(str, StringUtils.EMPTY);
    }

    @NotNull
    public final String e(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new Regex("[^A-Za-z0-9 ]").replace(StringsKt.replace$default(value, "'", StringUtils.EMPTY, false, 4, (Object) null), StringUtils.SPACE);
    }

    @NotNull
    public final String f(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return d(e(value));
    }

    @NotNull
    public final HashMap<String, String> g(@NotNull HashMap<String, String> values, @NotNull Set<String> exceptionKeys) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(exceptionKeys, "exceptionKeys");
        HashMap<String, String> map = new HashMap<>();
        for (Map.Entry<String, String> entry : values.entrySet()) {
            if (exceptionKeys.contains(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            } else if (Intrinsics.areEqual(entry.getKey(), "onesourceid")) {
                map.put(entry.getKey(), h(entry.getValue()));
            } else {
                map.put(entry.getKey(), e(entry.getValue()));
            }
        }
        return map;
    }

    @NotNull
    public final String h(@NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(oneSourceId, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null));
        return str == null ? oneSourceId : str;
    }
}
