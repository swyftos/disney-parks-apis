package yj;

import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nViewNodePathDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewNodePathDescriptor.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/viewhierarchy/ViewNodePathDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
public final class o0 {
    public static void a(si.e eVar, ArrayList arrayList) {
        si.e parent = eVar.getParent();
        if (parent != null) {
            a(parent, arrayList);
        }
        int childOrder = eVar.getChildOrder();
        arrayList.add(eVar.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String() + ":eq(" + childOrder + ')');
    }
}
