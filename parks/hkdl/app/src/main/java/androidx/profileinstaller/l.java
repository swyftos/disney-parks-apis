package androidx.profileinstaller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class l {
    static final byte[] a = {112, 114, 111, 0};
    static final byte[] b = {112, 114, 109, 0};

    private static void A(byte[] bArr, int i, int i2, d dVar) {
        int iM = m(i, i2, dVar.g);
        int i3 = iM / 8;
        bArr[i3] = (byte) ((1 << (iM % 8)) | bArr[i3]);
    }

    private static void B(InputStream inputStream) throws IOException {
        e.h(inputStream);
        int iJ = e.j(inputStream);
        if (iJ == 6 || iJ == 7) {
            return;
        }
        while (iJ > 0) {
            e.j(inputStream);
            for (int iJ2 = e.j(inputStream); iJ2 > 0; iJ2--) {
                e.h(inputStream);
            }
            iJ--;
        }
    }

    static boolean C(OutputStream outputStream, byte[] bArr, d[] dVarArr) throws IOException {
        if (Arrays.equals(bArr, n.a)) {
            P(outputStream, dVarArr);
            return true;
        }
        if (Arrays.equals(bArr, n.b)) {
            O(outputStream, dVarArr);
            return true;
        }
        if (Arrays.equals(bArr, n.d)) {
            M(outputStream, dVarArr);
            return true;
        }
        if (Arrays.equals(bArr, n.c)) {
            N(outputStream, dVarArr);
            return true;
        }
        if (!Arrays.equals(bArr, n.e)) {
            return false;
        }
        L(outputStream, dVarArr);
        return true;
    }

    private static void D(OutputStream outputStream, d dVar) throws IOException {
        int[] iArr = dVar.h;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            e.p(outputStream, i3 - i2);
            i++;
            i2 = i3;
        }
    }

    private static o E(d[] dVarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            e.p(byteArrayOutputStream, dVarArr.length);
            int i = 2;
            for (d dVar : dVarArr) {
                e.q(byteArrayOutputStream, dVar.c);
                e.q(byteArrayOutputStream, dVar.d);
                e.q(byteArrayOutputStream, dVar.g);
                String strJ = j(dVar.a, dVar.b, n.a);
                int iK = e.k(strJ);
                e.p(byteArrayOutputStream, iK);
                i = i + 14 + iK;
                e.n(byteArrayOutputStream, strJ);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                o oVar = new o(f.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return oVar;
            }
            throw e.c("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    static void F(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(a);
        outputStream.write(bArr);
    }

    private static void G(OutputStream outputStream, d dVar) throws IOException {
        K(outputStream, dVar);
        D(outputStream, dVar);
        I(outputStream, dVar);
    }

    private static void H(OutputStream outputStream, d dVar, String str) throws IOException {
        e.p(outputStream, e.k(str));
        e.p(outputStream, dVar.e);
        e.q(outputStream, dVar.f);
        e.q(outputStream, dVar.c);
        e.q(outputStream, dVar.g);
        e.n(outputStream, str);
    }

    private static void I(OutputStream outputStream, d dVar) throws IOException {
        byte[] bArr = new byte[k(dVar.g)];
        for (Map.Entry<Integer, Integer> entry : dVar.i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                A(bArr, 2, iIntValue, dVar);
            }
            if ((iIntValue2 & 4) != 0) {
                A(bArr, 4, iIntValue, dVar);
            }
        }
        outputStream.write(bArr);
    }

    private static void J(OutputStream outputStream, int i, d dVar) throws IOException {
        byte[] bArr = new byte[l(i, dVar.g)];
        for (Map.Entry<Integer, Integer> entry : dVar.i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int i2 = 0;
            for (int i3 = 1; i3 <= 4; i3 <<= 1) {
                if (i3 != 1 && (i3 & i) != 0) {
                    if ((i3 & iIntValue2) == i3) {
                        int i4 = (dVar.g * i2) + iIntValue;
                        int i5 = i4 / 8;
                        bArr[i5] = (byte) ((1 << (i4 % 8)) | bArr[i5]);
                    }
                    i2++;
                }
            }
        }
        outputStream.write(bArr);
    }

    private static void K(OutputStream outputStream, d dVar) throws IOException {
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : dVar.i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                e.p(outputStream, iIntValue - i);
                e.p(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    private static void L(OutputStream outputStream, d[] dVarArr) throws IOException {
        e.p(outputStream, dVarArr.length);
        for (d dVar : dVarArr) {
            String strJ = j(dVar.a, dVar.b, n.e);
            e.p(outputStream, e.k(strJ));
            e.p(outputStream, dVar.i.size());
            e.p(outputStream, dVar.h.length);
            e.q(outputStream, dVar.c);
            e.n(outputStream, strJ);
            Iterator<Integer> it = dVar.i.keySet().iterator();
            while (it.hasNext()) {
                e.p(outputStream, it.next().intValue());
            }
            for (int i : dVar.h) {
                e.p(outputStream, i);
            }
        }
    }

    private static void M(OutputStream outputStream, d[] dVarArr) throws IOException {
        e.r(outputStream, dVarArr.length);
        for (d dVar : dVarArr) {
            int size = dVar.i.size() * 4;
            String strJ = j(dVar.a, dVar.b, n.d);
            e.p(outputStream, e.k(strJ));
            e.p(outputStream, dVar.h.length);
            e.q(outputStream, size);
            e.q(outputStream, dVar.c);
            e.n(outputStream, strJ);
            Iterator<Integer> it = dVar.i.keySet().iterator();
            while (it.hasNext()) {
                e.p(outputStream, it.next().intValue());
                e.p(outputStream, 0);
            }
            for (int i : dVar.h) {
                e.p(outputStream, i);
            }
        }
    }

    private static void N(OutputStream outputStream, d[] dVarArr) throws IOException {
        byte[] bArrB = b(dVarArr, n.c);
        e.r(outputStream, dVarArr.length);
        e.m(outputStream, bArrB);
    }

    private static void O(OutputStream outputStream, d[] dVarArr) throws IOException {
        byte[] bArrB = b(dVarArr, n.b);
        e.r(outputStream, dVarArr.length);
        e.m(outputStream, bArrB);
    }

    private static void P(OutputStream outputStream, d[] dVarArr) throws IOException {
        Q(outputStream, dVarArr);
    }

    private static void Q(OutputStream outputStream, d[] dVarArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(E(dVarArr));
        arrayList.add(c(dVarArr));
        arrayList.add(d(dVarArr));
        long length2 = ((long) n.a.length) + ((long) a.length) + 4 + ((long) (arrayList.size() * 16));
        e.q(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            o oVar = (o) arrayList.get(i);
            e.q(outputStream, oVar.a.getValue());
            e.q(outputStream, length2);
            if (oVar.d) {
                byte[] bArr = oVar.c;
                long length3 = bArr.length;
                byte[] bArrB = e.b(bArr);
                arrayList2.add(bArrB);
                e.q(outputStream, bArrB.length);
                e.q(outputStream, length3);
                length = bArrB.length;
            } else {
                arrayList2.add(oVar.c);
                e.q(outputStream, oVar.c.length);
                e.q(outputStream, 0L);
                length = oVar.c.length;
            }
            length2 += (long) length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }

    private static int a(d dVar) {
        Iterator<Map.Entry<Integer, Integer>> it = dVar.i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= it.next().getValue().intValue();
        }
        return iIntValue;
    }

    private static byte[] b(d[] dVarArr, byte[] bArr) throws IOException {
        int i = 0;
        int iK = 0;
        for (d dVar : dVarArr) {
            iK += e.k(j(dVar.a, dVar.b, bArr)) + 16 + (dVar.e * 2) + dVar.f + k(dVar.g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iK);
        if (Arrays.equals(bArr, n.c)) {
            int length = dVarArr.length;
            while (i < length) {
                d dVar2 = dVarArr[i];
                H(byteArrayOutputStream, dVar2, j(dVar2.a, dVar2.b, bArr));
                G(byteArrayOutputStream, dVar2);
                i++;
            }
        } else {
            for (d dVar3 : dVarArr) {
                H(byteArrayOutputStream, dVar3, j(dVar3.a, dVar3.b, bArr));
            }
            int length2 = dVarArr.length;
            while (i < length2) {
                G(byteArrayOutputStream, dVarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == iK) {
            return byteArrayOutputStream.toByteArray();
        }
        throw e.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iK);
    }

    private static o c(d[] dVarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < dVarArr.length; i2++) {
            try {
                d dVar = dVarArr[i2];
                e.p(byteArrayOutputStream, i2);
                e.p(byteArrayOutputStream, dVar.e);
                i = i + 4 + (dVar.e * 2);
                D(byteArrayOutputStream, dVar);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            o oVar = new o(f.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return oVar;
        }
        throw e.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    private static o d(d[] dVarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < dVarArr.length; i2++) {
            try {
                d dVar = dVarArr[i2];
                int iA = a(dVar);
                byte[] bArrE = e(iA, dVar);
                byte[] bArrF = f(dVar);
                e.p(byteArrayOutputStream, i2);
                int length = bArrE.length + 2 + bArrF.length;
                e.q(byteArrayOutputStream, length);
                e.p(byteArrayOutputStream, iA);
                byteArrayOutputStream.write(bArrE);
                byteArrayOutputStream.write(bArrF);
                i = i + 6 + length;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            o oVar = new o(f.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return oVar;
        }
        throw e.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    private static byte[] e(int i, d dVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            J(byteArrayOutputStream, i, dVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static byte[] f(d dVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            K(byteArrayOutputStream, dVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static String g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        return ":".equals(str2) ? str.replace("!", ":") : str;
    }

    private static String h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    private static d i(d[] dVarArr, String str) {
        if (dVarArr.length <= 0) {
            return null;
        }
        String strH = h(str);
        for (int i = 0; i < dVarArr.length; i++) {
            if (dVarArr[i].b.equals(strH)) {
                return dVarArr[i];
            }
        }
        return null;
    }

    private static String j(String str, String str2, byte[] bArr) {
        String strA = n.a(bArr);
        if (str.length() <= 0) {
            return g(str2, strA);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return g(str2, strA);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + n.a(bArr) + str2;
    }

    private static int k(int i) {
        return z(i * 2) / 8;
    }

    private static int l(int i, int i2) {
        return z(Integer.bitCount(i & (-2)) * i2) / 8;
    }

    private static int m(int i, int i2, int i3) {
        if (i == 1) {
            throw e.c("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw e.c("Unexpected flag: " + i);
    }

    private static int[] n(InputStream inputStream, int i) throws IOException {
        int[] iArr = new int[i];
        int iH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iH += e.h(inputStream);
            iArr[i2] = iH;
        }
        return iArr;
    }

    private static int o(BitSet bitSet, int i, int i2) {
        int i3 = bitSet.get(m(2, i, i2)) ? 2 : 0;
        return bitSet.get(m(4, i, i2)) ? i3 | 4 : i3;
    }

    static byte[] p(InputStream inputStream, byte[] bArr) throws IOException {
        if (Arrays.equals(bArr, e.d(inputStream, bArr.length))) {
            return e.d(inputStream, n.b.length);
        }
        throw e.c("Invalid magic");
    }

    private static void q(InputStream inputStream, d dVar) throws IOException {
        int iAvailable = inputStream.available() - dVar.f;
        int iH = 0;
        while (inputStream.available() > iAvailable) {
            iH += e.h(inputStream);
            dVar.i.put(Integer.valueOf(iH), 1);
            for (int iH2 = e.h(inputStream); iH2 > 0; iH2--) {
                B(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw e.c("Read too much data during profile line parse");
        }
    }

    static d[] r(InputStream inputStream, byte[] bArr, byte[] bArr2, d[] dVarArr) throws IOException {
        if (Arrays.equals(bArr, n.f)) {
            if (Arrays.equals(n.a, bArr2)) {
                throw e.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return s(inputStream, bArr, dVarArr);
        }
        if (Arrays.equals(bArr, n.g)) {
            return u(inputStream, bArr2, dVarArr);
        }
        throw e.c("Unsupported meta version");
    }

    static d[] s(InputStream inputStream, byte[] bArr, d[] dVarArr) throws IOException {
        if (!Arrays.equals(bArr, n.f)) {
            throw e.c("Unsupported meta version");
        }
        int iJ = e.j(inputStream);
        byte[] bArrE = e.e(inputStream, (int) e.i(inputStream), (int) e.i(inputStream));
        if (inputStream.read() > 0) {
            throw e.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            d[] dVarArrT = t(byteArrayInputStream, iJ, dVarArr);
            byteArrayInputStream.close();
            return dVarArrT;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static d[] t(InputStream inputStream, int i, d[] dVarArr) throws IOException {
        if (inputStream.available() == 0) {
            return new d[0];
        }
        if (i != dVarArr.length) {
            throw e.c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = e.h(inputStream);
            iArr[i2] = e.h(inputStream);
            strArr[i2] = e.f(inputStream, iH);
        }
        for (int i3 = 0; i3 < i; i3++) {
            d dVar = dVarArr[i3];
            if (!dVar.b.equals(strArr[i3])) {
                throw e.c("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            dVar.e = i4;
            dVar.h = n(inputStream, i4);
        }
        return dVarArr;
    }

    static d[] u(InputStream inputStream, byte[] bArr, d[] dVarArr) throws IOException {
        int iH = e.h(inputStream);
        byte[] bArrE = e.e(inputStream, (int) e.i(inputStream), (int) e.i(inputStream));
        if (inputStream.read() > 0) {
            throw e.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            d[] dVarArrV = v(byteArrayInputStream, bArr, iH, dVarArr);
            byteArrayInputStream.close();
            return dVarArrV;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static d[] v(InputStream inputStream, byte[] bArr, int i, d[] dVarArr) throws IOException {
        if (inputStream.available() == 0) {
            return new d[0];
        }
        if (i != dVarArr.length) {
            throw e.c("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            e.h(inputStream);
            String strF = e.f(inputStream, e.h(inputStream));
            long jI = e.i(inputStream);
            int iH = e.h(inputStream);
            d dVarI = i(dVarArr, strF);
            if (dVarI == null) {
                throw e.c("Missing profile key: " + strF);
            }
            dVarI.d = jI;
            int[] iArrN = n(inputStream, iH);
            if (Arrays.equals(bArr, n.e)) {
                dVarI.e = iH;
                dVarI.h = iArrN;
            }
        }
        return dVarArr;
    }

    private static void w(InputStream inputStream, d dVar) throws IOException {
        BitSet bitSetValueOf = BitSet.valueOf(e.d(inputStream, e.a(dVar.g * 2)));
        int i = 0;
        while (true) {
            int i2 = dVar.g;
            if (i >= i2) {
                return;
            }
            int iO = o(bitSetValueOf, i, i2);
            if (iO != 0) {
                Integer num = dVar.i.get(Integer.valueOf(i));
                if (num == null) {
                    num = 0;
                }
                dVar.i.put(Integer.valueOf(i), Integer.valueOf(iO | num.intValue()));
            }
            i++;
        }
    }

    static d[] x(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, n.b)) {
            throw e.c("Unsupported version");
        }
        int iJ = e.j(inputStream);
        byte[] bArrE = e.e(inputStream, (int) e.i(inputStream), (int) e.i(inputStream));
        if (inputStream.read() > 0) {
            throw e.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            d[] dVarArrY = y(byteArrayInputStream, str, iJ);
            byteArrayInputStream.close();
            return dVarArrY;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static d[] y(InputStream inputStream, String str, int i) throws IOException {
        if (inputStream.available() == 0) {
            return new d[0];
        }
        d[] dVarArr = new d[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = e.h(inputStream);
            int iH2 = e.h(inputStream);
            dVarArr[i2] = new d(str, e.f(inputStream, iH), e.i(inputStream), 0L, iH2, (int) e.i(inputStream), (int) e.i(inputStream), new int[iH2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            d dVar = dVarArr[i3];
            q(inputStream, dVar);
            dVar.h = n(inputStream, dVar.e);
            w(inputStream, dVar);
        }
        return dVarArr;
    }

    private static int z(int i) {
        return (i + 7) & (-8);
    }
}
