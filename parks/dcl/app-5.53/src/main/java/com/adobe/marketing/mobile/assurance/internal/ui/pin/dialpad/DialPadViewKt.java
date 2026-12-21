package com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.assurance.R;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceUiTestTags;
import com.adobe.marketing.mobile.assurance.internal.ui.common.AssuranceHeaderKt;
import com.adobe.marketing.mobile.assurance.internal.ui.common.AssuranceSubHeaderKt;
import com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenAction;
import com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenState;
import com.adobe.marketing.mobile.assurance.internal.ui.theme.AssuranceTheme;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DialPadView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0006H\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"DialPadView", "", "pinScreenState", "Landroidx/compose/runtime/State;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenState;", "onAction", "Lkotlin/Function1;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "Lkotlin/ParameterName;", "name", "action", "(Landroidx/compose/runtime/State;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nDialPadView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialPadView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadViewKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,85:1\n67#2,6:86\n73#2:118\n77#2:195\n75#3:92\n76#3,11:94\n75#3:124\n76#3,11:126\n89#3:182\n89#3:194\n76#4:93\n76#4:125\n460#5,13:105\n460#5,13:137\n36#5:151\n36#5:158\n36#5:165\n36#5:172\n473#5,3:179\n36#5:184\n473#5,3:191\n75#6,5:119\n80#6:150\n84#6:183\n1114#7,6:152\n1114#7,6:159\n1114#7,6:166\n1114#7,6:173\n1114#7,6:185\n*S KotlinDebug\n*F\n+ 1 DialPadView.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadViewKt\n*L\n53#1:86,6\n53#1:118\n53#1:195\n53#1:92\n53#1:94,11\n61#1:124\n61#1:126,11\n61#1:182\n53#1:194\n53#1:93\n61#1:125\n53#1:105,13\n61#1:137,13\n68#1:151\n69#1:158\n70#1:165\n71#1:172\n61#1:179,3\n81#1:184\n53#1:191,3\n61#1:119,5\n61#1:150\n61#1:183\n68#1:152,6\n69#1:159,6\n70#1:166,6\n71#1:173,6\n81#1:185,6\n*E\n"})
public final class DialPadViewKt {
    public static final void DialPadView(State<PinScreenState> state, final Function1<? super PinScreenAction, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final State<PinScreenState> state2 = state;
        Intrinsics.checkNotNullParameter(state2, "pinScreenState");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1031054516);
        if ((i & 14) == 0) {
            i2 = (composerStartRestartGroup.changed(state2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1031054516, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadView (DialPadView.kt:46)");
            }
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, (Object) null), scrollStateRememberScrollState, false, (FlingBehavior) null, false, 14, (Object) null);
            AssuranceTheme assuranceTheme = AssuranceTheme.INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(modifierVerticalScroll$default, assuranceTheme.m322getBackgroundColor0d7_KjU$assurance_phoneRelease(), (Shape) null, 2, (Object) null), assuranceTheme.getDimensions$assurance_phoneRelease().getPadding$assurance_phoneRelease().getXxLarge(), 0.0f, 2, (Object) null), AssuranceUiTestTags.PinScreen.DIAL_PAD_VIEW);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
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
            Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer3, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.set-impl(composer3, density, companion3.getSetDensity());
            Updater.set-impl(composer3, layoutDirection, companion3.getSetLayoutDirection());
            Updater.set-impl(composer3, viewConfiguration, companion3.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, (Object) null);
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(assuranceTheme.getDimensions$assurance_phoneRelease().getSpacing$assurance_phoneRelease().getMedium());
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVertical, companion2.getStart(), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection2 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            Function0 constructor2 = companion3.getConstructor();
            Function3 function3MaterializerOf2 = LayoutKt.materializerOf(modifierFillMaxSize$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerStartRestartGroup.disableReusing();
            Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.set-impl(composer4, density2, companion3.getSetDensity());
            Updater.set-impl(composer4, layoutDirection2, companion3.getSetLayoutDirection());
            Updater.set-impl(composer4, viewConfiguration2, companion3.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf2.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            AssuranceHeaderKt.AssuranceHeader(composerStartRestartGroup, 0);
            AssuranceSubHeaderKt.AssuranceSubHeader(StringResources_androidKt.stringResource(R.string.pin_screen_header, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            InputFeedbackRowKt.InputFeedbackRow(((PinScreenState) state.getValue()).getPin(), composerStartRestartGroup, 0);
            List listListOf = CollectionsKt.listOf(new String[]{"1", "2", "3"});
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged = composerStartRestartGroup.changed(function1);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function1<PinScreenAction, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadViewKt$DialPadView$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((PinScreenAction) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(PinScreenAction pinScreenAction) {
                        Intrinsics.checkNotNullParameter(pinScreenAction, "action");
                        function1.invoke(pinScreenAction);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            NumberRowKt.NumberRow(listListOf, (Function1) objRememberedValue, composerStartRestartGroup, 6);
            List listListOf2 = CollectionsKt.listOf(new String[]{"4", "5", "6"});
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged2 = composerStartRestartGroup.changed(function1);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function1<PinScreenAction, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadViewKt$DialPadView$1$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((PinScreenAction) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(PinScreenAction pinScreenAction) {
                        Intrinsics.checkNotNullParameter(pinScreenAction, "action");
                        function1.invoke(pinScreenAction);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            NumberRowKt.NumberRow(listListOf2, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
            List listListOf3 = CollectionsKt.listOf(new String[]{"7", "8", "9"});
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged3 = composerStartRestartGroup.changed(function1);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                objRememberedValue3 = new Function1<PinScreenAction, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadViewKt$DialPadView$1$1$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((PinScreenAction) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(PinScreenAction pinScreenAction) {
                        Intrinsics.checkNotNullParameter(pinScreenAction, "action");
                        function1.invoke(pinScreenAction);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            NumberRowKt.NumberRow(listListOf3, (Function1) objRememberedValue3, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged4 = composerStartRestartGroup.changed(function1);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                objRememberedValue4 = new Function1<PinScreenAction, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadViewKt$DialPadView$1$1$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((PinScreenAction) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(PinScreenAction pinScreenAction) {
                        Intrinsics.checkNotNullParameter(pinScreenAction, "action");
                        function1.invoke(pinScreenAction);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceableGroup();
            SymbolRowKt.SymbolRow((Function1) objRememberedValue4, composerStartRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(companion, assuranceTheme.getDimensions$assurance_phoneRelease().getSpacing$assurance_phoneRelease().getXLarge()), composerStartRestartGroup, 6);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifier = PaddingKt.padding-qDBjuR0$default(boxScopeInstance.align(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), companion2.getBottomStart()), 0.0f, 0.0f, 0.0f, assuranceTheme.getDimensions$assurance_phoneRelease().getPadding$assurance_phoneRelease().getMedium(), 7, (Object) null);
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged5 = composerStartRestartGroup.changed(function1);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                objRememberedValue5 = new Function1<PinScreenAction, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadViewKt$DialPadView$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((PinScreenAction) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(PinScreenAction pinScreenAction) {
                        Intrinsics.checkNotNullParameter(pinScreenAction, "action");
                        function1.invoke(pinScreenAction);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceableGroup();
            composer2 = composerStartRestartGroup;
            state2 = state;
            ActionButtonRowKt.ActionButtonRow(modifier, state2, (Function1) objRememberedValue5, composer2, (i2 << 3) & 112, 0);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadViewKt.DialPadView.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer5, int i3) {
                DialPadViewKt.DialPadView(state2, function1, composer5, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
