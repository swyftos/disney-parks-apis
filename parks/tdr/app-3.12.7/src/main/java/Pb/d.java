package Pb;

import android.annotation.TargetApi;

/* JADX INFO: compiled from: Pdu.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f9989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f9993e;

    @TargetApi(9)
    public static d e(byte[] bArr, int i10) {
        int i11;
        if (bArr.length - i10 < 2 || (i11 = bArr[i10]) <= 0) {
            return null;
        }
        byte b10 = bArr[i10 + 1];
        int i12 = i10 + 2;
        if (i12 >= bArr.length) {
            return null;
        }
        d dVar = new d();
        int i13 = i10 + i11;
        dVar.f9992d = i13;
        if (i13 >= bArr.length) {
            dVar.f9992d = bArr.length - 1;
        }
        dVar.f9989a = b10;
        dVar.f9990b = i11;
        dVar.f9991c = i12;
        dVar.f9993e = bArr;
        return dVar;
    }

    public int a() {
        return this.f9990b;
    }

    public int b() {
        return this.f9992d;
    }

    public int c() {
        return this.f9991c;
    }

    public byte d() {
        return this.f9989a;
    }
}
