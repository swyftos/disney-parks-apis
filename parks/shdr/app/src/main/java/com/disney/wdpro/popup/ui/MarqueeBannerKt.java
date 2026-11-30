package com.disney.wdpro.popup.ui;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.IconKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.exoplayer.RendererCapabilities;
import coil.ComponentRegistry;
import coil.ImageLoader;
import coil.decode.ImageDecoderDecoder;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.popup.R$dimen;
import com.disney.wdpro.popup.R$mipmap;
import com.disney.wdpro.popup.model.FirstTemplateBean;
import com.google.accompanist.pager.Pager;
import com.google.accompanist.pager.PagerState;
import com.google.accompanist.pager.PagerStateKt;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class MarqueeBannerKt {
    public static final void showMarqueeBanner(final AnalyticsHelper analyticsHelper, FirstTemplateBean firstTemplateBean, final Function2 onCloseClick, final Function2 onItemClick, Composer composer, final int i) {
        int i2;
        Modifier.Companion companion;
        Object obj;
        float f;
        final FirstTemplateBean data = firstTemplateBean;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(680636384);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(analyticsHelper) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(data) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(onCloseClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(onItemClick) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(680636384, i2, -1, "com.disney.wdpro.popup.ui.showMarqueeBanner (MarqueeBanner.kt:55)");
            }
            List items = data.getItems();
            int size = items != null ? items.size() : 0;
            final PagerState pagerStateRememberPagerState = PagerStateKt.rememberPagerState(0, composerStartRestartGroup, 6, 0);
            ImageLoader.Builder builderAllowHardware = new ImageLoader.Builder((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).crossfade(data.getCloseAnimation() ? 0 : 1000).allowHardware(false);
            ComponentRegistry.Builder builder = new ComponentRegistry.Builder();
            builder.add(new ImageDecoderDecoder.Factory(false, 1, null));
            ImageLoader imageLoaderBuild = builderAllowHardware.components(builder.build()).build();
            int maskLayerAlpha = ((int) (data.getMaskLayerAlpha() * 255)) & 255;
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            String closeButtonPosition = data.getCloseButtonPosition();
            Modifier.Companion companion3 = Modifier.Companion;
            Modifier modifierM40backgroundbw27NRU$default = BackgroundKt.m40backgroundbw27NRU$default(SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null), ColorKt.Color(0, 0, 0, maskLayerAlpha), null, 2, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Companion companion4 = Alignment.Companion;
            Alignment.Horizontal centerHorizontally = companion4.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion5 = ComposeUiNode.Companion;
            Function0 constructor = companion5.getConstructor();
            Function3 function3MaterializerOf = LayoutKt.materializerOf(modifierM40backgroundbw27NRU$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerStartRestartGroup.disableReusing();
            Composer composerM295constructorimpl = Updater.m295constructorimpl(composerStartRestartGroup);
            Updater.m296setimpl(composerM295constructorimpl, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m296setimpl(composerM295constructorimpl, density, companion5.getSetDensity());
            Updater.m296setimpl(composerM295constructorimpl, layoutDirection, companion5.getSetLayoutDirection());
            Updater.m296setimpl(composerM295constructorimpl, viewConfiguration, companion5.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.m288boximpl(SkippableUpdater.m289constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-1163856341);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(1493015083);
            if (StringsKt.equals(UIProperty.bottom, closeButtonPosition, true) || !showMarqueeBanner$lambda$2(mutableState) || Intrinsics.areEqual(data.getShowCloseButton(), "0")) {
                companion = companion3;
                obj = null;
                f = 0.0f;
            } else {
                Painter painterPainterResource = PainterResources_androidKt.painterResource(R$mipmap.popup_marquee_banner_close, composerStartRestartGroup, 0);
                Modifier modifierM142paddingqDBjuR0$default = PaddingKt.m142paddingqDBjuR0$default(columnScopeInstance.align(companion3, companion4.getEnd()), 0.0f, 0.0f, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_close_icon_padding_right, composerStartRestartGroup, 0), 0.0f, 11, null);
                composerStartRestartGroup.startReplaceableGroup(-1746271574);
                boolean zChanged = composerStartRestartGroup.changed(onCloseClick) | composerStartRestartGroup.changed(data) | composerStartRestartGroup.changed(pagerStateRememberPagerState);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == companion2.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.disney.wdpro.popup.ui.MarqueeBannerKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return MarqueeBannerKt.showMarqueeBanner$lambda$8$lambda$5$lambda$4(onCloseClick, data, pagerStateRememberPagerState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                obj = null;
                f = 0.0f;
                companion = companion3;
                IconKt.m251Iconww6aTOc(painterPainterResource, null, ClickableKt.m54clickableXHw0xAI$default(modifierM142paddingqDBjuR0$default, false, null, null, (Function0) objRememberedValue2, 7, null), Color.Companion.m522getWhite0d7_KjU(), composerStartRestartGroup, 3120, 0);
                SpacerKt.Spacer(SizeKt.m151height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_close_icon_padding_bottom, composerStartRestartGroup, 0)), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceableGroup();
            PaddingValues paddingValuesM138PaddingValuesYgX7TsA$default = PaddingKt.m138PaddingValuesYgX7TsA$default(Dp.m1392constructorimpl(Dp.m1392constructorimpl(Dp.m1392constructorimpl(((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).screenWidthDp) - PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_card_width, composerStartRestartGroup, 0)) / 2), f, 2, obj);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, f, 1, obj);
            Modifier.Companion companion6 = companion;
            MarqueeBannerKt$showMarqueeBanner$1$2 marqueeBannerKt$showMarqueeBanner$1$2 = new MarqueeBannerKt$showMarqueeBanner$1$2(items, pagerStateRememberPagerState, data, analyticsHelper, onItemClick, imageLoaderBuild, mutableState);
            data = data;
            Pager.m3173HorizontalPager7SJwSw(size, modifierFillMaxWidth$default, pagerStateRememberPagerState, false, 0.0f, paddingValuesM138PaddingValuesYgX7TsA$default, null, null, null, false, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -624038651, true, marqueeBannerKt$showMarqueeBanner$1$2), composerStartRestartGroup, 48, 6, 984);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.startReplaceableGroup(1493102197);
            if (StringsKt.equals(UIProperty.bottom, closeButtonPosition, true) && showMarqueeBanner$lambda$2(mutableState) && !Intrinsics.areEqual(data.getShowCloseButton(), "0")) {
                SpacerKt.Spacer(SizeKt.m151height3ABfNKs(companion6, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_close_icon_padding_top, composerStartRestartGroup, 0)), composerStartRestartGroup, 0);
                Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R$mipmap.popup_marquee_banner_close, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1746271574);
                boolean zChanged2 = composerStartRestartGroup.changed(onCloseClick) | composerStartRestartGroup.changed(data) | composerStartRestartGroup.changed(pagerStateRememberPagerState);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue3 == companion2.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.disney.wdpro.popup.ui.MarqueeBannerKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return MarqueeBannerKt.showMarqueeBanner$lambda$8$lambda$7$lambda$6(onCloseClick, data, pagerStateRememberPagerState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                IconKt.m251Iconww6aTOc(painterPainterResource2, null, ClickableKt.m54clickableXHw0xAI$default(companion6, false, null, null, (Function0) objRememberedValue3, 7, null), Color.Companion.m522getWhite0d7_KjU(), composerStartRestartGroup, 3120, 0);
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.disney.wdpro.popup.ui.MarqueeBannerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return MarqueeBannerKt.showMarqueeBanner$lambda$9(analyticsHelper, data, onCloseClick, onItemClick, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean showMarqueeBanner$lambda$2(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMarqueeBanner$lambda$3(MutableState mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMarqueeBanner$lambda$8$lambda$5$lambda$4(Function2 function2, FirstTemplateBean firstTemplateBean, PagerState pagerState) {
        function2.invoke(firstTemplateBean, Integer.valueOf(pagerState.getCurrentPage()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMarqueeBanner$lambda$8$lambda$7$lambda$6(Function2 function2, FirstTemplateBean firstTemplateBean, PagerState pagerState) {
        function2.invoke(firstTemplateBean, Integer.valueOf(pagerState.getCurrentPage()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMarqueeBanner$lambda$9(AnalyticsHelper analyticsHelper, FirstTemplateBean firstTemplateBean, Function2 function2, Function2 function3, int i, Composer composer, int i2) {
        showMarqueeBanner(analyticsHelper, firstTemplateBean, function2, function3, composer, i | 1);
        return Unit.INSTANCE;
    }
}
