package Fb;

import Eb.C0325d;
import Eb.D;
import Eb.q;
import Eb.v;
import java.io.EOFException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0014\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\" \u0010\u001b\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001c"}, d2 = {"LEb/v;", "segment", "", "segmentPos", "", "bytes", "bytesOffset", "bytesLimit", "", "b", "(LEb/v;I[BII)Z", "LEb/d;", "", "newline", "", "c", "(LEb/d;J)Ljava/lang/String;", "LEb/q;", "options", "selectTruncated", "d", "(LEb/d;LEb/q;Z)I", "a", "[B", "()[B", "getHEX_DIGIT_BYTES$annotations", "()V", "HEX_DIGIT_BYTES", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a {
    private static final byte[] a = D.a("0123456789abcdef");

    public static final byte[] a() {
        return a;
    }

    public static final boolean b(v segment, int i, byte[] bytes, int i2, int i3) {
        C1346t.f(segment, "segment");
        C1346t.f(bytes, "bytes");
        int i4 = segment.limit;
        byte[] bArr = segment.data;
        while (i2 < i3) {
            if (i == i4) {
                segment = segment.next;
                C1346t.c(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i = segment.pos;
                i4 = segment.limit;
            }
            if (bArr[i] != bytes[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(C0325d c0325d, long j) throws EOFException {
        C1346t.f(c0325d, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (c0325d.q0(j2) == 13) {
                String strY0 = c0325d.Y0(j2);
                c0325d.l(2L);
                return strY0;
            }
        }
        String strY1 = c0325d.Y0(j);
        c0325d.l(1L);
        return strY1;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    public static final int d(C0325d c0325d, q options, boolean z) {
        int i;
        int i2;
        v vVar;
        int i3;
        int i4;
        C1346t.f(c0325d, "<this>");
        C1346t.f(options, "options");
        v vVar2 = c0325d.head;
        if (vVar2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = vVar2.data;
        int i5 = vVar2.pos;
        int i6 = vVar2.limit;
        int[] iArrN = options.getTrie();
        v vVar3 = vVar2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i10 = i8 + 1;
            int i11 = iArrN[i8];
            int i12 = i8 + 2;
            int i13 = iArrN[i10];
            if (i13 != -1) {
                i7 = i13;
            }
            if (vVar3 == null) {
                break;
            }
            if (i11 >= 0) {
                i = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i12 + i11;
                while (i12 != i15) {
                    if (i14 == iArrN[i12]) {
                        i2 = iArrN[i12 + i11];
                        if (i == i6) {
                            vVar3 = vVar3.next;
                            C1346t.c(vVar3);
                            i = vVar3.pos;
                            bArr = vVar3.data;
                            i6 = vVar3.limit;
                            if (vVar3 == vVar2) {
                                vVar3 = null;
                            }
                        }
                        if (i2 >= 0) {
                            return i2;
                        }
                        i8 = -i2;
                        i5 = i;
                    } else {
                        i12++;
                    }
                }
                return i7;
            }
            int i16 = i12 + (i11 * (-1));
            while (true) {
                int i17 = i5 + 1;
                int i18 = i12 + 1;
                if ((bArr[i5] & 255) == iArrN[i12]) {
                    boolean z2 = i18 == i16;
                    if (i17 == i6) {
                        C1346t.c(vVar3);
                        v vVar4 = vVar3.next;
                        C1346t.c(vVar4);
                        i4 = vVar4.pos;
                        byte[] bArr2 = vVar4.data;
                        i3 = vVar4.limit;
                        if (vVar4 != vVar2) {
                            vVar = vVar4;
                            bArr = bArr2;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr2;
                            vVar = null;
                        }
                    } else {
                        vVar = vVar3;
                        i3 = i6;
                        i4 = i17;
                    }
                    if (z2) {
                        i2 = iArrN[i18];
                        i = i4;
                        i6 = i3;
                        vVar3 = vVar;
                        break;
                    }
                    i5 = i4;
                    i6 = i3;
                    vVar3 = vVar;
                    i12 = i18;
                }
                return i7;
            }
            if (i2 >= 0) {
                return i2;
            }
            i8 = -i2;
            i5 = i;
        }
        if (z) {
            return -2;
        }
        return i7;
    }

    public static /* synthetic */ int e(C0325d c0325d, q qVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return d(c0325d, qVar, z);
    }
}
