package dd;

import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.ExtensionApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kd.l;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ldd/d;", "Ldd/e;", "Ldd/g;", "definition", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Ldd/g;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lkd/e;", "a", "()Lkd/e;", "b", "Ldd/g;", "c", "Lcom/adobe/marketing/mobile/ExtensionApi;", "d", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoricalCondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoricalCondition.kt\ncom/adobe/marketing/mobile/launch/rulesengine/json/HistoricalCondition\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1549#2:99\n1620#2,3:100\n*S KotlinDebug\n*F\n+ 1 HistoricalCondition.kt\ncom/adobe/marketing/mobile/launch/rulesengine/json/HistoricalCondition\n*L\n52#1:99\n52#1:100,3\n*E\n"})
public final class d extends e {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final JSONDefinition definition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ExtensionApi extensionApi;

    public d(@NotNull JSONDefinition gVar, @NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(gVar, "definition");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.definition = gVar;
        this.extensionApi = extensionApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer d(d dVar, Object[] objArr) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        int iC = 0;
        try {
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.adobe.marketing.mobile.EventHistoryRequest>");
            iC = bd.a.c((List) obj, dVar.extensionApi);
        } catch (Exception unused) {
        }
        return Integer.valueOf(iC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer e(d dVar, Object[] objArr) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        int iB = 0;
        try {
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.adobe.marketing.mobile.EventHistoryRequest>");
            Object obj2 = objArr[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            iB = bd.a.b((List) obj, (String) obj2, dVar.extensionApi);
        } catch (Exception unused) {
        }
        return Integer.valueOf(iB);
    }

    @Override // dd.e
    @Nullable
    public kd.e a() {
        Object objI = this.definition.getValue();
        String str = k.INSTANCE.a().get(this.definition.getMatcher());
        if (this.definition.b() == null || str == null || !(objI instanceof Integer)) {
            t.b("LaunchRulesEngine", "HistoricalCondition", "Failed to build Evaluable from definition JSON: \n " + this.definition, new Object[0]);
            return null;
        }
        Long lC = this.definition.getFrom();
        long jLongValue = lC != null ? lC.longValue() : 0L;
        Long lH = this.definition.getTo();
        long jLongValue2 = lH != null ? lH.longValue() : 0L;
        String strG = this.definition.getSearchType();
        if (strG == null) {
            strG = "any";
        }
        List<Map<String, Object>> listB = this.definition.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new EventHistoryRequest((Map) it.next(), jLongValue, jLongValue2));
        }
        return Intrinsics.areEqual(strG, "mostRecent") ? new kd.a(new kd.k(new kd.g() { // from class: dd.b
            @Override // kd.g
            public final Object a(Object[] objArr) {
                return d.d(this.a, objArr);
            }
        }, arrayList), str, new l(objI)) : new kd.a(new kd.k(new kd.g() { // from class: dd.c
            @Override // kd.g
            public final Object a(Object[] objArr) {
                return d.e(this.a, objArr);
            }
        }, arrayList, strG), str, new l(objI));
    }
}
