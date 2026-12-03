package com.braze.triggers.conditions.logical;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b implements com.braze.triggers.conditions.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15420b = BrazeLogger.getBrazeLogTag((Class<?>) b.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15421a;

    public b(ArrayList arrayList) {
        this.f15421a = arrayList;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONArray getJsonKey() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = this.f15421a.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.braze.triggers.conditions.c) it.next()).getJsonKey());
            }
        } catch (Exception e5) {
            BrazeLogger.e(f15420b, "Caught exception creating Json.", e5);
        }
        return jSONArray;
    }
}
