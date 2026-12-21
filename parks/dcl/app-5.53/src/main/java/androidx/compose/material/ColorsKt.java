package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.KeyResolver23;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Colors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0088\u0001\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001c\u0010\u0014\u001a\u00020\u0000*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001a\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\" \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/Color;", "primary", "primaryVariant", "secondary", "secondaryVariant", "background", "surface", "error", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "Landroidx/compose/material/Colors;", "lightColors-2qZNXz8", "(JJJJJJJJJJJJ)Landroidx/compose/material/Colors;", "lightColors", "backgroundColor", "contentColorFor-4WTKRHQ", "(Landroidx/compose/material/Colors;J)J", "contentColorFor", "contentColorFor-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)J", "other", "", "updateColorsFrom", "(Landroidx/compose/material/Colors;Landroidx/compose/material/Colors;)V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalColors", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalColors", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "material_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Colors.kt\nandroidx/compose/material/ColorsKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,352:1\n708#2:353\n696#2:354\n75#3:355\n*S KotlinDebug\n*F\n+ 1 Colors.kt\nandroidx/compose/material/ColorsKt\n*L\n312#1:353\n312#1:354\n312#1:355\n*E\n"})
public final class ColorsKt {
    private static final ProvidableCompositionLocal<Colors> LocalColors = CompositionLocalKt.staticCompositionLocalOf(new Function0<Colors>() { // from class: androidx.compose.material.ColorsKt$LocalColors$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Colors m748invoke() {
            return ColorsKt.m747lightColors2qZNXz8$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, null);
        }
    });

    /* JADX INFO: renamed from: lightColors-2qZNXz8$default, reason: not valid java name */
    public static /* synthetic */ Colors m747lightColors2qZNXz8$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, int i, Object obj) {
        long jColor = (i & 1) != 0 ? ColorKt.Color(4284612846L) : j;
        long jColor2 = (i & 2) != 0 ? ColorKt.Color(4281794739L) : j2;
        long jColor3 = (i & 4) != 0 ? ColorKt.Color(4278442694L) : j3;
        long jColor4 = (i & 8) != 0 ? ColorKt.Color(4278290310L) : j4;
        long jM1472getWhite0d7_KjU = (i & 16) != 0 ? Color.INSTANCE.m1472getWhite0d7_KjU() : j5;
        long jM1472getWhite0d7_KjU2 = (i & 32) != 0 ? Color.INSTANCE.m1472getWhite0d7_KjU() : j6;
        long jColor5 = (i & 64) != 0 ? ColorKt.Color(4289724448L) : j7;
        long jM1472getWhite0d7_KjU3 = (i & 128) != 0 ? Color.INSTANCE.m1472getWhite0d7_KjU() : j8;
        long j13 = jColor;
        long jM1464getBlack0d7_KjU = (i & KeyResolver23.KEY_LENGTH) != 0 ? Color.INSTANCE.m1464getBlack0d7_KjU() : j9;
        long jM1464getBlack0d7_KjU2 = (i & AESEncryption23.CIPHER_CHUNK) != 0 ? Color.INSTANCE.m1464getBlack0d7_KjU() : j10;
        long jM1464getBlack0d7_KjU3 = (i & 1024) != 0 ? Color.INSTANCE.m1464getBlack0d7_KjU() : j11;
        if ((i & 2048) != 0) {
            j12 = Color.INSTANCE.m1472getWhite0d7_KjU();
        }
        return m746lightColors2qZNXz8(j13, jColor2, jColor3, jColor4, jM1472getWhite0d7_KjU, jM1472getWhite0d7_KjU2, jColor5, jM1472getWhite0d7_KjU3, jM1464getBlack0d7_KjU, jM1464getBlack0d7_KjU2, jM1464getBlack0d7_KjU3, j12);
    }

    /* JADX INFO: renamed from: lightColors-2qZNXz8, reason: not valid java name */
    public static final Colors m746lightColors2qZNXz8(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        return new Colors(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, true, null);
    }

    /* JADX INFO: renamed from: contentColorFor-4WTKRHQ, reason: not valid java name */
    public static final long m744contentColorFor4WTKRHQ(Colors colors, long j) {
        if (!Color.m1455equalsimpl0(j, colors.m727getPrimary0d7_KjU()) && !Color.m1455equalsimpl0(j, colors.m728getPrimaryVariant0d7_KjU())) {
            if (!Color.m1455equalsimpl0(j, colors.m729getSecondary0d7_KjU()) && !Color.m1455equalsimpl0(j, colors.m730getSecondaryVariant0d7_KjU())) {
                if (Color.m1455equalsimpl0(j, colors.m720getBackground0d7_KjU())) {
                    return colors.m722getOnBackground0d7_KjU();
                }
                if (Color.m1455equalsimpl0(j, colors.m731getSurface0d7_KjU())) {
                    return colors.m726getOnSurface0d7_KjU();
                }
                return Color.m1455equalsimpl0(j, colors.m721getError0d7_KjU()) ? colors.m723getOnError0d7_KjU() : Color.INSTANCE.m1471getUnspecified0d7_KjU();
            }
            return colors.m725getOnSecondary0d7_KjU();
        }
        return colors.m724getOnPrimary0d7_KjU();
    }

    /* JADX INFO: renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m745contentColorForek8zF_U(long j, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(441849991, i, -1, "androidx.compose.material.contentColorFor (Colors.kt:311)");
        }
        composer.startReplaceGroup(-702388415);
        long jM744contentColorFor4WTKRHQ = m744contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColors(composer, 6), j);
        if (jM744contentColorFor4WTKRHQ == 16) {
            jM744contentColorFor4WTKRHQ = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).getValue();
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM744contentColorFor4WTKRHQ;
    }

    public static final void updateColorsFrom(Colors colors, Colors colors2) {
        colors.m739setPrimary8_81llA$material_release(colors2.m727getPrimary0d7_KjU());
        colors.m740setPrimaryVariant8_81llA$material_release(colors2.m728getPrimaryVariant0d7_KjU());
        colors.m741setSecondary8_81llA$material_release(colors2.m729getSecondary0d7_KjU());
        colors.m742setSecondaryVariant8_81llA$material_release(colors2.m730getSecondaryVariant0d7_KjU());
        colors.m732setBackground8_81llA$material_release(colors2.m720getBackground0d7_KjU());
        colors.m743setSurface8_81llA$material_release(colors2.m731getSurface0d7_KjU());
        colors.m733setError8_81llA$material_release(colors2.m721getError0d7_KjU());
        colors.m736setOnPrimary8_81llA$material_release(colors2.m724getOnPrimary0d7_KjU());
        colors.m737setOnSecondary8_81llA$material_release(colors2.m725getOnSecondary0d7_KjU());
        colors.m734setOnBackground8_81llA$material_release(colors2.m722getOnBackground0d7_KjU());
        colors.m738setOnSurface8_81llA$material_release(colors2.m726getOnSurface0d7_KjU());
        colors.m735setOnError8_81llA$material_release(colors2.m723getOnError0d7_KjU());
        colors.setLight$material_release(colors2.isLight());
    }

    public static final ProvidableCompositionLocal<Colors> getLocalColors() {
        return LocalColors;
    }
}
