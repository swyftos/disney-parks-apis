package ak;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class p {
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    @NotNull
    public static List a(@NotNull q8 q8Var, boolean z) {
        Intrinsics.checkNotNullParameter(q8Var, "node");
        List<q8> list = q8Var.d;
        if (list == null) {
            return CollectionsKt.listOf(new q8(q8Var));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<q8> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(a(it.next(), false));
        }
        boolean z2 = false;
        for (int i = 0; !z && i < arrayList.size() && !z2; i++) {
            q8 q8Var2 = (q8) arrayList.get(i);
            JSONObject jSONObject = q8Var.g;
            JSONObject jSONObject2 = q8Var2.g;
            if (jSONObject != null && jSONObject2 != null) {
                int iOptInt = jSONObject.optInt("x");
                int iOptInt2 = jSONObject.optInt("y");
                int iOptInt3 = jSONObject.optInt("width");
                int iOptInt4 = jSONObject.optInt("height");
                int iOptInt5 = jSONObject2.optInt("x");
                int iOptInt6 = jSONObject2.optInt("y");
                int iOptInt7 = jSONObject2.optInt("width");
                int iOptInt8 = jSONObject2.optInt("height");
                if (iOptInt < iOptInt5 || iOptInt2 < iOptInt6 || iOptInt + iOptInt3 > iOptInt5 + iOptInt7 || iOptInt2 + iOptInt4 > iOptInt6 + iOptInt8) {
                    z2 = jSONObject == null ? false : false;
                } else {
                    z2 = true;
                }
            } else if ((jSONObject == null && (jSONObject.optInt("width") == 0 || jSONObject.optInt("height") == 0)) || (jSONObject != null && !jSONObject.optBoolean("visibility"))) {
                z2 = true;
            }
        }
        if (z2) {
            return arrayList;
        }
        q8 q8Var3 = new q8(q8Var);
        q8Var3.d = arrayList;
        return CollectionsKt.listOf(q8Var3);
    }
}
