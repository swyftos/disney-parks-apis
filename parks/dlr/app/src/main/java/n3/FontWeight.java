package n3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: n3.e0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Ln3/e0;", "", "", "weight", "<init>", "(I)V", "other", "u", "(Ln3/e0;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "v", "b", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontWeight.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontWeight.kt\nandroidx/compose/ui/text/font/FontWeight\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,120:1\n118#2,4:121\n*S KotlinDebug\n*F\n+ 1 FontWeight.kt\nandroidx/compose/ui/text/font/FontWeight\n*L\n78#1:121,4\n*E\n"})
public final class FontWeight implements Comparable<FontWeight> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19944n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19945o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19946p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19947q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19948r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19949s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private static final FontWeight f19950t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private static final List<FontWeight> f19951u;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int weight;

    /* JADX INFO: renamed from: n3.e0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR \u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR \u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\bR \u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010\bR \u0010%\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0006\u0012\u0004\b'\u0010\u0003\u001a\u0004\b&\u0010\bR \u0010(\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\u0006\u0012\u0004\b*\u0010\u0003\u001a\u0004\b)\u0010\bR \u0010+\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\u0006\u0012\u0004\b-\u0010\u0003\u001a\u0004\b,\u0010\bR \u0010.\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010\u0006\u0012\u0004\b0\u0010\u0003\u001a\u0004\b/\u0010\bR \u00101\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010\u0006\u0012\u0004\b3\u0010\u0003\u001a\u0004\b2\u0010\bR \u00104\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010\u0006\u0012\u0004\b6\u0010\u0003\u001a\u0004\b5\u0010\bR \u00107\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010\u0006\u0012\u0004\b9\u0010\u0003\u001a\u0004\b8\u0010\b¨\u0006:"}, d2 = {"Ln3/e0$a;", "", "<init>", "()V", "Ln3/e0;", "W100", "Ln3/e0;", "i", "()Ln3/e0;", "getW100$annotations", "W200", "j", "getW200$annotations", "W300", "k", "getW300$annotations", "W400", "l", "getW400$annotations", "W500", "m", "getW500$annotations", "W600", "n", "getW600$annotations", "W700", "o", "getW700$annotations", "W800", "p", "getW800$annotations", "W900", "q", "getW900$annotations", "Thin", "h", "getThin$annotations", "Light", "d", "getLight$annotations", "Normal", "f", "getNormal$annotations", "Medium", "e", "getMedium$annotations", "SemiBold", "g", "getSemiBold$annotations", "Bold", "b", "getBold$annotations", "ExtraBold", "c", "getExtraBold$annotations", "Black", "a", "getBlack$annotations", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FontWeight a() {
            return FontWeight.f19950t;
        }

        @NotNull
        public final FontWeight b() {
            return FontWeight.f19948r;
        }

        @NotNull
        public final FontWeight c() {
            return FontWeight.f19949s;
        }

        @NotNull
        public final FontWeight d() {
            return FontWeight.f19944n;
        }

        @NotNull
        public final FontWeight e() {
            return FontWeight.f19946p;
        }

        @NotNull
        public final FontWeight f() {
            return FontWeight.f19945o;
        }

        @NotNull
        public final FontWeight g() {
            return FontWeight.f19947q;
        }

        @NotNull
        public final FontWeight h() {
            return FontWeight.f19942l;
        }

        @NotNull
        public final FontWeight i() {
            return FontWeight.f19933c;
        }

        @NotNull
        public final FontWeight j() {
            return FontWeight.f19934d;
        }

        @NotNull
        public final FontWeight k() {
            return FontWeight.f19935e;
        }

        @NotNull
        public final FontWeight l() {
            return FontWeight.f19936f;
        }

        @NotNull
        public final FontWeight m() {
            return FontWeight.f19937g;
        }

        @NotNull
        public final FontWeight n() {
            return FontWeight.f19938h;
        }

        @NotNull
        public final FontWeight o() {
            return FontWeight.f19939i;
        }

        @NotNull
        public final FontWeight p() {
            return FontWeight.f19940j;
        }

        @NotNull
        public final FontWeight q() {
            return FontWeight.f19941k;
        }

        private Companion() {
        }
    }

    static {
        FontWeight fontWeight = new FontWeight(100);
        f19933c = fontWeight;
        FontWeight fontWeight2 = new FontWeight(200);
        f19934d = fontWeight2;
        FontWeight fontWeight3 = new FontWeight(300);
        f19935e = fontWeight3;
        FontWeight fontWeight4 = new FontWeight(400);
        f19936f = fontWeight4;
        FontWeight fontWeight5 = new FontWeight(500);
        f19937g = fontWeight5;
        FontWeight fontWeight6 = new FontWeight(600);
        f19938h = fontWeight6;
        FontWeight fontWeight7 = new FontWeight(700);
        f19939i = fontWeight7;
        FontWeight fontWeight8 = new FontWeight(800);
        f19940j = fontWeight8;
        FontWeight fontWeight9 = new FontWeight(900);
        f19941k = fontWeight9;
        f19942l = fontWeight;
        f19943m = fontWeight2;
        f19944n = fontWeight3;
        f19945o = fontWeight4;
        f19946p = fontWeight5;
        f19947q = fontWeight6;
        f19948r = fontWeight7;
        f19949s = fontWeight8;
        f19950t = fontWeight9;
        f19951u = CollectionsKt.listOf(new FontWeight[]{fontWeight, fontWeight2, fontWeight3, fontWeight4, fontWeight5, fontWeight6, fontWeight7, fontWeight8, fontWeight9});
    }

    public FontWeight(int i6) {
        this.weight = i6;
        boolean z5 = false;
        if (1 <= i6 && i6 < 1001) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        p3.a.a("Font weight can be in range [1, 1000]. Current value: " + i6);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FontWeight) && this.weight == ((FontWeight) other).weight;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public int getWeight() {
        return this.weight;
    }

    @NotNull
    public String toString() {
        return "FontWeight(weight=" + this.weight + ')';
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull FontWeight other) {
        return Intrinsics.compare(this.weight, other.weight);
    }

    public final int v() {
        return this.weight;
    }
}
