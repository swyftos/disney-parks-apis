package com.contentsquare.android.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class V4 {
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    @NotNull
    public static List a(@NotNull G2 g2, boolean z) {
        Intrinsics.checkNotNullParameter(g2, "node");
        List<G2> list = g2.c;
        if (list == null) {
            return CollectionsKt.listOf(new G2(g2));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<G2> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(a(it.next(), false));
        }
        boolean z2 = false;
        for (int i = 0; !z && i < arrayList.size() && !z2; i++) {
            G2 g3 = (G2) arrayList.get(i);
            JSONObject jSONObject = g2.f;
            JSONObject jSONObject2 = g3.f;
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
        G2 g4 = new G2(g2);
        g4.c = arrayList;
        return CollectionsKt.listOf(g4);
    }
}
