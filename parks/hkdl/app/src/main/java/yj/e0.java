package yj;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nViewNodeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewNodeConverter.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/compose/ViewNodeConverter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1549#2:74\n1620#2,3:75\n*S KotlinDebug\n*F\n+ 1 ViewNodeConverter.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/compose/ViewNodeConverter\n*L\n25#1:74\n25#1:75,3\n*E\n"})
public final class e0 {
    public static q8 a(si.e eVar, String str) {
        JSONObject jSONObject;
        String str2 = str + '>' + eVar.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String() + ":eq(" + eVar.getChildOrder() + ')';
        String str3 = eVar.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String();
        int childOrder = eVar.getChildOrder();
        Intrinsics.checkNotNullParameter(str3, "className");
        Intrinsics.checkNotNullParameter(str2, "fullPath");
        aj.c cVar = new aj.c("JsonMetadataView");
        Rect bounds = eVar.getBounds();
        e8 e8Var = new e8(bounds.width(), bounds.height(), bounds.left, bounds.top, eVar.getPosZ(), eVar.getBitmap(), eVar.getBackground(), eVar.getIsVisible(), eVar.getViewAlpha(), 512);
        if (eVar.getIsEmptyOverlay()) {
            e8Var.j = Boolean.FALSE;
        }
        qi.a scrollWatcher = eVar.getScrollWatcher();
        String str4 = (scrollWatcher == null || !scrollWatcher.getIsMain()) ? null : "0";
        q8 q8Var = new q8();
        String id = eVar.getId();
        Intrinsics.checkNotNullParameter(id, "<set-?>");
        q8Var.a = id;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("class_name", str3);
            jSONObject.put("fullpath", str2);
            jSONObject.put("child_order", childOrder);
        } catch (JSONException e) {
            wd.a(cVar, "Failed to build metadata object", e);
            jSONObject = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        q8Var.c = jSONObject;
        JSONObject jSONObjectA = e8Var.a();
        Intrinsics.checkNotNullParameter(jSONObjectA, "<set-?>");
        q8Var.g = jSONObjectA;
        q8.a aVar = q8.a.COMPOSE_NODE;
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        q8Var.i = aVar;
        q8Var.b = str4;
        Pair pair = new Pair(q8Var, str2);
        q8 q8Var2 = (q8) pair.component1();
        String str5 = (String) pair.component2();
        List<si.e> listG = eVar.g();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listG, 10));
        Iterator<T> it = listG.iterator();
        while (it.hasNext()) {
            arrayList.add(a((si.e) it.next(), str5));
        }
        q8Var2.d = arrayList;
        return q8Var2;
    }
}
