package com.adobe.marketing.mobile.assurance.internal.ui.quickconnect;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ButtonColors;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonElevation;
import androidx.compose.material.ButtonKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceUiTestTags;
import com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState;
import com.adobe.marketing.mobile.assurance.internal.ui.theme.AssuranceTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActionButtonRow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"ActionButtonRow", "", "quickConnectState", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "onAction", "Lkotlin/Function1;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectScreenAction;", "(Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nActionButtonRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionButtonRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ActionButtonRowKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,103:1\n79#2,2:104\n81#2:132\n85#2:158\n75#3:106\n76#3,11:108\n89#3:157\n76#4:107\n460#5,13:119\n36#5:137\n50#5:146\n49#5:147\n473#5,3:154\n154#6:133\n154#6:134\n154#6:135\n154#6:136\n154#6:144\n154#6:145\n1114#7,6:138\n1114#7,6:148\n*S KotlinDebug\n*F\n+ 1 ActionButtonRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ActionButtonRowKt\n*L\n49#1:104,2\n49#1:132\n49#1:158\n49#1:106\n49#1:108,11\n49#1:157\n49#1:107\n49#1:119,13\n67#1:137\n93#1:146\n93#1:147\n49#1:154,3\n63#1:133\n64#1:134\n70#1:135\n71#1:136\n90#1:144\n91#1:145\n67#1:138,6\n93#1:148,6\n*E\n"})
public final class ActionButtonRowKt {
    public static final void ActionButtonRow(final ConnectionState connectionState, final Function1<? super QuickConnectScreenAction, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(connectionState, "quickConnectState");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Composer composerStartRestartGroup = composer.startRestartGroup(284006471);
        if ((i & 14) == 0) {
            i2 = (composerStartRestartGroup.changed(connectionState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(284006471, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.ActionButtonRow (ActionButtonRow.kt:43)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null);
            AssuranceTheme assuranceTheme = AssuranceTheme.INSTANCE;
            Modifier modifier = PaddingKt.padding-VpY3zN4(modifierFillMaxWidth$default, assuranceTheme.getDimensions$assurance_phoneRelease().getPadding$assurance_phoneRelease().getSmall(), assuranceTheme.getDimensions$assurance_phoneRelease().getPadding$assurance_phoneRelease().getMedium());
            Arrangement.HorizontalOrVertical spaceEvenly = Arrangement.INSTANCE.getSpaceEvenly();
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceEvenly, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            Function3 function3MaterializerOf = LayoutKt.materializerOf(modifier);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (!composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.useNode();
            } else {
                composerStartRestartGroup.createNode(constructor);
            }
            composerStartRestartGroup.disableReusing();
            Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.set-impl(composer2, density, companion2.getSetDensity());
            Updater.set-impl(composer2, layoutDirection, companion2.getSetLayoutDirection());
            Updater.set-impl(composer2, viewConfiguration, companion2.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.defaultMinSize-VpY3zN4(companion, Dp.constructor-impl(assuranceTheme.getDimensions$assurance_phoneRelease().getButton$assurance_phoneRelease().getWidth().getMedium()), Dp.constructor-impl(assuranceTheme.getDimensions$assurance_phoneRelease().getButton$assurance_phoneRelease().getHeight().getMedium())), AssuranceUiTestTags.QuickConnectScreen.CANCEL_BUTTON);
            float f = Dp.constructor-impl(2);
            Color.Companion companion3 = Color.Companion;
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(f, companion3.getWhite-0d7_KjU());
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20));
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.outlinedButtonColors-RGew2ao(companion3.getTransparent-0d7_KjU(), companion3.getWhite-0d7_KjU(), 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 9) | 54, 4);
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged = composerStartRestartGroup.changed(function1);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.ActionButtonRowKt$ActionButtonRow$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m308invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m308invoke() {
                        function1.invoke(QuickConnectScreenAction.Cancel.INSTANCE);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag, false, (MutableInteractionSource) null, (ButtonElevation) null, roundedCornerShape, borderStroke, buttonColors, (PaddingValues) null, ComposableSingletons$ActionButtonRowKt.INSTANCE.m314getLambda1$assurance_phoneRelease(), composerStartRestartGroup, 806879232, 284);
            final ButtonState buttonStateFrom = ButtonState.INSTANCE.from(connectionState);
            Modifier modifier2 = SizeKt.defaultMinSize-VpY3zN4(companion, Dp.constructor-impl(assuranceTheme.getDimensions$assurance_phoneRelease().getButton$assurance_phoneRelease().getWidth().getMedium()), Dp.constructor-impl(assuranceTheme.getDimensions$assurance_phoneRelease().getButton$assurance_phoneRelease().getHeight().getMedium()));
            composerStartRestartGroup.startReplaceableGroup(511388516);
            boolean zChanged2 = composerStartRestartGroup.changed(buttonStateFrom) | composerStartRestartGroup.changed(function1);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.ActionButtonRowKt$ActionButtonRow$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m309invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m309invoke() {
                        Object obj;
                        if (buttonStateFrom instanceof ButtonState.Idle) {
                            obj = QuickConnectScreenAction.Connect.INSTANCE;
                        } else {
                            obj = QuickConnectScreenAction.Retry.INSTANCE;
                        }
                        function1.invoke(obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ProgressButtonKt.ProgressButton(modifier2, buttonStateFrom, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.ActionButtonRowKt.ActionButtonRow.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i3) {
                ActionButtonRowKt.ActionButtonRow(connectionState, function1, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
