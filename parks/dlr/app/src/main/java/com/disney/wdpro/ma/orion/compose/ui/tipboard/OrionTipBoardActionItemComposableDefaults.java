package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.MAColorSelectionStates;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionActionItemDisplayType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import j2.g;
import j3.m0;
import j3.p2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n3.a0;
import n3.m;
import n3.z;
import org.jetbrains.annotations.NotNull;
import q3.e;
import u3.a;
import u3.k;
import u3.q;
import x3.w;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardActionItemComposableDefaults;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;", "bookedStateActionItemColorInformation", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;", "getBookedStateActionItemColorInformation", "()Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;", "nonBookedStateActionItemColorInformation", "getNonBookedStateActionItemColorInformation", "Lj3/p2;", "blackFont16SpanStyle", "Lj3/p2;", "getBlackFont16SpanStyle", "()Lj3/p2;", "blackFont18SpanStyle", "getBlackFont18SpanStyle", "blackFont18SpanGrayColorStyle", "getBlackFont18SpanGrayColorStyle", "romanFont14SpanStyle", "getRomanFont14SpanStyle", "romanFont16SpanStyle", "getRomanFont16SpanStyle", "heavyFont14SpanStyle", "getHeavyFont14SpanStyle", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardActionItemComposableDefaults {
    public static final int $stable;

    @NotNull
    public static final OrionTipBoardActionItemComposableDefaults INSTANCE = new OrionTipBoardActionItemComposableDefaults();

    @NotNull
    private static final p2 blackFont16SpanStyle;

    @NotNull
    private static final p2 blackFont18SpanGrayColorStyle;

    @NotNull
    private static final p2 blackFont18SpanStyle;

    @NotNull
    private static final OrionExperienceActionItemColorInformation bookedStateActionItemColorInformation;

    @NotNull
    private static final p2 heavyFont14SpanStyle;

    @NotNull
    private static final OrionExperienceActionItemColorInformation nonBookedStateActionItemColorInformation;

    @NotNull
    private static final p2 romanFont14SpanStyle;

    @NotNull
    private static final p2 romanFont16SpanStyle;

    static {
        OrionActionItemDisplayType orionActionItemDisplayType = OrionActionItemDisplayType.GREEN_STROKE;
        MAColorSelectionStates mAColorSelectionStates = new MAColorSelectionStates(new MAColorType.MAHexColor("#006C00"), new MAColorType.MAHexColor("#FFFFFF"), new MAColorType.MAHexColor("#006C00"));
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        long j = mAHyperionColors.getSlate().getColor900-0d7_KjU();
        i0.a aVar = i0.b;
        bookedStateActionItemColorInformation = new OrionExperienceActionItemColorInformation(orionActionItemDisplayType, mAColorSelectionStates, new MAHyperionColorSelectionStates(j, aVar.k(), mAHyperionColors.getSlate().getColor900-0d7_KjU(), (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(mAHyperionColors.getGreen().getColor800-0d7_KjU(), aVar.k(), mAHyperionColors.getGreen().getColor800-0d7_KjU(), (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(mAHyperionColors.getGreen().getColor800-0d7_KjU(), aVar.k(), mAHyperionColors.getGreen().getColor800-0d7_KjU(), (DefaultConstructorMarker) null));
        nonBookedStateActionItemColorInformation = new OrionExperienceActionItemColorInformation(OrionActionItemDisplayType.BLUE_STROKE, new MAColorSelectionStates(new MAColorType.MAHexColor("#00233C"), new MAColorType.MAHexColor("#FFFFFF"), new MAColorType.MAHexColor("#607682")), new MAHyperionColorSelectionStates(mAHyperionColors.getSlate().getColor900-0d7_KjU(), aVar.k(), mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor700-0d7_KjU(), aVar.k(), mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (DefaultConstructorMarker) null), new MAHyperionColorSelectionStates(mAHyperionColors.getSlate().getColor900-0d7_KjU(), aVar.k(), mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (DefaultConstructorMarker) null));
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
        blackFont16SpanStyle = new p2(0L, w.i(16), hyperionFontWeight.getValue(), (z) null, (a0) null, (m) null, (String) null, w.i(0), (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65401, (DefaultConstructorMarker) null);
        blackFont18SpanStyle = new p2(0L, w.i(18), hyperionFontWeight.getValue(), (z) null, (a0) null, (m) null, (String) null, w.i(0), (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65401, (DefaultConstructorMarker) null);
        blackFont18SpanGrayColorStyle = new p2(mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), w.i(18), hyperionFontWeight.getValue(), (z) null, (a0) null, (m) null, (String) null, w.i(0), (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65400, (DefaultConstructorMarker) null);
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        romanFont14SpanStyle = new p2(0L, w.i(14), hyperionFontWeight2.getValue(), (z) null, (a0) null, (m) null, (String) null, w.i(0), (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65401, (DefaultConstructorMarker) null);
        romanFont16SpanStyle = new p2(0L, w.i(16), hyperionFontWeight2.getValue(), (z) null, (a0) null, (m) null, (String) null, w.i(0), (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65401, (DefaultConstructorMarker) null);
        heavyFont14SpanStyle = new p2(0L, w.i(14), MAHyperionTypography.HyperionFontWeight.HEAVY_700.getValue(), (z) null, (a0) null, (m) null, (String) null, w.i(0), (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65401, (DefaultConstructorMarker) null);
        $stable = 8;
    }

    private OrionTipBoardActionItemComposableDefaults() {
    }

    @NotNull
    public final p2 getBlackFont16SpanStyle() {
        return blackFont16SpanStyle;
    }

    @NotNull
    public final p2 getBlackFont18SpanGrayColorStyle() {
        return blackFont18SpanGrayColorStyle;
    }

    @NotNull
    public final p2 getBlackFont18SpanStyle() {
        return blackFont18SpanStyle;
    }

    @NotNull
    public final OrionExperienceActionItemColorInformation getBookedStateActionItemColorInformation() {
        return bookedStateActionItemColorInformation;
    }

    @NotNull
    public final p2 getHeavyFont14SpanStyle() {
        return heavyFont14SpanStyle;
    }

    @NotNull
    public final OrionExperienceActionItemColorInformation getNonBookedStateActionItemColorInformation() {
        return nonBookedStateActionItemColorInformation;
    }

    @NotNull
    public final p2 getRomanFont14SpanStyle() {
        return romanFont14SpanStyle;
    }

    @NotNull
    public final p2 getRomanFont16SpanStyle() {
        return romanFont16SpanStyle;
    }
}
