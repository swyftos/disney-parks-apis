package org.jsoup.parser;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class j {
    private String a;
    private int b = 0;

    public j(String str) {
        zp0.b.i(str);
        this.a = str;
    }

    private int r() {
        return this.a.length() - this.b;
    }

    public static String s(String str) {
        StringBuilder sbB = aq0.b.b();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        char c = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 != '\\') {
                sbB.append(c2);
            } else if (c != 0 && c == '\\') {
                sbB.append(c2);
            }
            i++;
            c = c2;
        }
        return aq0.b.m(sbB);
    }

    public String a(char c, char c2) {
        char c3 = 0;
        int i = -1;
        int i2 = -1;
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        while (!j()) {
            char c4 = c();
            if (c3 == 0 || c3 != '\\') {
                if (c4 == '\'' && c4 != c && !z) {
                    z2 = !z2;
                } else if (c4 == '\"' && c4 != c && !z2) {
                    z = !z;
                }
                if (!z2 && !z) {
                    if (c4 == c) {
                        i3++;
                        if (i == -1) {
                            i = this.b;
                        }
                    } else if (c4 == c2) {
                        i3--;
                    }
                    if (i3 > 0 && c3 != 0) {
                        i2 = this.b;
                    }
                    c3 = c4;
                }
            } else {
                if (i3 > 0) {
                    i2 = this.b;
                }
                c3 = c4;
            }
            if (i3 <= 0) {
                break;
            }
        }
        String strSubstring = i2 >= 0 ? this.a.substring(i, i2) : "";
        if (i3 > 0) {
            zp0.b.a("Did not find balanced marker at '" + strSubstring + "'");
        }
        return strSubstring;
    }

    public String b(String str) {
        String strG = g(str);
        k(str);
        return strG;
    }

    public char c() {
        String str = this.a;
        int i = this.b;
        this.b = i + 1;
        return str.charAt(i);
    }

    public void d(String str) {
        if (!l(str)) {
            throw new IllegalStateException("Queue did not match expected sequence");
        }
        int length = str.length();
        if (length > r()) {
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        this.b += length;
    }

    public String e() {
        int i = this.b;
        while (!j() && (p() || m('-', '_'))) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public String f() {
        int i = this.b;
        while (!j() && (p() || n("*|", "|", "_", "-"))) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public String g(String str) {
        int iIndexOf = this.a.indexOf(str, this.b);
        if (iIndexOf == -1) {
            return q();
        }
        String strSubstring = this.a.substring(this.b, iIndexOf);
        this.b += strSubstring.length();
        return strSubstring;
    }

    public String h(String... strArr) {
        int i = this.b;
        while (!j() && !n(strArr)) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public boolean i() {
        boolean z = false;
        while (o()) {
            this.b++;
            z = true;
        }
        return z;
    }

    public boolean j() {
        return r() == 0;
    }

    public boolean k(String str) {
        if (!l(str)) {
            return false;
        }
        this.b += str.length();
        return true;
    }

    public boolean l(String str) {
        return this.a.regionMatches(true, this.b, str, 0, str.length());
    }

    public boolean m(char... cArr) {
        if (j()) {
            return false;
        }
        for (char c : cArr) {
            if (this.a.charAt(this.b) == c) {
                return true;
            }
        }
        return false;
    }

    public boolean n(String... strArr) {
        for (String str : strArr) {
            if (l(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean o() {
        return !j() && aq0.b.i(this.a.charAt(this.b));
    }

    public boolean p() {
        return !j() && Character.isLetterOrDigit(this.a.charAt(this.b));
    }

    public String q() {
        String str = this.a;
        String strSubstring = str.substring(this.b, str.length());
        this.b = this.a.length();
        return strSubstring;
    }

    public String toString() {
        return this.a.substring(this.b);
    }
}
