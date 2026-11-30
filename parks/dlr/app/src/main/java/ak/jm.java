package ak;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nScreenCaptureConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenCaptureConverter.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ScreenCaptureConverter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n1855#2,2:45\n1855#2,2:47\n*S KotlinDebug\n*F\n+ 1 ScreenCaptureConverter.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ScreenCaptureConverter\n*L\n28#1:45,2\n42#1:47,2\n*E\n"})
public final class jm {

    @NotNull
    public final fj.e a;

    @NotNull
    public final List<String> b;

    public jm(@NotNull fj.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = eVar;
        this.b = CollectionsKt.listOf(new String[]{"x", "y", "width", "height"});
    }

    public final void a(q8 q8Var) throws JSONException {
        JSONObject jSONObject = q8Var.g;
        for (String str : this.b) {
            if (jSONObject.has(str)) {
                jSONObject.put(str, this.a.t(jSONObject.getInt(str)));
            }
        }
        List<q8> list = q8Var.d;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                a((q8) it.next());
            }
        }
    }
}
