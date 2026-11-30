package com.adobe.marketing.mobile.services.ui.message.views;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.webkit.WebView;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.CardKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnPlacedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.message.GestureTracker;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageAlignmentMapper;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageArrangementMapper;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageOffsetMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MessageFrame.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aM\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0002\u0010\u000e\u001a(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a\u000e\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u0018H\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"MessageFrame", "", "visibility", "Landroidx/compose/animation/core/MutableTransitionState;", "", "inAppMessageSettings", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "gestureTracker", "Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;", "onCreated", "Lkotlin/Function1;", "Landroid/webkit/WebView;", "onDisposed", "Lkotlin/Function0;", "(Landroidx/compose/animation/core/MutableTransitionState;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "getMessageFrameWidthInDp", "Landroidx/compose/ui/unit/Dp;", "density", "Landroidx/compose/ui/unit/Density;", "contentViewWidthPx", "", "(Landroidx/compose/ui/unit/Density;ILcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;)F", "findActivity", "Landroid/app/Activity;", "Landroid/content/Context;", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MessageFrameKt {
    public static final void MessageFrame(final MutableTransitionState<Boolean> mutableTransitionState, final InAppMessageSettings inAppMessageSettings, final GestureTracker gestureTracker, final Function1<? super WebView, Unit> function1, final Function0<Unit> function0, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(mutableTransitionState, "visibility");
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "inAppMessageSettings");
        Intrinsics.checkNotNullParameter(gestureTracker, "gestureTracker");
        Intrinsics.checkNotNullParameter(function1, "onCreated");
        Intrinsics.checkNotNullParameter(function0, "onDisposed");
        Composer composerStartRestartGroup = composer.startRestartGroup(1004155363);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1004155363, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame (MessageFrame.kt:65)");
        }
        CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composerStartRestartGroup.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        Activity activityFindActivity = findActivity((Context) objConsume);
        if (activityFindActivity == null) {
            function0.invoke();
            Log.debug(ServiceConstants.LOG_TAG, "MessageFrame", "Unable to get the current activity. Dismissing the message.", new Object[0]);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$currentActivity$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    MessageFrameKt.MessageFrame(mutableTransitionState, inAppMessageSettings, gestureTracker, function1, function0, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
            return;
        }
        CompositionLocal localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = composerStartRestartGroup.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        final Density density = (Density) objConsume2;
        final View viewFindViewById = activityFindActivity.findViewById(R.id.content);
        float f = density.toDp-u2uoSUM(viewFindViewById.getHeight());
        float f2 = density.toDp-u2uoSUM(viewFindViewById.getWidth());
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf$default(Dp.box-impl(Dp.constructor-impl(Dp.constructor-impl(inAppMessageSettings.getHeight() * f) / 100)), (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState = (MutableState) objRememberedValue;
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(Dp.box-impl(getMessageFrameWidthInDp(density, viewFindViewById.getWidth(), inAppMessageSettings)), (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState2 = (MutableState) objRememberedValue2;
        final float fM183getHorizontalOffsetsI9pFWI$core_phoneRelease = MessageOffsetMapper.INSTANCE.m183getHorizontalOffsetsI9pFWI$core_phoneRelease(inAppMessageSettings.getHorizontalAlignment(), inAppMessageSettings.getHorizontalInset(), f2);
        final float fM184getVerticalOffsetsI9pFWI$core_phoneRelease = MessageOffsetMapper.INSTANCE.m184getVerticalOffsetsI9pFWI$core_phoneRelease(inAppMessageSettings.getVerticalAlignment(), inAppMessageSettings.getVerticalInset(), f);
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
            objRememberedValue3 = Boolean.valueOf(!inAppMessageSettings.getGestureMap().isEmpty());
            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final boolean zBooleanValue = ((Boolean) objRememberedValue3).booleanValue();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
            objRememberedValue4 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState3 = (MutableState) objRememberedValue4;
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
            objRememberedValue5 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState4 = (MutableState) objRememberedValue5;
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue6 == Composer.Companion.getEmpty()) {
            objRememberedValue6 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState5 = (MutableState) objRememberedValue6;
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue7 == Composer.Companion.getEmpty()) {
            objRememberedValue7 = false;
            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final boolean zBooleanValue2 = ((Boolean) objRememberedValue7).booleanValue();
        AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, (Modifier) null, MessageAnimationMapper.INSTANCE.getEnterTransitionFor(inAppMessageSettings.getDisplayAnimation()), gestureTracker.getCurrentExitTransition(), (String) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -813844469, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt.MessageFrame.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(animatedVisibilityScope, "$this$AnimatedVisibility");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-813844469, i2, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame.<anonymous> (MessageFrame.kt:116)");
                }
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                final InAppMessageSettings inAppMessageSettings2 = inAppMessageSettings;
                final MutableState<Dp> mutableState6 = mutableState;
                final Density density2 = density;
                final MutableState<Dp> mutableState7 = mutableState2;
                final View view = viewFindViewById;
                Modifier modifierTestTag = TestTagKt.testTag(BackgroundKt.background-bw27NRU$default(OffsetKt.offset-VpY3zN4(OnPlacedModifierKt.onPlaced(modifierFillMaxSize$default, new Function1<LayoutCoordinates, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt.MessageFrame.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((LayoutCoordinates) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LayoutCoordinates layoutCoordinates) {
                        Intrinsics.checkNotNullParameter(layoutCoordinates, "it");
                        if (!inAppMessageSettings2.getFitToContent()) {
                            mutableState6.setValue(Dp.box-impl(Dp.constructor-impl(Dp.constructor-impl(density2.toDp-u2uoSUM(view.getHeight()) * inAppMessageSettings2.getHeight()) / 100)));
                        }
                        mutableState7.setValue(Dp.box-impl(MessageFrameKt.getMessageFrameWidthInDp(density2, view.getWidth(), inAppMessageSettings2)));
                    }
                }), fM183getHorizontalOffsetsI9pFWI$core_phoneRelease, fM184getVerticalOffsetsI9pFWI$core_phoneRelease), Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), MessageTestTags.MESSAGE_FRAME);
                Arrangement.Horizontal horizontalArrangement$core_phoneRelease = MessageArrangementMapper.INSTANCE.getHorizontalArrangement$core_phoneRelease(inAppMessageSettings.getHorizontalAlignment());
                Alignment.Vertical verticalAlignment$core_phoneRelease = MessageAlignmentMapper.INSTANCE.getVerticalAlignment$core_phoneRelease(inAppMessageSettings.getVerticalAlignment());
                final InAppMessageSettings inAppMessageSettings3 = inAppMessageSettings;
                final MutableState<Float> mutableState8 = mutableState3;
                boolean z = zBooleanValue;
                final MutableState<Float> mutableState9 = mutableState4;
                final Function0<Unit> function2 = function0;
                final int i3 = i;
                boolean z2 = zBooleanValue2;
                GestureTracker gestureTracker2 = gestureTracker;
                MutableState<Float> mutableState10 = mutableState5;
                final MutableState<Dp> mutableState11 = mutableState;
                final MutableState<Dp> mutableState12 = mutableState2;
                final Function1<WebView, Unit> function3 = function1;
                composer2.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation(composer2, "CC(Row)P(2,1,3)78@3913L58,79@3976L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalArrangement$core_phoneRelease, verticalAlignment$core_phoneRelease, composer2, 0);
                composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composer2, "C(Layout)P(!1,2)74@2915L7,75@2970L7,76@3029L7,77@3041L460:Layout.kt#80mrfh");
                CompositionLocal localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composer2.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Density density3 = (Density) objConsume3;
                CompositionLocal localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume4 = composer2.consume(localLayoutDirection);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LayoutDirection layoutDirection = (LayoutDirection) objConsume4;
                CompositionLocal localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume5 = composer2.consume(localViewConfiguration);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ViewConfiguration viewConfiguration = (ViewConfiguration) objConsume5;
                Function0 constructor = ComposeUiNode.Companion.getConstructor();
                Function3 function3MaterializerOf = LayoutKt.materializerOf(modifierTestTag);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                composer2.disableReusing();
                Composer composer3 = Updater.constructor-impl(composer2);
                Updater.set-impl(composer3, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, density3, ComposeUiNode.Companion.getSetDensity());
                Updater.set-impl(composer3, layoutDirection, ComposeUiNode.Companion.getSetLayoutDirection());
                Updater.set-impl(composer3, viewConfiguration, ComposeUiNode.Companion.getSetViewConfiguration());
                composer2.enableReusing();
                function3MaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composer2, -326682283, "C80@4021L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                long j = Color.Companion.getTransparent-0d7_KjU();
                float f3 = Dp.constructor-impl(0);
                Modifier modifierClip = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(inAppMessageSettings3.getCornerRadius())));
                if (z2) {
                    modifierClip = AlphaKt.alpha(modifierClip, 0.99f);
                }
                composer2.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composer2, "CC(remember)P(1):Composables.kt#9igjgp");
                boolean zChanged = composer2.changed(mutableState8);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (zChanged || objRememberedValue8 == Composer.Companion.getEmpty()) {
                    objRememberedValue8 = (Function1) new Function1<Float, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke(((Number) obj).floatValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(float f4) {
                            MutableState<Float> mutableState13 = mutableState8;
                            mutableState13.setValue(Float.valueOf(((Number) mutableState13.getValue()).floatValue() + f4));
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                composer2.endReplaceableGroup();
                Modifier modifierDraggable$default = DraggableKt.draggable$default(modifierClip, DraggableKt.rememberDraggableState((Function1) objRememberedValue8, composer2, 0), Orientation.Horizontal, z, (MutableInteractionSource) null, false, (Function3) null, new MessageFrameKt$MessageFrame$1$2$3(gestureTracker2, mutableState8, mutableState9, mutableState10, null), false, 184, (Object) null);
                composer2.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composer2, "CC(remember)P(1):Composables.kt#9igjgp");
                boolean zChanged2 = composer2.changed(mutableState9);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue9 == Composer.Companion.getEmpty()) {
                    objRememberedValue9 = (Function1) new Function1<Float, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke(((Number) obj).floatValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(float f4) {
                            MutableState<Float> mutableState13 = mutableState9;
                            mutableState13.setValue(Float.valueOf(((Number) mutableState13.getValue()).floatValue() + f4));
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                composer2.endReplaceableGroup();
                CardKt.Card-F-jzlyU(DraggableKt.draggable$default(modifierDraggable$default, DraggableKt.rememberDraggableState((Function1) objRememberedValue9, composer2, 0), Orientation.Vertical, z, (MutableInteractionSource) null, false, (Function3) null, new MessageFrameKt$MessageFrame$1$2$5(gestureTracker2, mutableState8, mutableState9, mutableState10, null), false, 184, (Object) null), (Shape) null, j, 0L, (BorderStroke) null, f3, ComposableLambdaKt.composableLambda(composer2, -582408732, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i4) {
                        if ((i4 & 11) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-582408732, i4, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame.<anonymous>.<anonymous>.<anonymous> (MessageFrame.kt:180)");
                        }
                        Modifier modifier = SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(Modifier.Companion, ((Dp) mutableState11.getValue()).unbox-impl()), ((Dp) mutableState12.getValue()).unbox-impl());
                        InAppMessageSettings inAppMessageSettings4 = inAppMessageSettings3;
                        final InAppMessageSettings inAppMessageSettings5 = inAppMessageSettings3;
                        final MutableState<Dp> mutableState13 = mutableState11;
                        MessageContentKt.MessageContent(modifier, inAppMessageSettings4, new Function1<String, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$6.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((String) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(String str) {
                                Unit unit;
                                Integer intOrNull;
                                if (inAppMessageSettings5.getFitToContent()) {
                                    if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                                        unit = null;
                                    } else {
                                        mutableState13.setValue(Dp.box-impl(Dp.constructor-impl(intOrNull.intValue())));
                                        unit = Unit.INSTANCE;
                                    }
                                    if (unit == null) {
                                        Log.warning(ServiceConstants.LOG_TAG, "MessageFrame", "Invalid height value received: " + str, new Object[0]);
                                    }
                                }
                            }
                        }, function3, composer4, (i3 & 7168) | 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, 1769856, 26);
                Unit unit = Unit.INSTANCE;
                composer2.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composer2, "CC(remember)P(1):Composables.kt#9igjgp");
                boolean zChanged3 = composer2.changed(function2);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (zChanged3 || objRememberedValue10 == Composer.Companion.getEmpty()) {
                    objRememberedValue10 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$7$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            Intrinsics.checkNotNullParameter(disposableEffectScope, "$this$DisposableEffect");
                            final Function0<Unit> function4 = function2;
                            return new DisposableEffectResult() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$7$1$invoke$$inlined$onDispose$1
                                public void dispose() {
                                    function4.invoke();
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceableGroup();
                EffectsKt.DisposableEffect(unit, (Function1) objRememberedValue10, composer2, 6);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), composerStartRestartGroup, 196608 | MutableTransitionState.$stable | (i & 14), 18);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt.MessageFrame.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                MessageFrameKt.MessageFrame(mutableTransitionState, inAppMessageSettings, gestureTracker, function1, function0, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    private static final Activity findActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.baseContext");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float getMessageFrameWidthInDp(Density density, int i, InAppMessageSettings inAppMessageSettings) {
        return density.toDp-u2uoSUM(Math.min((i * inAppMessageSettings.getWidth()) / 100, inAppMessageSettings.getMaxWidth()));
    }
}
