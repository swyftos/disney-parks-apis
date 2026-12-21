package Fb;

import Eb.C0797d;
import Eb.g;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\b\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0010\" \u0010\u0018\u001a\u00020\u00118\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"LEb/g;", "LEb/d;", "buffer", "", "offset", "byteCount", "Lza/G;", "d", "(LEb/g;LEb/d;II)V", "", "c", "e", "(C)I", "", "s", "codePointCount", "([BI)I", "", "a", "[C", "f", "()[C", "getHEX_DIGIT_CHARS$annotations", "()V", "HEX_DIGIT_CHARS", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f2080a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(byte[] bArr, int i10) {
        byte b10;
        int i11;
        int i12 = 1;
        int length = bArr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < length) {
            byte b11 = bArr[i13];
            if (b11 >= 0) {
                int i16 = i15 + 1;
                if (i15 == i10) {
                    break;
                }
                if ((b11 != 10 && b11 != 13 && ((b11 >= 0 && b11 < 32) || (127 <= b11 && b11 < 160))) || b11 == 65533) {
                    return -1;
                }
                i14 += b11 < 65536 ? i12 : 2;
                i13 += i12;
                while (true) {
                    i15 = i16;
                    if (i13 >= length || (b10 = bArr[i13]) < 0) {
                        break;
                    }
                    i13 += i12;
                    i16 = i15 + 1;
                    if (i15 == i10) {
                        return i14;
                    }
                    if ((b10 != 10 && b10 != 13 && ((b10 >= 0 && b10 < 32) || (127 <= b10 && b10 < 160))) || b10 == 65533) {
                        return -1;
                    }
                    i14 += b10 < 65536 ? i12 : 2;
                }
            } else {
                int i17 = i12;
                if ((b11 >> 5) == -2) {
                    int i18 = i13 + 1;
                    if (length <= i18) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    byte b12 = bArr[i18];
                    if ((b12 & 192) != 128) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    int i19 = (b12 ^ 3968) ^ (b11 << 6);
                    if (i19 < 128) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    i11 = i15 + 1;
                    if (i15 == i10) {
                        break;
                    }
                    if ((i19 != 10 && i19 != 13 && ((i19 >= 0 && i19 < 32) || (127 <= i19 && i19 < 160))) || i19 == 65533) {
                        return -1;
                    }
                    i14 += i19 < 65536 ? i17 : 2;
                    G g10 = G.f62060a;
                    i13 += 2;
                    i15 = i11;
                    i12 = i17;
                } else if ((b11 >> 4) == -2) {
                    int i20 = i13 + 2;
                    if (length <= i20) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    byte b13 = bArr[i13 + 1];
                    if ((b13 & 192) != 128) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    byte b14 = bArr[i20];
                    if ((b14 & 192) != 128) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    int i21 = ((b14 ^ (-123008)) ^ (b13 << 6)) ^ (b11 << 12);
                    if (i21 < 2048) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    if (55296 <= i21 && i21 < 57344) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    i11 = i15 + 1;
                    if (i15 == i10) {
                        break;
                    }
                    if ((i21 != 10 && i21 != 13 && ((i21 >= 0 && i21 < 32) || (127 <= i21 && i21 < 160))) || i21 == 65533) {
                        return -1;
                    }
                    i14 += i21 < 65536 ? i17 : 2;
                    G g11 = G.f62060a;
                    i13 += 3;
                    i15 = i11;
                    i12 = i17;
                } else {
                    if ((b11 >> 3) != -2) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    int i22 = i13 + 3;
                    if (length <= i22) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    byte b15 = bArr[i13 + 1];
                    if ((b15 & 192) != 128) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    byte b16 = bArr[i13 + 2];
                    if ((b16 & 192) != 128) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    byte b17 = bArr[i22];
                    if ((b17 & 192) != 128) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    int i23 = (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << 12)) ^ (b11 << 18);
                    if (i23 > 1114111) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    if (55296 <= i23 && i23 < 57344) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    if (i23 < 65536) {
                        if (i15 == i10) {
                            break;
                        }
                        return -1;
                    }
                    i11 = i15 + 1;
                    if (i15 == i10) {
                        break;
                    }
                    if ((i23 != 10 && i23 != 13 && ((i23 >= 0 && i23 < 32) || (127 <= i23 && i23 < 160))) || i23 == 65533) {
                        return -1;
                    }
                    i14 += i23 < 65536 ? i17 : 2;
                    G g12 = G.f62060a;
                    i13 += 4;
                    i15 = i11;
                    i12 = i17;
                }
            }
        }
        return i14;
    }

    public static final void d(g gVar, C0797d buffer, int i10, int i11) {
        C4448t.f(gVar, "<this>");
        C4448t.f(buffer, "buffer");
        buffer.F0(gVar.getCom.disney.id.android.Guest.DATA java.lang.String(), i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' <= c10 && c10 < 'G') {
            return c10 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c10);
    }

    public static final char[] f() {
        return f2080a;
    }
}
