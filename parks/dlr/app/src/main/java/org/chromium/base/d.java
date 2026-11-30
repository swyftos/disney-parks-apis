package org.chromium.base;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class d {
    private static final d d = new d();
    private Map<String, String> a;
    private ArrayList<String> b;
    private volatile int c;

    interface a {
        void a(String str, String str2);

        String b(String str);

        boolean c(String str);

        void init(List<String> list);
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

    public static d c() {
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
                e.d().a(str, str2);
                return;
            }
            map.put(str, str2);
            String str3 = "--" + str;
            if (!str2.isEmpty()) {
                str3 = str3 + "=" + str2;
            }
            cl0.b.a(this.b);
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
        String strB;
        Map<String, String> map = this.a;
        if (map == null) {
            strB = e.d().b(str);
        } else {
            synchronized (this) {
                str2 = map.get(str);
            }
            strB = str2;
        }
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return strB;
    }

    public boolean e(String str) {
        boolean zContainsKey;
        Map<String, String> map = this.a;
        if (map == null) {
            return e.d().c(str);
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
        e.d().init((List) cl0.b.a(this.b));
        this.b = null;
        this.a = null;
        m.n("CommandLine", "Switched to native command-line", new Object[0]);
    }
}
