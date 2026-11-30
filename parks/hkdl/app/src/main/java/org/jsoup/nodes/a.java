package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a implements Map.Entry<String, String>, Cloneable {
    private static final String[] d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    private String a;
    private String b;
    b c;

    public a(String str, String str2, b bVar) {
        zp0.b.i(str);
        String strTrim = str.trim();
        zp0.b.g(strTrim);
        this.a = strTrim;
        this.b = str2;
        this.c = bVar;
    }

    protected static void g(String str, String str2, Appendable appendable, f.a aVar) throws IOException {
        appendable.append(str);
        if (k(str, str2, aVar)) {
            return;
        }
        appendable.append("=\"");
        i.e(appendable, b.m(str2), aVar, true, false, false);
        appendable.append('\"');
    }

    protected static boolean h(String str) {
        return Arrays.binarySearch(d, str) >= 0;
    }

    protected static boolean k(String str, String str2, f.a aVar) {
        if (aVar.m() != f.a.EnumC0087a.html) {
            return false;
        }
        if (str2 != null) {
            return ("".equals(str2) || str2.equalsIgnoreCase(str)) && h(str);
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
        return b.m(this.b);
    }

    public String d() {
        StringBuilder sbB = aq0.b.b();
        try {
            e(sbB, new f("").S0());
            return aq0.b.m(sbB);
        } catch (IOException e) {
            throw new yp0.b(e);
        }
    }

    protected void e(Appendable appendable, f.a aVar) throws IOException {
        g(this.a, this.b, appendable, aVar);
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
    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String setValue(String str) {
        String strR = this.b;
        b bVar = this.c;
        if (bVar != null) {
            strR = bVar.r(this.a);
            int iZ = this.c.z(this.a);
            if (iZ != -1) {
                this.c.c[iZ] = str;
            }
        }
        this.b = str;
        return b.m(strR);
    }

    public String toString() {
        return d();
    }
}
