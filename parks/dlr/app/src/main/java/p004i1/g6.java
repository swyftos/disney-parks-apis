package p004i1;

import android.R;
import android.content.Context;
import android.os.Build;
import androidx.compose.ui.graphics.k0;
import k1.a;
import k1.b;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a\u001d\u0010\f\u001a\u00020\t*\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0007\u001a\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroid/content/Context;", "context", "Li1/hi;", "g", "(Landroid/content/Context;)Li1/hi;", "Li1/e2;", "d", "(Landroid/content/Context;)Li1/e2;", "a", "Landroidx/compose/ui/graphics/i0;", "", "newLuminance", "h", "(JF)J", "tonalPalette", "e", "(Li1/hi;)Li1/e2;", "f", "b", "c", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "DynamicTonalPaletteKt")
public final class g6 {
    @NotNull
    public static final ColorScheme a(@NotNull Context context) {
        return Build.VERSION.SDK_INT >= 34 ? c(context) : b(g(context));
    }

    @NotNull
    public static final ColorScheme b(@NotNull hi hiVar) {
        long primary80 = hiVar.getPrimary80();
        long primary20 = hiVar.getPrimary20();
        long primary30 = hiVar.getPrimary30();
        long primary90 = hiVar.getPrimary90();
        long primary40 = hiVar.getPrimary40();
        long secondary80 = hiVar.getSecondary80();
        long secondary20 = hiVar.getSecondary20();
        long secondary30 = hiVar.getSecondary30();
        long secondary90 = hiVar.getSecondary90();
        long tertiary80 = hiVar.getTertiary80();
        long tertiary20 = hiVar.getTertiary20();
        long tertiary30 = hiVar.getTertiary30();
        long tertiary90 = hiVar.getTertiary90();
        long neutralVariant6 = hiVar.getNeutralVariant6();
        long neutralVariant90 = hiVar.getNeutralVariant90();
        long neutralVariant7 = hiVar.getNeutralVariant6();
        long neutralVariant91 = hiVar.getNeutralVariant90();
        long neutralVariant30 = hiVar.getNeutralVariant30();
        long neutralVariant80 = hiVar.getNeutralVariant80();
        long neutralVariant92 = hiVar.getNeutralVariant90();
        long neutralVariant20 = hiVar.getNeutralVariant20();
        long neutralVariant60 = hiVar.getNeutralVariant60();
        long neutralVariant31 = hiVar.getNeutralVariant30();
        long neutralVariant0 = hiVar.getNeutralVariant0();
        long neutralVariant24 = hiVar.getNeutralVariant24();
        long neutralVariant8 = hiVar.getNeutralVariant6();
        return h2.k(primary80, primary20, primary30, primary90, primary40, secondary80, secondary20, secondary30, secondary90, tertiary80, tertiary20, tertiary30, tertiary90, neutralVariant6, neutralVariant90, neutralVariant7, neutralVariant91, neutralVariant30, neutralVariant80, hiVar.getPrimary80(), neutralVariant92, neutralVariant20, 0L, 0L, 0L, 0L, neutralVariant60, neutralVariant31, neutralVariant0, neutralVariant24, hiVar.getNeutralVariant12(), hiVar.getNeutralVariant17(), hiVar.getNeutralVariant22(), hiVar.getNeutralVariant10(), hiVar.getNeutralVariant4(), neutralVariant8, hiVar.getPrimary90(), hiVar.getPrimary80(), hiVar.getPrimary10(), hiVar.getPrimary30(), hiVar.getSecondary90(), hiVar.getSecondary80(), hiVar.getSecondary10(), hiVar.getSecondary30(), hiVar.getTertiary90(), hiVar.getTertiary80(), hiVar.getTertiary10(), hiVar.getTertiary30(), 62914560, 0, null);
    }

    @NotNull
    public static final ColorScheme c(@NotNull Context context) {
        d2 d2Var = d2.f13007a;
        long jA = d2Var.a(context, R.color.system_primary_dark);
        long jA2 = d2Var.a(context, R.color.system_on_primary_dark);
        long jA3 = d2Var.a(context, R.color.system_primary_container_dark);
        long jA4 = d2Var.a(context, R.color.system_on_primary_container_dark);
        long jA5 = d2Var.a(context, R.color.system_primary_light);
        long jA6 = d2Var.a(context, R.color.system_secondary_dark);
        long jA7 = d2Var.a(context, R.color.system_on_secondary_dark);
        long jA8 = d2Var.a(context, R.color.system_secondary_container_dark);
        long jA9 = d2Var.a(context, R.color.system_on_secondary_container_dark);
        long jA10 = d2Var.a(context, R.color.system_tertiary_dark);
        long jA11 = d2Var.a(context, R.color.system_on_tertiary_dark);
        long jA12 = d2Var.a(context, R.color.system_tertiary_container_dark);
        long jA13 = d2Var.a(context, R.color.system_on_tertiary_container_dark);
        long jA14 = d2Var.a(context, R.color.system_background_dark);
        long jA15 = d2Var.a(context, R.color.system_on_background_dark);
        long jA16 = d2Var.a(context, R.color.system_surface_dark);
        long jA17 = d2Var.a(context, R.color.system_on_surface_dark);
        long jA18 = d2Var.a(context, R.color.system_surface_variant_dark);
        long jA19 = d2Var.a(context, R.color.system_on_surface_variant_dark);
        long jA20 = d2Var.a(context, R.color.system_surface_light);
        long jA21 = d2Var.a(context, R.color.system_on_surface_light);
        long jA22 = d2Var.a(context, R.color.system_outline_dark);
        long jA23 = d2Var.a(context, R.color.system_outline_variant_dark);
        long jA24 = d2Var.a(context, R.color.system_surface_bright_dark);
        long jA25 = d2Var.a(context, R.color.system_surface_dim_dark);
        return h2.k(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, d2Var.a(context, R.color.system_primary_dark), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, d2Var.a(context, R.color.system_surface_container_dark), d2Var.a(context, R.color.system_surface_container_high_dark), d2Var.a(context, R.color.system_surface_container_highest_dark), d2Var.a(context, R.color.system_surface_container_low_dark), d2Var.a(context, R.color.system_surface_container_lowest_dark), jA25, d2Var.a(context, R.color.system_primary_fixed), d2Var.a(context, R.color.system_primary_fixed_dim), d2Var.a(context, R.color.system_on_primary_fixed), d2Var.a(context, R.color.system_on_primary_fixed_variant), d2Var.a(context, R.color.system_secondary_fixed), d2Var.a(context, R.color.system_secondary_fixed_dim), d2Var.a(context, R.color.system_on_secondary_fixed), d2Var.a(context, R.color.system_on_secondary_fixed_variant), d2Var.a(context, R.color.system_tertiary_fixed), d2Var.a(context, R.color.system_tertiary_fixed_dim), d2Var.a(context, R.color.system_on_tertiary_fixed), d2Var.a(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0, null);
    }

    @NotNull
    public static final ColorScheme d(@NotNull Context context) {
        return Build.VERSION.SDK_INT >= 34 ? f(context) : e(g(context));
    }

    @NotNull
    public static final ColorScheme e(@NotNull hi hiVar) {
        long primary40 = hiVar.getPrimary40();
        long primary100 = hiVar.getPrimary100();
        long primary90 = hiVar.getPrimary90();
        long primary10 = hiVar.getPrimary10();
        long primary80 = hiVar.getPrimary80();
        long secondary40 = hiVar.getSecondary40();
        long secondary100 = hiVar.getSecondary100();
        long secondary90 = hiVar.getSecondary90();
        long secondary10 = hiVar.getSecondary10();
        long tertiary40 = hiVar.getTertiary40();
        long tertiary100 = hiVar.getTertiary100();
        long tertiary90 = hiVar.getTertiary90();
        long tertiary10 = hiVar.getTertiary10();
        long neutralVariant98 = hiVar.getNeutralVariant98();
        long neutralVariant10 = hiVar.getNeutralVariant10();
        long neutralVariant99 = hiVar.getNeutralVariant98();
        long neutralVariant11 = hiVar.getNeutralVariant10();
        long neutralVariant90 = hiVar.getNeutralVariant90();
        long neutralVariant30 = hiVar.getNeutralVariant30();
        long neutralVariant20 = hiVar.getNeutralVariant20();
        long neutralVariant95 = hiVar.getNeutralVariant95();
        long neutralVariant50 = hiVar.getNeutralVariant50();
        long neutralVariant80 = hiVar.getNeutralVariant80();
        long neutralVariant0 = hiVar.getNeutralVariant0();
        long neutralVariant910 = hiVar.getNeutralVariant98();
        long neutralVariant87 = hiVar.getNeutralVariant87();
        return h2.r(primary40, primary100, primary90, primary10, primary80, secondary40, secondary100, secondary90, secondary10, tertiary40, tertiary100, tertiary90, tertiary10, neutralVariant98, neutralVariant10, neutralVariant99, neutralVariant11, neutralVariant90, neutralVariant30, hiVar.getPrimary40(), neutralVariant20, neutralVariant95, 0L, 0L, 0L, 0L, neutralVariant50, neutralVariant80, neutralVariant0, neutralVariant910, hiVar.getNeutralVariant94(), hiVar.getNeutralVariant92(), hiVar.getNeutralVariant90(), hiVar.getNeutralVariant96(), hiVar.getNeutralVariant100(), neutralVariant87, hiVar.getPrimary90(), hiVar.getPrimary80(), hiVar.getPrimary10(), hiVar.getPrimary30(), hiVar.getSecondary90(), hiVar.getSecondary80(), hiVar.getSecondary10(), hiVar.getSecondary30(), hiVar.getTertiary90(), hiVar.getTertiary80(), hiVar.getTertiary10(), hiVar.getTertiary30(), 62914560, 0, null);
    }

    @NotNull
    public static final ColorScheme f(@NotNull Context context) {
        d2 d2Var = d2.f13007a;
        long jA = d2Var.a(context, R.color.system_primary_light);
        long jA2 = d2Var.a(context, R.color.system_on_primary_light);
        long jA3 = d2Var.a(context, R.color.system_primary_container_light);
        long jA4 = d2Var.a(context, R.color.system_on_primary_container_light);
        long jA5 = d2Var.a(context, R.color.system_primary_dark);
        long jA6 = d2Var.a(context, R.color.system_secondary_light);
        long jA7 = d2Var.a(context, R.color.system_on_secondary_light);
        long jA8 = d2Var.a(context, R.color.system_secondary_container_light);
        long jA9 = d2Var.a(context, R.color.system_on_secondary_container_light);
        long jA10 = d2Var.a(context, R.color.system_tertiary_light);
        long jA11 = d2Var.a(context, R.color.system_on_tertiary_light);
        long jA12 = d2Var.a(context, R.color.system_tertiary_container_light);
        long jA13 = d2Var.a(context, R.color.system_on_tertiary_container_light);
        long jA14 = d2Var.a(context, R.color.system_background_light);
        long jA15 = d2Var.a(context, R.color.system_on_background_light);
        long jA16 = d2Var.a(context, R.color.system_surface_light);
        long jA17 = d2Var.a(context, R.color.system_on_surface_light);
        long jA18 = d2Var.a(context, R.color.system_surface_variant_light);
        long jA19 = d2Var.a(context, R.color.system_on_surface_variant_light);
        long jA20 = d2Var.a(context, R.color.system_surface_dark);
        long jA21 = d2Var.a(context, R.color.system_on_surface_dark);
        long jA22 = d2Var.a(context, R.color.system_outline_light);
        long jA23 = d2Var.a(context, R.color.system_outline_variant_light);
        long jA24 = d2Var.a(context, R.color.system_surface_bright_light);
        long jA25 = d2Var.a(context, R.color.system_surface_dim_light);
        return h2.r(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, d2Var.a(context, R.color.system_primary_light), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, d2Var.a(context, R.color.system_surface_container_light), d2Var.a(context, R.color.system_surface_container_high_light), d2Var.a(context, R.color.system_surface_container_highest_light), d2Var.a(context, R.color.system_surface_container_low_light), d2Var.a(context, R.color.system_surface_container_lowest_light), jA25, d2Var.a(context, R.color.system_primary_fixed), d2Var.a(context, R.color.system_primary_fixed_dim), d2Var.a(context, R.color.system_on_primary_fixed), d2Var.a(context, R.color.system_on_primary_fixed_variant), d2Var.a(context, R.color.system_secondary_fixed), d2Var.a(context, R.color.system_secondary_fixed_dim), d2Var.a(context, R.color.system_on_secondary_fixed), d2Var.a(context, R.color.system_on_secondary_fixed_variant), d2Var.a(context, R.color.system_tertiary_fixed), d2Var.a(context, R.color.system_tertiary_fixed_dim), d2Var.a(context, R.color.system_on_tertiary_fixed), d2Var.a(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0, null);
    }

    @NotNull
    public static final hi g(@NotNull Context context) {
        d2 d2Var = d2.f13007a;
        return new hi(d2Var.a(context, R.color.system_neutral1_0), d2Var.a(context, R.color.system_neutral1_10), h(d2Var.a(context, R.color.system_neutral1_600), 98.0f), h(d2Var.a(context, R.color.system_neutral1_600), 96.0f), d2Var.a(context, R.color.system_neutral1_50), h(d2Var.a(context, R.color.system_neutral1_600), 94.0f), h(d2Var.a(context, R.color.system_neutral1_600), 92.0f), d2Var.a(context, R.color.system_neutral1_100), h(d2Var.a(context, R.color.system_neutral1_600), 87.0f), d2Var.a(context, R.color.system_neutral1_200), d2Var.a(context, R.color.system_neutral1_300), d2Var.a(context, R.color.system_neutral1_400), d2Var.a(context, R.color.system_neutral1_500), d2Var.a(context, R.color.system_neutral1_600), d2Var.a(context, R.color.system_neutral1_700), h(d2Var.a(context, R.color.system_neutral1_600), 24.0f), h(d2Var.a(context, R.color.system_neutral1_600), 22.0f), d2Var.a(context, R.color.system_neutral1_800), h(d2Var.a(context, R.color.system_neutral1_600), 17.0f), h(d2Var.a(context, R.color.system_neutral1_600), 12.0f), d2Var.a(context, R.color.system_neutral1_900), h(d2Var.a(context, R.color.system_neutral1_600), 6.0f), h(d2Var.a(context, R.color.system_neutral1_600), 4.0f), d2Var.a(context, R.color.system_neutral1_1000), d2Var.a(context, R.color.system_neutral2_0), d2Var.a(context, R.color.system_neutral2_10), h(d2Var.a(context, R.color.system_neutral2_600), 98.0f), h(d2Var.a(context, R.color.system_neutral2_600), 96.0f), d2Var.a(context, R.color.system_neutral2_50), h(d2Var.a(context, R.color.system_neutral2_600), 94.0f), h(d2Var.a(context, R.color.system_neutral2_600), 92.0f), d2Var.a(context, R.color.system_neutral2_100), h(d2Var.a(context, R.color.system_neutral2_600), 87.0f), d2Var.a(context, R.color.system_neutral2_200), d2Var.a(context, R.color.system_neutral2_300), d2Var.a(context, R.color.system_neutral2_400), d2Var.a(context, R.color.system_neutral2_500), d2Var.a(context, R.color.system_neutral2_600), d2Var.a(context, R.color.system_neutral2_700), h(d2Var.a(context, R.color.system_neutral2_600), 24.0f), h(d2Var.a(context, R.color.system_neutral2_600), 22.0f), d2Var.a(context, R.color.system_neutral2_800), h(d2Var.a(context, R.color.system_neutral2_600), 17.0f), h(d2Var.a(context, R.color.system_neutral2_600), 12.0f), d2Var.a(context, R.color.system_neutral2_900), h(d2Var.a(context, R.color.system_neutral2_600), 6.0f), h(d2Var.a(context, R.color.system_neutral2_600), 4.0f), d2Var.a(context, R.color.system_neutral2_1000), d2Var.a(context, R.color.system_accent1_0), d2Var.a(context, R.color.system_accent1_10), d2Var.a(context, R.color.system_accent1_50), d2Var.a(context, R.color.system_accent1_100), d2Var.a(context, R.color.system_accent1_200), d2Var.a(context, R.color.system_accent1_300), d2Var.a(context, R.color.system_accent1_400), d2Var.a(context, R.color.system_accent1_500), d2Var.a(context, R.color.system_accent1_600), d2Var.a(context, R.color.system_accent1_700), d2Var.a(context, R.color.system_accent1_800), d2Var.a(context, R.color.system_accent1_900), d2Var.a(context, R.color.system_accent1_1000), d2Var.a(context, R.color.system_accent2_0), d2Var.a(context, R.color.system_accent2_10), d2Var.a(context, R.color.system_accent2_50), d2Var.a(context, R.color.system_accent2_100), d2Var.a(context, R.color.system_accent2_200), d2Var.a(context, R.color.system_accent2_300), d2Var.a(context, R.color.system_accent2_400), d2Var.a(context, R.color.system_accent2_500), d2Var.a(context, R.color.system_accent2_600), d2Var.a(context, R.color.system_accent2_700), d2Var.a(context, R.color.system_accent2_800), d2Var.a(context, R.color.system_accent2_900), d2Var.a(context, R.color.system_accent2_1000), d2Var.a(context, R.color.system_accent3_0), d2Var.a(context, R.color.system_accent3_10), d2Var.a(context, R.color.system_accent3_50), d2Var.a(context, R.color.system_accent3_100), d2Var.a(context, R.color.system_accent3_200), d2Var.a(context, R.color.system_accent3_300), d2Var.a(context, R.color.system_accent3_400), d2Var.a(context, R.color.system_accent3_500), d2Var.a(context, R.color.system_accent3_600), d2Var.a(context, R.color.system_accent3_700), d2Var.a(context, R.color.system_accent3_800), d2Var.a(context, R.color.system_accent3_900), d2Var.a(context, R.color.system_accent3_1000), null);
    }

    public static final long h(long j6, float f6) {
        double d6 = f6;
        if ((d6 < 1.0E-4d) || (d6 > 99.9999d)) {
            return k0.b(b.f17454a.b(d6));
        }
        a.Companion companion = a.INSTANCE;
        a aVarB = companion.b(k0.j(j6));
        return k0.b(companion.f(aVarB.getHue(), aVarB.getChroma(), f6));
    }
}
