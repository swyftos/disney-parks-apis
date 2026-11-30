package org.chromium.base;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e {
    private static final e d = new e();
    private Map<String, String> a;
    private ArrayList<String> b;
    private volatile int c;

    interface a {
        void a(String str, String str2);

        void b(List<String> list);

        String c(String str);

        boolean d(String str);
    }

    private void b(String[] strArr, int i) {
        boolean z = true;
        for (String str : strArr) {
            if (i > 0) {
                i--;
            } else {
                if (str.equals("--")) {
                    z = false;
                }
                if (z && str.startsWith("--")) {
                    String[] strArrSplit = str.split("=", 2);
                    a(strArrSplit[0].substring(2), strArrSplit.length > 1 ? strArrSplit[1] : null);
                } else {
                    this.b.add(str);
                }
            }
        }
    }

    public static e c() {
        return d;
    }

    public static boolean f() {
        return d.b == null;
    }

    public static void g(String[] strArr) {
        d.h(strArr);
    }

    private synchronized void h(String[] strArr) {
        String str;
        try {
            this.b = new ArrayList<>();
            this.a = new HashMap();
            this.c = 1;
            if (strArr == null || strArr.length == 0 || (str = strArr[0]) == null) {
                this.b.add("");
            } else {
                this.b.add(str);
                b(strArr, 1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean i() {
        return d.c != 0;
    }

    public synchronized void a(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        try {
            Map<String, String> map = this.a;
            if (map == null) {
                f.e().a(str, str2);
                return;
            }
            map.put(str, str2);
            String str3 = "--" + str;
            if (!str2.isEmpty()) {
                str3 = str3 + "=" + str2;
            }
            ll0.b.a(this.b);
            ArrayList<String> arrayList = this.b;
            int i = this.c;
            this.c = i + 1;
            arrayList.add(i, str3);
        } catch (Throwable th) {
            throw th;
        }
    }

    public String d(String str) {
        String str2;
        String strC;
        Map<String, String> map = this.a;
        if (map == null) {
            strC = f.e().c(str);
        } else {
            synchronized (this) {
                str2 = map.get(str);
            }
            strC = str2;
        }
        if (TextUtils.isEmpty(strC)) {
            return null;
        }
        return strC;
    }

    public boolean e(String str) {
        boolean zContainsKey;
        Map<String, String> map = this.a;
        if (map == null) {
            return f.e().d(str);
        }
        synchronized (this) {
            zContainsKey = map.containsKey(str);
        }
        return zContainsKey;
    }

    public synchronized void j() {
        if (f()) {
            return;
        }
        f.e().b((List) ll0.b.a(this.b));
        this.b = null;
        this.a = null;
        n.n("CommandLine", "Switched to native command-line", new Object[0]);
    }
}
