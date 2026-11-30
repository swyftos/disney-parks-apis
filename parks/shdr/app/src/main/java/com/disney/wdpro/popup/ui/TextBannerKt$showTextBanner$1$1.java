package com.disney.wdpro.popup.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ButtonColors;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.exoplayer.RendererCapabilities;
import com.disney.wdpro.popup.R$dimen;
import com.disney.wdpro.popup.model.FourTemplateBean;
import com.disney.wdpro.popup.ui.theme.TypeKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class TextBannerKt$showTextBanner$1$1 implements Function2 {
    final /* synthetic */ FourTemplateBean $data;
    final /* synthetic */ Function4 $onButtonClick;

    TextBannerKt$showTextBanner$1$1(FourTemplateBean fourTemplateBean, Function4 function4) {
        this.$data = fourTemplateBean;
        this.$onButtonClick = function4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$3$lambda$2(Function4 function4, FourTemplateBean fourTemplateBean) {
        function4.invoke(fourTemplateBean.getFirstButtonDeeplink(), fourTemplateBean.getFirstButtonClickProperties(), fourTemplateBean.getClosePopupAfterClickFirstButton(), 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$6$lambda$5(Function4 function4, FourTemplateBean fourTemplateBean) {
        function4.invoke(fourTemplateBean.getSecondButtonDeeplink(), fourTemplateBean.getSecondButtonClickProperties(), fourTemplateBean.getClosePopupAfterClickSecondButton(), 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$9$lambda$8(Function4 function4, FourTemplateBean fourTemplateBean) {
        function4.invoke(fourTemplateBean.getThirdButtonDeeplink(), fourTemplateBean.getThirdButtonClickProperties(), fourTemplateBean.getClosePopupAfterClickThirdButton(), 2);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Function4 function4;
        Integer num;
        ColumnScopeInstance columnScopeInstance;
        Modifier.Companion companion;
        FourTemplateBean fourTemplateBean;
        Modifier.Companion companion2;
        FourTemplateBean fourTemplateBean2;
        Object obj;
        Object obj2;
        String str;
        Modifier.Companion companion3;
        Function4 function5;
        int i2;
        int i3;
        FourTemplateBean fourTemplateBean3;
        Object obj3;
        Object obj4;
        String str2;
        final Function4 function6;
        Object obj5;
        Object obj6;
        String str3;
        Composer composer2 = composer;
        if ((i & 3) == 2 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(246643286, i, -1, "com.disney.wdpro.popup.ui.showTextBanner.<anonymous>.<anonymous> (TextBanner.kt:100)");
        }
        Alignment.Companion companion4 = Alignment.Companion;
        Alignment center = companion4.getCenter();
        Modifier.Companion companion5 = Modifier.Companion;
        Modifier modifierM142paddingqDBjuR0$default = PaddingKt.m142paddingqDBjuR0$default(companion5, 0.0f, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_padding_top, composer2, 0), 0.0f, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_padding_bottom, composer2, 0), 5, null);
        FourTemplateBean fourTemplateBean4 = this.$data;
        Function4 function7 = this.$onButtonClick;
        composer2.startReplaceableGroup(733328855);
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composer2, 6);
        composer2.startReplaceableGroup(-1323940314);
        Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
        LayoutDirection layoutDirection = (LayoutDirection) composer2.consume(CompositionLocalsKt.getLocalLayoutDirection());
        ViewConfiguration viewConfiguration = (ViewConfiguration) composer2.consume(CompositionLocalsKt.getLocalViewConfiguration());
        ComposeUiNode.Companion companion6 = ComposeUiNode.Companion;
        Function0 constructor = companion6.getConstructor();
        Function3 function3MaterializerOf = LayoutKt.materializerOf(modifierM142paddingqDBjuR0$default);
        if (composer2.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composer2.startReusableNode();
        if (composer2.getInserting()) {
            composer2.createNode(constructor);
        } else {
            composer2.useNode();
        }
        composer2.disableReusing();
        Composer composerM295constructorimpl = Updater.m295constructorimpl(composer2);
        Updater.m296setimpl(composerM295constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion6.getSetMeasurePolicy());
        Updater.m296setimpl(composerM295constructorimpl, density, companion6.getSetDensity());
        Updater.m296setimpl(composerM295constructorimpl, layoutDirection, companion6.getSetLayoutDirection());
        Updater.m296setimpl(composerM295constructorimpl, viewConfiguration, companion6.getSetViewConfiguration());
        composer2.enableReusing();
        function3MaterializerOf.invoke(SkippableUpdater.m288boximpl(SkippableUpdater.m289constructorimpl(composer2)), composer2, 0);
        composer2.startReplaceableGroup(2058660585);
        composer2.startReplaceableGroup(-2137368960);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        composer2.startReplaceableGroup(-483455358);
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion4.getStart(), composer2, 0);
        composer2.startReplaceableGroup(-1323940314);
        Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
        LayoutDirection layoutDirection2 = (LayoutDirection) composer2.consume(CompositionLocalsKt.getLocalLayoutDirection());
        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composer2.consume(CompositionLocalsKt.getLocalViewConfiguration());
        Function0 constructor2 = companion6.getConstructor();
        Function3 function3MaterializerOf2 = LayoutKt.materializerOf(companion5);
        if (composer2.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composer2.startReusableNode();
        if (composer2.getInserting()) {
            composer2.createNode(constructor2);
        } else {
            composer2.useNode();
        }
        composer2.disableReusing();
        Composer composerM295constructorimpl2 = Updater.m295constructorimpl(composer2);
        Updater.m296setimpl(composerM295constructorimpl2, measurePolicyColumnMeasurePolicy, companion6.getSetMeasurePolicy());
        Updater.m296setimpl(composerM295constructorimpl2, density2, companion6.getSetDensity());
        Updater.m296setimpl(composerM295constructorimpl2, layoutDirection2, companion6.getSetLayoutDirection());
        Updater.m296setimpl(composerM295constructorimpl2, viewConfiguration2, companion6.getSetViewConfiguration());
        composer2.enableReusing();
        function3MaterializerOf2.invoke(SkippableUpdater.m288boximpl(SkippableUpdater.m289constructorimpl(composer2)), composer2, 0);
        composer2.startReplaceableGroup(2058660585);
        composer2.startReplaceableGroup(-1163856341);
        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
        composer2.startReplaceableGroup(-703679718);
        String title = fourTemplateBean4.getTitle();
        if (title == null || title.length() == 0) {
            function4 = function7;
            num = 0;
            columnScopeInstance = columnScopeInstance2;
            companion = companion5;
            fourTemplateBean = fourTemplateBean4;
        } else {
            String title2 = fourTemplateBean4.getTitle();
            Intrinsics.checkNotNull(title2);
            float f = 0;
            fourTemplateBean = fourTemplateBean4;
            function4 = function7;
            columnScopeInstance = columnScopeInstance2;
            companion = companion5;
            num = 0;
            TextKt.m259TextfLXpl1I(title2, PaddingKt.m141paddingqDBjuR0(SizeKt.m155width3ABfNKs(companion5, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_width, composer2, 0)), Dp.m1392constructorimpl(f), Dp.m1392constructorimpl(f), Dp.m1392constructorimpl(f), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_summary_padding_top, composer2, 0)), 0L, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m1362getEllipsisgIe3tQ8(), false, 2, null, TypeKt.getTypography().getSubtitle1(), composer, 0, 3120, 22524);
            composer2 = composer;
        }
        composer2.endReplaceableGroup();
        ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composer2, 0, 1);
        composer2.startReplaceableGroup(-703652582);
        String text = fourTemplateBean.getText();
        if (text == null || text.length() == 0) {
            companion2 = companion;
        } else {
            companion2 = companion;
            Modifier modifierWeight = columnScopeInstance.weight(ScrollKt.verticalScroll$default(SizeKt.m155width3ABfNKs(companion2, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_width, composer2, 0)), scrollStateRememberScrollState, false, null, false, 14, null), 1.0f, false);
            composer2.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), false, composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            Density density3 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection3 = (LayoutDirection) composer2.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration3 = (ViewConfiguration) composer2.consume(CompositionLocalsKt.getLocalViewConfiguration());
            Function0 constructor3 = companion6.getConstructor();
            Function3 function3MaterializerOf3 = LayoutKt.materializerOf(modifierWeight);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            composer2.disableReusing();
            Composer composerM295constructorimpl3 = Updater.m295constructorimpl(composer2);
            Updater.m296setimpl(composerM295constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion6.getSetMeasurePolicy());
            Updater.m296setimpl(composerM295constructorimpl3, density3, companion6.getSetDensity());
            Updater.m296setimpl(composerM295constructorimpl3, layoutDirection3, companion6.getSetLayoutDirection());
            Updater.m296setimpl(composerM295constructorimpl3, viewConfiguration3, companion6.getSetViewConfiguration());
            composer2.enableReusing();
            function3MaterializerOf3.invoke(SkippableUpdater.m288boximpl(SkippableUpdater.m289constructorimpl(composer2)), composer2, num);
            composer2.startReplaceableGroup(2058660585);
            composer2.startReplaceableGroup(-2137368960);
            String text2 = fourTemplateBean.getText();
            if (text2 == null) {
                text2 = "";
            }
            TextBannerKt.HtmlText(text2, TypeKt.getTypography().getBody2(), composer2, 0, 0);
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m151height3ABfNKs(companion2, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_summary_padding_top, composer2, 0)), composer2, 0);
        }
        composer2.endReplaceableGroup();
        composer2.startReplaceableGroup(-703626540);
        String firstButtonTitle = fourTemplateBean.getFirstButtonTitle();
        if (firstButtonTitle == null || firstButtonTitle.length() == 0) {
            fourTemplateBean2 = fourTemplateBean;
            obj = "msg_element_content";
            obj2 = "msg_element_order";
            str = "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String?, kotlin.String?>";
            companion3 = companion2;
            function5 = function4;
            i2 = 2;
            i3 = 0;
        } else {
            if (TypeIntrinsics.isMutableMap(fourTemplateBean.getFirstButtonClickProperties())) {
                Map firstButtonClickProperties = fourTemplateBean.getFirstButtonClickProperties();
                Intrinsics.checkNotNull(firstButtonClickProperties, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String?, kotlin.String?>");
                Map mapAsMutableMap = TypeIntrinsics.asMutableMap(firstButtonClickProperties);
                mapAsMutableMap.put("msg_element_order", String.valueOf(1));
                mapAsMutableMap.put("msg_element_content", fourTemplateBean.getFirstButtonTitle());
            }
            SpacerKt.Spacer(SizeKt.m151height3ABfNKs(companion2, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_padding_top, composer2, 0)), composer2, 0);
            obj2 = "msg_element_order";
            obj = "msg_element_content";
            str = "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String?, kotlin.String?>";
            ButtonColors buttonColorsM222buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m222buttonColorsro_MJ88(Color.Companion.m520getTransparent0d7_KjU(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14);
            Composer composer3 = composer2;
            PaddingValues paddingValuesM136PaddingValues0680j_4 = PaddingKt.m136PaddingValues0680j_4(Dp.m1392constructorimpl(0));
            float f2 = 2;
            RoundedCornerShape roundedCornerShapeM201RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m201RoundedCornerShape0680j_4(Dp.m1392constructorimpl(PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_height, composer3, 0) / f2));
            Modifier.Companion companion7 = companion2;
            Modifier modifierM151height3ABfNKs = SizeKt.m151height3ABfNKs(SizeKt.m155width3ABfNKs(BackgroundKt.background$default(companion7, Brush.Companion.m490horizontalGradient8A3gB4$default(Brush.Companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m502boximpl(ColorKt.Color(4281172218L)), Color.m502boximpl(ColorKt.Color(4280442867L))}), 0.0f, 0.0f, 0, 14, null), RoundedCornerShapeKt.m201RoundedCornerShape0680j_4(Dp.m1392constructorimpl(PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_height, composer3, 0) / f2)), 0.0f, 4, null), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_width, composer3, 0)), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_height, composer3, 0));
            composer3.startReplaceableGroup(-1633490746);
            final Function4 function8 = function4;
            final FourTemplateBean fourTemplateBean5 = fourTemplateBean;
            boolean zChanged = composer3.changed(function8) | composer3.changed(fourTemplateBean5);
            Object objRememberedValue = composer3.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$showTextBanner$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return TextBannerKt$showTextBanner$1$1.invoke$lambda$11$lambda$10$lambda$3$lambda$2(function8, fourTemplateBean5);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue);
            }
            composer3.endReplaceableGroup();
            fourTemplateBean2 = fourTemplateBean5;
            function5 = function8;
            i2 = 2;
            companion3 = companion7;
            ButtonKt.Button((Function0) objRememberedValue, modifierM151height3ABfNKs, false, null, null, roundedCornerShapeM201RoundedCornerShape0680j_4, null, buttonColorsM222buttonColorsro_MJ88, paddingValuesM136PaddingValues0680j_4, ComposableLambdaKt.composableLambda(composer3, 2146293751, true, new Function3() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$showTextBanner$1$1$1$1$4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8, Object obj9) {
                    invoke((RowScope) obj7, (Composer) obj8, ((Number) obj9).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer4, int i4) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    if ((i4 & 17) == 16 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2146293751, i4, -1, "com.disney.wdpro.popup.ui.showTextBanner.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextBanner.kt:176)");
                    }
                    String firstButtonTitle2 = fourTemplateBean5.getFirstButtonTitle();
                    Intrinsics.checkNotNull(firstButtonTitle2);
                    TextKt.m259TextfLXpl1I(firstButtonTitle2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, TypeKt.getTypography().getButton(), composer4, 0, 0, 32766);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), composer, 905994240, 76);
            composer2 = composer;
            i3 = 1;
        }
        composer2.endReplaceableGroup();
        composer2.startReplaceableGroup(-703554598);
        String secondButtonTitle = fourTemplateBean2.getSecondButtonTitle();
        if (secondButtonTitle == null || secondButtonTitle.length() == 0) {
            fourTemplateBean3 = fourTemplateBean2;
            obj3 = obj;
            obj4 = obj2;
            str2 = str;
            function6 = function5;
        } else {
            int i4 = i3 + 1;
            if (TypeIntrinsics.isMutableMap(fourTemplateBean2.getSecondButtonClickProperties())) {
                Map secondButtonClickProperties = fourTemplateBean2.getSecondButtonClickProperties();
                str3 = str;
                Intrinsics.checkNotNull(secondButtonClickProperties, str3);
                Map mapAsMutableMap2 = TypeIntrinsics.asMutableMap(secondButtonClickProperties);
                obj6 = obj2;
                mapAsMutableMap2.put(obj6, String.valueOf(i4));
                obj5 = obj;
                mapAsMutableMap2.put(obj5, fourTemplateBean2.getSecondButtonTitle());
            } else {
                obj5 = obj;
                obj6 = obj2;
                str3 = str;
            }
            SpacerKt.Spacer(SizeKt.m151height3ABfNKs(companion3, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_padding_top, composer2, 0)), composer2, 0);
            obj3 = obj5;
            obj4 = obj6;
            ButtonColors buttonColorsM222buttonColorsro_MJ89 = ButtonDefaults.INSTANCE.m222buttonColorsro_MJ88(Color.Companion.m522getWhite0d7_KjU(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14);
            PaddingValues paddingValuesM136PaddingValues0680j_5 = PaddingKt.m136PaddingValues0680j_4(Dp.m1392constructorimpl(0));
            RoundedCornerShape roundedCornerShapeM201RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m201RoundedCornerShape0680j_4(Dp.m1392constructorimpl(PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_height, composer2, 0) / i2));
            BorderStroke borderStrokeM49BorderStrokecXLIe8U = BorderStrokeKt.m49BorderStrokecXLIe8U(Dp.m1392constructorimpl(1), ColorKt.Color(4278215920L));
            Modifier modifierM151height3ABfNKs2 = SizeKt.m151height3ABfNKs(SizeKt.m155width3ABfNKs(companion3, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_width, composer2, 0)), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_height, composer2, 0));
            composer2.startReplaceableGroup(-1633490746);
            function6 = function5;
            final FourTemplateBean fourTemplateBean6 = fourTemplateBean2;
            boolean zChanged2 = composer2.changed(function6) | composer2.changed(fourTemplateBean6);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$showTextBanner$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return TextBannerKt$showTextBanner$1$1.invoke$lambda$11$lambda$10$lambda$6$lambda$5(function6, fourTemplateBean6);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            composer2.endReplaceableGroup();
            fourTemplateBean3 = fourTemplateBean6;
            str2 = str3;
            ButtonKt.Button((Function0) objRememberedValue2, modifierM151height3ABfNKs2, false, null, null, roundedCornerShapeM201RoundedCornerShape0680j_5, borderStrokeM49BorderStrokecXLIe8U, buttonColorsM222buttonColorsro_MJ89, paddingValuesM136PaddingValues0680j_5, ComposableLambdaKt.composableLambda(composer2, 502344982, true, new Function3() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$showTextBanner$1$1$1$1$7
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8, Object obj9) {
                    invoke((RowScope) obj7, (Composer) obj8, ((Number) obj9).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer4, int i5) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    if ((i5 & 17) == 16 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(502344982, i5, -1, "com.disney.wdpro.popup.ui.showTextBanner.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextBanner.kt:210)");
                    }
                    String secondButtonTitle2 = fourTemplateBean6.getSecondButtonTitle();
                    Intrinsics.checkNotNull(secondButtonTitle2);
                    TextKt.m259TextfLXpl1I(secondButtonTitle2, null, ColorKt.Color(4278215920L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, TypeKt.getTypography().getButton(), composer4, RendererCapabilities.DECODER_SUPPORT_MASK, 0, 32762);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), composer, 907567104, 12);
            composer2 = composer;
            i3 = i4;
        }
        composer2.endReplaceableGroup();
        composer2.startReplaceableGroup(-703490539);
        String thirdButtonTitle = fourTemplateBean3.getThirdButtonTitle();
        if (thirdButtonTitle != null && thirdButtonTitle.length() != 0) {
            int i5 = i3 + 1;
            if (TypeIntrinsics.isMutableMap(fourTemplateBean3.getThirdButtonClickProperties())) {
                Map thirdButtonClickProperties = fourTemplateBean3.getThirdButtonClickProperties();
                Intrinsics.checkNotNull(thirdButtonClickProperties, str2);
                Map mapAsMutableMap3 = TypeIntrinsics.asMutableMap(thirdButtonClickProperties);
                mapAsMutableMap3.put(obj4, String.valueOf(i5));
                mapAsMutableMap3.put(obj3, fourTemplateBean3.getThirdButtonTitle());
            }
            SpacerKt.Spacer(SizeKt.m151height3ABfNKs(companion3, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_padding_top, composer2, 0)), composer2, 0);
            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
            Color.Companion companion8 = Color.Companion;
            ButtonColors buttonColorsM222buttonColorsro_MJ810 = buttonDefaults.m222buttonColorsro_MJ88(companion8.m520getTransparent0d7_KjU(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14);
            Composer composer4 = composer2;
            PaddingValues paddingValuesM136PaddingValues0680j_6 = PaddingKt.m136PaddingValues0680j_4(Dp.m1392constructorimpl(0));
            Modifier modifierM151height3ABfNKs3 = SizeKt.m151height3ABfNKs(SizeKt.m155width3ABfNKs(BackgroundKt.m40backgroundbw27NRU$default(companion3, companion8.m520getTransparent0d7_KjU(), null, 2, null), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_width, composer4, 0)), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_button_height, composer4, 0));
            composer4.startReplaceableGroup(-1633490746);
            final FourTemplateBean fourTemplateBean7 = fourTemplateBean3;
            boolean zChanged3 = composer4.changed(function6) | composer4.changed(fourTemplateBean7);
            Object objRememberedValue3 = composer4.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$showTextBanner$1$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return TextBannerKt$showTextBanner$1$1.invoke$lambda$11$lambda$10$lambda$9$lambda$8(function6, fourTemplateBean7);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue3);
            }
            composer4.endReplaceableGroup();
            ButtonKt.Button((Function0) objRememberedValue3, modifierM151height3ABfNKs3, false, null, null, null, null, buttonColorsM222buttonColorsro_MJ810, paddingValuesM136PaddingValues0680j_6, ComposableLambdaKt.composableLambda(composer4, -1141603787, true, new Function3() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$showTextBanner$1$1$1$1$10
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8, Object obj9) {
                    invoke((RowScope) obj7, (Composer) obj8, ((Number) obj9).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer5, int i6) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    if ((i6 & 17) == 16 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1141603787, i6, -1, "com.disney.wdpro.popup.ui.showTextBanner.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextBanner.kt:244)");
                    }
                    String thirdButtonTitle2 = fourTemplateBean7.getThirdButtonTitle();
                    Intrinsics.checkNotNull(thirdButtonTitle2);
                    TextKt.m259TextfLXpl1I(thirdButtonTitle2, null, ColorKt.Color(4278215920L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, TypeKt.getTypography().getButton(), composer5, RendererCapabilities.DECODER_SUPPORT_MASK, 0, 32762);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), composer, 905994240, 108);
        }
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
