package tl0;

import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import kotlin.Metadata;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b@\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010&\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010@\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\b¨\u0006D"}, d2 = {"Ltl0/a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "b", "J", "m", "()J", "White0", "c", "n", "White10", "d", "e", "Grey10", "f", "Grey20", "getGrey30-0d7_KjU", "Grey30", "g", "getGrey40-0d7_KjU", "Grey40", "h", "Grey50", "i", "Grey55", "j", "Grey60", "k", "Grey70", "l", "Grey80", "a", "Black85", "Black95", "o", "getBlack100-0d7_KjU", "Black100", "p", "getBlue10-0d7_KjU", "Blue10", "q", "Blue30", "r", "getBlue40-0d7_KjU", "Blue40", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "getBlue80-0d7_KjU", "Blue80", "t", "Red50", "u", "getYellow50-0d7_KjU", "Yellow50", "v", "Green50", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "getGreen60-0d7_KjU", "Green60", "x", "Yellow30", "y", "getYellow60-0d7_KjU", "Yellow60", "z", "getOrange40-0d7_KjU", "Orange40", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final long White0 = k0.d(4294967295L);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final long White10 = k0.d(4293716970L);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final long Grey10 = k0.d(4291413957L);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final long Grey20 = k0.d(4289768875L);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final long Grey30 = k0.d(2583691263L);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final long Grey40 = k0.d(2164260863L);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final long Grey50 = k0.d(2159062443L);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final long Grey55 = k0.d(4284901227L);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final long Grey60 = k0.d(4282335039L);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final long Grey70 = k0.d(4281349949L);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final long Grey80 = k0.d(4281018406L);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final long Black85 = k0.d(4279900958L);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final long Black95 = k0.d(4278716167L);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final long Black100 = k0.d(4278190080L);

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final long Blue10 = k0.d(4285449466L);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final long Blue30 = k0.d(4278221533L);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final long Blue40;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final long Blue80;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final long Red50;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final long Yellow50;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final long Green50;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final long Green60;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final long Yellow30;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final long Yellow60;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final long Orange40;

    static {
        b bVar = b.a;
        Blue40 = bVar.c();
        Blue80 = k0.d(4279644764L);
        Red50 = k0.d(4292104268L);
        Yellow50 = k0.d(4294948701L);
        Green50 = k0.d(4283157121L);
        Green60 = bVar.f();
        Yellow30 = k0.d(4294754307L);
        Yellow60 = bVar.t();
        Orange40 = bVar.k();
    }

    private a() {
    }

    public final long a() {
        return Black85;
    }

    public final long b() {
        return Black95;
    }

    public final long c() {
        return Blue30;
    }

    public final long d() {
        return Green50;
    }

    public final long e() {
        return Grey10;
    }

    public final long f() {
        return Grey20;
    }

    public final long g() {
        return Grey50;
    }

    public final long h() {
        return Grey55;
    }

    public final long i() {
        return Grey60;
    }

    public final long j() {
        return Grey70;
    }

    public final long k() {
        return Grey80;
    }

    public final long l() {
        return Red50;
    }

    public final long m() {
        return White0;
    }

    public final long n() {
        return White10;
    }

    public final long o() {
        return Yellow30;
    }
}
