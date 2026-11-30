package n3;

import androidx.compose.ui.graphics.k0;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b^\"\u0017\u0010\u0001\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\u0007\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\u0004\"\u0017\u0010\t\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0004\"\u0017\u0010\r\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0004\"\u0017\u0010\u000f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0011\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0004\"\u0017\u0010\u0013\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u0004\"\u0017\u0010\u0015\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0004\"\u0017\u0010\u0017\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0002\u001a\u0004\b\u0018\u0010\u0004\"\u0017\u0010\u0019\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0002\u001a\u0004\b\u001a\u0010\u0004\"\u0017\u0010\u001b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u0004\"\u0017\u0010\u001d\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0002\u001a\u0004\b\u001e\u0010\u0004\"\u0017\u0010\u001f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010\u0004\"\u0017\u0010!\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b!\u0010\u0002\u001a\u0004\b\"\u0010\u0004\"\u0017\u0010#\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b#\u0010\u0002\u001a\u0004\b$\u0010\u0004\"\u0017\u0010%\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b%\u0010\u0002\u001a\u0004\b&\u0010\u0004\"\u0017\u0010'\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b'\u0010\u0002\u001a\u0004\b(\u0010\u0004\"\u0017\u0010)\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b)\u0010\u0002\u001a\u0004\b*\u0010\u0004\"\u0017\u0010+\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b+\u0010\u0002\u001a\u0004\b,\u0010\u0004\"\u0017\u0010-\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b-\u0010\u0002\u001a\u0004\b.\u0010\u0004\"\u0017\u0010/\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b/\u0010\u0002\u001a\u0004\b0\u0010\u0004\"\u0017\u00101\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b1\u0010\u0002\u001a\u0004\b2\u0010\u0004\"\u0017\u00103\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b3\u0010\u0002\u001a\u0004\b4\u0010\u0004\"\u0017\u00105\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b5\u0010\u0002\u001a\u0004\b6\u0010\u0004\"\u0017\u00107\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b7\u0010\u0002\u001a\u0004\b8\u0010\u0004\"\u0017\u00109\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b9\u0010\u0002\u001a\u0004\b:\u0010\u0004\"\u0017\u0010;\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b;\u0010\u0002\u001a\u0004\b<\u0010\u0004\"\u0017\u0010=\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b=\u0010\u0002\u001a\u0004\b>\u0010\u0004\"\u0017\u0010?\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b?\u0010\u0002\u001a\u0004\b\u0002\u0010\u0004\"\u0017\u0010@\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b@\u0010\u0002\u001a\u0004\bA\u0010\u0004\"\u0017\u0010B\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bB\u0010\u0002\u001a\u0004\bC\u0010\u0004\"\u0017\u0010D\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bD\u0010\u0002\u001a\u0004\bE\u0010\u0004\"\u0017\u0010F\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bF\u0010\u0002\u001a\u0004\bG\u0010\u0004\"\u0017\u0010H\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bH\u0010\u0002\u001a\u0004\bI\u0010\u0004\"\u0017\u0010J\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bJ\u0010\u0002\u001a\u0004\bK\u0010\u0004\"\u0017\u0010L\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bL\u0010\u0002\u001a\u0004\bM\u0010\u0004\"\u0017\u0010N\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bN\u0010\u0002\u001a\u0004\bO\u0010\u0004\"\u0017\u0010P\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bP\u0010\u0002\u001a\u0004\bQ\u0010\u0004\"\u0017\u0010R\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bR\u0010\u0002\u001a\u0004\bS\u0010\u0004\"\u0017\u0010T\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bT\u0010\u0002\u001a\u0004\bU\u0010\u0004\"\u0017\u0010V\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bV\u0010\u0002\u001a\u0004\bW\u0010\u0004\"\u0017\u0010X\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bX\u0010\u0002\u001a\u0004\bY\u0010\u0004\"\u0017\u0010Z\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bZ\u0010\u0002\u001a\u0004\b[\u0010\u0004\"\u0017\u0010\\\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\\\u0010\u0002\u001a\u0004\b]\u0010\u0004¨\u0006^"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "Blue900", "J", "f", "()J", "Blue800", "e", "Blue700", "d", "Blue650", "c", "Blue300", "b", "Blue100", "a", "Blue50", "getBlue50", "Light_Blue", "s", "Plum900", "z", "Plum800", "getPlum800", "Plum700", "y", "Plum200", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "Plum100", "getPlum100", "Plum000", "w", "Slate900", "C", "Slate900Alpha80", "D", "Slate800", "B", "Slate700", "A", "SlateCustomCardLightText", "E", "SlateLineMuted", "F", "PanelBackgroundBlueTint", "getPanelBackgroundBlueTint", "TextMutedSlate", "G", "Green200", "j", "Green500", "getGreen500", "Green600", "getGreen600", "Green700", "k", "Green800", "l", "Green900", "m", "Green100", "getGreen100", "Orange700", "v", "WarningOrange", "Grey800", "r", "Grey700", "q", "Grey600", "p", "Grey300", "o", "Grey100", "n", "GrayDivider", "h", "GrayBackgroundFilters", "g", "GrayShadows", "i", "Violet900", "I", "Violet200", "H", "LocationBannerColorLeft", "t", "LocationBannerColorRight", "u", "Red200", "getRed200", "Red600", "getRed600", "Red800", "getRed800", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    private static final long Blue900 = k0.d(4278729821L);
    private static final long Blue800 = k0.d(4278214806L);
    private static final long Blue700 = k0.d(4278221244L);
    private static final long Blue650 = k0.d(4280052141L);
    private static final long Blue300 = k0.d(4290765813L);
    private static final long Blue100 = k0.d(4293457919L);
    private static final long Blue50 = k0.d(4293981439L);
    private static final long Light_Blue = k0.d(4284839818L);
    private static final long Plum900 = k0.d(4279772489L);
    private static final long Plum800 = k0.d(4281417315L);
    private static final long Plum700 = k0.d(4282668418L);
    private static final long Plum200 = k0.d(4291549173L);
    private static final long Plum100 = k0.d(4292601343L);
    private static final long Plum000 = k0.d(4294573055L);
    private static final long Slate900 = k0.d(4278199100L);
    private static final long Slate900Alpha80 = k0.d(3422561084L);
    private static final long Slate800 = k0.d(4278599529L);
    private static final long Slate700 = k0.d(4281688461L);
    private static final long SlateCustomCardLightText = k0.d(4280630102L);
    private static final long SlateLineMuted = k0.d(4287601315L);
    private static final long PanelBackgroundBlueTint = k0.d(4293850615L);
    private static final long TextMutedSlate = k0.d(4283851374L);
    private static final long Green200 = k0.d(4291033273L);
    private static final long Green500 = k0.d(4283215696L);
    private static final long Green600 = k0.d(4282759805L);
    private static final long Green700 = k0.d(4279404801L);
    private static final long Green800 = k0.d(4278610954L);
    private static final long Green900 = k0.d(4278211077L);
    private static final long Green100 = k0.d(4293196270L);
    private static final long Orange700 = k0.d(4292687616L);
    private static final long WarningOrange = k0.d(4292492091L);
    private static final long Grey800 = k0.d(4284181629L);
    private static final long Grey700 = k0.d(4284511874L);
    private static final long Grey600 = k0.d(4286156441L);
    private static final long Grey300 = k0.d(4290891729L);
    private static final long Grey100 = k0.d(4294243572L);
    private static final long GrayDivider = k0.d(4292861919L);
    private static final long GrayBackgroundFilters = k0.d(4294309624L);
    private static final long GrayShadows = k0.d(4289443519L);
    private static final long Violet900 = k0.d(4284356983L);
    private static final long Violet200 = k0.d(4294498815L);
    private static final long LocationBannerColorLeft = k0.d(4278864801L);
    private static final long LocationBannerColorRight = k0.d(4286071751L);
    private static final long Red200 = k0.d(4294757064L);
    private static final long Red600 = k0.d(4292035138L);
    private static final long Red800 = k0.d(4285996575L);

    public static final long A() {
        return Slate700;
    }

    public static final long B() {
        return Slate800;
    }

    public static final long C() {
        return Slate900;
    }

    public static final long D() {
        return Slate900Alpha80;
    }

    public static final long E() {
        return SlateCustomCardLightText;
    }

    public static final long F() {
        return SlateLineMuted;
    }

    public static final long G() {
        return TextMutedSlate;
    }

    public static final long H() {
        return Violet200;
    }

    public static final long I() {
        return Violet900;
    }

    public static final long J() {
        return WarningOrange;
    }

    public static final long a() {
        return Blue100;
    }

    public static final long b() {
        return Blue300;
    }

    public static final long c() {
        return Blue650;
    }

    public static final long d() {
        return Blue700;
    }

    public static final long e() {
        return Blue800;
    }

    public static final long f() {
        return Blue900;
    }

    public static final long g() {
        return GrayBackgroundFilters;
    }

    public static final long h() {
        return GrayDivider;
    }

    public static final long i() {
        return GrayShadows;
    }

    public static final long j() {
        return Green200;
    }

    public static final long k() {
        return Green700;
    }

    public static final long l() {
        return Green800;
    }

    public static final long m() {
        return Green900;
    }

    public static final long n() {
        return Grey100;
    }

    public static final long o() {
        return Grey300;
    }

    public static final long p() {
        return Grey600;
    }

    public static final long q() {
        return Grey700;
    }

    public static final long r() {
        return Grey800;
    }

    public static final long s() {
        return Light_Blue;
    }

    public static final long t() {
        return LocationBannerColorLeft;
    }

    public static final long u() {
        return LocationBannerColorRight;
    }

    public static final long v() {
        return Orange700;
    }

    public static final long w() {
        return Plum000;
    }

    public static final long x() {
        return Plum200;
    }

    public static final long y() {
        return Plum700;
    }

    public static final long z() {
        return Plum900;
    }
}
