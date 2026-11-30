package com.adobe.marketing.mobile.assurance.internal;

import android.content.SharedPreferences;
import com.adobe.marketing.mobile.MobileCore;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class r implements q {
    private x a;
    private SharedPreferences b = MobileCore.g().getSharedPreferences("com.adobe.assurance.preferences", 0);

    r() {
    }

    private void g() {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.remove("modifiedConfigKeys");
        editorEdit.apply();
    }

    private void h(Set<String> set) {
        if (this.b == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ConfigUpdate - Configuration modified for keys");
        Set<String> stringSet = this.b.getStringSet("modifiedConfigKeys", null);
        HashSet hashSet = stringSet == null ? new HashSet() : new HashSet(stringSet);
        hashSet.addAll(set);
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putStringSet("modifiedConfigKeys", hashSet);
        editorEdit.apply();
        for (String str : set) {
            sb2.append("\n ");
            sb2.append(str);
        }
        x xVar = this.a;
        if (xVar != null) {
            xVar.o(j.HIGH, sb2.toString());
        }
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void a() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void b() {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences == null) {
            return;
        }
        Set<String> stringSet = sharedPreferences.getStringSet("modifiedConfigKeys", null);
        if (stringSet != null) {
            HashMap map = new HashMap();
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                map.put(it.next(), null);
            }
            MobileCore.s(map);
        }
        g();
        this.a = null;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public String c() {
        return "configUpdate";
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void d(x xVar) {
        this.a = xVar;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public String e() {
        return "com.adobe.griffon.mobile";
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void f(int i) {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void onEventReceived(k kVar) {
        HashMap<String, Object> mapA = kVar.a();
        if (e0.h(mapA)) {
            ld.t.f("Assurance", "AssurancePluginConfigSwitcher", "ConfigUpdate Control event details is empty, Ignoring to update config.", new Object[0]);
            return;
        }
        ld.t.a("Assurance", "AssurancePluginConfigSwitcher", "Updating the configuration.", new Object[0]);
        MobileCore.s(mapA);
        h(mapA.keySet());
    }
}
