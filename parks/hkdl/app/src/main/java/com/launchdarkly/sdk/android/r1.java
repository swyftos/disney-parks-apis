package com.launchdarkly.sdk.android;

import android.app.Application;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class r1 implements jf0.k {
    private final Application a;
    private final ff0.c b;

    public r1(Application application, ff0.c cVar) {
        this.a = application;
        this.b = cVar;
    }

    private SharedPreferences e(String str) {
        return this.a.getSharedPreferences(str, 0);
    }

    @Override // jf0.k
    public void a(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = e(str).edit();
        if (str3 == null) {
            editorEdit.remove(str2);
        } else {
            editorEdit.putString(str2, str3);
        }
        editorEdit.apply();
    }

    @Override // jf0.k
    public void b(String str, boolean z) {
        e(str).edit().clear().apply();
        if (z) {
            new File(this.a.getFilesDir().getParent() + "/shared_prefs/" + str + ".xml").delete();
        }
    }

    @Override // jf0.k
    public Collection<String> c() {
        File[] fileArrListFiles = new File(this.a.getFilesDir().getParent() + "/shared_prefs/").listFiles();
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.getName().endsWith(".xml")) {
                    arrayList.add(file.getName().substring(0, file.getName().length() - 4));
                }
            }
        }
        return arrayList;
    }

    @Override // jf0.k
    public void d(String str, Map<String, String> map) {
        SharedPreferences.Editor editorEdit = e(str).edit();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            editorEdit.putString(entry.getKey(), entry.getValue());
        }
        editorEdit.apply();
    }

    @Override // jf0.k
    public String getValue(String str, String str2) {
        SharedPreferences sharedPreferencesE = e(str);
        try {
            return sharedPreferencesE.getString(str2, null);
        } catch (ClassCastException unused) {
            try {
                return String.valueOf(Long.valueOf(sharedPreferencesE.getLong(str2, 0L)));
            } catch (ClassCastException unused2) {
                return null;
            }
        }
    }
}
