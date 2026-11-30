package com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTheme;", "", "<init>", "()V", "colors", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionColors;", "getColors", "(Landroidx/compose/runtime/Composer;I)Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionColors;", "typography", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;", "getTypography", "(Landroidx/compose/runtime/Composer;I)Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;", "ma-jetpack-compose_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionTheme.kt\ncom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,52:1\n75#2:53\n75#2:54\n*S KotlinDebug\n*F\n+ 1 MAHyperionTheme.kt\ncom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTheme\n*L\n40#1:53\n50#1:54\n*E\n"})
public final class MAHyperionTheme {
    public static final int $stable = 0;
    public static final MAHyperionTheme INSTANCE = new MAHyperionTheme();

    private MAHyperionTheme() {
    }

    @JvmName(name = "getColors")
    public final MAHyperionColors getColors(Composer composer, int i) {
        if (d.P()) {
            d.Y(-101956123, i, -1, "com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme.<get-colors> (MAHyperionTheme.kt:39)");
        }
        MAHyperionColors mAHyperionColors = (MAHyperionColors) composer.p(MAHyperionColorsKt.getLocalHyperionColors());
        if (d.P()) {
            d.X();
        }
        return mAHyperionColors;
    }

    @JvmName(name = "getTypography")
    public final MAHyperionTypography getTypography(Composer composer, int i) {
        if (d.P()) {
            d.Y(265757956, i, -1, "com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme.<get-typography> (MAHyperionTheme.kt:49)");
        }
        MAHyperionTypography mAHyperionTypography = (MAHyperionTypography) composer.p(MAHyperionTypographyKt.getLocalHyperionTypography());
        if (d.P()) {
            d.X();
        }
        return mAHyperionTypography;
    }
}
