package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l23 {
    public static final byte[] e = {42};
    public static final List f;
    public static final l23 g;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    static {
        List listSingletonList = Collections.singletonList("*");
        vc0.i(listSingletonList, "singletonList(element)");
        f = listSingletonList;
        g = new l23();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    public final String a(String str) {
        String strA;
        String strA2;
        String strA3;
        List listJ;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        vc0.i(unicode, "unicodeDomain");
        int i = 0;
        List listJ2 = rn.j(unicode, new char[]{JwtParser.SEPARATOR_CHAR});
        if (listJ2.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        if (vc0.f(listJ2.get(listJ2.size() - 1), Utils.Str.EMPTY_STRING)) {
            int size3 = listJ2.size() - 1;
            if (size3 < 0) {
                size3 = 0;
            }
            listJ2 = wy4.p(size3, listJ2);
        }
        List list = listJ2;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        try {
                            b();
                            break;
                        } catch (IOException e2) {
                            u21 u21Var = u21.a;
                            u21.a.getClass();
                            u21.d("Failed to read public suffix list", 5, e2);
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size4 = list.size();
        byte[][] bArr = new byte[size4][];
        for (int i2 = 0; i2 < size4; i2++) {
            String str2 = (String) list.get(i2);
            Charset charset = StandardCharsets.UTF_8;
            vc0.i(charset, "UTF_8");
            byte[] bytes = str2.getBytes(charset);
            vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i2] = bytes;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= size4) {
                strA = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                vc0.h("publicSuffixListBytes");
                throw null;
            }
            strA = os2.a(bArr2, bArr, i3);
            if (strA != null) {
                break;
            }
            i3++;
        }
        if (size4 <= 1) {
            strA2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                strA2 = null;
                break;
            }
            bArr3[i4] = e;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                vc0.h("publicSuffixListBytes");
                throw null;
            }
            strA2 = os2.a(bArr4, bArr3, i4);
            if (strA2 != null) {
                break;
            }
            i4++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        int i5 = size4 - 1;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                strA3 = null;
                break;
            }
            byte[] bArr5 = this.d;
            if (bArr5 == null) {
                vc0.h("publicSuffixExceptionListBytes");
                throw null;
            }
            strA3 = os2.a(bArr5, bArr, i6);
            if (strA3 != null) {
                break;
            }
            i6++;
        }
        if (strA3 != null) {
            listJ = rn.j("!".concat(strA3), new char[]{JwtParser.SEPARATOR_CHAR});
        } else if (strA == null && strA2 == null) {
            listJ = f;
        } else {
            listJ = strA != null ? rn.j(strA, new char[]{JwtParser.SEPARATOR_CHAR}) : y7.a;
            List listJ3 = strA2 != null ? rn.j(strA2, new char[]{JwtParser.SEPARATOR_CHAR}) : y7.a;
            if (listJ.size() <= listJ3.size()) {
                listJ = listJ3;
            }
        }
        if (list.size() == listJ.size() && ((String) listJ.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listJ.get(0)).charAt(0) == '!') {
            size = list.size();
            size2 = listJ.size();
        } else {
            size = list.size();
            size2 = listJ.size() + 1;
        }
        int i7 = size - size2;
        List listJ4 = rn.j(str, new char[]{JwtParser.SEPARATOR_CHAR});
        if (listJ4.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        if (vc0.f(listJ4.get(listJ4.size() - 1), Utils.Str.EMPTY_STRING)) {
            int size5 = listJ4.size() - 1;
            if (size5 < 0) {
                size5 = 0;
            }
            listJ4 = wy4.p(size5, listJ4);
        }
        r9 n40Var = new n40(listJ4);
        if (i7 < 0) {
            throw new IllegalArgumentException(ax3.a("Requested element count ", i7, " is less than zero.").toString());
        }
        if (i7 != 0) {
            n40Var = new uh(n40Var, i7);
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) Utils.Str.EMPTY_STRING);
        Iterator it = n40Var.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            i++;
            if (i > 1) {
                sb.append((CharSequence) ".");
            }
            if (next == null ? true : next instanceof CharSequence) {
                sb.append((CharSequence) next);
            } else if (next instanceof Character) {
                sb.append(((Character) next).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(next));
            }
        }
        sb.append((CharSequence) Utils.Str.EMPTY_STRING);
        String string = sb.toString();
        vc0.i(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public final void b() {
        try {
            InputStream resourceAsStream = l23.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                this.b.countDown();
                return;
            }
            Logger logger = ah0.a;
            t41 t41Var = new t41(new ye(new j20(resourceAsStream, new mc3())));
            try {
                t41Var.w(4L);
                long jN0 = t41Var.b.N0();
                t41Var.w(jN0);
                byte[] bArrD0 = t41Var.b.d0(jN0);
                t41Var.w(4L);
                long jN1 = t41Var.b.N0();
                t41Var.w(jN1);
                byte[] bArrD1 = t41Var.b.d0(jN1);
                wd0.a(t41Var, null);
                synchronized (this) {
                    this.c = bArrD0;
                    this.d = bArrD1;
                }
                this.b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wd0.a(t41Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.b.countDown();
            throw th3;
        }
    }
}
