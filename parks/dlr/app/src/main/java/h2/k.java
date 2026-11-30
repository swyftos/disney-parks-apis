package h2;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087@\u0018\u0000 $2\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u0007\u001a\u00020\u00068Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\b\u001a\u00020\u00068Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010\u001e\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010#\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u001e\u001a\u0004\b!\u0010\u001c\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006%"}, d2 = {"Lh2/k;", "", "", "packedValue", "d", "(J)J", "", "width", "height", "e", "(JFF)J", "", "m", "(J)Z", "", "n", "(J)Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getPackedValue", "()J", "k", "(J)F", "getWidth$annotations", "()V", "i", "getHeight$annotations", "j", "getMinDimension$annotations", "minDimension", "b", "ui-geometry"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,187:1\n57#1:192\n61#1:195\n57#1:205\n61#1:208\n57#1:229\n61#1:232\n60#2:188\n70#2:190\n60#2:193\n70#2:196\n53#2,3:198\n60#2:201\n70#2:203\n60#2:206\n70#2:209\n60#2:210\n70#2:212\n53#2,3:213\n60#2:216\n70#2:218\n53#2,3:219\n65#2:222\n75#2:224\n65#2:225\n75#2:227\n60#2:230\n70#2:233\n22#3:189\n22#3:191\n22#3:194\n22#3:197\n22#3:202\n22#3:207\n22#3:211\n22#3:217\n22#3:223\n22#3:226\n22#3:231\n141#4:204\n136#4:228\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n63#1:192\n65#1:195\n90#1:205\n90#1:208\n125#1:229\n125#1:232\n57#1:188\n61#1:190\n63#1:193\n65#1:196\n69#1:198,3\n68#1:201\n68#1:203\n90#1:206\n90#1:209\n101#1:210\n101#1:212\n101#1:213,3\n111#1:216\n111#1:218\n111#1:219,3\n116#1:222\n116#1:224\n121#1:225\n121#1:227\n125#1:230\n125#1:233\n57#1:189\n61#1:191\n63#1:194\n65#1:197\n68#1:202\n90#1:207\n101#1:211\n111#1:217\n116#1:223\n121#1:226\n125#1:231\n90#1:204\n124#1:228\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f12083c = d(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f12084d = d(9205357640488583168L);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: renamed from: h2.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lh2/k$a;", "", "<init>", "()V", "Lh2/k;", "Zero", "J", "b", "()J", "getZero-NH-jbRc$annotations", "Unspecified", "a", "getUnspecified-NH-jbRc$annotations", "ui-geometry"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return k.f12084d;
        }

        public final long b() {
            return k.f12083c;
        }

        private Companion() {
        }
    }

    private /* synthetic */ k(long j6) {
        this.packedValue = j6;
    }

    public static final /* synthetic */ k c(long j6) {
        return new k(j6);
    }

    public static long d(long j6) {
        return j6;
    }

    public static final long e(long j6, float f6, float f7) {
        return d((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
    }

    public static /* synthetic */ long f(long j6, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = Float.intBitsToFloat((int) (j6 >> 32));
        }
        if ((i6 & 2) != 0) {
            f7 = Float.intBitsToFloat((int) (4294967295L & j6));
        }
        return e(j6, f6, f7);
    }

    public static boolean g(long j6, Object obj) {
        return (obj instanceof k) && j6 == ((k) obj).getPackedValue();
    }

    public static final boolean h(long j6, long j7) {
        return j6 == j7;
    }

    public static final float i(long j6) {
        return Float.intBitsToFloat((int) (j6 & 4294967295L));
    }

    public static final float j(long j6) {
        return Math.min(Float.intBitsToFloat((int) ((j6 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j6 & 2147483647L)));
    }

    public static final float k(long j6) {
        return Float.intBitsToFloat((int) (j6 >> 32));
    }

    public static int l(long j6) {
        return Long.hashCode(j6);
    }

    public static final boolean m(long j6) {
        return (j6 == 9205357640488583168L) | (Float.intBitsToFloat((int) (j6 >> 32)) <= 0.0f) | (Float.intBitsToFloat((int) (j6 & 4294967295L)) <= 0.0f);
    }

    @NotNull
    public static String n(long j6) {
        if (j6 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + b.a(Float.intBitsToFloat((int) (j6 >> 32)), 1) + ", " + b.a(Float.intBitsToFloat((int) (j6 & 4294967295L)), 1) + ')';
    }

    public boolean equals(Object other) {
        return g(this.packedValue, other);
    }

    public int hashCode() {
        return l(this.packedValue);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    @NotNull
    public String toString() {
        return n(this.packedValue);
    }
}
