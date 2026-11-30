package com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTheme;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionColors;", "getColors", "(Ln1/m;I)Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionColors;", "colors", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;", "getTypography", "(Ln1/m;I)Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;", "typography", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionTheme.kt\ncom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,52:1\n75#2:53\n75#2:54\n*S KotlinDebug\n*F\n+ 1 MAHyperionTheme.kt\ncom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTheme\n*L\n40#1:53\n50#1:54\n*E\n"})
public final class MAHyperionTheme {
    public static final int $stable = 0;

    @NotNull
    public static final MAHyperionTheme INSTANCE = new MAHyperionTheme();

    private MAHyperionTheme() {
    }

    @JvmName(name = "getColors")
    @NotNull
    public final MAHyperionColors getColors(@Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(-101956123, i, -1, "com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme.<get-colors> (MAHyperionTheme.kt:39)");
        }
        MAHyperionColors mAHyperionColors = (MAHyperionColors) mVar.l(MAHyperionColorsKt.getLocalHyperionColors());
        if (w.P()) {
            w.X();
        }
        return mAHyperionColors;
    }

    @JvmName(name = "getTypography")
    @NotNull
    public final MAHyperionTypography getTypography(@Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(265757956, i, -1, "com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme.<get-typography> (MAHyperionTheme.kt:49)");
        }
        MAHyperionTypography mAHyperionTypography = (MAHyperionTypography) mVar.l(MAHyperionTypographyKt.getLocalHyperionTypography());
        if (w.P()) {
            w.X();
        }
        return mAHyperionTypography;
    }
}
