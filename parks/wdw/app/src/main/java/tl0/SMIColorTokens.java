package tl0;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import i1.e2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: tl0.f, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001$B»\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b0\u0010'R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b1\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b3\u0010'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b5\u0010'R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b6\u0010'R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b2\u0010'R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b4\u0010'R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010%\u001a\u0004\b$\u0010'R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b,\u0010'R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b.\u0010'R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b7\u0010'R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b*\u0010'¨\u00068"}, d2 = {"Ltl0/f;", "", "Landroidx/compose/ui/graphics/i0;", "primary", "primaryVariant", "onPrimary", "secondary", "onSecondary", "surface", "surfaceVariant", "surfaceSecondary", "surfaceSecondaryVariant", "surfaceHighlight", "onSurface", "onSurfaceVariant", "background", "onBackground", "onBackgroundSemiTransparent", "error", "success", "highlight", "<init>", "(JJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Li1/e2;", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "()Li1/e2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "j", "()J", "b", "k", "c", "f", "d", "l", "e", "g", "n", "r", "h", "p", "i", "q", "o", "m", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SMIColorTokens {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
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

    /* JADX INFO: renamed from: tl0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ltl0/f$a;", "", "<init>", "()V", "Ltl0/f;", "a", "(Ln1/m;I)Ltl0/f;", "c", "()Ltl0/f;", "b", "defaultTokens", "Ltl0/f;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SMIColorTokens a(@Nullable m mVar, int i) {
            if (w.P()) {
                w.Y(-521309926, i, -1, "com.salesforce.android.smi.ui.internal.theme.colors.SMIColorTokens.Companion.defaultColorTokens (SMIColorTokens.kt:75)");
            }
            SMIColorTokens sMIColorTokens = new SMIColorTokens(e3.a.a(nk0.f.smi_color_primary, mVar, 0), 0L, e3.a.a(nk0.f.smi_color_on_primary, mVar, 0), e3.a.a(nk0.f.smi_color_secondary, mVar, 0), e3.a.a(nk0.f.smi_color_on_secondary, mVar, 0), e3.a.a(nk0.f.smi_color_surface, mVar, 0), e3.a.a(nk0.f.smi_color_surface_variant, mVar, 0), e3.a.a(nk0.f.smi_color_surface_secondary, mVar, 0), e3.a.a(nk0.f.smi_color_surface_secondary_variant, mVar, 0), e3.a.a(nk0.f.smi_color_surface_highlight, mVar, 0), e3.a.a(nk0.f.smi_color_on_surface, mVar, 0), e3.a.a(nk0.f.smi_color_on_surface_variant, mVar, 0), e3.a.a(nk0.f.smi_color_background, mVar, 0), e3.a.a(nk0.f.smi_color_on_background, mVar, 0), e3.a.a(nk0.f.smi_color_on_background_semi_transparent, mVar, 0), e3.a.a(nk0.f.smi_color_error, mVar, 0), e3.a.a(nk0.f.smi_color_success, mVar, 0), e3.a.a(nk0.f.smi_color_highlight, mVar, 0), 2, null);
            if (w.P()) {
                w.X();
            }
            return sMIColorTokens;
        }

        @NotNull
        public final SMIColorTokens b() {
            a aVar = a.a;
            return new SMIColorTokens(aVar.k(), aVar.k(), aVar.n(), aVar.c(), aVar.m(), aVar.a(), aVar.j(), aVar.j(), aVar.i(), aVar.h(), aVar.e(), aVar.m(), aVar.b(), aVar.f(), aVar.g(), aVar.l(), aVar.d(), aVar.o(), null);
        }

        @NotNull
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

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SMIColorTokens)) {
            return false;
        }
        SMIColorTokens sMIColorTokens = (SMIColorTokens) other;
        return i0.s(this.primary, sMIColorTokens.primary) && i0.s(this.primaryVariant, sMIColorTokens.primaryVariant) && i0.s(this.onPrimary, sMIColorTokens.onPrimary) && i0.s(this.secondary, sMIColorTokens.secondary) && i0.s(this.onSecondary, sMIColorTokens.onSecondary) && i0.s(this.surface, sMIColorTokens.surface) && i0.s(this.surfaceVariant, sMIColorTokens.surfaceVariant) && i0.s(this.surfaceSecondary, sMIColorTokens.surfaceSecondary) && i0.s(this.surfaceSecondaryVariant, sMIColorTokens.surfaceSecondaryVariant) && i0.s(this.surfaceHighlight, sMIColorTokens.surfaceHighlight) && i0.s(this.onSurface, sMIColorTokens.onSurface) && i0.s(this.onSurfaceVariant, sMIColorTokens.onSurfaceVariant) && i0.s(this.background, sMIColorTokens.background) && i0.s(this.onBackground, sMIColorTokens.onBackground) && i0.s(this.onBackgroundSemiTransparent, sMIColorTokens.onBackgroundSemiTransparent) && i0.s(this.error, sMIColorTokens.error) && i0.s(this.success, sMIColorTokens.success) && i0.s(this.highlight, sMIColorTokens.highlight);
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
        return (((((((((((((((((((((((((((((((((i0.y(this.primary) * 31) + i0.y(this.primaryVariant)) * 31) + i0.y(this.onPrimary)) * 31) + i0.y(this.secondary)) * 31) + i0.y(this.onSecondary)) * 31) + i0.y(this.surface)) * 31) + i0.y(this.surfaceVariant)) * 31) + i0.y(this.surfaceSecondary)) * 31) + i0.y(this.surfaceSecondaryVariant)) * 31) + i0.y(this.surfaceHighlight)) * 31) + i0.y(this.onSurface)) * 31) + i0.y(this.onSurfaceVariant)) * 31) + i0.y(this.background)) * 31) + i0.y(this.onBackground)) * 31) + i0.y(this.onBackgroundSemiTransparent)) * 31) + i0.y(this.error)) * 31) + i0.y(this.success)) * 31) + i0.y(this.highlight);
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

    @NotNull
    public final e2 s() {
        long j = this.secondary;
        long j2 = this.onSecondary;
        long j3 = this.onPrimary;
        long j4 = this.primary;
        long j5 = this.background;
        long j6 = this.onBackground;
        long j7 = this.highlight;
        long j8 = this.surface;
        return new e2(j, j2, j, j2, j3, j4, j3, j5, j6, j7, j2, j, j2, j5, j6, j8, this.onSurface, j5, this.onSurfaceVariant, j4, j4, j3, this.error, j4, j4, j4, this.surfaceVariant, this.onBackgroundSemiTransparent, j6, j8, j8, j8, j8, this.surfaceHighlight, j8, j8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public String toString() {
        return "SMIColorTokens(primary=" + i0.z(this.primary) + ", primaryVariant=" + i0.z(this.primaryVariant) + ", onPrimary=" + i0.z(this.onPrimary) + ", secondary=" + i0.z(this.secondary) + ", onSecondary=" + i0.z(this.onSecondary) + ", surface=" + i0.z(this.surface) + ", surfaceVariant=" + i0.z(this.surfaceVariant) + ", surfaceSecondary=" + i0.z(this.surfaceSecondary) + ", surfaceSecondaryVariant=" + i0.z(this.surfaceSecondaryVariant) + ", surfaceHighlight=" + i0.z(this.surfaceHighlight) + ", onSurface=" + i0.z(this.onSurface) + ", onSurfaceVariant=" + i0.z(this.onSurfaceVariant) + ", background=" + i0.z(this.background) + ", onBackground=" + i0.z(this.onBackground) + ", onBackgroundSemiTransparent=" + i0.z(this.onBackgroundSemiTransparent) + ", error=" + i0.z(this.error) + ", success=" + i0.z(this.success) + ", highlight=" + i0.z(this.highlight) + ")";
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
        long j27 = (i & 256) != 0 ? t.surfaceSecondaryVariant : j9;
        long j28 = (i & 512) != 0 ? t.surfaceHighlight : j10;
        long j29 = j20;
        long j30 = j21;
        long j31 = j19;
        this(j31, j29, j30, j22, j23, j24, j25, j26, j27, j28, (i & 1024) != 0 ? t.onSurface : j11, (i & 2048) != 0 ? t.onSurfaceVariant : j12, (i & 4096) != 0 ? t.background : j13, (i & 8192) != 0 ? t.onBackground : j14, (i & 16384) != 0 ? t.onBackgroundSemiTransparent : j15, (i & 32768) != 0 ? t.error : j16, (i & 65536) != 0 ? t.success : j17, (i & 131072) != 0 ? t.highlight : j18, null);
    }
}
