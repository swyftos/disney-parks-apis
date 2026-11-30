package x3;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\n\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010!\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010#\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u001a\u0010&\u001a\u00020\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0019\u001a\u0004\b$\u0010 R\u001a\u0010)\u001a\u00020\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0019\u001a\u0004\b'\u0010 R\u001a\u0010,\u001a\u00020\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0019\u001a\u0004\b*\u0010 \u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006-"}, d2 = {"Lx3/b;", "", "", "value", "b", "(J)J", "", "minWidth", "maxWidth", "minHeight", "maxHeight", "c", "(JIIII)J", "", "q", "(J)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getValue$annotations", "()V", "n", "(J)I", "l", "m", "k", "h", "(J)Z", "hasBoundedWidth", "g", "hasBoundedHeight", "j", "getHasFixedWidth$annotations", "hasFixedWidth", "i", "getHasFixedHeight$annotations", "hasFixedHeight", "p", "isZero$annotations", "isZero", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/Constraints\n+ 2 Constraints.kt\nandroidx/compose/ui/unit/ConstraintsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,634:1\n67#1:635\n67#1:638\n67#1:641\n67#1:645\n67#1:649\n67#1:652\n67#1:656\n67#1:660\n67#1:664\n618#2:636\n630#2:637\n618#2:639\n630#2:640\n618#2:642\n633#2:643\n627#2:644\n618#2:646\n633#2:647\n627#2:648\n618#2:650\n630#2:651\n618#2:653\n633#2:654\n627#2:655\n618#2:657\n630#2:658\n618#2:661\n633#2:662\n627#2:663\n618#2:665\n630#2:666\n627#2:667\n633#2:668\n1#3:659\n38#4,4:669\n*S KotlinDebug\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/Constraints\n*L\n72#1:635\n82#1:638\n90#1:641\n102#1:645\n116#1:649\n127#1:652\n137#1:656\n148#1:660\n166#1:664\n72#1:636\n72#1:637\n82#1:639\n82#1:640\n90#1:642\n91#1:643\n92#1:644\n102#1:646\n103#1:647\n104#1:648\n116#1:650\n116#1:651\n127#1:653\n128#1:654\n129#1:655\n137#1:657\n137#1:658\n148#1:661\n149#1:662\n150#1:663\n166#1:665\n167#1:666\n168#1:667\n169#1:668\n185#1:669,4\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long value;

    /* JADX INFO: renamed from: x3.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000bJ/\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lx3/b$a;", "", "<init>", "()V", "", "width", "height", "Lx3/b;", "c", "(II)J", "e", "(I)J", "d", "minWidth", "maxWidth", "minHeight", "maxHeight", "b", "(IIII)J", "a", "Infinity", "I", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/Constraints$Companion\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n+ 3 Constraints.kt\nandroidx/compose/ui/unit/ConstraintsKt\n*L\n1#1,634:1\n38#2,4:635\n38#2,4:639\n38#2,4:643\n465#3,6:647\n465#3,6:653\n*S KotlinDebug\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/Constraints$Companion\n*L\n224#1:635,4\n231#1:639,4\n243#1:643,4\n305#1:647,6\n341#1:653,6\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final long a(int minWidth, int maxWidth, int minHeight, int maxHeight) throws KotlinNothingValueException {
            int i6 = 262142;
            int iMin = Math.min(minHeight, 262142);
            int iMin2 = maxHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(maxHeight, 262142);
            int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
            if (i7 >= 8191) {
                if (i7 < 32767) {
                    i6 = 65534;
                } else if (i7 < 65535) {
                    i6 = 32766;
                } else {
                    if (i7 >= 262143) {
                        c.l(i7);
                        throw new KotlinNothingValueException();
                    }
                    i6 = 8190;
                }
            }
            return c.a(Math.min(i6, minWidth), maxWidth != Integer.MAX_VALUE ? Math.min(i6, maxWidth) : Integer.MAX_VALUE, iMin, iMin2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final long b(int minWidth, int maxWidth, int minHeight, int maxHeight) throws KotlinNothingValueException {
            int i6 = 262142;
            int iMin = Math.min(minWidth, 262142);
            int iMin2 = maxWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(maxWidth, 262142);
            int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
            if (i7 >= 8191) {
                if (i7 < 32767) {
                    i6 = 65534;
                } else if (i7 < 65535) {
                    i6 = 32766;
                } else {
                    if (i7 >= 262143) {
                        c.l(i7);
                        throw new KotlinNothingValueException();
                    }
                    i6 = 8190;
                }
            }
            return c.a(iMin, iMin2, Math.min(i6, minHeight), maxHeight != Integer.MAX_VALUE ? Math.min(i6, maxHeight) : Integer.MAX_VALUE);
        }

        public final long c(int width, int height) {
            if (!((height >= 0) & (width >= 0))) {
                m.a("width and height must be >= 0");
            }
            return c.h(width, width, height, height);
        }

        public final long d(int height) {
            if (!(height >= 0)) {
                m.a("height must be >= 0");
            }
            return c.h(0, Integer.MAX_VALUE, height, height);
        }

        public final long e(int width) {
            if (!(width >= 0)) {
                m.a("width must be >= 0");
            }
            return c.h(width, width, 0, Integer.MAX_VALUE);
        }

        private Companion() {
        }
    }

    private /* synthetic */ b(long j6) {
        this.value = j6;
    }

    public static final /* synthetic */ b a(long j6) {
        return new b(j6);
    }

    public static long b(long j6) {
        return j6;
    }

    public static final long c(long j6, int i6, int i7, int i8, int i9) {
        if (!(i7 >= i6 && i9 >= i8 && i6 >= 0 && i8 >= 0)) {
            m.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return c.h(i6, i7, i8, i9);
    }

    public static /* synthetic */ long d(long j6, int i6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = n(j6);
        }
        int i11 = i6;
        if ((i10 & 2) != 0) {
            i7 = l(j6);
        }
        int i12 = i7;
        if ((i10 & 4) != 0) {
            i8 = m(j6);
        }
        int i13 = i8;
        if ((i10 & 8) != 0) {
            i9 = k(j6);
        }
        return c(j6, i11, i12, i13, i9);
    }

    public static boolean e(long j6, Object obj) {
        return (obj instanceof b) && j6 == ((b) obj).getValue();
    }

    public static final boolean f(long j6, long j7) {
        return j6 == j7;
    }

    public static final boolean g(long j6) {
        int i6 = (int) (3 & j6);
        int i7 = ((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3);
        return (((int) (j6 >> (i7 + 46))) & ((1 << (18 - i7)) - 1)) != 0;
    }

    public static final boolean h(long j6) {
        int i6 = (int) (3 & j6);
        return (((int) (j6 >> 33)) & ((1 << ((((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3)) + 13)) - 1)) != 0;
    }

    public static final boolean i(long j6) {
        int i6 = (int) (3 & j6);
        int i7 = ((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3);
        int i8 = (1 << (18 - i7)) - 1;
        int i9 = ((int) (j6 >> (i7 + 15))) & i8;
        int i10 = ((int) (j6 >> (i7 + 46))) & i8;
        return i9 == (i10 == 0 ? Integer.MAX_VALUE : i10 - 1);
    }

    public static final boolean j(long j6) {
        int i6 = (int) (3 & j6);
        int i7 = (1 << ((((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3)) + 13)) - 1;
        int i8 = ((int) (j6 >> 2)) & i7;
        int i9 = ((int) (j6 >> 33)) & i7;
        return i8 == (i9 == 0 ? Integer.MAX_VALUE : i9 - 1);
    }

    public static final int k(long j6) {
        int i6 = (int) (3 & j6);
        int i7 = ((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3);
        int i8 = ((int) (j6 >> (i7 + 46))) & ((1 << (18 - i7)) - 1);
        if (i8 == 0) {
            return Integer.MAX_VALUE;
        }
        return i8 - 1;
    }

    public static final int l(long j6) {
        int i6 = (int) (3 & j6);
        int i7 = ((int) (j6 >> 33)) & ((1 << ((((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3)) + 13)) - 1);
        if (i7 == 0) {
            return Integer.MAX_VALUE;
        }
        return i7 - 1;
    }

    public static final int m(long j6) {
        int i6 = (int) (3 & j6);
        int i7 = ((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3);
        return ((int) (j6 >> (i7 + 15))) & ((1 << (18 - i7)) - 1);
    }

    public static final int n(long j6) {
        int i6 = (int) (3 & j6);
        return ((int) (j6 >> 2)) & ((1 << ((((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3)) + 13)) - 1);
    }

    public static int o(long j6) {
        return Long.hashCode(j6);
    }

    public static final boolean p(long j6) {
        int i6 = (int) (3 & j6);
        int i7 = ((i6 & 1) << 1) + (((i6 & 2) >> 1) * 3);
        return ((((int) (j6 >> 33)) & ((1 << (i7 + 13)) - 1)) - 1 == 0) | ((((int) (j6 >> (i7 + 46))) & ((1 << (18 - i7)) - 1)) - 1 == 0);
    }

    @NotNull
    public static String q(long j6) {
        int iL = l(j6);
        String strValueOf = iL == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iL);
        int iK = k(j6);
        return "Constraints(minWidth = " + n(j6) + ", maxWidth = " + strValueOf + ", minHeight = " + m(j6) + ", maxHeight = " + (iK != Integer.MAX_VALUE ? String.valueOf(iK) : "Infinity") + ')';
    }

    public boolean equals(Object other) {
        return e(this.value, other);
    }

    public int hashCode() {
        return o(this.value);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return q(this.value);
    }
}
