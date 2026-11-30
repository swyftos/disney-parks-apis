package bl0;

import com.snap.camerakit.internal.n36;
import com.snap.camerakit.internal.pf4;
import java.util.Objects;

/* JADX INFO: loaded from: classes29.dex */
public final class d {
    public static int a = 1469;
    static String b;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z) {
        if (z) {
            a(false);
        }
        b = a.d("Tari^D\tGj{h&@A\u0001RHG@\\\u001bS_\u001a\u001d");
    }

    public static void b(float[] fArr) {
        Objects.requireNonNull(fArr);
        int length = fArr.length;
        if (Integer.bitCount(length) != 1) {
            throw new IllegalArgumentException(b);
        }
        c(fArr, 0, length, new float[length]);
    }

    private static void c(float[] fArr, int i, int i2, float[] fArr2) {
        int i3;
        int i4;
        int i5;
        if (i2 == 1) {
            return;
        }
        int i6 = i2 / 2;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            int i9 = i + i8;
            float f = fArr[i9];
            float f2 = fArr[((i + i2) - 1) - i8];
            fArr2[i9] = f + f2;
            fArr2[i9 + i6] = (f - f2) / (((float) Math.cos(((((double) i8) + 0.5d) * 3.141592653589793d) / ((double) i2))) * 2.0f);
        }
        c(fArr2, i, i6, fArr);
        int i10 = i + i6;
        c(fArr2, i10, i6, fArr);
        loop1: while (true) {
            if (i7 >= i6 - 1) {
                int i11 = i + i2;
                int i12 = i11 - 2;
                if (a <= 1468) {
                    do {
                        int i13 = a;
                        i5 = i13 + n36.LENSSTUDIO_FILEPERMISSIONS_HOME_FIELD_NUMBER;
                        if (i5 == 4) {
                            a = (i13 % 36) % 84;
                            break;
                        } else if (i5 == 130) {
                            while (true) {
                                a = ((a ^ 3710) + i13) % 75;
                            }
                        } else if (i5 == 208) {
                            while (true) {
                                a = ((a * 34) + i13) % 32;
                            }
                        }
                    } while (i5 != 213);
                    a = ((a % 17) % 104) ^ 3161;
                }
                fArr[i12] = fArr2[i10 - 1];
                if (a <= 1468) {
                    while (true) {
                        i3 = a;
                        int i14 = i3 + 78;
                        if (i14 == 49) {
                            i4 = ((i3 % 26) + i3) >> 118;
                        } else {
                            if (i14 == 111) {
                                break;
                            }
                            if (i14 == 160) {
                                i4 = (i3 ^ 5439) % 88;
                            } else if (i14 == 245) {
                                a = (a >> n36.LENSSTUDIO_ONBOARDING_COMPLETE_FIELD_NUMBER) ^ 5196;
                            }
                        }
                        a = i4;
                        a = (a >> n36.LENSSTUDIO_ONBOARDING_COMPLETE_FIELD_NUMBER) ^ 5196;
                    }
                    a = i3 ^ 6359;
                }
                int i15 = i11 - 1;
                fArr[i15] = fArr2[i15];
                return;
            }
            int i16 = (i7 * 2) + i;
            int i17 = i + i7;
            fArr[i16] = fArr2[i17];
            int i18 = i17 + i6;
            fArr[i16 + 1] = fArr2[i18] + fArr2[i18 + 1];
            i7++;
            if (a <= 1468) {
                while (true) {
                    int i19 = a;
                    int i20 = i19 + 65;
                    if (i20 == 86) {
                        a = (i19 >> 14) + i19;
                        break loop1;
                    } else if (i20 == 99) {
                        a = (i19 + i19) >> 5;
                        break;
                    } else if (i20 == 135) {
                        break loop1;
                    } else if (i20 == 137) {
                        a = ((i19 >> n36.LENSSTUDIO_STARTSCREEN_BANNER_CLICK_ACTION_FIELD_NUMBER) % 55) + i19;
                    }
                }
            }
        }
        while (true) {
            a = (a % pf4.APP_TYPE_FIELD_NUMBER) * 98;
        }
    }
}
