package com.baidu.mapauto.auth.org.spongycastle.util.io.pem;

import com.baidu.mapauto.auth.org.spongycastle.util.d;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c extends BufferedWriter {
    public char[] a;

    public c(StringWriter stringWriter) {
        super(stringWriter);
        this.a = new char[64];
        int i = d.a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0109  */
    public final void a(b bVar) throws IOException {
        byte[] byteArray;
        int length;
        int i;
        char[] cArr;
        int i2;
        write("-----BEGIN RSA PUBLIC KEY-----");
        newLine();
        if (!bVar.a.isEmpty()) {
            Iterator it = bVar.a.iterator();
            while (it.hasNext()) {
                ((a) it.next()).getClass();
                write((String) null);
                write(": ");
                write((String) null);
                newLine();
            }
            newLine();
        }
        byte[] bArr = bVar.b;
        com.baidu.mapauto.auth.org.spongycastle.util.encoders.b bVar2 = com.baidu.mapauto.auth.org.spongycastle.util.encoders.a.a;
        int length2 = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((length2 + 2) / 3) * 4);
        try {
            bVar2.getClass();
            int i3 = length2 % 3;
            int i4 = length2 - i3;
            for (int i5 = 0; i5 < i4; i5 += 3) {
                int i10 = bArr[i5] & 255;
                int i11 = bArr[i5 + 1] & 255;
                byte b = bArr[i5 + 2];
                byteArrayOutputStream.write(bVar2.a[(i10 >>> 2) & 63]);
                byteArrayOutputStream.write(bVar2.a[((i10 << 4) | (i11 >>> 4)) & 63]);
                byteArrayOutputStream.write(bVar2.a[((i11 << 2) | ((b & 255) >>> 6)) & 63]);
                byteArrayOutputStream.write(bVar2.a[b & 63]);
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    int i12 = bArr[i4] & 255;
                    int i13 = bArr[i4 + 1] & 255;
                    byteArrayOutputStream.write(bVar2.a[(i12 >>> 2) & 63]);
                    byteArrayOutputStream.write(bVar2.a[((i12 << 4) | (i13 >>> 4)) & 63]);
                    byteArrayOutputStream.write(bVar2.a[(i13 << 2) & 63]);
                }
                byteArray = byteArrayOutputStream.toByteArray();
                length = 0;
                while (length < byteArray.length) {
                    i = 0;
                    while (true) {
                        cArr = this.a;
                        if (i == cArr.length || (i2 = length + i) >= byteArray.length) {
                            break;
                        }
                        cArr[i] = (char) byteArray[i2];
                        i++;
                    }
                    write(cArr, 0, i);
                    newLine();
                    length += this.a.length;
                }
                write("-----END RSA PUBLIC KEY-----");
                newLine();
            }
            int i14 = bArr[i4] & 255;
            byteArrayOutputStream.write(bVar2.a[(i14 >>> 2) & 63]);
            byteArrayOutputStream.write(bVar2.a[(i14 << 4) & 63]);
            byteArrayOutputStream.write(61);
            byteArrayOutputStream.write(61);
            byteArray = byteArrayOutputStream.toByteArray();
            length = 0;
            while (length < byteArray.length) {
                i = 0;
                while (true) {
                    cArr = this.a;
                    if (i == cArr.length) {
                        break;
                    }
                    cArr[i] = (char) byteArray[i2];
                    i++;
                }
                write(cArr, 0, i);
                newLine();
                length += this.a.length;
            }
            write("-----END RSA PUBLIC KEY-----");
            newLine();
        } catch (Exception e) {
            StringBuilder sbA = com.baidu.mapauto.auth.b.a("exception encoding base64 string: ");
            sbA.append(e.getMessage());
            throw new com.baidu.mapauto.auth.org.spongycastle.util.encoders.c(sbA.toString(), e);
        }
    }
}
