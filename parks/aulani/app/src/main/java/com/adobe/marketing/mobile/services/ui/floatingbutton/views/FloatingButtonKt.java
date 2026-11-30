package com.adobe.marketing.mobile.services.ui.floatingbutton.views;

import android.content.res.Configuration;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.FloatingActionButtonDefaults;
import androidx.compose.material.FloatingActionButtonElevation;
import androidx.compose.material.FloatingActionButtonKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonSettings;
import com.disney.wdpro.commons.settings.SecretConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: FloatingButton.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\fH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"FloatingButton", "", SecretConfig.PREFS_NAME, "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "graphic", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/ImageBitmap;", "offset", "Landroidx/compose/ui/geometry/Offset;", "onClick", "Lkotlin/Function0;", "onDragFinished", "Lkotlin/Function1;", "FloatingButton-Su4bsnU", "(Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;Landroidx/compose/runtime/State;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FloatingButtonKt {
    /* JADX INFO: renamed from: FloatingButton-Su4bsnU, reason: not valid java name */
    public static final void m173FloatingButtonSu4bsnU(final FloatingButtonSettings floatingButtonSettings, final State<? extends ImageBitmap> state, long j, final Function0<Unit> function0, final Function1<? super Offset, Unit> function1, Composer composer, final int i, final int i2) {
        String str;
        int i3;
        Intrinsics.checkNotNullParameter(floatingButtonSettings, SecretConfig.PREFS_NAME);
        Intrinsics.checkNotNullParameter(state, "graphic");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function1, "onDragFinished");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1368059556);
        long j2 = (i2 & 4) != 0 ? Offset.Companion.getUnspecified-F1C5BW0() : j;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1368059556, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButton (FloatingButton.kt:52)");
        }
        CompositionLocal localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composerStartRestartGroup.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Dp.box-impl(Dp.constructor-impl(((Configuration) objConsume).screenHeightDp)), (SnapshotMutationPolicy) null, 2, (Object) null);
        CompositionLocal localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = composerStartRestartGroup.consume(localConfiguration2);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(Dp.box-impl(Dp.constructor-impl(((Configuration) objConsume2).screenWidthDp)), (SnapshotMutationPolicy) null, 2, (Object) null);
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = Dp.box-impl(Dp.constructor-impl(floatingButtonSettings.getHeight()));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float f = ((Dp) objRememberedValue).unbox-impl();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = Dp.box-impl(Dp.constructor-impl(floatingButtonSettings.getWidth()));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float f2 = ((Dp) objRememberedValue2).unbox-impl();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
            objRememberedValue3 = Dp.box-impl(Dp.constructor-impl(4));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float f3 = ((Dp) objRememberedValue3).unbox-impl();
        composerStartRestartGroup.startReplaceableGroup(1952321679);
        CompositionLocal localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume3 = composerStartRestartGroup.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        Density density = (Density) objConsume3;
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
            objRememberedValue4 = Float.valueOf(density.toPx-0680j_4(((Dp) mutableStateMutableStateOf$default2.getValue()).unbox-impl()));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float fFloatValue = ((Number) objRememberedValue4).floatValue();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.startReplaceableGroup(1952321764);
        CompositionLocal localDensity2 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume4 = composerStartRestartGroup.consume(localDensity2);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        Density density2 = (Density) objConsume4;
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
            objRememberedValue5 = Float.valueOf(density2.toPx-0680j_4(f2));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float fFloatValue2 = ((Number) objRememberedValue5).floatValue();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.startReplaceableGroup(1952321845);
        CompositionLocal localDensity3 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume5 = composerStartRestartGroup.consume(localDensity3);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        Density density3 = (Density) objConsume5;
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue6 == Composer.Companion.getEmpty()) {
            objRememberedValue6 = Float.valueOf(density3.toPx-0680j_4(f3));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float fFloatValue3 = ((Number) objRememberedValue6).floatValue();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue7 == Composer.Companion.getEmpty()) {
            objRememberedValue7 = Offset.box-impl(Offset.equals-impl0(j2, Offset.Companion.getUnspecified-F1C5BW0()) ? OffsetKt.Offset((fFloatValue - fFloatValue2) - fFloatValue3, 0.0f) : j2);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
        }
        composerStartRestartGroup.endReplaceableGroup();
        long j3 = ((Offset) objRememberedValue7).unbox-impl();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue8 == Composer.Companion.getEmpty()) {
            MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(j3), (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
            objRememberedValue8 = mutableStateMutableStateOf$default3;
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState = (MutableState) objRememberedValue8;
        Modifier modifierTestTag = TestTagKt.testTag(BackgroundKt.background-bw27NRU$default(SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(Modifier.Companion, ((Dp) mutableStateMutableStateOf$default.getValue()).unbox-impl()), ((Dp) mutableStateMutableStateOf$default2.getValue()).unbox-impl()), Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), FloatingButtonTestTags.FLOATING_BUTTON_AREA);
        composerStartRestartGroup.startReplaceableGroup(733328855);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)70@3267L67,71@3339L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composerStartRestartGroup, 0);
        composerStartRestartGroup.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Layout)P(!1,2)74@2915L7,75@2970L7,76@3029L7,77@3041L460:Layout.kt#80mrfh");
        CompositionLocal localDensity4 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
        Object objConsume6 = composerStartRestartGroup.consume(localDensity4);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        Density density4 = (Density) objConsume6;
        CompositionLocal localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
        Object objConsume7 = composerStartRestartGroup.consume(localLayoutDirection);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        LayoutDirection layoutDirection = (LayoutDirection) objConsume7;
        CompositionLocal localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
        Object objConsume8 = composerStartRestartGroup.consume(localViewConfiguration);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        ViewConfiguration viewConfiguration = (ViewConfiguration) objConsume8;
        Function0 constructor = ComposeUiNode.Companion.getConstructor();
        Function3 function3MaterializerOf = LayoutKt.materializerOf(modifierTestTag);
        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composerStartRestartGroup.startReusableNode();
        if (composerStartRestartGroup.getInserting()) {
            composerStartRestartGroup.createNode(constructor);
        } else {
            composerStartRestartGroup.useNode();
        }
        composerStartRestartGroup.disableReusing();
        Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
        Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer2, density4, ComposeUiNode.Companion.getSetDensity());
        Updater.set-impl(composer2, layoutDirection, ComposeUiNode.Companion.getSetLayoutDirection());
        Updater.set-impl(composer2, viewConfiguration, ComposeUiNode.Companion.getSetViewConfiguration());
        composerStartRestartGroup.enableReusing();
        function3MaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
        composerStartRestartGroup.startReplaceableGroup(2058660585);
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629305, "C72@3384L9:Box.kt#2w3rfo");
        BoxScope boxScope = BoxScopeInstance.INSTANCE;
        Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(PaddingKt.padding-3ABfNKs(SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(Modifier.Companion, f), f2), f3), (Alignment) null, false, 3, (Object) null);
        composerStartRestartGroup.startReplaceableGroup(1157296644);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = composerStartRestartGroup.changed(mutableState);
        Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
        if (zChanged || objRememberedValue9 == Composer.Companion.getEmpty()) {
            objRememberedValue9 = (Function1) new Function1<Density, IntOffset>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return IntOffset.box-impl(m174invokeBjo55l4((Density) obj));
                }

                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                public final long m174invokeBjo55l4(Density density5) {
                    Intrinsics.checkNotNullParameter(density5, "$this$offset");
                    return IntOffsetKt.IntOffset(MathKt.roundToInt(Offset.getX-impl(((Offset) mutableState.getValue()).unbox-impl())), MathKt.roundToInt(Offset.getY-impl(((Offset) mutableState.getValue()).unbox-impl())));
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
        }
        composerStartRestartGroup.endReplaceableGroup();
        Modifier modifierOffset = androidx.compose.foundation.layout.OffsetKt.offset(modifierWrapContentSize$default, (Function1) objRememberedValue9);
        Unit unit = Unit.INSTANCE;
        Object[] objArr = {function1, mutableState, mutableStateMutableStateOf$default2, Dp.box-impl(f2), mutableStateMutableStateOf$default, Dp.box-impl(f)};
        composerStartRestartGroup.startReplaceableGroup(-568225417);
        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged2 = false;
        for (int i4 = 0; i4 < 6; i4++) {
            zChanged2 |= composerStartRestartGroup.changed(objArr[i4]);
        }
        FloatingButtonKt$FloatingButton$1$2$1 floatingButtonKt$FloatingButton$1$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
        if (zChanged2 || floatingButtonKt$FloatingButton$1$2$1RememberedValue == Composer.Companion.getEmpty()) {
            str = "CC(remember)P(1):Composables.kt#9igjgp";
            i3 = 0;
            floatingButtonKt$FloatingButton$1$2$1RememberedValue = new FloatingButtonKt$FloatingButton$1$2$1(function1, mutableState, mutableStateMutableStateOf$default2, f2, mutableStateMutableStateOf$default, f, null);
            composerStartRestartGroup.updateRememberedValue(floatingButtonKt$FloatingButton$1$2$1RememberedValue);
        } else {
            str = "CC(remember)P(1):Composables.kt#9igjgp";
            i3 = 0;
        }
        composerStartRestartGroup.endReplaceableGroup();
        Modifier modifierTestTag2 = TestTagKt.testTag(SuspendingPointerInputFilterKt.pointerInput(modifierOffset, unit, (Function2) floatingButtonKt$FloatingButton$1$2$1RememberedValue), FloatingButtonTestTags.FLOATING_BUTTON);
        float f4 = i3;
        FloatingActionButtonElevation floatingActionButtonElevation = FloatingActionButtonDefaults.INSTANCE.elevation-xZ9-QkE(Dp.constructor-impl(f4), Dp.constructor-impl(f4), 0.0f, 0.0f, composerStartRestartGroup, (FloatingActionButtonDefaults.$stable << 12) | 54, 12);
        Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(floatingButtonSettings.getCornerRadius()));
        long j4 = Color.Companion.getTransparent-0d7_KjU();
        composerStartRestartGroup.startReplaceableGroup(1157296644);
        ComposerKt.sourceInformation(composerStartRestartGroup, str);
        boolean zChanged3 = composerStartRestartGroup.changed(function0);
        Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
        if (zChanged3 || objRememberedValue10 == Composer.Companion.getEmpty()) {
            objRememberedValue10 = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m177invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m177invoke() {
                    function0.invoke();
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final long j5 = j2;
        FloatingActionButtonKt.FloatingActionButton-bogVsAg((Function0) objRememberedValue10, modifierTestTag2, (MutableInteractionSource) null, shape, j4, 0L, floatingActionButtonElevation, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1818417068, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i5) {
                if ((i5 & 11) != 2 || !composer3.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1818417068, i5, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButton.<anonymous>.<anonymous> (FloatingButton.kt:135)");
                    }
                    ImageKt.Image-5h-nEew((ImageBitmap) state.getValue(), "Floating Button", TestTagKt.testTag(SizeKt.wrapContentSize$default(BackgroundKt.background-bw27NRU$default(Modifier.Companion, Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), (Alignment) null, false, 3, (Object) null), FloatingButtonTestTags.FLOATING_BUTTON_GRAPHIC), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, composer3, 56, 248);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer3.skipToGroupEnd();
            }
        }), composerStartRestartGroup, 12607488, 36);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.endNode();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i5) {
                FloatingButtonKt.m173FloatingButtonSu4bsnU(floatingButtonSettings, state, j5, function0, function1, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
