package com.disney.wdpro.popup.ui;

import android.content.Context;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.exoplayer.RendererCapabilities;
import coil.ComponentRegistry;
import coil.ImageLoader;
import coil.compose.AsyncImageKt;
import coil.compose.AsyncImagePainter;
import coil.decode.ImageDecoderDecoder;
import com.disney.wdpro.popup.R$dimen;
import com.disney.wdpro.popup.R$mipmap;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BottomBannerOnlyImageKt {

    /* JADX INFO: renamed from: com.disney.wdpro.popup.ui.BottomBannerOnlyImageKt$cardBannerOnlyImage$1, reason: invalid class name */
    static final class AnonymousClass1 implements Function2 {
        final /* synthetic */ MutableState $imageLoaded$delegate;
        final /* synthetic */ ImageLoader $imageLoader;
        final /* synthetic */ MutableState $imageSize$delegate;
        final /* synthetic */ Function0 $onClickClose;
        final /* synthetic */ Function1 $onClickItem;
        final /* synthetic */ SecondTemplateBean $popupData;

        AnonymousClass1(SecondTemplateBean secondTemplateBean, MutableState mutableState, Function1 function1, ImageLoader imageLoader, MutableState mutableState2, Function0 function0) {
            this.$popupData = secondTemplateBean;
            this.$imageSize$delegate = mutableState;
            this.$onClickItem = function1;
            this.$imageLoader = imageLoader;
            this.$imageLoaded$delegate = mutableState2;
            this.$onClickClose = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, LayoutCoordinates it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BottomBannerOnlyImageKt.cardBannerOnlyImage$lambda$8(mutableState, it.mo881getSizeYbymL2g());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function1 function1, SecondTemplateBean secondTemplateBean) {
            function1.invoke(secondTemplateBean.getDeeplink());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, AsyncImagePainter.State.Success it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BottomBannerOnlyImageKt.cardBannerOnlyImage$lambda$5(mutableState, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1296228786, i, -1, "com.disney.wdpro.popup.ui.cardBannerOnlyImage.<anonymous> (BottomBannerOnlyImage.kt:107)");
            }
            String bgImg = this.$popupData.getBgImg();
            String bgImgAcc = this.$popupData.getBgImgAcc();
            ContentScale fillHeight = this.$popupData.getImageRatio() > 5.131579f ? ContentScale.Companion.getFillHeight() : ContentScale.Companion.getFillWidth();
            Modifier.Companion companion = Modifier.Companion;
            composer.startReplaceableGroup(5004770);
            boolean zChanged = composer.changed(this.$imageSize$delegate);
            final MutableState mutableState = this.$imageSize$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.disney.wdpro.popup.ui.BottomBannerOnlyImageKt$cardBannerOnlyImage$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BottomBannerOnlyImageKt.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, (LayoutCoordinates) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            Modifier modifierM153heightInVpY3zN4$default = SizeKt.m153heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) objRememberedValue), 0.0f, 1, null), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_card_min_height, composer, 0), 0.0f, 2, null);
            composer.startReplaceableGroup(-1633490746);
            boolean zChanged2 = composer.changed(this.$onClickItem) | composer.changed(this.$popupData);
            final Function1 function1 = this.$onClickItem;
            final SecondTemplateBean secondTemplateBean = this.$popupData;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.disney.wdpro.popup.ui.BottomBannerOnlyImageKt$cardBannerOnlyImage$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return BottomBannerOnlyImageKt.AnonymousClass1.invoke$lambda$3$lambda$2(function1, secondTemplateBean);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceableGroup();
            Modifier modifierM54clickableXHw0xAI$default = ClickableKt.m54clickableXHw0xAI$default(modifierM153heightInVpY3zN4$default, false, null, null, (Function0) objRememberedValue2, 7, null);
            ImageLoader imageLoader = this.$imageLoader;
            composer.startReplaceableGroup(5004770);
            boolean zChanged3 = composer.changed(this.$imageLoaded$delegate);
            final MutableState mutableState2 = this.$imageLoaded$delegate;
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.disney.wdpro.popup.ui.BottomBannerOnlyImageKt$cardBannerOnlyImage$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BottomBannerOnlyImageKt.AnonymousClass1.invoke$lambda$5$lambda$4(mutableState2, (AsyncImagePainter.State.Success) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceableGroup();
            AsyncImageKt.m1677AsyncImageQ4Kwu38(bgImg, bgImgAcc, imageLoader, modifierM54clickableXHw0xAI$default, null, null, null, null, (Function1) objRememberedValue3, null, null, fillHeight, 0.0f, null, 0, composer, 100663296, 0, 30448);
            Modifier modifierM140padding3ABfNKs = PaddingKt.m140padding3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_info_padding, composer, 0));
            SecondTemplateBean secondTemplateBean2 = this.$popupData;
            Function0 function0 = this.$onClickClose;
            MutableState mutableState3 = this.$imageLoaded$delegate;
            composer.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composer.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
            Function3 function3MaterializerOf = LayoutKt.materializerOf(modifierM140padding3ABfNKs);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            composer.disableReusing();
            Composer composerM295constructorimpl = Updater.m295constructorimpl(composer);
            Updater.m296setimpl(composerM295constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m296setimpl(composerM295constructorimpl, density, companion3.getSetDensity());
            Updater.m296setimpl(composerM295constructorimpl, layoutDirection, companion3.getSetLayoutDirection());
            Updater.m296setimpl(composerM295constructorimpl, viewConfiguration, companion3.getSetViewConfiguration());
            composer.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.m288boximpl(SkippableUpdater.m289constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            composer.startReplaceableGroup(-1163856341);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical top2 = companion2.getTop();
            Modifier modifierM151height3ABfNKs = SizeKt.m151height3ABfNKs(PaddingKt.m142paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, 0.0f, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_title_padding, composer, 0), 0.0f, 11, null), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_title_height, composer, 0));
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), top2, composer, 48);
            composer.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection2 = (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composer.consume(CompositionLocalsKt.getLocalViewConfiguration());
            Function0 constructor2 = companion3.getConstructor();
            Function3 function3MaterializerOf2 = LayoutKt.materializerOf(modifierM151height3ABfNKs);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            composer.disableReusing();
            Composer composerM295constructorimpl2 = Updater.m295constructorimpl(composer);
            Updater.m296setimpl(composerM295constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m296setimpl(composerM295constructorimpl2, density2, companion3.getSetDensity());
            Updater.m296setimpl(composerM295constructorimpl2, layoutDirection2, companion3.getSetLayoutDirection());
            Updater.m296setimpl(composerM295constructorimpl2, viewConfiguration2, companion3.getSetViewConfiguration());
            composer.enableReusing();
            function3MaterializerOf2.invoke(SkippableUpdater.m288boximpl(SkippableUpdater.m289constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            composer.startReplaceableGroup(-678309503);
            SpacerKt.Spacer(RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), composer, 0);
            composer.startReplaceableGroup(815727176);
            if (BottomBannerOnlyImageKt.cardBannerOnlyImage$lambda$4(mutableState3) && !Intrinsics.areEqual(secondTemplateBean2.getShowCloseButton(), "0")) {
                ImageKt.Image(PainterResources_androidKt.painterResource(R$mipmap.popup_bottom_banner_close, composer, 0), null, SizeKt.m154size3ABfNKs(ClickableKt.m54clickableXHw0xAI$default(companion, false, null, null, function0, 7, null), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_title_height, composer, 0)), null, null, 0.0f, null, composer, 48, 120);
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

    public static final void cardBannerOnlyImage(final SecondTemplateBean popupData, final int i, final Function1 onClickItem, final Function0 onClickClose, Composer composer, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(popupData, "popupData");
        Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
        Intrinsics.checkNotNullParameter(onClickClose, "onClickClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(253417746);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(popupData) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(onClickItem) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(onClickClose) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(253417746, i3, -1, "com.disney.wdpro.popup.ui.cardBannerOnlyImage (BottomBannerOnlyImage.kt:75)");
            }
            Number numberValueOf = popupData.getAnimationInterval() == 0.0f ? 450 : Float.valueOf(popupData.getAnimationInterval() * 1000);
            ImageLoader.Builder builderAllowHardware = new ImageLoader.Builder((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).crossfade(popupData.getCloseAnimation() ? 0 : numberValueOf.intValue()).allowHardware(false);
            ComponentRegistry.Builder builder = new ComponentRegistry.Builder();
            builder.add(new ImageDecoderDecoder.Factory(false, 1, null));
            ImageLoader imageLoaderBuild = builderAllowHardware.components(builder.build()).build();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m1435boximpl(IntSize.Companion.m1444getZeroYbymL2g()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            SurfaceKt.m253SurfaceFjzlyU(PaddingKt.m142paddingqDBjuR0$default(OffsetKt.m132offsetVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0.0f, Dp.m1392constructorimpl(Dp.m1392constructorimpl(20) * cardBannerOnlyImage$lambda$9(AnimateAsStateKt.animateFloatAsState(cardBannerOnlyImage$lambda$4(mutableState) ? 0.0f : 1.0f, popupData.getCloseAnimation() ? AnimationSpecKt.tween$default(0, 0, null, 6, null) : AnimationSpecKt.tween$default(numberValueOf.intValue(), 0, new CubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f), 2, null), 0.0f, "percentY", null, composerStartRestartGroup, 3072, 20))), 1, null), 0.0f, 0.0f, 0.0f, Dp.m1392constructorimpl(((Dp) RangesKt.coerceAtLeast(Dp.m1390boximpl(Dp.m1392constructorimpl(0)), Dp.m1390boximpl(Dp.m1392constructorimpl((i / ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).getDensity()) - 15)))).m1398unboximpl() + Dp.m1392constructorimpl(popupData.getBottomPadding())), 7, null), null, Color.Companion.m520getTransparent0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1296228786, true, new AnonymousClass1(popupData, mutableState2, onClickItem, imageLoaderBuild, mutableState, onClickClose)), composerStartRestartGroup, 1573248, 58);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.disney.wdpro.popup.ui.BottomBannerOnlyImageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomBannerOnlyImageKt.cardBannerOnlyImage$lambda$10(popupData, i, onClickItem, onClickClose, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cardBannerOnlyImage$lambda$10(SecondTemplateBean secondTemplateBean, int i, Function1 function1, Function0 function0, int i2, Composer composer, int i3) {
        cardBannerOnlyImage(secondTemplateBean, i, function1, function0, composer, i2 | 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cardBannerOnlyImage$lambda$4(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cardBannerOnlyImage$lambda$5(MutableState mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cardBannerOnlyImage$lambda$8(MutableState mutableState, long j) {
        mutableState.setValue(IntSize.m1435boximpl(j));
    }

    private static final float cardBannerOnlyImage$lambda$9(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    public static final void showBottomBannerOnlyImage(final SecondTemplateBean popupData, final int i, final Function1 onClickItem, final Function0 onClickClose, Composer composer, final int i2) {
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(popupData, "popupData");
        Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
        Intrinsics.checkNotNullParameter(onClickClose, "onClickClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1029870566);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(popupData) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 = i;
            i3 |= composerStartRestartGroup.changed(i4) ? 32 : 16;
        } else {
            i4 = i;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(onClickItem) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(onClickClose) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1029870566, i3, -1, "com.disney.wdpro.popup.ui.showBottomBannerOnlyImage (BottomBannerOnlyImage.kt:59)");
            }
            int maskLayerAlpha = ((int) (popupData.getMaskLayerAlpha() * 255)) & 255;
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM40backgroundbw27NRU$default = BackgroundKt.m40backgroundbw27NRU$default(companion, ColorKt.Color(0, 0, 0, maskLayerAlpha), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            Updater.m296setimpl(composerM295constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m296setimpl(composerM295constructorimpl, density, companion2.getSetDensity());
            Updater.m296setimpl(composerM295constructorimpl, layoutDirection, companion2.getSetLayoutDirection());
            Updater.m296setimpl(composerM295constructorimpl, viewConfiguration, companion2.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.m288boximpl(SkippableUpdater.m289constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-1163856341);
            SpacerKt.Spacer(ColumnScope.weight$default(ColumnScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            cardBannerOnlyImage(popupData, i4, onClickItem, onClickClose, composerStartRestartGroup, i3 & 8190);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.disney.wdpro.popup.ui.BottomBannerOnlyImageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomBannerOnlyImageKt.showBottomBannerOnlyImage$lambda$1(popupData, i, onClickItem, onClickClose, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showBottomBannerOnlyImage$lambda$1(SecondTemplateBean secondTemplateBean, int i, Function1 function1, Function0 function0, int i2, Composer composer, int i3) {
        showBottomBannerOnlyImage(secondTemplateBean, i, function1, function0, composer, i2 | 1);
        return Unit.INSTANCE;
    }
}
