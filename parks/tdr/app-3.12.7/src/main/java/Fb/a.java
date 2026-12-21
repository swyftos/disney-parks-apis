package Fb;

import Eb.C0797d;
import Eb.D;
import Eb.q;
import Eb.v;
import java.io.EOFException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0014\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\" \u0010\u001b\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001c"}, d2 = {"LEb/v;", "segment", "", "segmentPos", "", "bytes", "bytesOffset", "bytesLimit", "", "b", "(LEb/v;I[BII)Z", "LEb/d;", "", "newline", "", "c", "(LEb/d;J)Ljava/lang/String;", "LEb/q;", "options", "selectTruncated", "d", "(LEb/d;LEb/q;Z)I", "a", "[B", "()[B", "getHEX_DIGIT_BYTES$annotations", "()V", "HEX_DIGIT_BYTES", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f2079a = D.a("0123456789abcdef");

    public static final byte[] a() {
        return f2079a;
    }

    public static final boolean b(v segment, int i10, byte[] bytes, int i11, int i12) {
        C4448t.f(segment, "segment");
        C4448t.f(bytes, "bytes");
        int i13 = segment.limit;
        byte[] bArr = segment.com.disney.id.android.Guest.DATA java.lang.String;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.next;
                C4448t.c(segment);
                byte[] bArr2 = segment.com.disney.id.android.Guest.DATA java.lang.String;
                bArr = bArr2;
                i10 = segment.pos;
                i13 = segment.limit;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static final String c(C0797d c0797d, long j10) throws EOFException {
        C4448t.f(c0797d, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c0797d.m0(j11) == 13) {
                String strY0 = c0797d.Y0(j11);
                c0797d.l(2L);
                return strY0;
            }
        }
        String strY1 = c0797d.Y0(j10);
        c0797d.l(1L);
        return strY1;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    public static final int d(C0797d c0797d, q options, boolean z10) {
        int i10;
        int i11;
        v vVar;
        int i12;
        int i13;
        C4448t.f(c0797d, "<this>");
        C4448t.f(options, "options");
        v vVar2 = c0797d.head;
        if (vVar2 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = vVar2.com.disney.id.android.Guest.DATA java.lang.String;
        int i14 = vVar2.pos;
        int i15 = vVar2.limit;
        int[] iArrK = options.getTrie();
        v vVar3 = vVar2;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrK[i17];
            int i20 = i17 + 2;
            int i21 = iArrK[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (vVar3 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrK[i20]) {
                        i11 = iArrK[i20 + i19];
                        if (i10 == i15) {
                            vVar3 = vVar3.next;
                            C4448t.c(vVar3);
                            i10 = vVar3.pos;
                            bArr = vVar3.com.disney.id.android.Guest.DATA java.lang.String;
                            i15 = vVar3.limit;
                            if (vVar3 == vVar2) {
                                vVar3 = null;
                            }
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        i17 = -i11;
                        i14 = i10;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) == iArrK[i20]) {
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        C4448t.c(vVar3);
                        v vVar4 = vVar3.next;
                        C4448t.c(vVar4);
                        i13 = vVar4.pos;
                        byte[] bArr2 = vVar4.com.disney.id.android.Guest.DATA java.lang.String;
                        i12 = vVar4.limit;
                        if (vVar4 != vVar2) {
                            vVar = vVar4;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            vVar = null;
                        }
                    } else {
                        vVar = vVar3;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrK[i26];
                        i10 = i13;
                        i15 = i12;
                        vVar3 = vVar;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    vVar3 = vVar;
                    i20 = i26;
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    public static /* synthetic */ int e(C0797d c0797d, q qVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return d(c0797d, qVar, z10);
    }
}
