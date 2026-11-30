package p000;

import com.assaabloy.mobilekeys.common.tools.ArrayUtils;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕϕϕϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0516 {

    /* JADX INFO: renamed from: Є0404ЄЄЄЄЄ, reason: contains not printable characters */
    public static int f24140404 = 1;

    /* JADX INFO: renamed from: ЄЄ0404ЄЄЄЄ, reason: contains not printable characters */
    public static int f24150404 = 2;

    /* JADX INFO: renamed from: ЄЄЄ0404ЄЄЄ, reason: contains not printable characters */
    public static int f24160404 = 0;

    /* JADX INFO: renamed from: Ї0407Ї0407040704070407, reason: contains not printable characters */
    public static int f241704070407040704070407 = 22;

    /* JADX INFO: renamed from: ю044E044Eюю044Eю, reason: contains not printable characters */
    private byte[][] f2418044E044E044E;

    /* JADX INFO: renamed from: ююю044Eю044Eю, reason: contains not printable characters */
    private byte[] f2419044E044E;

    public C0516(byte[][] bArr, byte[] bArr2) {
        this.f2418044E044E044E = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 0, 0);
        this.f2419044E044E = new byte[0];
        this.f2418044E044E044E = ArrayUtils.copy(bArr);
        this.f2419044E044E = ArrayUtils.copy(bArr2);
    }

    /* JADX INFO: renamed from: Є04040404ЄЄЄЄ, reason: contains not printable characters */
    public static int m198604040404() {
        return 34;
    }

    /* JADX INFO: renamed from: ЇЇ04070407040704070407, reason: contains not printable characters */
    public static int m198704070407040704070407() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѩ046804680468ѨѨ0468, reason: contains not printable characters */
    public static C0516 m19880468046804680468() {
        int i = f241704070407040704070407;
        if (((f24140404 + i) * i) % f24150404 != m198704070407040704070407()) {
            f241704070407040704070407 = m198604040404();
            f24140404 = m198604040404();
        }
        return new C0516((byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 0, 0), new byte[0]);
    }

    /* JADX INFO: renamed from: Ѩ04680468Ѩ0468Ѩ0468, reason: contains not printable characters */
    public boolean m19890468046804680468() {
        byte[] bArr = this.f2419044E044E;
        return bArr != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨ0468Ѩ0468, reason: contains not printable characters */
    public byte[] m1990046804680468() {
        if (((m198604040404() + f24140404) * m198604040404()) % f24150404 != f24160404) {
            f241704070407040704070407 = m198604040404();
            f24160404 = 8;
        }
        return ArrayUtils.copy(this.f2419044E044E);
    }

    /* JADX INFO: renamed from: ѨѨ0468Ѩ0468Ѩ0468, reason: contains not printable characters */
    public boolean m1991046804680468() {
        byte[][] bArr = this.f2418044E044E044E;
        return bArr != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: ѨѨѨѨ0468Ѩ0468, reason: contains not printable characters */
    public byte[][] m199204680468() {
        byte[][] bArr = this.f2418044E044E044E;
        int i = f241704070407040704070407;
        if (((f24140404 + i) * i) % f24150404 != f24160404) {
            f241704070407040704070407 = 29;
            f24160404 = 2;
        }
        return ArrayUtils.copy(bArr);
    }
}
