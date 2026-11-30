package androidx.compose.ui.graphics;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\u001a;\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\t\u001a\u0019\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0012\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u000b2\b\b\u0001\u0010\u0002\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u000b2\b\b\u0003\u0010\u0004\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0001\u0010\u0016\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u0000*\u00020\u0007H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u000b*\u00020\u0007H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"", "red", "green", "blue", "alpha", "Li2/c;", "colorSpace", "Landroidx/compose/ui/graphics/i0;", "a", "(FFFFLi2/c;)J", "f", "", "color", "b", "(I)J", "", "d", "(J)J", "c", "(IIII)J", "start", "stop", "fraction", "h", "(JJF)J", "background", "g", "(JJ)J", "i", "(J)F", "j", "(J)I", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n+ 4 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n*L\n1#1,659:1\n583#1:986\n583#1:987\n583#1:988\n635#1:1003\n65#2,10:660\n65#2,10:670\n65#2,10:680\n65#2,10:690\n65#2,10:708\n65#2,10:756\n65#2,10:804\n65#2,10:852\n65#2,10:976\n65#2,10:993\n34#3,4:700\n34#3,4:704\n34#3,4:989\n535#4,38:718\n535#4,38:766\n535#4,38:814\n535#4,38:862\n535#4,38:900\n535#4,38:938\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n568#1:986\n569#1:987\n570#1:988\n646#1:1003\n387#1:660,10\n388#1:670,10\n389#1:680,10\n390#1:690,10\n403#1:708,10\n404#1:756,10\n405#1:804,10\n406#1:852,10\n537#1:976,10\n617#1:993,10\n394#1:700,4\n399#1:704,4\n607#1:989,4\n403#1:718,38\n404#1:766,38\n405#1:814,38\n441#1:862,38\n442#1:900,38\n443#1:938,38\n*E\n"})
public final class k0 {
    /* JADX WARN: Code duplicated, block: B:100:0x0144  */
    /* JADX WARN: Code duplicated, block: B:101:0x0147  */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0157  */
    /* JADX WARN: Code duplicated, block: B:110:0x016f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0176  */
    /* JADX WARN: Code duplicated, block: B:117:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0185  */
    /* JADX WARN: Code duplicated, block: B:120:0x018a  */
    /* JADX WARN: Code duplicated, block: B:122:0x018e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0196  */
    /* JADX WARN: Code duplicated, block: B:127:0x019f  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0123  */
    /* JADX WARN: Code duplicated, block: B:89:0x0126  */
    /* JADX WARN: Code duplicated, block: B:91:0x0129  */
    /* JADX WARN: Code duplicated, block: B:93:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0135  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e  */
    public static final long a(float f6, float f7, float f8, float f9, @NotNull i2.c cVar) {
        int i6;
        int i7;
        int i8;
        float f10;
        float fE;
        int iFloatToRawIntBits;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f11;
        float fE2;
        int iFloatToRawIntBits2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        float f12;
        if (cVar.getIsSrgb()) {
            float f13 = f9 < 0.0f ? 0.0f : f9;
            if (f13 > 1.0f) {
                f13 = 1.0f;
            }
            int i25 = ((int) ((f13 * 255.0f) + 0.5f)) << 24;
            float f14 = f6 < 0.0f ? 0.0f : f6;
            if (f14 > 1.0f) {
                f14 = 1.0f;
            }
            int i26 = i25 | (((int) ((f14 * 255.0f) + 0.5f)) << 16);
            float f15 = f7 < 0.0f ? 0.0f : f7;
            if (f15 > 1.0f) {
                f15 = 1.0f;
            }
            int i27 = i26 | (((int) ((f15 * 255.0f) + 0.5f)) << 8);
            f12 = f8 >= 0.0f ? f8 : 0.0f;
            return i0.n(ULong.constructor-impl(ULong.constructor-impl(i27 | ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 255.0f) + 0.5f))) << 32));
        }
        int i28 = 0;
        if (!(cVar.c() == 3)) {
            c1.a("Color only works with ColorSpaces with 3 components");
        }
        int iD = cVar.getId();
        if (!(iD != -1)) {
            c1.a("Unknown color space, please use a color space in ColorSpaces");
        }
        float f16 = cVar.f(0);
        float fE3 = cVar.e(0);
        if (f6 >= f16) {
            f16 = f6;
        }
        if (f16 <= fE3) {
            fE3 = f16;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fE3);
        int i29 = iFloatToRawIntBits3 >>> 31;
        int i30 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i31 = iFloatToRawIntBits3 & 8388607;
        if (i30 == 255) {
            i7 = i31 != 0 ? 512 : 0;
            i6 = 31;
        } else {
            i6 = i30 - 112;
            if (i6 >= 31) {
                i7 = 0;
                i6 = 49;
            } else {
                if (i6 > 0) {
                    int i32 = i31 >> 13;
                    if ((iFloatToRawIntBits3 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i8 = (((i6 << 10) | i32) + 1) | (i29 << 15);
                    } else {
                        i7 = i32;
                    }
                    short s5 = (short) i8;
                    f10 = cVar.f(1);
                    fE = cVar.e(1);
                    if (f7 >= f10) {
                        f10 = f7;
                    }
                    if (f10 <= fE) {
                        fE = f10;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fE);
                    i9 = iFloatToRawIntBits >>> 31;
                    i10 = (iFloatToRawIntBits >>> 23) & 255;
                    i11 = iFloatToRawIntBits & 8388607;
                    if (i10 == 255) {
                        if (i11 != 0) {
                            i14 = 512;
                        } else {
                            i14 = 0;
                        }
                        i12 = 31;
                    } else {
                        i12 = i10 - 112;
                        if (i12 >= 31) {
                            i14 = 0;
                            i12 = 49;
                        } else {
                            if (i12 <= 0) {
                                i13 = i11 >> 13;
                                if ((iFloatToRawIntBits & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i15 = (((i12 << 10) | i13) + 1) | (i9 << 15);
                                } else {
                                    i14 = i13;
                                }
                                short s6 = (short) i15;
                                f11 = cVar.f(2);
                                fE2 = cVar.e(2);
                                if (f8 >= f11) {
                                    f11 = f8;
                                }
                                if (f11 <= fE2) {
                                    fE2 = f11;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fE2);
                                i17 = iFloatToRawIntBits2 >>> 31;
                                i18 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i19 = 8388607 & iFloatToRawIntBits2;
                                if (i18 == 255) {
                                    i22 = i19 != 0 ? 512 : 0;
                                    i28 = 31;
                                } else {
                                    i20 = i18 - 112;
                                    if (i20 >= 31) {
                                        i22 = 0;
                                        i28 = 49;
                                    } else {
                                        if (i20 <= 0) {
                                            i21 = i19 >> 13;
                                            if ((iFloatToRawIntBits2 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                                i23 = (((i20 << 10) | i21) + 1) | (i17 << 15);
                                            } else {
                                                i22 = i21;
                                                i28 = i20;
                                            }
                                            short s7 = (short) i23;
                                            f12 = f9 >= 0.0f ? f9 : 0.0f;
                                            return i0.n(ULong.constructor-impl((((long) iD) & 63) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((65535 & ((long) s7)) << 16) | ((((long) ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                                        }
                                        if (i20 >= -10) {
                                            i24 = (i19 | 8388608) >> (1 - i20);
                                            if ((i24 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                                i24 += 8192;
                                            }
                                            i22 = i24 >> 13;
                                        } else {
                                            i22 = 0;
                                        }
                                    }
                                }
                                i23 = i22 | (i17 << 15) | (i28 << 10);
                                short s8 = (short) i23;
                                if (f9 >= 0.0f) {
                                }
                                return i0.n(ULong.constructor-impl((((long) iD) & 63) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((65535 & ((long) s8)) << 16) | ((((long) ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                            }
                            if (i12 >= -10) {
                                i16 = (i11 | 8388608) >> (1 - i12);
                                if ((i16 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i16 += 8192;
                                }
                                i14 = i16 >> 13;
                                i12 = 0;
                            } else {
                                i14 = 0;
                                i12 = 0;
                            }
                        }
                    }
                    i15 = i14 | (i9 << 15) | (i12 << 10);
                    short s9 = (short) i15;
                    f11 = cVar.f(2);
                    fE2 = cVar.e(2);
                    if (f8 >= f11) {
                        f11 = f8;
                    }
                    if (f11 <= fE2) {
                        fE2 = f11;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fE2);
                    i17 = iFloatToRawIntBits2 >>> 31;
                    i18 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i19 = 8388607 & iFloatToRawIntBits2;
                    if (i18 == 255) {
                        i22 = i19 != 0 ? 512 : 0;
                        i28 = 31;
                    } else {
                        i20 = i18 - 112;
                        if (i20 >= 31) {
                            i22 = 0;
                            i28 = 49;
                        } else {
                            if (i20 <= 0) {
                                i21 = i19 >> 13;
                                if ((iFloatToRawIntBits2 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i23 = (((i20 << 10) | i21) + 1) | (i17 << 15);
                                } else {
                                    i22 = i21;
                                    i28 = i20;
                                }
                                short s10 = (short) i23;
                                if (f9 >= 0.0f) {
                                }
                                return i0.n(ULong.constructor-impl((((long) iD) & 63) | ((((long) s5) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((65535 & ((long) s10)) << 16) | ((((long) ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                            }
                            if (i20 >= -10) {
                                i24 = (i19 | 8388608) >> (1 - i20);
                                if ((i24 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i24 += 8192;
                                }
                                i22 = i24 >> 13;
                            } else {
                                i22 = 0;
                            }
                        }
                    }
                    i23 = i22 | (i17 << 15) | (i28 << 10);
                    short s11 = (short) i23;
                    if (f9 >= 0.0f) {
                    }
                    return i0.n(ULong.constructor-impl((((long) iD) & 63) | ((((long) s5) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((65535 & ((long) s11)) << 16) | ((((long) ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                }
                if (i6 >= -10) {
                    int i33 = (i31 | 8388608) >> (1 - i6);
                    if ((i33 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i33 += 8192;
                    }
                    i7 = i33 >> 13;
                    i6 = 0;
                } else {
                    i7 = 0;
                    i6 = 0;
                }
            }
        }
        i8 = i7 | (i29 << 15) | (i6 << 10);
        short s12 = (short) i8;
        f10 = cVar.f(1);
        fE = cVar.e(1);
        if (f7 >= f10) {
            f10 = f7;
        }
        if (f10 <= fE) {
            fE = f10;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fE);
        i9 = iFloatToRawIntBits >>> 31;
        i10 = (iFloatToRawIntBits >>> 23) & 255;
        i11 = iFloatToRawIntBits & 8388607;
        if (i10 == 255) {
            if (i11 != 0) {
                i14 = 512;
            } else {
                i14 = 0;
            }
            i12 = 31;
        } else {
            i12 = i10 - 112;
            if (i12 >= 31) {
                i14 = 0;
                i12 = 49;
            } else {
                if (i12 <= 0) {
                    i13 = i11 >> 13;
                    if ((iFloatToRawIntBits & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i15 = (((i12 << 10) | i13) + 1) | (i9 << 15);
                    } else {
                        i14 = i13;
                    }
                    short s13 = (short) i15;
                    f11 = cVar.f(2);
                    fE2 = cVar.e(2);
                    if (f8 >= f11) {
                        f11 = f8;
                    }
                    if (f11 <= fE2) {
                        fE2 = f11;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fE2);
                    i17 = iFloatToRawIntBits2 >>> 31;
                    i18 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i19 = 8388607 & iFloatToRawIntBits2;
                    if (i18 == 255) {
                        i22 = i19 != 0 ? 512 : 0;
                        i28 = 31;
                    } else {
                        i20 = i18 - 112;
                        if (i20 >= 31) {
                            i22 = 0;
                            i28 = 49;
                        } else {
                            if (i20 <= 0) {
                                i21 = i19 >> 13;
                                if ((iFloatToRawIntBits2 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i23 = (((i20 << 10) | i21) + 1) | (i17 << 15);
                                } else {
                                    i22 = i21;
                                    i28 = i20;
                                }
                                short s14 = (short) i23;
                                if (f9 >= 0.0f) {
                                }
                                return i0.n(ULong.constructor-impl((((long) iD) & 63) | ((((long) s12) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((65535 & ((long) s14)) << 16) | ((((long) ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                            }
                            if (i20 >= -10) {
                                i24 = (i19 | 8388608) >> (1 - i20);
                                if ((i24 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i24 += 8192;
                                }
                                i22 = i24 >> 13;
                            } else {
                                i22 = 0;
                            }
                        }
                    }
                    i23 = i22 | (i17 << 15) | (i28 << 10);
                    short s15 = (short) i23;
                    if (f9 >= 0.0f) {
                    }
                    return i0.n(ULong.constructor-impl((((long) iD) & 63) | ((((long) s12) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((65535 & ((long) s15)) << 16) | ((((long) ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                }
                if (i12 >= -10) {
                    i16 = (i11 | 8388608) >> (1 - i12);
                    if ((i16 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i16 += 8192;
                    }
                    i14 = i16 >> 13;
                    i12 = 0;
                } else {
                    i14 = 0;
                    i12 = 0;
                }
            }
        }
        i15 = i14 | (i9 << 15) | (i12 << 10);
        short s16 = (short) i15;
        f11 = cVar.f(2);
        fE2 = cVar.e(2);
        if (f8 >= f11) {
            f11 = f8;
        }
        if (f11 <= fE2) {
            fE2 = f11;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fE2);
        i17 = iFloatToRawIntBits2 >>> 31;
        i18 = (iFloatToRawIntBits2 >>> 23) & 255;
        i19 = 8388607 & iFloatToRawIntBits2;
        if (i18 == 255) {
            i22 = i19 != 0 ? 512 : 0;
            i28 = 31;
        } else {
            i20 = i18 - 112;
            if (i20 >= 31) {
                i22 = 0;
                i28 = 49;
            } else {
                if (i20 <= 0) {
                    i21 = i19 >> 13;
                    if ((iFloatToRawIntBits2 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i23 = (((i20 << 10) | i21) + 1) | (i17 << 15);
                    } else {
                        i22 = i21;
                        i28 = i20;
                    }
                    short s17 = (short) i23;
                    if (f9 >= 0.0f) {
                    }
                    return i0.n(ULong.constructor-impl((((long) iD) & 63) | ((((long) s12) & 65535) << 48) | ((((long) s16) & 65535) << 32) | ((65535 & ((long) s17)) << 16) | ((((long) ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                }
                if (i20 >= -10) {
                    i24 = (i19 | 8388608) >> (1 - i20);
                    if ((i24 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i24 += 8192;
                    }
                    i22 = i24 >> 13;
                } else {
                    i22 = 0;
                }
            }
        }
        i23 = i22 | (i17 << 15) | (i28 << 10);
        short s18 = (short) i23;
        if (f9 >= 0.0f) {
        }
        return i0.n(ULong.constructor-impl((((long) iD) & 63) | ((((long) s12) & 65535) << 48) | ((((long) s16) & 65535) << 32) | ((65535 & ((long) s18)) << 16) | ((((long) ((int) (((f12 <= 1.0f ? f12 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
    }

    public static final long b(int i6) {
        return i0.n(ULong.constructor-impl(ULong.constructor-impl(i6) << 32));
    }

    public static final long c(int i6, int i7, int i8, int i9) {
        return b(((i6 & 255) << 16) | ((i9 & 255) << 24) | ((i7 & 255) << 8) | (i8 & 255));
    }

    public static final long d(long j6) {
        return i0.n(ULong.constructor-impl(j6 << 32));
    }

    public static /* synthetic */ long e(int i6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            i9 = 255;
        }
        return c(i6, i7, i8, i9);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0103  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:70:0x011c  */
    public static final long f(float f6, float f7, float f8, float f9, @NotNull i2.c cVar) {
        int i6;
        int i7;
        int i8;
        int iFloatToRawIntBits;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iFloatToRawIntBits2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        if (cVar.getIsSrgb()) {
            return i0.n(ULong.constructor-impl(ULong.constructor-impl((((((int) ((f9 * 255.0f) + 0.5f)) << 24) | (((int) ((f6 * 255.0f) + 0.5f)) << 16)) | (((int) ((f7 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f8) + 0.5f))) << 32));
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f6);
        int i23 = iFloatToRawIntBits3 >>> 31;
        int i24 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i25 = iFloatToRawIntBits3 & 8388607;
        int i26 = 49;
        int i27 = 0;
        if (i24 == 255) {
            i7 = i25 != 0 ? 512 : 0;
            i6 = 31;
        } else {
            i6 = i24 - 112;
            if (i6 >= 31) {
                i6 = 49;
                i7 = 0;
            } else {
                if (i6 > 0) {
                    int i28 = i25 >> 13;
                    if ((iFloatToRawIntBits3 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i8 = (((i6 << 10) | i28) + 1) | (i23 << 15);
                    } else {
                        i7 = i28;
                    }
                    short s5 = (short) i8;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f7);
                    i9 = iFloatToRawIntBits >>> 31;
                    i10 = (iFloatToRawIntBits >>> 23) & 255;
                    i11 = iFloatToRawIntBits & 8388607;
                    if (i10 == 255) {
                        if (i11 != 0) {
                            i14 = 512;
                        } else {
                            i14 = 0;
                        }
                        i12 = 31;
                    } else {
                        i12 = i10 - 112;
                        if (i12 >= 31) {
                            i12 = 49;
                            i14 = 0;
                        } else {
                            if (i12 <= 0) {
                                i13 = i11 >> 13;
                                if ((iFloatToRawIntBits & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i15 = (((i12 << 10) | i13) + 1) | (i9 << 15);
                                } else {
                                    i14 = i13;
                                }
                                short s6 = (short) i15;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                                i17 = iFloatToRawIntBits2 >>> 31;
                                i18 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i19 = 8388607 & iFloatToRawIntBits2;
                                if (i18 == 255) {
                                    i20 = i18 - 112;
                                    if (i20 < 31) {
                                        if (i20 <= 0) {
                                            i27 = i19 >> 13;
                                            if ((iFloatToRawIntBits2 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                                i21 = (((i20 << 10) | i27) + 1) | (i17 << 15);
                                            } else {
                                                i26 = i20;
                                            }
                                        } else if (i20 >= -10) {
                                            i22 = (i19 | 8388608) >> (1 - i20);
                                            if ((i22 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                                i22 += 8192;
                                            }
                                            i26 = 0;
                                            i27 = i22 >> 13;
                                        } else {
                                            i26 = 0;
                                        }
                                    }
                                    return i0.n(ULong.constructor-impl(((((long) ((short) i21)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.getId()) & 63)));
                                }
                                i27 = i19 == 0 ? 0 : 512;
                                i26 = 31;
                                i21 = (i17 << 15) | (i26 << 10) | i27;
                                return i0.n(ULong.constructor-impl(((((long) ((short) i21)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.getId()) & 63)));
                            }
                            if (i12 >= -10) {
                                i16 = (i11 | 8388608) >> (1 - i12);
                                if ((i16 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i16 += 8192;
                                }
                                i14 = i16 >> 13;
                                i12 = 0;
                            } else {
                                i14 = 0;
                                i12 = 0;
                            }
                        }
                    }
                    i15 = i14 | (i9 << 15) | (i12 << 10);
                    short s7 = (short) i15;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                    i17 = iFloatToRawIntBits2 >>> 31;
                    i18 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i19 = 8388607 & iFloatToRawIntBits2;
                    if (i18 == 255) {
                        i20 = i18 - 112;
                        if (i20 < 31) {
                            if (i20 <= 0) {
                                i27 = i19 >> 13;
                                if ((iFloatToRawIntBits2 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i21 = (((i20 << 10) | i27) + 1) | (i17 << 15);
                                } else {
                                    i26 = i20;
                                }
                            } else if (i20 >= -10) {
                                i22 = (i19 | 8388608) >> (1 - i20);
                                if ((i22 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i22 += 8192;
                                }
                                i26 = 0;
                                i27 = i22 >> 13;
                            } else {
                                i26 = 0;
                            }
                        }
                        return i0.n(ULong.constructor-impl(((((long) ((short) i21)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s7) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.getId()) & 63)));
                    }
                    i27 = i19 == 0 ? 0 : 512;
                    i26 = 31;
                    i21 = (i17 << 15) | (i26 << 10) | i27;
                    return i0.n(ULong.constructor-impl(((((long) ((short) i21)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s7) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.getId()) & 63)));
                }
                if (i6 >= -10) {
                    int i29 = (i25 | 8388608) >> (1 - i6);
                    if ((i29 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i29 += 8192;
                    }
                    i7 = i29 >> 13;
                    i6 = 0;
                } else {
                    i7 = 0;
                    i6 = 0;
                }
            }
        }
        i8 = i7 | (i23 << 15) | (i6 << 10);
        short s8 = (short) i8;
        iFloatToRawIntBits = Float.floatToRawIntBits(f7);
        i9 = iFloatToRawIntBits >>> 31;
        i10 = (iFloatToRawIntBits >>> 23) & 255;
        i11 = iFloatToRawIntBits & 8388607;
        if (i10 == 255) {
            if (i11 != 0) {
                i14 = 512;
            } else {
                i14 = 0;
            }
            i12 = 31;
        } else {
            i12 = i10 - 112;
            if (i12 >= 31) {
                i12 = 49;
                i14 = 0;
            } else {
                if (i12 <= 0) {
                    i13 = i11 >> 13;
                    if ((iFloatToRawIntBits & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i15 = (((i12 << 10) | i13) + 1) | (i9 << 15);
                    } else {
                        i14 = i13;
                    }
                    short s9 = (short) i15;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                    i17 = iFloatToRawIntBits2 >>> 31;
                    i18 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i19 = 8388607 & iFloatToRawIntBits2;
                    if (i18 == 255) {
                        i20 = i18 - 112;
                        if (i20 < 31) {
                            if (i20 <= 0) {
                                i27 = i19 >> 13;
                                if ((iFloatToRawIntBits2 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i21 = (((i20 << 10) | i27) + 1) | (i17 << 15);
                                } else {
                                    i26 = i20;
                                }
                            } else if (i20 >= -10) {
                                i22 = (i19 | 8388608) >> (1 - i20);
                                if ((i22 & NotificationCompat.FLAG_BUBBLE) != 0) {
                                    i22 += 8192;
                                }
                                i26 = 0;
                                i27 = i22 >> 13;
                            } else {
                                i26 = 0;
                            }
                        }
                        return i0.n(ULong.constructor-impl(((((long) ((short) i21)) & 65535) << 16) | ((((long) s8) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.getId()) & 63)));
                    }
                    i27 = i19 == 0 ? 0 : 512;
                    i26 = 31;
                    i21 = (i17 << 15) | (i26 << 10) | i27;
                    return i0.n(ULong.constructor-impl(((((long) ((short) i21)) & 65535) << 16) | ((((long) s8) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.getId()) & 63)));
                }
                if (i12 >= -10) {
                    i16 = (i11 | 8388608) >> (1 - i12);
                    if ((i16 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i16 += 8192;
                    }
                    i14 = i16 >> 13;
                    i12 = 0;
                } else {
                    i14 = 0;
                    i12 = 0;
                }
            }
        }
        i15 = i14 | (i9 << 15) | (i12 << 10);
        short s10 = (short) i15;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
        i17 = iFloatToRawIntBits2 >>> 31;
        i18 = (iFloatToRawIntBits2 >>> 23) & 255;
        i19 = 8388607 & iFloatToRawIntBits2;
        if (i18 == 255) {
            i20 = i18 - 112;
            if (i20 < 31) {
                if (i20 <= 0) {
                    i27 = i19 >> 13;
                    if ((iFloatToRawIntBits2 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i21 = (((i20 << 10) | i27) + 1) | (i17 << 15);
                    } else {
                        i26 = i20;
                    }
                } else if (i20 >= -10) {
                    i22 = (i19 | 8388608) >> (1 - i20);
                    if ((i22 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        i22 += 8192;
                    }
                    i26 = 0;
                    i27 = i22 >> 13;
                } else {
                    i26 = 0;
                }
            }
            return i0.n(ULong.constructor-impl(((((long) ((short) i21)) & 65535) << 16) | ((((long) s8) & 65535) << 48) | ((((long) s10) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.getId()) & 63)));
        }
        i27 = i19 == 0 ? 0 : 512;
        i26 = 31;
        i21 = (i17 << 15) | (i26 << 10) | i27;
        return i0.n(ULong.constructor-impl(((((long) ((short) i21)) & 65535) << 16) | ((((long) s8) & 65535) << 48) | ((((long) s10) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f9, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.getId()) & 63)));
    }

    public static final long g(long j6, long j7) {
        long jO = i0.o(j6, i0.v(j7));
        float fT = i0.t(j7);
        float fT2 = i0.t(jO);
        float f6 = 1.0f - fT2;
        float f7 = (fT * f6) + fT2;
        return f(f7 == 0.0f ? 0.0f : ((i0.x(jO) * fT2) + ((i0.x(j7) * fT) * f6)) / f7, f7 == 0.0f ? 0.0f : ((i0.w(jO) * fT2) + ((i0.w(j7) * fT) * f6)) / f7, f7 != 0.0f ? ((i0.u(jO) * fT2) + ((i0.u(j7) * fT) * f6)) / f7 : 0.0f, f7, i0.v(j7));
    }

    public static final long h(long j6, long j7, float f6) {
        i2.c cVarD = i2.k.f16050a.D();
        long jO = i0.o(j6, cVarD);
        long jO2 = i0.o(j7, cVarD);
        float fT = i0.t(jO);
        float fX = i0.x(jO);
        float fW = i0.w(jO);
        float fU = i0.u(jO);
        float fT2 = i0.t(jO2);
        float fX2 = i0.x(jO2);
        float fW2 = i0.w(jO2);
        float fU2 = i0.u(jO2);
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        return i0.o(f(z3.c.b(fX, fX2, f6), z3.c.b(fW, fW2, f6), z3.c.b(fU, fU2, f6), z3.c.b(fT, fT2, f6), cVarD), i0.v(j7));
    }

    public static final float i(long j6) {
        i2.c cVarV = i0.v(j6);
        if (!i2.b.e(cVarV.getModel(), i2.b.INSTANCE.b())) {
            c1.a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) i2.b.h(cVarV.getModel())));
        }
        Intrinsics.checkNotNull(cVarV, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        i2.n nVarA = ((i2.f0) cVarV).getEotfFunc();
        float fA = (float) ((nVarA.a(i0.x(j6)) * 0.2126d) + (nVarA.a(i0.w(j6)) * 0.7152d) + (nVarA.a(i0.u(j6)) * 0.0722d));
        if (fA < 0.0f) {
            fA = 0.0f;
        }
        if (fA > 1.0f) {
            return 1.0f;
        }
        return fA;
    }

    public static final int j(long j6) {
        return (int) ULong.constructor-impl(i0.o(j6, i2.k.f16050a.G()) >>> 32);
    }
}
