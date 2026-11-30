package tl0;

import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import kotlin.Metadata;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010&\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b\u001e\u0010\b¨\u0006<"}, d2 = {"Ltl0/b;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "b", "J", "n", "()J", "White0", "c", "o", "White10", "d", "p", "White20", "e", "q", "White30", "f", "r", "White40", "g", "Grey20", "h", "Grey30", "i", "Grey50", "j", "Grey80", "k", "getBlack100-0d7_KjU", "Black100", "l", "a", "Blue10", "m", "Blue20", "Blue40", "getBlue50-0d7_KjU", "Blue50", "getBlue80-0d7_KjU", "Blue80", "Purple20", "Red50", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "Green20", "t", "Green50", "u", "Green60", "v", "Yellow30", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "getYellow50-0d7_KjU", "Yellow50", "x", "Yellow60", "y", "Orange40", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final long White0 = k0.d(4294967295L);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final long White10 = k0.d(4294638329L);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final long White20 = k0.d(4294177522L);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final long White30 = k0.d(4292729818L);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final long White40 = k0.d(4291743954L);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final long Grey20 = k0.d(4289967027L);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final long Grey30 = k0.d(4285558379L);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final long Grey50 = k0.d(2154851947L);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final long Grey80 = k0.d(4281018406L);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final long Black100 = k0.d(4278190080L);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final long Blue10 = k0.d(4293784831L);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final long Blue20 = k0.d(4278218962L);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final long Blue40 = k0.d(4279270573L);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final long Blue50 = k0.d(4278273157L);

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final long Blue80 = k0.d(4278593152L);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final long Purple20 = k0.d(4286549229L);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final long Red50 = k0.d(4289075732L);

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final long Green20 = k0.d(4278625690L);

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final long Green50 = k0.d(4278486091L);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final long Green60 = k0.d(4281238602L);

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final long Yellow30 = k0.d(4294754307L);

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final long Yellow50 = k0.d(4294948701L);

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final long Yellow60 = k0.d(4293173761L);

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final long Orange40 = k0.d(4294148867L);

    private b() {
    }

    public final long a() {
        return Blue10;
    }

    public final long b() {
        return Blue20;
    }

    public final long c() {
        return Blue40;
    }

    public final long d() {
        return Green20;
    }

    public final long e() {
        return Green50;
    }

    public final long f() {
        return Green60;
    }

    public final long g() {
        return Grey20;
    }

    public final long h() {
        return Grey30;
    }

    public final long i() {
        return Grey50;
    }

    public final long j() {
        return Grey80;
    }

    public final long k() {
        return Orange40;
    }

    public final long l() {
        return Purple20;
    }

    public final long m() {
        return Red50;
    }

    public final long n() {
        return White0;
    }

    public final long o() {
        return White10;
    }

    public final long p() {
        return White20;
    }

    public final long q() {
        return White30;
    }

    public final long r() {
        return White40;
    }

    public final long s() {
        return Yellow30;
    }

    public final long t() {
        return Yellow60;
    }
}
