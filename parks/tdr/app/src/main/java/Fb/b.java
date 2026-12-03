package Fb;

import Eb.C0325d;
import Eb.g;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\b\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0010\" \u0010\u0018\u001a\u00020\u00118\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"LEb/g;", "LEb/d;", "buffer", "", "offset", "byteCount", "Lza/G;", "d", "(LEb/g;LEb/d;II)V", "", "c", "e", "(C)I", "", "s", "codePointCount", "([BI)I", "", "a", "[C", "f", "()[C", "getHEX_DIGIT_CHARS$annotations", "()V", "HEX_DIGIT_CHARS", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(byte[] bArr, int i) {
        byte b;
        int i2;
        int i3 = 1;
        int length = bArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            byte b2 = bArr[i4];
            if (b2 >= 0) {
                int i7 = i6 + 1;
                if (i6 == i) {
                    break;
                }
                if ((b2 != 10 && b2 != 13 && ((b2 >= 0 && b2 < 32) || (127 <= b2 && b2 < 160))) || b2 == 65533) {
                    return -1;
                }
                i5 += b2 < 65536 ? i3 : 2;
                i4 += i3;
                while (true) {
                    i6 = i7;
                    if (i4 >= length || (b = bArr[i4]) < 0) {
                        break;
                    }
                    i4 += i3;
                    i7 = i6 + 1;
                    if (i6 == i) {
                        return i5;
                    }
                    if ((b != 10 && b != 13 && ((b >= 0 && b < 32) || (127 <= b && b < 160))) || b == 65533) {
                        return -1;
                    }
                    i5 += b < 65536 ? i3 : 2;
                }
            } else {
                int i8 = i3;
                if ((b2 >> 5) == -2) {
                    int i10 = i4 + 1;
                    if (length <= i10) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b3 = bArr[i10];
                    if ((b3 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    int i11 = (b3 ^ 3968) ^ (b2 << 6);
                    if (i11 < 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    i2 = i6 + 1;
                    if (i6 == i) {
                        break;
                    }
                    if ((i11 != 10 && i11 != 13 && ((i11 >= 0 && i11 < 32) || (127 <= i11 && i11 < 160))) || i11 == 65533) {
                        return -1;
                    }
                    i5 += i11 < 65536 ? i8 : 2;
                    G g = G.a;
                    i4 += 2;
                    i6 = i2;
                    i3 = i8;
                } else if ((b2 >> 4) == -2) {
                    int i12 = i4 + 2;
                    if (length <= i12) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b4 = bArr[i4 + 1];
                    if ((b4 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b5 = bArr[i12];
                    if ((b5 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    int i13 = ((b5 ^ (-123008)) ^ (b4 << 6)) ^ (b2 << 12);
                    if (i13 < 2048) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    if (55296 <= i13 && i13 < 57344) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    i2 = i6 + 1;
                    if (i6 == i) {
                        break;
                    }
                    if ((i13 != 10 && i13 != 13 && ((i13 >= 0 && i13 < 32) || (127 <= i13 && i13 < 160))) || i13 == 65533) {
                        return -1;
                    }
                    i5 += i13 < 65536 ? i8 : 2;
                    G g2 = G.a;
                    i4 += 3;
                    i6 = i2;
                    i3 = i8;
                } else {
                    if ((b2 >> 3) != -2) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    int i14 = i4 + 3;
                    if (length <= i14) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b6 = bArr[i4 + 1];
                    if ((b6 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b7 = bArr[i4 + 2];
                    if ((b7 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b8 = bArr[i14];
                    if ((b8 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    int i15 = (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12)) ^ (b2 << 18);
                    if (i15 > 1114111) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    if (55296 <= i15 && i15 < 57344) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    if (i15 < 65536) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    i2 = i6 + 1;
                    if (i6 == i) {
                        break;
                    }
                    if ((i15 != 10 && i15 != 13 && ((i15 >= 0 && i15 < 32) || (127 <= i15 && i15 < 160))) || i15 == 65533) {
                        return -1;
                    }
                    i5 += i15 < 65536 ? i8 : 2;
                    G g3 = G.a;
                    i4 += 4;
                    i6 = i2;
                    i3 = i8;
                }
            }
        }
        return i5;
    }

    public static final void d(g gVar, C0325d buffer, int i, int i2) {
        C1346t.f(gVar, "<this>");
        C1346t.f(buffer, "buffer");
        buffer.D0(gVar.getData(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static final char[] f() {
        return a;
    }
}
