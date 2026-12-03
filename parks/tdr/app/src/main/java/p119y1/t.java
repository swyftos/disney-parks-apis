package p119y1;

import N0.C0574a;
import N0.m;
import p023e1.O;

/* JADX INFO: compiled from: TrackEncryptionBox.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.a f21646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f21648e;

    public t(boolean z4, String str, int i5, byte[] bArr, int i6, int i7, byte[] bArr2) {
        C0574a.a((bArr2 == null) ^ (i5 == 0));
        this.f21644a = z4;
        this.f21645b = str;
        this.f21647d = i5;
        this.f21648e = bArr2;
        this.f21646c = new O.a(a(str), bArr, i6, i7);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(String str) {
        if (str == null) {
            return 1;
        }
        byte b5 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b5 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b5 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b5 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b5 = 3;
                }
                break;
        }
        switch (b5) {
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
