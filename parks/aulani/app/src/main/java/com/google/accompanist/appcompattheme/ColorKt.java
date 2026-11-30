package com.google.accompanist.appcompattheme;

import androidx.compose.ui.graphics.Color;
import androidx.core.graphics.ColorUtils;
import com.google.android.exoplayer2.offline.DownloadService;
import kotlin.Metadata;

/* JADX INFO: compiled from: Color.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a!\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u0003H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\n\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"MINIMUM_CONTRAST", "", "calculateContrastForForeground", "Landroidx/compose/ui/graphics/Color;", DownloadService.KEY_FOREGROUND, "calculateContrastForForeground--OWjLjI", "(JJ)D", "calculateOnColor", "calculateOnColor-8_81llA", "(J)J", "calculateOnColorWithTextColorPrimary", "textColorPrimary", "calculateOnColorWithTextColorPrimary--OWjLjI", "(JJ)J", "appcompat-theme_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ColorKt {
    private static final double MINIMUM_CONTRAST = 4.5d;

    /* JADX INFO: renamed from: calculateContrastForForeground--OWjLjI, reason: not valid java name */
    public static final double m185calculateContrastForForegroundOWjLjI(long j, long j2) {
        return ColorUtils.calculateContrast(androidx.compose.ui.graphics.ColorKt.toArgb-8_81llA(j2), androidx.compose.ui.graphics.ColorKt.toArgb-8_81llA(j));
    }

    /* JADX INFO: renamed from: calculateOnColorWithTextColorPrimary--OWjLjI, reason: not valid java name */
    public static final long m187calculateOnColorWithTextColorPrimaryOWjLjI(long j, long j2) {
        return (Color.equals-impl0(j2, Color.Companion.getUnspecified-0d7_KjU()) || m185calculateContrastForForegroundOWjLjI(j, j2) < MINIMUM_CONTRAST) ? m186calculateOnColor8_81llA(j) : j2;
    }

    /* JADX INFO: renamed from: calculateOnColor-8_81llA, reason: not valid java name */
    public static final long m186calculateOnColor8_81llA(long j) {
        return m185calculateContrastForForegroundOWjLjI(j, Color.Companion.getBlack-0d7_KjU()) > m185calculateContrastForForegroundOWjLjI(j, Color.Companion.getWhite-0d7_KjU()) ? Color.Companion.getBlack-0d7_KjU() : Color.Companion.getWhite-0d7_KjU();
    }
}
