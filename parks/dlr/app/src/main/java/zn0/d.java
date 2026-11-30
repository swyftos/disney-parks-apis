package zn0;

import android.annotation.TargetApi;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class d {
    private byte a;
    private int b;
    private int c;
    private int d;
    private byte[] e;

    @TargetApi(9)
    public static d e(byte[] bArr, int i) {
        int i2;
        if (bArr.length - i < 2 || (i2 = bArr[i]) <= 0) {
            return null;
        }
        byte b = bArr[i + 1];
        int i3 = i + 2;
        if (i3 >= bArr.length) {
            return null;
        }
        d dVar = new d();
        int i4 = i + i2;
        dVar.d = i4;
        if (i4 >= bArr.length) {
            dVar.d = bArr.length - 1;
        }
        dVar.a = b;
        dVar.b = i2;
        dVar.c = i3;
        dVar.e = bArr;
        return dVar;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public byte d() {
        return this.a;
    }
}
