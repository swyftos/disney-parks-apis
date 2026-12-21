package com.adobe.marketing.mobile.services.ui.floatingbutton.views;

import android.content.res.Configuration;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.FloatingActionButtonDefaults;
import androidx.compose.material.FloatingActionButtonElevation;
import androidx.compose.material.FloatingActionButtonKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: FloatingButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\fH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"FloatingButton", "", "settings", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "graphic", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/ImageBitmap;", "offset", "Landroidx/compose/ui/geometry/Offset;", "onClick", "Lkotlin/Function0;", "onDragFinished", "Lkotlin/Function1;", "FloatingButton-Su4bsnU", "(Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;Landroidx/compose/runtime/State;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n*L\n1#1,149:1\n76#2:150\n76#2:153\n76#2:179\n76#2:187\n76#2:195\n76#2:224\n1#3:151\n154#4:152\n154#4:154\n154#4:159\n154#4:167\n154#4:175\n154#4:266\n174#4:267\n25#5:155\n25#5:163\n25#5:171\n25#5:180\n25#5:188\n25#5:196\n25#5:203\n25#5:210\n460#5,13:236\n36#5:250\n83#5,3:257\n36#5:268\n473#5,3:275\n1114#6,3:156\n1117#6,3:160\n1114#6,3:164\n1117#6,3:168\n1114#6,3:172\n1117#6,3:176\n1114#6,6:181\n1114#6,6:189\n1114#6,6:197\n1114#6,6:204\n1114#6,6:211\n1114#6,6:251\n1114#6,6:260\n1114#6,6:269\n67#7,6:217\n73#7:249\n77#7:279\n75#8:223\n76#8,11:225\n89#8:278\n*S KotlinDebug\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt\n*L\n61#1:150\n62#1:153\n71#1:179\n72#1:187\n73#1:195\n89#1:224\n61#1:152\n62#1:154\n65#1:159\n66#1:167\n67#1:175\n132#1:266\n134#1:267\n65#1:155\n66#1:163\n67#1:171\n71#1:180\n72#1:188\n73#1:196\n74#1:203\n86#1:210\n89#1:236,13\n102#1:250\n108#1:257,3\n133#1:268\n89#1:275,3\n65#1:156,3\n65#1:160,3\n66#1:164,3\n66#1:168,3\n67#1:172,3\n67#1:176,3\n71#1:181,6\n72#1:189,6\n73#1:197,6\n74#1:204,6\n86#1:211,6\n102#1:251,6\n108#1:260,6\n133#1:269,6\n89#1:217,6\n89#1:249\n89#1:279\n89#1:223\n89#1:225,11\n89#1:278\n*E\n"})
public final class FloatingButtonKt {
    /* JADX INFO: renamed from: FloatingButton-Su4bsnU, reason: not valid java name */
    public static final void m407FloatingButtonSu4bsnU(final FloatingButtonSettings floatingButtonSettings, final State<? extends ImageBitmap> state, long j, final Function0<Unit> function0, final Function1<? super Offset, Unit> function1, Composer composer, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(floatingButtonSettings, "settings");
        Intrinsics.checkNotNullParameter(state, "graphic");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function1, "onDragFinished");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1368059556);
        long j2 = (i2 & 4) != 0 ? Offset.Companion.getUnspecified-F1C5BW0() : j;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1368059556, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButton (FloatingButton.kt:52)");
        }
        MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Dp.box-impl(Dp.constructor-impl(((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).screenHeightDp)), (SnapshotMutationPolicy) null, 2, (Object) null);
        MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(Dp.box-impl(Dp.constructor-impl(((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).screenWidthDp)), (SnapshotMutationPolicy) null, 2, (Object) null);
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = Dp.box-impl(Dp.constructor-impl(floatingButtonSettings.getHeight()));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float f = ((Dp) objRememberedValue).unbox-impl();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = Dp.box-impl(Dp.constructor-impl(floatingButtonSettings.getWidth()));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float f2 = ((Dp) objRememberedValue2).unbox-impl();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = Dp.box-impl(Dp.constructor-impl(4));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float f3 = ((Dp) objRememberedValue3).unbox-impl();
        composerStartRestartGroup.startReplaceableGroup(1952321679);
        Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue4 == companion.getEmpty()) {
            objRememberedValue4 = Float.valueOf(density.toPx-0680j_4(((Dp) mutableStateMutableStateOf$default2.getValue()).unbox-impl()));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float fFloatValue = ((Number) objRememberedValue4).floatValue();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.startReplaceableGroup(1952321764);
        Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue5 == companion.getEmpty()) {
            objRememberedValue5 = Float.valueOf(density2.toPx-0680j_4(f2));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float fFloatValue2 = ((Number) objRememberedValue5).floatValue();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.startReplaceableGroup(1952321845);
        Density density3 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue6 == companion.getEmpty()) {
            objRememberedValue6 = Float.valueOf(density3.toPx-0680j_4(f3));
            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
        }
        composerStartRestartGroup.endReplaceableGroup();
        float fFloatValue3 = ((Number) objRememberedValue6).floatValue();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue7 == companion.getEmpty()) {
            objRememberedValue7 = Offset.box-impl(Offset.equals-impl0(j2, Offset.Companion.getUnspecified-F1C5BW0()) ? OffsetKt.Offset((fFloatValue - fFloatValue2) - fFloatValue3, 0.0f) : j2);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
        }
        composerStartRestartGroup.endReplaceableGroup();
        long j3 = ((Offset) objRememberedValue7).unbox-impl();
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue8 == companion.getEmpty()) {
            MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(j3), (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
            objRememberedValue8 = mutableStateMutableStateOf$default3;
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState = (MutableState) objRememberedValue8;
        Modifier.Companion companion2 = Modifier.Companion;
        Modifier modifierTestTag = TestTagKt.testTag(BackgroundKt.background-bw27NRU$default(SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(companion2, ((Dp) mutableStateMutableStateOf$default.getValue()).unbox-impl()), ((Dp) mutableStateMutableStateOf$default2.getValue()).unbox-impl()), Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), FloatingButtonTestTags.FLOATING_BUTTON_AREA);
        composerStartRestartGroup.startReplaceableGroup(733328855);
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composerStartRestartGroup, 0);
        composerStartRestartGroup.startReplaceableGroup(-1323940314);
        Density density4 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
        LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
        ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
        Function0 constructor = companion3.getConstructor();
        Function3 function3MaterializerOf = LayoutKt.materializerOf(modifierTestTag);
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
        Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
        final long j4 = j2;
        Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
        Updater.set-impl(composer2, density4, companion3.getSetDensity());
        Updater.set-impl(composer2, layoutDirection, companion3.getSetLayoutDirection());
        Updater.set-impl(composer2, viewConfiguration, companion3.getSetViewConfiguration());
        composerStartRestartGroup.enableReusing();
        function3MaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
        composerStartRestartGroup.startReplaceableGroup(2058660585);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(PaddingKt.padding-3ABfNKs(SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(companion2, f), f2), f3), (Alignment) null, false, 3, (Object) null);
        composerStartRestartGroup.startReplaceableGroup(1157296644);
        boolean zChanged = composerStartRestartGroup.changed(mutableState);
        Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
        if (zChanged || objRememberedValue9 == companion.getEmpty()) {
            objRememberedValue9 = new Function1<Density, IntOffset>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return IntOffset.box-impl(m408invokeBjo55l4((Density) obj));
                }

                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                public final long m408invokeBjo55l4(Density density5) {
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
        boolean zChanged2 = false;
        for (int i3 = 0; i3 < 6; i3++) {
            zChanged2 |= composerStartRestartGroup.changed(objArr[i3]);
        }
        Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
        if (zChanged2 || objRememberedValue10 == Composer.Companion.getEmpty()) {
            objRememberedValue10 = new FloatingButtonKt$FloatingButton$1$2$1(function1, mutableState, mutableStateMutableStateOf$default2, f2, mutableStateMutableStateOf$default, f, null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
        }
        composerStartRestartGroup.endReplaceableGroup();
        Modifier modifierTestTag2 = TestTagKt.testTag(SuspendingPointerInputFilterKt.pointerInput(modifierOffset, unit, (Function2) objRememberedValue10), FloatingButtonTestTags.FLOATING_BUTTON);
        float f4 = 0;
        FloatingActionButtonElevation floatingActionButtonElevation = FloatingActionButtonDefaults.INSTANCE.elevation-xZ9-QkE(Dp.constructor-impl(f4), Dp.constructor-impl(f4), 0.0f, 0.0f, composerStartRestartGroup, (FloatingActionButtonDefaults.$stable << 12) | 54, 12);
        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(floatingButtonSettings.getCornerRadius()));
        long j5 = Color.Companion.getTransparent-0d7_KjU();
        composerStartRestartGroup.startReplaceableGroup(1157296644);
        boolean zChanged3 = composerStartRestartGroup.changed(function0);
        Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
        if (zChanged3 || objRememberedValue11 == Composer.Companion.getEmpty()) {
            objRememberedValue11 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m411invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m411invoke() {
                    function0.invoke();
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
        }
        composerStartRestartGroup.endReplaceableGroup();
        FloatingActionButtonKt.FloatingActionButton-bogVsAg((Function0) objRememberedValue11, modifierTestTag2, (MutableInteractionSource) null, roundedCornerShape, j5, 0L, floatingActionButtonElevation, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1818417068, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i4) {
                if ((i4 & 11) != 2 || !composer3.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1818417068, i4, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButton.<anonymous>.<anonymous> (FloatingButton.kt:135)");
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

            public final void invoke(Composer composer3, int i4) {
                FloatingButtonKt.m407FloatingButtonSu4bsnU(floatingButtonSettings, state, j4, function0, function1, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
