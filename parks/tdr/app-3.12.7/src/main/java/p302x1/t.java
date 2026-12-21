package p302x1;

import M0.C1466a;
import M0.m;
import p042d1.O;

/* JADX INFO: compiled from: TrackEncryptionBox.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f60288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f60289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.a f60290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f60291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f60292e;

    public t(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        C1466a.a((bArr2 == null) ^ (i10 == 0));
        this.f60288a = z10;
        this.f60289b = str;
        this.f60291d = i10;
        this.f60292e = bArr2;
        this.f60290c = new O.a(a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(String str) {
        if (str == null) {
            return 1;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b10 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b10 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b10 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b10 = 3;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
                return 2;
            default:
                m.h("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
