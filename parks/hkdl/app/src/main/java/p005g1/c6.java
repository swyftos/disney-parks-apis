package p005g1;

import android.R;
import android.content.Context;
import android.os.Build;
import androidx.compose.ui.graphics.k0;
import i1.a;
import i1.b;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a\u001d\u0010\f\u001a\u00020\t*\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0007\u001a\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroid/content/Context;", "context", "Lg1/zg;", "g", "(Landroid/content/Context;)Lg1/zg;", "Lg1/a2;", "d", "(Landroid/content/Context;)Lg1/a2;", "a", "Landroidx/compose/ui/graphics/i0;", "", "newLuminance", "h", "(JF)J", "tonalPalette", "e", "(Lg1/zg;)Lg1/a2;", "f", "b", "c", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "DynamicTonalPaletteKt")
public final class c6 {
    public static final ColorScheme a(Context context) {
        return Build.VERSION.SDK_INT >= 34 ? c(context) : b(g(context));
    }

    public static final ColorScheme b(zg zgVar) {
        long primary80 = zgVar.getPrimary80();
        long primary20 = zgVar.getPrimary20();
        long primary30 = zgVar.getPrimary30();
        long primary90 = zgVar.getPrimary90();
        long primary40 = zgVar.getPrimary40();
        long secondary80 = zgVar.getSecondary80();
        long secondary20 = zgVar.getSecondary20();
        long secondary30 = zgVar.getSecondary30();
        long secondary90 = zgVar.getSecondary90();
        long tertiary80 = zgVar.getTertiary80();
        long tertiary20 = zgVar.getTertiary20();
        long tertiary30 = zgVar.getTertiary30();
        long tertiary90 = zgVar.getTertiary90();
        long neutralVariant6 = zgVar.getNeutralVariant6();
        long neutralVariant90 = zgVar.getNeutralVariant90();
        long neutralVariant7 = zgVar.getNeutralVariant6();
        long neutralVariant91 = zgVar.getNeutralVariant90();
        long neutralVariant30 = zgVar.getNeutralVariant30();
        long neutralVariant80 = zgVar.getNeutralVariant80();
        long neutralVariant92 = zgVar.getNeutralVariant90();
        long neutralVariant20 = zgVar.getNeutralVariant20();
        long neutralVariant60 = zgVar.getNeutralVariant60();
        long neutralVariant31 = zgVar.getNeutralVariant30();
        long neutralVariant0 = zgVar.getNeutralVariant0();
        long neutralVariant24 = zgVar.getNeutralVariant24();
        long neutralVariant8 = zgVar.getNeutralVariant6();
        return d2.k(primary80, primary20, primary30, primary90, primary40, secondary80, secondary20, secondary30, secondary90, tertiary80, tertiary20, tertiary30, tertiary90, neutralVariant6, neutralVariant90, neutralVariant7, neutralVariant91, neutralVariant30, neutralVariant80, zgVar.getPrimary80(), neutralVariant92, neutralVariant20, 0L, 0L, 0L, 0L, neutralVariant60, neutralVariant31, neutralVariant0, neutralVariant24, zgVar.getNeutralVariant12(), zgVar.getNeutralVariant17(), zgVar.getNeutralVariant22(), zgVar.getNeutralVariant10(), zgVar.getNeutralVariant4(), neutralVariant8, zgVar.getPrimary90(), zgVar.getPrimary80(), zgVar.getPrimary10(), zgVar.getPrimary30(), zgVar.getSecondary90(), zgVar.getSecondary80(), zgVar.getSecondary10(), zgVar.getSecondary30(), zgVar.getTertiary90(), zgVar.getTertiary80(), zgVar.getTertiary10(), zgVar.getTertiary30(), 62914560, 0, null);
    }

    public static final ColorScheme c(Context context) {
        z1 z1Var = z1.f15533a;
        long jA = z1Var.a(context, R.color.system_primary_dark);
        long jA2 = z1Var.a(context, R.color.system_on_primary_dark);
        long jA3 = z1Var.a(context, R.color.system_primary_container_dark);
        long jA4 = z1Var.a(context, R.color.system_on_primary_container_dark);
        long jA5 = z1Var.a(context, R.color.system_primary_light);
        long jA6 = z1Var.a(context, R.color.system_secondary_dark);
        long jA7 = z1Var.a(context, R.color.system_on_secondary_dark);
        long jA8 = z1Var.a(context, R.color.system_secondary_container_dark);
        long jA9 = z1Var.a(context, R.color.system_on_secondary_container_dark);
        long jA10 = z1Var.a(context, R.color.system_tertiary_dark);
        long jA11 = z1Var.a(context, R.color.system_on_tertiary_dark);
        long jA12 = z1Var.a(context, R.color.system_tertiary_container_dark);
        long jA13 = z1Var.a(context, R.color.system_on_tertiary_container_dark);
        long jA14 = z1Var.a(context, R.color.system_background_dark);
        long jA15 = z1Var.a(context, R.color.system_on_background_dark);
        long jA16 = z1Var.a(context, R.color.system_surface_dark);
        long jA17 = z1Var.a(context, R.color.system_on_surface_dark);
        long jA18 = z1Var.a(context, R.color.system_surface_variant_dark);
        long jA19 = z1Var.a(context, R.color.system_on_surface_variant_dark);
        long jA20 = z1Var.a(context, R.color.system_surface_light);
        long jA21 = z1Var.a(context, R.color.system_on_surface_light);
        long jA22 = z1Var.a(context, R.color.system_outline_dark);
        long jA23 = z1Var.a(context, R.color.system_outline_variant_dark);
        long jA24 = z1Var.a(context, R.color.system_surface_bright_dark);
        long jA25 = z1Var.a(context, R.color.system_surface_dim_dark);
        return d2.k(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, z1Var.a(context, R.color.system_primary_dark), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, z1Var.a(context, R.color.system_surface_container_dark), z1Var.a(context, R.color.system_surface_container_high_dark), z1Var.a(context, R.color.system_surface_container_highest_dark), z1Var.a(context, R.color.system_surface_container_low_dark), z1Var.a(context, R.color.system_surface_container_lowest_dark), jA25, z1Var.a(context, R.color.system_primary_fixed), z1Var.a(context, R.color.system_primary_fixed_dim), z1Var.a(context, R.color.system_on_primary_fixed), z1Var.a(context, R.color.system_on_primary_fixed_variant), z1Var.a(context, R.color.system_secondary_fixed), z1Var.a(context, R.color.system_secondary_fixed_dim), z1Var.a(context, R.color.system_on_secondary_fixed), z1Var.a(context, R.color.system_on_secondary_fixed_variant), z1Var.a(context, R.color.system_tertiary_fixed), z1Var.a(context, R.color.system_tertiary_fixed_dim), z1Var.a(context, R.color.system_on_tertiary_fixed), z1Var.a(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0, null);
    }

    public static final ColorScheme d(Context context) {
        return Build.VERSION.SDK_INT >= 34 ? f(context) : e(g(context));
    }

    public static final ColorScheme e(zg zgVar) {
        long primary40 = zgVar.getPrimary40();
        long primary100 = zgVar.getPrimary100();
        long primary90 = zgVar.getPrimary90();
        long primary10 = zgVar.getPrimary10();
        long primary80 = zgVar.getPrimary80();
        long secondary40 = zgVar.getSecondary40();
        long secondary100 = zgVar.getSecondary100();
        long secondary90 = zgVar.getSecondary90();
        long secondary10 = zgVar.getSecondary10();
        long tertiary40 = zgVar.getTertiary40();
        long tertiary100 = zgVar.getTertiary100();
        long tertiary90 = zgVar.getTertiary90();
        long tertiary10 = zgVar.getTertiary10();
        long neutralVariant98 = zgVar.getNeutralVariant98();
        long neutralVariant10 = zgVar.getNeutralVariant10();
        long neutralVariant99 = zgVar.getNeutralVariant98();
        long neutralVariant11 = zgVar.getNeutralVariant10();
        long neutralVariant90 = zgVar.getNeutralVariant90();
        long neutralVariant30 = zgVar.getNeutralVariant30();
        long neutralVariant20 = zgVar.getNeutralVariant20();
        long neutralVariant95 = zgVar.getNeutralVariant95();
        long neutralVariant50 = zgVar.getNeutralVariant50();
        long neutralVariant80 = zgVar.getNeutralVariant80();
        long neutralVariant0 = zgVar.getNeutralVariant0();
        long neutralVariant910 = zgVar.getNeutralVariant98();
        long neutralVariant87 = zgVar.getNeutralVariant87();
        return d2.r(primary40, primary100, primary90, primary10, primary80, secondary40, secondary100, secondary90, secondary10, tertiary40, tertiary100, tertiary90, tertiary10, neutralVariant98, neutralVariant10, neutralVariant99, neutralVariant11, neutralVariant90, neutralVariant30, zgVar.getPrimary40(), neutralVariant20, neutralVariant95, 0L, 0L, 0L, 0L, neutralVariant50, neutralVariant80, neutralVariant0, neutralVariant910, zgVar.getNeutralVariant94(), zgVar.getNeutralVariant92(), zgVar.getNeutralVariant90(), zgVar.getNeutralVariant96(), zgVar.getNeutralVariant100(), neutralVariant87, zgVar.getPrimary90(), zgVar.getPrimary80(), zgVar.getPrimary10(), zgVar.getPrimary30(), zgVar.getSecondary90(), zgVar.getSecondary80(), zgVar.getSecondary10(), zgVar.getSecondary30(), zgVar.getTertiary90(), zgVar.getTertiary80(), zgVar.getTertiary10(), zgVar.getTertiary30(), 62914560, 0, null);
    }

    public static final ColorScheme f(Context context) {
        z1 z1Var = z1.f15533a;
        long jA = z1Var.a(context, R.color.system_primary_light);
        long jA2 = z1Var.a(context, R.color.system_on_primary_light);
        long jA3 = z1Var.a(context, R.color.system_primary_container_light);
        long jA4 = z1Var.a(context, R.color.system_on_primary_container_light);
        long jA5 = z1Var.a(context, R.color.system_primary_dark);
        long jA6 = z1Var.a(context, R.color.system_secondary_light);
        long jA7 = z1Var.a(context, R.color.system_on_secondary_light);
        long jA8 = z1Var.a(context, R.color.system_secondary_container_light);
        long jA9 = z1Var.a(context, R.color.system_on_secondary_container_light);
        long jA10 = z1Var.a(context, R.color.system_tertiary_light);
        long jA11 = z1Var.a(context, R.color.system_on_tertiary_light);
        long jA12 = z1Var.a(context, R.color.system_tertiary_container_light);
        long jA13 = z1Var.a(context, R.color.system_on_tertiary_container_light);
        long jA14 = z1Var.a(context, R.color.system_background_light);
        long jA15 = z1Var.a(context, R.color.system_on_background_light);
        long jA16 = z1Var.a(context, R.color.system_surface_light);
        long jA17 = z1Var.a(context, R.color.system_on_surface_light);
        long jA18 = z1Var.a(context, R.color.system_surface_variant_light);
        long jA19 = z1Var.a(context, R.color.system_on_surface_variant_light);
        long jA20 = z1Var.a(context, R.color.system_surface_dark);
        long jA21 = z1Var.a(context, R.color.system_on_surface_dark);
        long jA22 = z1Var.a(context, R.color.system_outline_light);
        long jA23 = z1Var.a(context, R.color.system_outline_variant_light);
        long jA24 = z1Var.a(context, R.color.system_surface_bright_light);
        long jA25 = z1Var.a(context, R.color.system_surface_dim_light);
        return d2.r(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, z1Var.a(context, R.color.system_primary_light), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, z1Var.a(context, R.color.system_surface_container_light), z1Var.a(context, R.color.system_surface_container_high_light), z1Var.a(context, R.color.system_surface_container_highest_light), z1Var.a(context, R.color.system_surface_container_low_light), z1Var.a(context, R.color.system_surface_container_lowest_light), jA25, z1Var.a(context, R.color.system_primary_fixed), z1Var.a(context, R.color.system_primary_fixed_dim), z1Var.a(context, R.color.system_on_primary_fixed), z1Var.a(context, R.color.system_on_primary_fixed_variant), z1Var.a(context, R.color.system_secondary_fixed), z1Var.a(context, R.color.system_secondary_fixed_dim), z1Var.a(context, R.color.system_on_secondary_fixed), z1Var.a(context, R.color.system_on_secondary_fixed_variant), z1Var.a(context, R.color.system_tertiary_fixed), z1Var.a(context, R.color.system_tertiary_fixed_dim), z1Var.a(context, R.color.system_on_tertiary_fixed), z1Var.a(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0, null);
    }

    public static final zg g(Context context) {
        z1 z1Var = z1.f15533a;
        return new zg(z1Var.a(context, R.color.system_neutral1_0), z1Var.a(context, R.color.system_neutral1_10), h(z1Var.a(context, R.color.system_neutral1_600), 98.0f), h(z1Var.a(context, R.color.system_neutral1_600), 96.0f), z1Var.a(context, R.color.system_neutral1_50), h(z1Var.a(context, R.color.system_neutral1_600), 94.0f), h(z1Var.a(context, R.color.system_neutral1_600), 92.0f), z1Var.a(context, R.color.system_neutral1_100), h(z1Var.a(context, R.color.system_neutral1_600), 87.0f), z1Var.a(context, R.color.system_neutral1_200), z1Var.a(context, R.color.system_neutral1_300), z1Var.a(context, R.color.system_neutral1_400), z1Var.a(context, R.color.system_neutral1_500), z1Var.a(context, R.color.system_neutral1_600), z1Var.a(context, R.color.system_neutral1_700), h(z1Var.a(context, R.color.system_neutral1_600), 24.0f), h(z1Var.a(context, R.color.system_neutral1_600), 22.0f), z1Var.a(context, R.color.system_neutral1_800), h(z1Var.a(context, R.color.system_neutral1_600), 17.0f), h(z1Var.a(context, R.color.system_neutral1_600), 12.0f), z1Var.a(context, R.color.system_neutral1_900), h(z1Var.a(context, R.color.system_neutral1_600), 6.0f), h(z1Var.a(context, R.color.system_neutral1_600), 4.0f), z1Var.a(context, R.color.system_neutral1_1000), z1Var.a(context, R.color.system_neutral2_0), z1Var.a(context, R.color.system_neutral2_10), h(z1Var.a(context, R.color.system_neutral2_600), 98.0f), h(z1Var.a(context, R.color.system_neutral2_600), 96.0f), z1Var.a(context, R.color.system_neutral2_50), h(z1Var.a(context, R.color.system_neutral2_600), 94.0f), h(z1Var.a(context, R.color.system_neutral2_600), 92.0f), z1Var.a(context, R.color.system_neutral2_100), h(z1Var.a(context, R.color.system_neutral2_600), 87.0f), z1Var.a(context, R.color.system_neutral2_200), z1Var.a(context, R.color.system_neutral2_300), z1Var.a(context, R.color.system_neutral2_400), z1Var.a(context, R.color.system_neutral2_500), z1Var.a(context, R.color.system_neutral2_600), z1Var.a(context, R.color.system_neutral2_700), h(z1Var.a(context, R.color.system_neutral2_600), 24.0f), h(z1Var.a(context, R.color.system_neutral2_600), 22.0f), z1Var.a(context, R.color.system_neutral2_800), h(z1Var.a(context, R.color.system_neutral2_600), 17.0f), h(z1Var.a(context, R.color.system_neutral2_600), 12.0f), z1Var.a(context, R.color.system_neutral2_900), h(z1Var.a(context, R.color.system_neutral2_600), 6.0f), h(z1Var.a(context, R.color.system_neutral2_600), 4.0f), z1Var.a(context, R.color.system_neutral2_1000), z1Var.a(context, R.color.system_accent1_0), z1Var.a(context, R.color.system_accent1_10), z1Var.a(context, R.color.system_accent1_50), z1Var.a(context, R.color.system_accent1_100), z1Var.a(context, R.color.system_accent1_200), z1Var.a(context, R.color.system_accent1_300), z1Var.a(context, R.color.system_accent1_400), z1Var.a(context, R.color.system_accent1_500), z1Var.a(context, R.color.system_accent1_600), z1Var.a(context, R.color.system_accent1_700), z1Var.a(context, R.color.system_accent1_800), z1Var.a(context, R.color.system_accent1_900), z1Var.a(context, R.color.system_accent1_1000), z1Var.a(context, R.color.system_accent2_0), z1Var.a(context, R.color.system_accent2_10), z1Var.a(context, R.color.system_accent2_50), z1Var.a(context, R.color.system_accent2_100), z1Var.a(context, R.color.system_accent2_200), z1Var.a(context, R.color.system_accent2_300), z1Var.a(context, R.color.system_accent2_400), z1Var.a(context, R.color.system_accent2_500), z1Var.a(context, R.color.system_accent2_600), z1Var.a(context, R.color.system_accent2_700), z1Var.a(context, R.color.system_accent2_800), z1Var.a(context, R.color.system_accent2_900), z1Var.a(context, R.color.system_accent2_1000), z1Var.a(context, R.color.system_accent3_0), z1Var.a(context, R.color.system_accent3_10), z1Var.a(context, R.color.system_accent3_50), z1Var.a(context, R.color.system_accent3_100), z1Var.a(context, R.color.system_accent3_200), z1Var.a(context, R.color.system_accent3_300), z1Var.a(context, R.color.system_accent3_400), z1Var.a(context, R.color.system_accent3_500), z1Var.a(context, R.color.system_accent3_600), z1Var.a(context, R.color.system_accent3_700), z1Var.a(context, R.color.system_accent3_800), z1Var.a(context, R.color.system_accent3_900), z1Var.a(context, R.color.system_accent3_1000), null);
    }

    public static final long h(long j6, float f6) {
        double d7 = f6;
        if ((d7 < 1.0E-4d) || (d7 > 99.9999d)) {
            return k0.b(b.f17294a.b(d7));
        }
        a.Companion companion = a.INSTANCE;
        a aVarB = companion.b(k0.k(j6));
        return k0.b(companion.f(aVarB.getHue(), aVarB.getChroma(), f6));
    }
}
