package com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.preview;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.MACloseDialogConfig;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog.ShowCloseDialog;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import u3.j;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"getData", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MACloseDialogConfig;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMACloseDialogDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MACloseDialogDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/preview/MACloseDialogDataProviderKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,80:1\n113#2:81\n113#2:82\n*S KotlinDebug\n*F\n+ 1 MACloseDialogDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/preview/MACloseDialogDataProviderKt\n*L\n34#1:81\n47#1:82\n*E\n"})
public final class MACloseDialogDataProviderKt {
    @NotNull
    public static final MACloseDialogConfig getData() {
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Are You Sure ?", (String) null, 2, (DefaultConstructorMarker) null);
        j.a aVar = j.b;
        int iA = aVar.a();
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        float f = 16;
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(textWithAccessibility, iA, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 27, 8, (Object) null), new MAPadding(h.h(f), h.h(f), 0.0f, 0.0f, 12, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
        float f2 = 12;
        MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(new TextWithAccessibility("Your selections will not be saved.", (String) null, 2, (DefaultConstructorMarker) null), aVar.a(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), new MAPadding(0.0f, 0.0f, h.h(f2), h.h(f2), 3, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Stay", (String) null, 2, (DefaultConstructorMarker) null);
        int iA2 = aVar.a();
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.BLACK_900;
        return new MACloseDialogConfig(mATextStyleConfig, mATextStyleConfig2, new MATextStyleConfig(textWithAccessibility2, iA2, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 22, 8, (Object) null), (MAPadding) null, 8, (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility("Leave", (String) null, 2, (DefaultConstructorMarker) null), aVar.a(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 22, 8, (Object) null), (MAPadding) null, 8, (DefaultConstructorMarker) null), new ShowCloseDialog(true), new Function0() { // from class: k00.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: k00.b
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: k00.c
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: k00.d
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, null, 512, null);
    }
}
