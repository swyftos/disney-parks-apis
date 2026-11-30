package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class b implements Iterable<org.jsoup.nodes.a>, Cloneable {
    private static final String[] d = new String[0];
    private int a = 0;
    String[] b;
    String[] c;

    class a implements Iterator<org.jsoup.nodes.a> {
        int a = 0;

        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.jsoup.nodes.a next() {
            b bVar = b.this;
            String[] strArr = bVar.b;
            int i = this.a;
            org.jsoup.nodes.a aVar = new org.jsoup.nodes.a(strArr[i], bVar.c[i], bVar);
            this.a++;
            return aVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.a < b.this.a) {
                b bVar = b.this;
                if (!bVar.A(bVar.b[this.a])) {
                    break;
                }
                this.a++;
            }
            return this.a < b.this.a;
        }

        @Override // java.util.Iterator
        public void remove() {
            b bVar = b.this;
            int i = this.a - 1;
            this.a = i;
            bVar.G(i);
        }
    }

    public b() {
        String[] strArr = d;
        this.b = strArr;
        this.c = strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(int i) {
        cq0.b.b(i >= this.a);
        int i2 = (this.a - i) - 1;
        if (i2 > 0) {
            String[] strArr = this.b;
            int i3 = i + 1;
            System.arraycopy(strArr, i3, strArr, i, i2);
            String[] strArr2 = this.c;
            System.arraycopy(strArr2, i3, strArr2, i, i2);
        }
        int i4 = this.a - 1;
        this.a = i4;
        this.b[i4] = null;
        this.c[i4] = null;
    }

    private void i(int i) {
        cq0.b.c(i >= this.a);
        String[] strArr = this.b;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = length >= 2 ? 2 * this.a : 2;
        if (i <= i2) {
            i = i2;
        }
        this.b = l(strArr, i);
        this.c = l(this.c, i);
    }

    static String j(String str) {
        return str == null ? "" : str;
    }

    private static String[] l(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i));
        return strArr2;
    }

    private int y(String str) {
        cq0.b.i(str);
        for (int i = 0; i < this.a; i++) {
            if (str.equalsIgnoreCase(this.b[i])) {
                return i;
            }
        }
        return -1;
    }

    static String z(String str) {
        return '/' + str;
    }

    public void B() {
        for (int i = 0; i < this.a; i++) {
            String[] strArr = this.b;
            strArr[i] = dq0.a.a(strArr[i]);
        }
    }

    public b C(String str, String str2) {
        cq0.b.i(str);
        int iX = x(str);
        if (iX != -1) {
            this.c[iX] = str2;
            return this;
        }
        f(str, str2);
        return this;
    }

    public b E(org.jsoup.nodes.a aVar) {
        cq0.b.i(aVar);
        C(aVar.getKey(), aVar.getValue());
        aVar.c = this;
        return this;
    }

    void F(String str, String str2) {
        int iY = y(str);
        if (iY == -1) {
            f(str, str2);
            return;
        }
        this.c[iY] = str2;
        if (this.b[iY].equals(str)) {
            return;
        }
        this.b[iY] = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.a == bVar.a && Arrays.equals(this.b, bVar.b)) {
            return Arrays.equals(this.c, bVar.c);
        }
        return false;
    }

    public b f(String str, String str2) {
        i(this.a + 1);
        String[] strArr = this.b;
        int i = this.a;
        strArr[i] = str;
        this.c[i] = str2;
        this.a = i + 1;
        return this;
    }

    public void g(b bVar) {
        if (bVar.size() == 0) {
            return;
        }
        i(this.a + bVar.a);
        Iterator<org.jsoup.nodes.a> it = bVar.iterator();
        while (it.hasNext()) {
            E(it.next());
        }
    }

    public List<org.jsoup.nodes.a> h() {
        ArrayList arrayList = new ArrayList(this.a);
        for (int i = 0; i < this.a; i++) {
            if (!A(this.b[i])) {
                arrayList.add(new org.jsoup.nodes.a(this.b[i], this.c[i], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int hashCode() {
        return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    public boolean isEmpty() {
        return this.a == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<org.jsoup.nodes.a> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.a = this.a;
            this.b = l(this.b, this.a);
            this.c = l(this.c, this.a);
            return bVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    public int o(org.jsoup.parser.f fVar) {
        String str;
        int i = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean zD = fVar.d();
        int i2 = 0;
        while (i < this.b.length) {
            int i3 = i + 1;
            int i4 = i3;
            while (true) {
                String[] strArr = this.b;
                if (i4 >= strArr.length || (str = strArr[i4]) == null) {
                    break;
                }
                if (zD && strArr[i].equals(str)) {
                    i2++;
                    G(i4);
                    i4--;
                } else if (!zD) {
                    String[] strArr2 = this.b;
                    if (strArr2[i].equalsIgnoreCase(strArr2[i4])) {
                        i2++;
                        G(i4);
                        i4--;
                    }
                }
                i4++;
            }
            i = i3;
        }
        return i2;
    }

    public String p(String str) {
        int iX = x(str);
        return iX == -1 ? "" : j(this.c[iX]);
    }

    public String r(String str) {
        int iY = y(str);
        return iY == -1 ? "" : j(this.c[iY]);
    }

    public boolean s(String str) {
        return x(str) != -1;
    }

    public int size() {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            if (!A(this.b[i2])) {
                i++;
            }
        }
        return i;
    }

    public boolean t(String str) {
        return y(str) != -1;
    }

    public String toString() {
        return u();
    }

    public String u() {
        StringBuilder sbB = dq0.b.b();
        try {
            v(sbB, new f("").P0());
            return dq0.b.m(sbB);
        } catch (IOException e) {
            throw new bq0.b(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    final void v(Appendable appendable, f.a aVar) throws IOException {
        Appendable appendable2;
        f.a aVar2;
        int i = this.a;
        int i2 = 0;
        while (i2 < i) {
            if (A(this.b[i2])) {
                appendable2 = appendable;
                aVar2 = aVar;
            } else {
                String str = this.b[i2];
                String str2 = this.c[i2];
                appendable.append(' ').append(str);
                if (org.jsoup.nodes.a.i(str, str2, aVar)) {
                    appendable2 = appendable;
                    aVar2 = aVar;
                } else {
                    appendable.append("=\"");
                    if (str2 == null) {
                        str2 = "";
                    }
                    appendable2 = appendable;
                    aVar2 = aVar;
                    i.e(appendable2, str2, aVar2, true, false, false);
                    appendable2.append('\"');
                }
            }
            i2++;
            appendable = appendable2;
            aVar = aVar2;
        }
    }

    int x(String str) {
        cq0.b.i(str);
        for (int i = 0; i < this.a; i++) {
            if (str.equals(this.b[i])) {
                return i;
            }
        }
        return -1;
    }
}
