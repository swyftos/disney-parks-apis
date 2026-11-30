package com.baidu.platform.comapi.b.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapapi.JNIInitializer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class c {
    private static final Map<String, a> a = new HashMap();
    private b b;
    private a c;

    private static class a {
        private final SharedPreferences a;
        private SharedPreferences.Editor b;

        public a(SharedPreferences sharedPreferences) {
            this.a = sharedPreferences;
        }
    }

    private c(b bVar) {
        if (JNIInitializer.getCachedContext() == null) {
            return;
        }
        this.b = bVar;
        String strA = bVar.a();
        if (!bVar.b()) {
            this.c = new a(JNIInitializer.getCachedContext().getSharedPreferences(strA, 0));
            return;
        }
        Map<String, a> map = a;
        a aVar = map.get(strA);
        if (aVar != null) {
            this.c = aVar;
            return;
        }
        a aVar2 = new a(JNIInitializer.getCachedContext().getSharedPreferences(strA, 0));
        this.c = aVar2;
        map.put(strA, aVar2);
    }

    public static c a(b bVar) {
        if (TextUtils.isEmpty(bVar.a())) {
            throw new IllegalArgumentException();
        }
        return new c(bVar);
    }

    public void b(String str, int i) {
        synchronized (this.b) {
            a();
            this.c.b.putInt(str, i).apply();
        }
    }

    public int a(String str, int i) {
        int i2;
        synchronized (this.b) {
            i2 = this.c.a.getInt(str, i);
        }
        return i2;
    }

    public void a(String str) {
        synchronized (this.b) {
            a();
            this.c.b.remove(str).apply();
        }
    }

    private void a() {
        synchronized (this.b) {
            try {
                a aVar = this.c;
                if (aVar.b != null) {
                    return;
                }
                aVar.b = aVar.a.edit();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
