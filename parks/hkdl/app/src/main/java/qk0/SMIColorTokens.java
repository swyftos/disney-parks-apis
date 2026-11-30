package qk0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.i0;
import com.twobigears.audio360.AudioEngine;
import g1.a2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: qk0.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001$B»\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b0\u0010'R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b1\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b3\u0010'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b5\u0010'R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b6\u0010'R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b2\u0010'R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b4\u0010'R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010%\u001a\u0004\b$\u0010'R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b,\u0010'R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b.\u0010'R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b7\u0010'R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b*\u0010'¨\u00068"}, d2 = {"Lqk0/f;", "", "Landroidx/compose/ui/graphics/i0;", "primary", "primaryVariant", "onPrimary", "secondary", "onSecondary", "surface", "surfaceVariant", "surfaceSecondary", "surfaceSecondaryVariant", "surfaceHighlight", "onSurface", "onSurfaceVariant", "background", "onBackground", "onBackgroundSemiTransparent", "error", "success", "highlight", "<init>", "(JJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lg1/a2;", "s", "()Lg1/a2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "j", "()J", "b", "k", "c", "f", "d", "l", "e", "g", "n", "r", "h", "p", "i", "q", "o", "m", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SMIColorTokens {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final SMIColorTokens t;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long primary;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long primaryVariant;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long onPrimary;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long secondary;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long onSecondary;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long surface;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final long surfaceVariant;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final long surfaceSecondary;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final long surfaceSecondaryVariant;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final long surfaceHighlight;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final long onSurface;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final long onSurfaceVariant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final long background;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final long onBackground;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final long onBackgroundSemiTransparent;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final long error;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final long success;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private final long highlight;

    /* JADX INFO: renamed from: qk0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lqk0/f$a;", "", "<init>", "()V", "Lqk0/f;", "a", "(Landroidx/compose/runtime/Composer;I)Lqk0/f;", "c", "()Lqk0/f;", "b", "defaultTokens", "Lqk0/f;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SMIColorTokens a(Composer composer, int i) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-521309926, i, -1, "com.salesforce.android.smi.ui.internal.theme.colors.SMIColorTokens.Companion.defaultColorTokens (SMIColorTokens.kt:75)");
            }
            SMIColorTokens sMIColorTokens = new SMIColorTokens(b3.a.a(kj0.f.a0, composer, 0), 0L, b3.a.a(kj0.f.W, composer, 0), b3.a.a(kj0.f.b0, composer, 0), b3.a.a(kj0.f.X, composer, 0), b3.a.a(kj0.f.d0, composer, 0), b3.a.a(kj0.f.h0, composer, 0), b3.a.a(kj0.f.f0, composer, 0), b3.a.a(kj0.f.g0, composer, 0), b3.a.a(kj0.f.e0, composer, 0), b3.a.a(kj0.f.Y, composer, 0), b3.a.a(kj0.f.Z, composer, 0), b3.a.a(kj0.f.J, composer, 0), b3.a.a(kj0.f.U, composer, 0), b3.a.a(kj0.f.V, composer, 0), b3.a.a(kj0.f.K, composer, 0), b3.a.a(kj0.f.c0, composer, 0), b3.a.a(kj0.f.T, composer, 0), 2, null);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return sMIColorTokens;
        }

        public final SMIColorTokens b() {
            a aVar = a.a;
            return new SMIColorTokens(aVar.k(), aVar.k(), aVar.n(), aVar.c(), aVar.m(), aVar.a(), aVar.j(), aVar.j(), aVar.i(), aVar.h(), aVar.e(), aVar.m(), aVar.b(), aVar.f(), aVar.g(), aVar.l(), aVar.d(), aVar.o(), null);
        }

        public final SMIColorTokens c() {
            b bVar = b.a;
            return new SMIColorTokens(bVar.o(), bVar.h(), bVar.j(), bVar.b(), bVar.n(), bVar.o(), bVar.q(), bVar.r(), bVar.a(), bVar.g(), bVar.j(), bVar.b(), bVar.p(), bVar.h(), bVar.i(), bVar.m(), bVar.e(), bVar.s(), null);
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        t = companion.c();
    }

    public /* synthetic */ SMIColorTokens(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getOnBackground() {
        return this.onBackground;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getOnBackgroundSemiTransparent() {
        return this.onBackgroundSemiTransparent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SMIColorTokens)) {
            return false;
        }
        SMIColorTokens sMIColorTokens = (SMIColorTokens) other;
        return i0.r(this.primary, sMIColorTokens.primary) && i0.r(this.primaryVariant, sMIColorTokens.primaryVariant) && i0.r(this.onPrimary, sMIColorTokens.onPrimary) && i0.r(this.secondary, sMIColorTokens.secondary) && i0.r(this.onSecondary, sMIColorTokens.onSecondary) && i0.r(this.surface, sMIColorTokens.surface) && i0.r(this.surfaceVariant, sMIColorTokens.surfaceVariant) && i0.r(this.surfaceSecondary, sMIColorTokens.surfaceSecondary) && i0.r(this.surfaceSecondaryVariant, sMIColorTokens.surfaceSecondaryVariant) && i0.r(this.surfaceHighlight, sMIColorTokens.surfaceHighlight) && i0.r(this.onSurface, sMIColorTokens.onSurface) && i0.r(this.onSurfaceVariant, sMIColorTokens.onSurfaceVariant) && i0.r(this.background, sMIColorTokens.background) && i0.r(this.onBackground, sMIColorTokens.onBackground) && i0.r(this.onBackgroundSemiTransparent, sMIColorTokens.onBackgroundSemiTransparent) && i0.r(this.error, sMIColorTokens.error) && i0.r(this.success, sMIColorTokens.success) && i0.r(this.highlight, sMIColorTokens.highlight);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getOnPrimary() {
        return this.onPrimary;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getOnSecondary() {
        return this.onSecondary;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getOnSurface() {
        return this.onSurface;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((i0.x(this.primary) * 31) + i0.x(this.primaryVariant)) * 31) + i0.x(this.onPrimary)) * 31) + i0.x(this.secondary)) * 31) + i0.x(this.onSecondary)) * 31) + i0.x(this.surface)) * 31) + i0.x(this.surfaceVariant)) * 31) + i0.x(this.surfaceSecondary)) * 31) + i0.x(this.surfaceSecondaryVariant)) * 31) + i0.x(this.surfaceHighlight)) * 31) + i0.x(this.onSurface)) * 31) + i0.x(this.onSurfaceVariant)) * 31) + i0.x(this.background)) * 31) + i0.x(this.onBackground)) * 31) + i0.x(this.onBackgroundSemiTransparent)) * 31) + i0.x(this.error)) * 31) + i0.x(this.success)) * 31) + i0.x(this.highlight);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getOnSurfaceVariant() {
        return this.onSurfaceVariant;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getPrimaryVariant() {
        return this.primaryVariant;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getSecondary() {
        return this.secondary;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getSurface() {
        return this.surface;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getSurfaceHighlight() {
        return this.surfaceHighlight;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getSurfaceSecondary() {
        return this.surfaceSecondary;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getSurfaceSecondaryVariant() {
        return this.surfaceSecondaryVariant;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final long getSurfaceVariant() {
        return this.surfaceVariant;
    }

    public final a2 s() {
        long j = this.secondary;
        long j2 = this.onSecondary;
        long j3 = this.onPrimary;
        long j4 = this.primary;
        long j5 = this.background;
        long j6 = this.onBackground;
        long j7 = this.highlight;
        long j8 = this.surface;
        return new a2(j, j2, j, j2, j3, j4, j3, j5, j6, j7, j2, j, j2, j5, j6, j8, this.onSurface, j5, this.onSurfaceVariant, j4, j4, j3, this.error, j4, j4, j4, this.surfaceVariant, this.onBackgroundSemiTransparent, j6, j8, j8, j8, j8, this.surfaceHighlight, j8, j8, (DefaultConstructorMarker) null);
    }

    public String toString() {
        return "SMIColorTokens(primary=" + i0.y(this.primary) + ", primaryVariant=" + i0.y(this.primaryVariant) + ", onPrimary=" + i0.y(this.onPrimary) + ", secondary=" + i0.y(this.secondary) + ", onSecondary=" + i0.y(this.onSecondary) + ", surface=" + i0.y(this.surface) + ", surfaceVariant=" + i0.y(this.surfaceVariant) + ", surfaceSecondary=" + i0.y(this.surfaceSecondary) + ", surfaceSecondaryVariant=" + i0.y(this.surfaceSecondaryVariant) + ", surfaceHighlight=" + i0.y(this.surfaceHighlight) + ", onSurface=" + i0.y(this.onSurface) + ", onSurfaceVariant=" + i0.y(this.onSurfaceVariant) + ", background=" + i0.y(this.background) + ", onBackground=" + i0.y(this.onBackground) + ", onBackgroundSemiTransparent=" + i0.y(this.onBackgroundSemiTransparent) + ", error=" + i0.y(this.error) + ", success=" + i0.y(this.success) + ", highlight=" + i0.y(this.highlight) + ")";
    }

    private SMIColorTokens(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18) {
        this.primary = j;
        this.primaryVariant = j2;
        this.onPrimary = j3;
        this.secondary = j4;
        this.onSecondary = j5;
        this.surface = j6;
        this.surfaceVariant = j7;
        this.surfaceSecondary = j8;
        this.surfaceSecondaryVariant = j9;
        this.surfaceHighlight = j10;
        this.onSurface = j11;
        this.onSurfaceVariant = j12;
        this.background = j13;
        this.onBackground = j14;
        this.onBackgroundSemiTransparent = j15;
        this.error = j16;
        this.success = j17;
        this.highlight = j18;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SMIColorTokens(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j19 = (i & 1) != 0 ? t.primary : j;
        long j20 = (i & 2) != 0 ? t.primaryVariant : j2;
        long j21 = (i & 4) != 0 ? t.onPrimary : j3;
        long j22 = (i & 8) != 0 ? t.secondary : j4;
        long j23 = (i & 16) != 0 ? t.onSecondary : j5;
        long j24 = (i & 32) != 0 ? t.surface : j6;
        long j25 = (i & 64) != 0 ? t.surfaceVariant : j7;
        long j26 = (i & 128) != 0 ? t.surfaceSecondary : j8;
        long j27 = (i & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0 ? t.surfaceSecondaryVariant : j9;
        long j28 = (i & 512) != 0 ? t.surfaceHighlight : j10;
        long j29 = j20;
        long j30 = j21;
        long j31 = j19;
        this(j31, j29, j30, j22, j23, j24, j25, j26, j27, j28, (i & 1024) != 0 ? t.onSurface : j11, (i & 2048) != 0 ? t.onSurfaceVariant : j12, (i & 4096) != 0 ? t.background : j13, (i & 8192) != 0 ? t.onBackground : j14, (i & 16384) != 0 ? t.onBackgroundSemiTransparent : j15, (i & 32768) != 0 ? t.error : j16, (i & 65536) != 0 ? t.success : j17, (i & 131072) != 0 ? t.highlight : j18, null);
    }
}
