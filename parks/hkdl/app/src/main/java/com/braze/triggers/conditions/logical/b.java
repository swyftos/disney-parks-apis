package com.braze.triggers.conditions.logical;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class b implements com.braze.triggers.conditions.c {
    public static final String b = BrazeLogger.getBrazeLogTag((Class<?>) b.class);
    public final ArrayList a;

    public b(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONArray getValue() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.braze.triggers.conditions.c) it.next()).getValue());
            }
            return jSONArray;
        } catch (Exception e) {
            BrazeLogger.e(b, "Caught exception creating Json.", e);
            return jSONArray;
        }
    }
}
