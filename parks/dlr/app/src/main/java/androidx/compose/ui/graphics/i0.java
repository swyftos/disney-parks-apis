package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087@\u0018\u0000 ,2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\r\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b'\u0010\"\u001a\u0004\b&\u0010$R\u001a\u0010\u000e\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010\"\u001a\u0004\b(\u0010$R\u001a\u0010\u000b\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\"\u001a\u0004\b*\u0010$\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006-"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "", "Lkotlin/ULong;", "value", "n", "(J)J", "Li2/c;", "colorSpace", "o", "(JLi2/c;)J", "", "alpha", "red", "green", "blue", "p", "(JFFFF)J", "", "z", "(J)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getValue-s-VKNKU", "()J", "v", "(J)Li2/c;", "getColorSpace$annotations", "()V", "x", "(J)F", "getRed$annotations", "w", "getGreen$annotations", "u", "getBlue$annotations", "t", "getAlpha$annotations", "b", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 2 ColorSpaces.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaces\n+ 3 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,659:1\n360#2:660\n578#3,12:661\n590#3,17:674\n578#3,12:691\n590#3,17:704\n578#3,12:721\n590#3,17:734\n22#4:673\n22#4:703\n22#4:733\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color\n*L\n123#1:660\n156#1:661,12\n156#1:674,17\n177#1:691,12\n177#1:704,17\n198#1:721,12\n198#1:734,17\n156#1:673\n177#1:703\n198#1:733\n*E\n"})
public final class i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f5153c = k0.d(4278190080L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f5154d = k0.d(4282664004L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f5155e = k0.d(4287137928L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f5156f = k0.d(4291611852L);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f5157g = k0.d(4294967295L);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f5158h = k0.d(4294901760L);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f5159i = k0.d(4278255360L);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f5160j = k0.d(4278190335L);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f5161k = k0.d(4294967040L);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f5162l = k0.d(4278255615L);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f5163m = k0.d(4294902015L);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f5164n = k0.b(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f5165o = k0.a(0.0f, 0.0f, 0.0f, 0.0f, i2.k.f16050a.I());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long value;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.i0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR \u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR \u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\bR \u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010\bR \u0010%\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0006\u0012\u0004\b'\u0010\u0003\u001a\u0004\b&\u0010\bR \u0010(\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\u0006\u0012\u0004\b*\u0010\u0003\u001a\u0004\b)\u0010\b¨\u0006+"}, d2 = {"Landroidx/compose/ui/graphics/i0$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "Black", "J", "a", "()J", "getBlack-0d7_KjU$annotations", "DarkGray", "d", "getDarkGray-0d7_KjU$annotations", "Gray", "e", "getGray-0d7_KjU$annotations", "LightGray", "g", "getLightGray-0d7_KjU$annotations", "White", "k", "getWhite-0d7_KjU$annotations", "Red", "h", "getRed-0d7_KjU$annotations", "Green", "f", "getGreen-0d7_KjU$annotations", "Blue", "b", "getBlue-0d7_KjU$annotations", "Yellow", "l", "getYellow-0d7_KjU$annotations", "Cyan", "c", "getCyan-0d7_KjU$annotations", "Transparent", "i", "getTransparent-0d7_KjU$annotations", "Unspecified", "j", "getUnspecified-0d7_KjU$annotations", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color$Companion\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n*L\n1#1,659:1\n34#2,4:660\n34#2,4:664\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color$Companion\n*L\n310#1:660,4\n343#1:664,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return i0.f5153c;
        }

        public final long b() {
            return i0.f5160j;
        }

        public final long c() {
            return i0.f5162l;
        }

        public final long d() {
            return i0.f5154d;
        }

        public final long e() {
            return i0.f5155e;
        }

        public final long f() {
            return i0.f5159i;
        }

        public final long g() {
            return i0.f5156f;
        }

        public final long h() {
            return i0.f5158h;
        }

        public final long i() {
            return i0.f5164n;
        }

        public final long j() {
            return i0.f5165o;
        }

        public final long k() {
            return i0.f5157g;
        }

        public final long l() {
            return i0.f5161k;
        }

        private Companion() {
        }
    }

    private /* synthetic */ i0(long j6) {
        this.value = j6;
    }

    public static final /* synthetic */ i0 m(long j6) {
        return new i0(j6);
    }

    public static long n(long j6) {
        return j6;
    }

    public static final long o(long j6, @NotNull i2.c cVar) {
        return i2.d.i(v(j6), cVar, 0, 2, null).a(j6);
    }

    public static final long p(long j6, float f6, float f7, float f8, float f9) {
        return k0.a(f7, f8, f9, f6, v(j6));
    }

    public static /* synthetic */ long q(long j6, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = t(j6);
        }
        float f10 = f6;
        if ((i6 & 2) != 0) {
            f7 = x(j6);
        }
        float f11 = f7;
        if ((i6 & 4) != 0) {
            f8 = w(j6);
        }
        float f12 = f8;
        if ((i6 & 8) != 0) {
            f9 = u(j6);
        }
        return p(j6, f10, f11, f12, f9);
    }

    public static boolean r(long j6, Object obj) {
        return (obj instanceof i0) && j6 == ((i0) obj).getValue();
    }

    public static final boolean s(long j6, long j7) {
        return ULong.equals-impl0(j6, j7);
    }

    public static final float t(long j6) {
        float fUlongToDouble;
        float f6;
        if (ULong.constructor-impl(63 & j6) == 0) {
            fUlongToDouble = (float) UnsignedKt.ulongToDouble(ULong.constructor-impl(ULong.constructor-impl(j6 >>> 56) & 255));
            f6 = 255.0f;
        } else {
            fUlongToDouble = (float) UnsignedKt.ulongToDouble(ULong.constructor-impl(ULong.constructor-impl(j6 >>> 6) & 1023));
            f6 = 1023.0f;
        }
        return fUlongToDouble / f6;
    }

    public static final float u(long j6) {
        int i6;
        int i7;
        int i8;
        if (ULong.constructor-impl(63 & j6) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.constructor-impl(ULong.constructor-impl(j6 >>> 32) & 255))) / 255.0f;
        }
        short s5 = (short) ULong.constructor-impl(ULong.constructor-impl(j6 >>> 16) & 65535);
        int i9 = Short.MIN_VALUE & s5;
        int i10 = ((65535 & s5) >>> 10) & 31;
        int i11 = s5 & 1023;
        if (i10 != 0) {
            int i12 = i11 << 13;
            if (i10 == 31) {
                i6 = 255;
                if (i12 != 0) {
                    i12 |= 4194304;
                }
            } else {
                i6 = i10 + 112;
            }
            int i13 = i6;
            i7 = i12;
            i8 = i13;
        } else {
            if (i11 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i11 + 1056964608) - u0.f5241a;
                return i9 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i8 = 0;
            i7 = 0;
        }
        return Float.intBitsToFloat((i8 << 23) | (i9 << 16) | i7);
    }

    @NotNull
    public static final i2.c v(long j6) {
        i2.k kVar = i2.k.f16050a;
        return kVar.v()[(int) ULong.constructor-impl(j6 & 63)];
    }

    public static final float w(long j6) {
        int i6;
        int i7;
        int i8;
        if (ULong.constructor-impl(63 & j6) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.constructor-impl(ULong.constructor-impl(j6 >>> 40) & 255))) / 255.0f;
        }
        short s5 = (short) ULong.constructor-impl(ULong.constructor-impl(j6 >>> 32) & 65535);
        int i9 = Short.MIN_VALUE & s5;
        int i10 = ((65535 & s5) >>> 10) & 31;
        int i11 = s5 & 1023;
        if (i10 != 0) {
            int i12 = i11 << 13;
            if (i10 == 31) {
                i6 = 255;
                if (i12 != 0) {
                    i12 |= 4194304;
                }
            } else {
                i6 = i10 + 112;
            }
            int i13 = i6;
            i7 = i12;
            i8 = i13;
        } else {
            if (i11 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i11 + 1056964608) - u0.f5241a;
                return i9 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i8 = 0;
            i7 = 0;
        }
        return Float.intBitsToFloat((i8 << 23) | (i9 << 16) | i7);
    }

    public static final float x(long j6) {
        int i6;
        int i7;
        int i8;
        if (ULong.constructor-impl(63 & j6) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.constructor-impl(ULong.constructor-impl(j6 >>> 48) & 255))) / 255.0f;
        }
        short s5 = (short) ULong.constructor-impl(ULong.constructor-impl(j6 >>> 48) & 65535);
        int i9 = Short.MIN_VALUE & s5;
        int i10 = ((65535 & s5) >>> 10) & 31;
        int i11 = s5 & 1023;
        if (i10 != 0) {
            int i12 = i11 << 13;
            if (i10 == 31) {
                i6 = 255;
                if (i12 != 0) {
                    i12 |= 4194304;
                }
            } else {
                i6 = i10 + 112;
            }
            int i13 = i6;
            i7 = i12;
            i8 = i13;
        } else {
            if (i11 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i11 + 1056964608) - u0.f5241a;
                return i9 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i8 = 0;
            i7 = 0;
        }
        return Float.intBitsToFloat((i8 << 23) | (i9 << 16) | i7);
    }

    public static int y(long j6) {
        return ULong.hashCode-impl(j6);
    }

    @NotNull
    public static String z(long j6) {
        return "Color(" + x(j6) + ", " + w(j6) + ", " + u(j6) + ", " + t(j6) + ", " + v(j6).getName() + ')';
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        return r(this.value, other);
    }

    public int hashCode() {
        return y(this.value);
    }

    @NotNull
    public String toString() {
        return z(this.value);
    }
}
