package com.airbnb.lottie.compose;

import android.graphics.Matrix;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.ScaleFactor;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.utils.Utils;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: LottieAnimation.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008b\u0001\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0017\u001a±\u0001\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\u0087\u0001\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0002\u0010 \u001a\"\u0010!\u001a\u00020\"*\u00020#2\u0006\u0010$\u001a\u00020%H\u0082\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010'\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"LottieAnimation", "", "composition", "Lcom/airbnb/lottie/LottieComposition;", "progress", "Lkotlin/Function0;", "", "modifier", "Landroidx/compose/ui/Modifier;", "outlineMasksAndMattes", "", "applyOpacityToLayers", "enableMergePaths", "renderMode", "Lcom/airbnb/lottie/RenderMode;", "maintainOriginalImageBounds", "dynamicProperties", "Lcom/airbnb/lottie/compose/LottieDynamicProperties;", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "clipToCompositionBounds", "(Lcom/airbnb/lottie/LottieComposition;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZZLcom/airbnb/lottie/RenderMode;ZLcom/airbnb/lottie/compose/LottieDynamicProperties;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;ZLandroidx/compose/runtime/Composer;III)V", "isPlaying", "restartOnPlay", "clipSpec", "Lcom/airbnb/lottie/compose/LottieClipSpec;", "speed", "iterations", "", "(Lcom/airbnb/lottie/LottieComposition;Landroidx/compose/ui/Modifier;ZZLcom/airbnb/lottie/compose/LottieClipSpec;FIZZZLcom/airbnb/lottie/RenderMode;ZLcom/airbnb/lottie/compose/LottieDynamicProperties;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;ZLandroidx/compose/runtime/Composer;III)V", "(Lcom/airbnb/lottie/LottieComposition;FLandroidx/compose/ui/Modifier;ZZZLcom/airbnb/lottie/RenderMode;ZLcom/airbnb/lottie/compose/LottieDynamicProperties;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;ZLandroidx/compose/runtime/Composer;III)V", "times", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/geometry/Size;", "scale", "Landroidx/compose/ui/layout/ScaleFactor;", "times-UQTWf7w", "(JJ)J", "lottie-compose_release"}, k = 2, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LottieAnimationKt {
    public static final void LottieAnimation(final LottieComposition lottieComposition, final Function0<Float> function0, Modifier modifier, boolean z, boolean z2, boolean z3, RenderMode renderMode, boolean z4, LottieDynamicProperties lottieDynamicProperties, Alignment alignment, ContentScale contentScale, boolean z5, Composer composer, final int i, final int i2, final int i3) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(function0, "progress");
        Composer composerStartRestartGroup = composer.startRestartGroup(185150517);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LottieAnimation)P(3,10,8,9,1,6,11,7,5!1,4)");
        final Modifier modifier2 = (i3 & 4) != 0 ? (Modifier) Modifier.Companion : modifier;
        final boolean z6 = (i3 & 8) != 0 ? false : z;
        final boolean z7 = (i3 & 16) != 0 ? false : z2;
        final boolean z8 = (i3 & 32) != 0 ? false : z3;
        final RenderMode renderMode2 = (i3 & 64) != 0 ? RenderMode.AUTOMATIC : renderMode;
        final boolean z9 = (i3 & 128) != 0 ? false : z4;
        final LottieDynamicProperties lottieDynamicProperties2 = (i3 & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? null : lottieDynamicProperties;
        final Alignment center = (i3 & 512) != 0 ? Alignment.Companion.getCenter() : alignment;
        final ContentScale fit = (i3 & 1024) != 0 ? ContentScale.Companion.getFit() : contentScale;
        final boolean z10 = (i3 & 2048) != 0 ? true : z5;
        composerStartRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember):Composables.kt#9igjgp");
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new LottieDrawable();
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final LottieDrawable lottieDrawable = (LottieDrawable) objRememberedValue;
        composerStartRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember):Composables.kt#9igjgp");
        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new Matrix();
            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final Matrix matrix = (Matrix) objRememberedValue2;
        composerStartRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember):Composables.kt#9igjgp");
        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
            objRememberedValue3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState = (MutableState) objRememberedValue3;
        composerStartRestartGroup.startReplaceableGroup(185151250);
        if (lottieComposition == null || lottieComposition.getDuration() == 0.0f) {
            final LottieDynamicProperties lottieDynamicProperties3 = lottieDynamicProperties2;
            final boolean z11 = z6;
            composerStartRestartGroup.endReplaceableGroup();
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt.LottieAnimation.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i4) {
                        LottieAnimationKt.LottieAnimation(lottieComposition, function0, modifier2, z11, z7, z8, renderMode2, z9, lottieDynamicProperties3, center, fit, z10, composer3, i | 1, i2, i3);
                    }
                });
            }
            BoxKt.Box(modifier2, composer2, (i >> 6) & 14);
            return;
        }
        composerStartRestartGroup.endReplaceableGroup();
        float fDpScale = Utils.dpScale();
        final boolean z12 = z7;
        final boolean z13 = z8;
        final RenderMode renderMode3 = renderMode2;
        final boolean z14 = z9;
        final Alignment alignment2 = center;
        final ContentScale contentScale2 = fit;
        final boolean z15 = z10;
        final LottieDynamicProperties lottieDynamicProperties4 = lottieDynamicProperties2;
        final boolean z16 = z6;
        CanvasKt.Canvas(SizeKt.size-VpY3zN4(modifier2, Dp.constructor-impl(lottieComposition.getBounds().width() / fDpScale), Dp.constructor-impl(lottieComposition.getBounds().height() / fDpScale)), new Function1<DrawScope, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt.LottieAnimation.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((DrawScope) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(DrawScope drawScope) {
                Intrinsics.checkNotNullParameter(drawScope, "$this$Canvas");
                LottieComposition lottieComposition2 = lottieComposition;
                ContentScale contentScale3 = contentScale2;
                Alignment alignment3 = alignment2;
                Matrix matrix2 = matrix;
                LottieDrawable lottieDrawable2 = lottieDrawable;
                boolean z17 = z13;
                RenderMode renderMode4 = renderMode3;
                LottieDynamicProperties lottieDynamicProperties5 = lottieDynamicProperties2;
                boolean z18 = z6;
                boolean z19 = z12;
                boolean z20 = z14;
                boolean z21 = z15;
                Function0<Float> function1 = function0;
                MutableState<LottieDynamicProperties> mutableState2 = mutableState;
                Canvas canvas = drawScope.getDrawContext().getCanvas();
                long jSize = androidx.compose.ui.geometry.SizeKt.Size(lottieComposition2.getBounds().width(), lottieComposition2.getBounds().height());
                long jIntSize = IntSizeKt.IntSize(MathKt.roundToInt(Size.getWidth-impl(drawScope.getSize-NH-jbRc())), MathKt.roundToInt(Size.getHeight-impl(drawScope.getSize-NH-jbRc())));
                long j = contentScale3.computeScaleFactor-H7hwNQA(jSize, drawScope.getSize-NH-jbRc());
                long j2 = alignment3.align-KFBX0sM(LottieAnimationKt.m228timesUQTWf7w(jSize, j), jIntSize, drawScope.getLayoutDirection());
                matrix2.reset();
                matrix2.preTranslate(IntOffset.getX-impl(j2), IntOffset.getY-impl(j2));
                matrix2.preScale(ScaleFactor.getScaleX-impl(j), ScaleFactor.getScaleY-impl(j));
                lottieDrawable2.enableMergePathsForKitKatAndAbove(z17);
                lottieDrawable2.setRenderMode(renderMode4);
                lottieDrawable2.setComposition(lottieComposition2);
                if (lottieDynamicProperties5 != LottieAnimationKt.m221LottieAnimation$lambda3(mutableState2)) {
                    LottieDynamicProperties lottieDynamicPropertiesM221LottieAnimation$lambda3 = LottieAnimationKt.m221LottieAnimation$lambda3(mutableState2);
                    if (lottieDynamicPropertiesM221LottieAnimation$lambda3 != null) {
                        lottieDynamicPropertiesM221LottieAnimation$lambda3.removeFrom$lottie_compose_release(lottieDrawable2);
                    }
                    if (lottieDynamicProperties5 != null) {
                        lottieDynamicProperties5.addTo$lottie_compose_release(lottieDrawable2);
                    }
                    LottieAnimationKt.m222LottieAnimation$lambda4(mutableState2, lottieDynamicProperties5);
                }
                lottieDrawable2.setOutlineMasksAndMattes(z18);
                lottieDrawable2.setApplyingOpacityToLayersEnabled(z19);
                lottieDrawable2.setMaintainOriginalImageBounds(z20);
                lottieDrawable2.setClipToCompositionBounds(z21);
                lottieDrawable2.setProgress(((Number) function1.invoke()).floatValue());
                lottieDrawable2.setBounds(0, 0, lottieComposition2.getBounds().width(), lottieComposition2.getBounds().height());
                lottieDrawable2.draw(AndroidCanvas_androidKt.getNativeCanvas(canvas), matrix2);
            }
        }, composerStartRestartGroup, 0);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt.LottieAnimation.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i4) {
                LottieAnimationKt.LottieAnimation(lottieComposition, function0, modifier2, z16, z7, z8, renderMode2, z9, lottieDynamicProperties4, center, fit, z10, composer3, i | 1, i2, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: LottieAnimation$lambda-3, reason: not valid java name */
    public static final LottieDynamicProperties m221LottieAnimation$lambda3(MutableState<LottieDynamicProperties> mutableState) {
        return (LottieDynamicProperties) ((State) mutableState).getValue();
    }

    @Deprecated(message = "Pass progress as a lambda instead of a float. This overload will be removed in the next release.")
    public static final void LottieAnimation(final LottieComposition lottieComposition, float f, Modifier modifier, boolean z, boolean z2, boolean z3, RenderMode renderMode, boolean z4, LottieDynamicProperties lottieDynamicProperties, Alignment alignment, ContentScale contentScale, boolean z5, Composer composer, final int i, final int i2, final int i3) {
        final float f2;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(185153286);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LottieAnimation)P(3,10,8,9,1,6,11,7,5!1,4)");
        Modifier modifier2 = (i3 & 4) != 0 ? (Modifier) Modifier.Companion : modifier;
        boolean z6 = (i3 & 8) != 0 ? false : z;
        boolean z7 = (i3 & 16) != 0 ? false : z2;
        boolean z8 = (i3 & 32) != 0 ? false : z3;
        RenderMode renderMode2 = (i3 & 64) != 0 ? RenderMode.AUTOMATIC : renderMode;
        boolean z9 = (i3 & 128) != 0 ? false : z4;
        LottieDynamicProperties lottieDynamicProperties2 = (i3 & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? null : lottieDynamicProperties;
        Alignment center = (i3 & 512) != 0 ? Alignment.Companion.getCenter() : alignment;
        ContentScale fit = (i3 & 1024) != 0 ? ContentScale.Companion.getFit() : contentScale;
        boolean z10 = (i3 & 2048) != 0 ? true : z5;
        Float fValueOf = Float.valueOf(f);
        composerStartRestartGroup.startReplaceableGroup(-3686930);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = composerStartRestartGroup.changed(fValueOf);
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            f2 = f;
            obj = (Function0) new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Float m229invoke() {
                    return Float.valueOf(f2);
                }
            };
            composerStartRestartGroup.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
            f2 = f;
        }
        composerStartRestartGroup.endReplaceableGroup();
        LottieAnimation(lottieComposition, (Function0<Float>) obj, modifier2, z6, z7, z8, renderMode2, z9, lottieDynamicProperties2, center, fit, z10, composerStartRestartGroup, (i & 896) | 134217736 | (i & 7168) | (57344 & i) | (458752 & i) | (3670016 & i) | (29360128 & i) | (1879048192 & i), i2 & 126, 0);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final Modifier modifier3 = modifier2;
        final boolean z11 = z6;
        final boolean z12 = z7;
        final boolean z13 = z8;
        final RenderMode renderMode3 = renderMode2;
        final boolean z14 = z9;
        final LottieDynamicProperties lottieDynamicProperties3 = lottieDynamicProperties2;
        final Alignment alignment2 = center;
        final ContentScale contentScale2 = fit;
        final boolean z15 = z10;
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt.LottieAnimation.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i4) {
                LottieAnimationKt.LottieAnimation(lottieComposition, f2, modifier3, z11, z12, z13, renderMode3, z14, lottieDynamicProperties3, alignment2, contentScale2, z15, composer2, i | 1, i2, i3);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0185 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0186  */
    public static final void LottieAnimation(final LottieComposition lottieComposition, Modifier modifier, boolean z, boolean z2, LottieClipSpec lottieClipSpec, float f, int i, boolean z3, boolean z4, boolean z5, RenderMode renderMode, boolean z6, LottieDynamicProperties lottieDynamicProperties, Alignment alignment, ContentScale contentScale, boolean z7, Composer composer, final int i2, final int i3, final int i4) {
        boolean z8;
        final boolean z9;
        final boolean z10;
        final boolean z11;
        final boolean z12;
        final RenderMode renderMode2;
        final Alignment alignment2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(185154444);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LottieAnimation)P(4,11,8,14,2,15,9,12,1,7,13,10,6!1,5)");
        Modifier modifier2 = (i4 & 2) != 0 ? (Modifier) Modifier.Companion : modifier;
        boolean z13 = (i4 & 4) != 0 ? true : z;
        boolean z14 = (i4 & 8) != 0 ? true : z2;
        LottieClipSpec lottieClipSpec2 = (i4 & 16) != 0 ? null : lottieClipSpec;
        float f2 = (i4 & 32) != 0 ? 1.0f : f;
        int i5 = (i4 & 64) != 0 ? 1 : i;
        boolean z15 = (i4 & 128) != 0 ? false : z3;
        boolean z16 = (i4 & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? false : z4;
        boolean z17 = (i4 & 512) != 0 ? false : z5;
        RenderMode renderMode3 = (i4 & 1024) != 0 ? RenderMode.AUTOMATIC : renderMode;
        boolean z18 = (i4 & 2048) == 0 ? z6 : false;
        LottieDynamicProperties lottieDynamicProperties2 = (i4 & 4096) == 0 ? lottieDynamicProperties : null;
        Alignment center = (i4 & 8192) != 0 ? Alignment.Companion.getCenter() : alignment;
        ContentScale fit = (i4 & 16384) != 0 ? ContentScale.Companion.getFit() : contentScale;
        final boolean z19 = (i4 & 32768) != 0 ? true : z7;
        int i6 = i2 >> 3;
        final boolean z20 = z14;
        final LottieClipSpec lottieClipSpec3 = lottieClipSpec2;
        final float f3 = f2;
        final int i7 = i5;
        final LottieAnimationState lottieAnimationStateAnimateLottieCompositionAsState = AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState(lottieComposition, z13, z20, lottieClipSpec3, f3, i7, null, false, composerStartRestartGroup, (i6 & 458752) | (i6 & 112) | 8 | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 192);
        final Modifier modifier3 = modifier2;
        final ContentScale contentScale2 = fit;
        final LottieDynamicProperties lottieDynamicProperties3 = lottieDynamicProperties2;
        composerStartRestartGroup.startReplaceableGroup(-3686930);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = composerStartRestartGroup.changed(lottieAnimationStateAnimateLottieCompositionAsState);
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (!zChanged) {
            z8 = z13;
            if (objRememberedValue == Composer.Companion.getEmpty()) {
            }
            composerStartRestartGroup.endReplaceableGroup();
            int i8 = i2 >> 12;
            int i9 = ((i2 << 3) & 896) | 134217736 | (i8 & 7168) | (i8 & 57344) | (i8 & 458752);
            int i10 = i3 << 18;
            z9 = z15;
            z10 = z18;
            z11 = z16;
            z12 = z17;
            renderMode2 = renderMode3;
            alignment2 = center;
            LottieAnimation(lottieComposition, (Function0<Float>) objRememberedValue, modifier3, z9, z11, z12, renderMode2, z10, lottieDynamicProperties3, alignment2, contentScale2, z19, composerStartRestartGroup, i9 | (i10 & 3670016) | (i10 & 29360128) | (i10 & 1879048192), (i3 >> 12) & 126, 0);
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            final boolean z21 = z8;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt.LottieAnimation.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i11) {
                    LottieAnimationKt.LottieAnimation(lottieComposition, modifier3, z21, z20, lottieClipSpec3, f3, i7, z9, z11, z12, renderMode2, z10, lottieDynamicProperties3, alignment2, contentScale2, z19, composer2, i2 | 1, i3, i4);
                }
            });
        }
        z8 = z13;
        objRememberedValue = (Function0) new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$6$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Float m230invoke() {
                return Float.valueOf(LottieAnimationKt.m223LottieAnimation$lambda6(lottieAnimationStateAnimateLottieCompositionAsState));
            }
        };
        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        composerStartRestartGroup.endReplaceableGroup();
        int i11 = i2 >> 12;
        int i12 = ((i2 << 3) & 896) | 134217736 | (i11 & 7168) | (i11 & 57344) | (i11 & 458752);
        int i13 = i3 << 18;
        z9 = z15;
        z10 = z18;
        z11 = z16;
        z12 = z17;
        renderMode2 = renderMode3;
        alignment2 = center;
        LottieAnimation(lottieComposition, (Function0<Float>) objRememberedValue, modifier3, z9, z11, z12, renderMode2, z10, lottieDynamicProperties3, alignment2, contentScale2, z19, composerStartRestartGroup, i12 | (i13 & 3670016) | (i13 & 29360128) | (i13 & 1879048192), (i3 >> 12) & 126, 0);
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final boolean z22 = z8;
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt.LottieAnimation.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i14) {
                LottieAnimationKt.LottieAnimation(lottieComposition, modifier3, z22, z20, lottieClipSpec3, f3, i7, z9, z11, z12, renderMode2, z10, lottieDynamicProperties3, alignment2, contentScale2, z19, composer2, i2 | 1, i3, i4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: LottieAnimation$lambda-6, reason: not valid java name */
    public static final float m223LottieAnimation$lambda6(LottieAnimationState lottieAnimationState) {
        return ((Number) lottieAnimationState.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: times-UQTWf7w, reason: not valid java name */
    public static final long m228timesUQTWf7w(long j, long j2) {
        return IntSizeKt.IntSize((int) (Size.getWidth-impl(j) * ScaleFactor.getScaleX-impl(j2)), (int) (Size.getHeight-impl(j) * ScaleFactor.getScaleY-impl(j2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: LottieAnimation$lambda-4, reason: not valid java name */
    public static final void m222LottieAnimation$lambda4(MutableState<LottieDynamicProperties> mutableState, LottieDynamicProperties lottieDynamicProperties) {
        mutableState.setValue(lottieDynamicProperties);
    }
}
