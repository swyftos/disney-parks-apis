package dd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ldd/a;", "Ldd/e;", "Ldd/g;", "definition", "<init>", "(Ldd/g;)V", "Lkd/e;", "a", "()Lkd/e;", "b", "Ldd/g;", "c", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nGroupCondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupCondition.kt\ncom/adobe/marketing/mobile/launch/rulesengine/json/GroupCondition\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1549#2:49\n1620#2,3:50\n*S KotlinDebug\n*F\n+ 1 GroupCondition.kt\ncom/adobe/marketing/mobile/launch/rulesengine/json/GroupCondition\n*L\n44#1:49\n44#1:50,3\n*E\n"})
public final class a extends e {

    @NotNull
    private static final List<String> d = CollectionsKt.listOf(new String[]{"or", "and"});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final JSONDefinition definition;

    public a(@NotNull JSONDefinition gVar) {
        Intrinsics.checkNotNullParameter(gVar, "definition");
        this.definition = gVar;
    }

    @Override // dd.e
    public /* synthetic */ kd.e a() {
        if (this.definition.getLogic() == null || this.definition.a() == null || this.definition.a().isEmpty()) {
            return null;
        }
        String strE = this.definition.getLogic();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = strE.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!d.contains(lowerCase)) {
            t.b("LaunchRulesEngine", "GroupCondition", "Unsupported logical operator: " + lowerCase, new Object[0]);
            return null;
        }
        List<e> listA = this.definition.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(((e) it.next()).a());
        }
        return new kd.h(arrayList, lowerCase);
    }
}
