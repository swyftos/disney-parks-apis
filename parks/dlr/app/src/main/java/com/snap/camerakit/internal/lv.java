package com.snap.camerakit.internal;

import android.content.SharedPreferences;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lv implements zh0 {
    public final SharedPreferences a;
    public final ua0 b;

    public lv(SharedPreferences sharedPreferences, a5 a5Var) {
        this.a = sharedPreferences;
        this.b = ts1.a(a5Var.i, 1);
    }

    public static final void e(lv lvVar) {
        vc0.j(lvVar, "this$0");
        lvVar.a.edit().clear().commit();
    }

    public static final void f(lv lvVar, long j) {
        vc0.j(lvVar, "this$0");
        Map<String, ?> all = lvVar.a.getAll();
        vc0.i(all, "allValues");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            vc0.i(key, "key");
            if (key.endsWith("_updated_at") && (value instanceof Long) && ((Number) value).longValue() < j) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = lvVar.a.edit();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            vc0.i(str, "key");
            editorEdit.remove(rn.h(str, "_updated_at", Utils.Str.EMPTY_STRING)).remove(str);
        }
        editorEdit.commit();
    }

    public static final void g(lv lvVar, tb0 tb0Var, byte[] bArr, long j) {
        vc0.j(lvVar, "this$0");
        vc0.j(tb0Var, "$id");
        vc0.j(bArr, "$data");
        lvVar.a.edit().putString(tb0Var.a, new String(bArr, hn0.b)).putLong(ej1.a(new StringBuilder(), tb0Var.a, "_updated_at"), j).commit();
    }

    public static final byte[] h(lv lvVar, tb0 tb0Var) {
        vc0.j(lvVar, "this$0");
        vc0.j(tb0Var, "$id");
        String string = lvVar.a.getString(tb0Var.a, null);
        if (string == null) {
            return x84.a;
        }
        byte[] bytes = string.getBytes(hn0.b);
        vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public final fp2 a(final tb0 tb0Var) {
        vc0.j(tb0Var, "id");
        return wj3.k(new Callable() { // from class: com.snap.camerakit.internal.gv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return lv.h(this.a, tb0Var);
            }
        }).t(this.b);
    }

    public final kj5 b() {
        return ep4.f(new Runnable() { // from class: com.snap.camerakit.internal.iv
            @Override // java.lang.Runnable
            public final void run() {
                lv.e(this.a);
            }
        }).k(this.b);
    }

    public final kj5 c(final long j) {
        return ep4.f(new Runnable() { // from class: com.snap.camerakit.internal.jv
            @Override // java.lang.Runnable
            public final void run() {
                lv.f(this.a, j);
            }
        }).k(this.b);
    }

    public final kj5 d(final tb0 tb0Var, final byte[] bArr, final long j) {
        return ep4.f(new Runnable() { // from class: com.snap.camerakit.internal.kv
            @Override // java.lang.Runnable
            public final void run() {
                lv.g(this.a, tb0Var, bArr, j);
            }
        }).k(this.b);
    }
}
