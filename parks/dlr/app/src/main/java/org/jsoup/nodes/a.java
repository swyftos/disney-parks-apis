package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class a implements Map.Entry<String, String>, Cloneable {
    private static final String[] d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    private String a;
    private String b;
    b c;

    public a(String str, String str2, b bVar) {
        cq0.b.i(str);
        String strTrim = str.trim();
        cq0.b.g(strTrim);
        this.a = strTrim;
        this.b = str2;
        this.c = bVar;
    }

    protected static void f(String str, String str2, Appendable appendable, f.a aVar) throws IOException {
        appendable.append(str);
        if (i(str, str2, aVar)) {
            return;
        }
        appendable.append("=\"");
        i.e(appendable, b.j(str2), aVar, true, false, false);
        appendable.append('\"');
    }

    protected static boolean g(String str) {
        return Arrays.binarySearch(d, str) >= 0;
    }

    protected static boolean i(String str, String str2, f.a aVar) {
        if (aVar.k() != f.a.EnumC0070a.html) {
            return false;
        }
        if (str2 != null) {
            return ("".equals(str2) || str2.equalsIgnoreCase(str)) && g(str);
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String getValue() {
        return b.j(this.b);
    }

    public String d() {
        StringBuilder sbB = dq0.b.b();
        try {
            e(sbB, new f("").P0());
            return dq0.b.m(sbB);
        } catch (IOException e) {
            throw new bq0.b(e);
        }
    }

    protected void e(Appendable appendable, f.a aVar) throws IOException {
        f(this.a, this.b, appendable, aVar);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            String str = this.a;
            if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
                return false;
            }
            String str2 = this.b;
            if (str2 != null) {
                return str2.equals(aVar.b);
            }
            if (aVar.b == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String setValue(String str) {
        String strP = this.b;
        b bVar = this.c;
        if (bVar != null) {
            strP = bVar.p(this.a);
            int iX = this.c.x(this.a);
            if (iX != -1) {
                this.c.c[iX] = str;
            }
        }
        this.b = str;
        return b.j(strP);
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return d();
    }
}
