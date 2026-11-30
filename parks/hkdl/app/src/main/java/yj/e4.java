package yj;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e4 {
    public static final aj.c c = new aj.c("StoredBatch");
    public final String a;
    public final byte[] b;

    public static final class a {
        public static int a(byte[] bArr, int i) {
            Intrinsics.checkNotNullParameter(bArr, "bytes");
            return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        }

        public static String b(byte[] bArr, int i) {
            Intrinsics.checkNotNullParameter(bArr, "bytes");
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 8, bArr2, 0, i);
            return new String(bArr2, Charsets.UTF_8);
        }
    }

    public e4(String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(str, "batchUrl");
        Intrinsics.checkNotNullParameter(bArr, "data");
        this.a = str;
        this.b = bArr;
    }

    public final byte[] a() {
        byte[] bytes = this.a.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        int length2 = this.b.length;
        int i = length + 12;
        byte[] bArr = new byte[i + length2];
        System.arraycopy(new byte[]{(byte) 0, (byte) 0, (byte) 0, (byte) 1}, 0, bArr, 0, 4);
        System.arraycopy(new byte[]{(byte) (length >> 24), (byte) (length >> 16), (byte) (length >> 8), (byte) length}, 0, bArr, 4, 4);
        System.arraycopy(bytes, 0, bArr, 8, length);
        System.arraycopy(new byte[]{(byte) (length2 >> 24), (byte) (length2 >> 16), (byte) (length2 >> 8), (byte) length2}, 0, bArr, length + 8, 4);
        System.arraycopy(this.b, 0, bArr, i, length2);
        return bArr;
    }
}
