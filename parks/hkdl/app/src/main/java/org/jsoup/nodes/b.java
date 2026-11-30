package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
                if (!bVar.E(bVar.b[this.a])) {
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
            bVar.K(i);
        }
    }

    public b() {
        String[] strArr = d;
        this.b = strArr;
        this.c = strArr;
    }

    private int C(String str) {
        zp0.b.i(str);
        for (int i = 0; i < this.a; i++) {
            if (str.equalsIgnoreCase(this.b[i])) {
                return i;
            }
        }
        return -1;
    }

    static String D(String str) {
        return '/' + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(int i) {
        zp0.b.b(i >= this.a);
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

    private void j(int i) {
        zp0.b.c(i >= this.a);
        String[] strArr = this.b;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = length >= 2 ? 2 * this.a : 2;
        if (i <= i2) {
            i = i2;
        }
        this.b = o(strArr, i);
        this.c = o(this.c, i);
    }

    static String m(String str) {
        return str == null ? "" : str;
    }

    private static String[] o(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i));
        return strArr2;
    }

    public void G() {
        for (int i = 0; i < this.a; i++) {
            String[] strArr = this.b;
            strArr[i] = aq0.a.a(strArr[i]);
        }
    }

    public b H(String str, String str2) {
        zp0.b.i(str);
        int iZ = z(str);
        if (iZ != -1) {
            this.c[iZ] = str2;
            return this;
        }
        e(str, str2);
        return this;
    }

    public b I(org.jsoup.nodes.a aVar) {
        zp0.b.i(aVar);
        H(aVar.getKey(), aVar.getValue());
        aVar.c = this;
        return this;
    }

    void J(String str, String str2) {
        int iC = C(str);
        if (iC == -1) {
            e(str, str2);
            return;
        }
        this.c[iC] = str2;
        if (this.b[iC].equals(str)) {
            return;
        }
        this.b[iC] = str;
    }

    public b e(String str, String str2) {
        j(this.a + 1);
        String[] strArr = this.b;
        int i = this.a;
        strArr[i] = str;
        this.c[i] = str2;
        this.a = i + 1;
        return this;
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

    public void g(b bVar) {
        if (bVar.size() == 0) {
            return;
        }
        j(this.a + bVar.a);
        Iterator<org.jsoup.nodes.a> it = bVar.iterator();
        while (it.hasNext()) {
            I(it.next());
        }
    }

    public List<org.jsoup.nodes.a> h() {
        ArrayList arrayList = new ArrayList(this.a);
        for (int i = 0; i < this.a; i++) {
            if (!E(this.b[i])) {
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

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.a = this.a;
            this.b = o(this.b, this.a);
            this.c = o(this.c, this.a);
            return bVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    public int p(org.jsoup.parser.f fVar) {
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
                    K(i4);
                    i4--;
                } else if (!zD) {
                    String[] strArr2 = this.b;
                    if (strArr2[i].equalsIgnoreCase(strArr2[i4])) {
                        i2++;
                        K(i4);
                        i4--;
                    }
                }
                i4++;
            }
            i = i3;
        }
        return i2;
    }

    public String r(String str) {
        int iZ = z(str);
        return iZ == -1 ? "" : m(this.c[iZ]);
    }

    public int size() {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            if (!E(this.b[i2])) {
                i++;
            }
        }
        return i;
    }

    public String t(String str) {
        int iC = C(str);
        return iC == -1 ? "" : m(this.c[iC]);
    }

    public String toString() {
        return w();
    }

    public boolean u(String str) {
        return z(str) != -1;
    }

    public boolean v(String str) {
        return C(str) != -1;
    }

    public String w() {
        StringBuilder sbB = aq0.b.b();
        try {
            x(sbB, new f("").S0());
            return aq0.b.m(sbB);
        } catch (IOException e) {
            throw new yp0.b(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    final void x(Appendable appendable, f.a aVar) throws IOException {
        Appendable appendable2;
        f.a aVar2;
        int i = this.a;
        int i2 = 0;
        while (i2 < i) {
            if (E(this.b[i2])) {
                appendable2 = appendable;
                aVar2 = aVar;
            } else {
                String str = this.b[i2];
                String str2 = this.c[i2];
                appendable.append(' ').append(str);
                if (org.jsoup.nodes.a.k(str, str2, aVar)) {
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

    int z(String str) {
        zp0.b.i(str);
        for (int i = 0; i < this.a; i++) {
            if (str.equals(this.b[i])) {
                return i;
            }
        }
        return -1;
    }
}
