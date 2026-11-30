package dd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kd.b0;
import kd.l;
import kd.m;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ldd/k;", "Ldd/e;", "Ldd/g;", "definition", "<init>", "(Ldd/g;)V", "", "key", "matcher", "", "value", "Lkd/e;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lkd/e;", "a", "()Lkd/e;", "b", "Ldd/g;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMatcherCondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MatcherCondition.kt\ncom/adobe/marketing/mobile/launch/rulesengine/json/MatcherCondition\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n1549#2:131\n1620#2,3:132\n*S KotlinDebug\n*F\n+ 1 MatcherCondition.kt\ncom/adobe/marketing/mobile/launch/rulesengine/json/MatcherCondition\n*L\n66#1:131\n66#1:132,3\n*E\n"})
public final class k extends e {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Map<String, String> d = MapsKt.mapOf(new Pair[]{TuplesKt.to("eq", "equals"), TuplesKt.to("ne", "notEquals"), TuplesKt.to("gt", "greaterThan"), TuplesKt.to("ge", "greaterEqual"), TuplesKt.to("lt", "lessThan"), TuplesKt.to("le", "lessEqual"), TuplesKt.to("co", "contains"), TuplesKt.to("nc", "notContains"), TuplesKt.to("sw", "startsWith"), TuplesKt.to("ew", "endsWith"), TuplesKt.to("ex", "exists"), TuplesKt.to("nx", "notExist")});

    @NotNull
    private static final Set<String> e = SetsKt.setOf(new String[]{"ne", "nc"});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final JSONDefinition definition;

    /* JADX INFO: renamed from: dd.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Ldd/k$a;", "", "<init>", "()V", "", "", "MATCHER_MAPPING", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "LOG_TAG", "Ljava/lang/String;", "", "NEGATIVE_MATCHERS", "Ljava/util/Set;", "OPERATION_NAME_AND", "OPERATION_NAME_OR", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, String> a() {
            return k.d;
        }

        private Companion() {
        }
    }

    public k(@NotNull JSONDefinition jSONDefinition) {
        Intrinsics.checkNotNullParameter(jSONDefinition, "definition");
        this.definition = jSONDefinition;
    }

    private final kd.e c(String key, String matcher, Object value) {
        Pair pair;
        String str = d.get(matcher);
        if (str == null) {
            t.b("LaunchRulesEngine", "MatcherCondition", "Failed to build Evaluable from [type:matcher] json, [definition.matcher = " + matcher + "] is not supported.", new Object[0]);
            return null;
        }
        if (value == null) {
            return new b0(new m("{{" + key + "}}", Object.class), str);
        }
        if (value instanceof String) {
            pair = new Pair(String.class, "{{string(" + key + ")}}");
        } else if (value instanceof Integer) {
            pair = new Pair(Number.class, "{{int(" + key + ")}}");
        } else if (value instanceof Double) {
            pair = new Pair(Number.class, "{{double(" + key + ")}}");
        } else if (value instanceof Boolean) {
            pair = new Pair(Boolean.class, "{{bool(" + key + ")}}");
        } else if (value instanceof Float) {
            pair = new Pair(Number.class, "{{double(" + key + ")}}");
        } else {
            pair = new Pair(Object.class, "{{" + key + "}}");
        }
        Class cls = (Class) pair.component1();
        String str2 = (String) pair.component2();
        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<*>");
        return new kd.a(new m(str2, cls), str, new l(value));
    }

    @Override // dd.e
    public /* synthetic */ kd.e a() {
        if (this.definition.getMatcher() == null || this.definition.getKey() == null) {
            t.b("LaunchRulesEngine", "MatcherCondition", "[key] or [matcher] is not String, failed to build Evaluable from definition JSON: \n " + this.definition, new Object[0]);
            return null;
        }
        List<Object> listJ = this.definition.j();
        if (listJ == null) {
            listJ = CollectionsKt.emptyList();
        }
        int size = listJ.size();
        if (size == 0) {
            return c(this.definition.getKey(), this.definition.getMatcher(), null);
        }
        if (size == 1) {
            return c(this.definition.getKey(), this.definition.getMatcher(), listJ.get(0));
        }
        if (2 > size || size > Integer.MAX_VALUE) {
            return null;
        }
        List<Object> list = listJ;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c(this.definition.getKey(), this.definition.getMatcher(), it.next()));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new kd.h(arrayList, e.contains(this.definition.getMatcher()) ? "and" : "or");
    }
}
