package com.adobe.marketing.mobile.assurance.internal.ui.quickconnect;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceUiTestTags;
import com.adobe.marketing.mobile.assurance.internal.ui.theme.AssuranceTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: QuickConnectErrorPanel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"QuickConnectErrorPanel", "", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "(Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickConnectErrorPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickConnectErrorPanel.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectErrorPanelKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,86:1\n75#2,6:87\n81#2:119\n85#2:163\n75#3:93\n76#3,11:95\n75#3:127\n76#3,11:129\n89#3:157\n89#3:162\n76#4:94\n76#4:128\n460#5,13:106\n460#5,13:140\n473#5,3:154\n473#5,3:159\n73#6,7:120\n80#6:153\n84#6:158\n*S KotlinDebug\n*F\n+ 1 QuickConnectErrorPanel.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectErrorPanelKt\n*L\n41#1:87,6\n41#1:119\n41#1:163\n41#1:93\n41#1:95,11\n42#1:127\n42#1:129,11\n42#1:157\n41#1:162\n41#1:94\n42#1:128\n41#1:106,13\n42#1:140,13\n42#1:154,3\n41#1:159,3\n42#1:120,7\n42#1:153\n42#1:158\n*E\n"})
public final class QuickConnectErrorPanelKt {
    public static final void QuickConnectErrorPanel(final AssuranceConstants.AssuranceConnectionError assuranceConnectionError, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(assuranceConnectionError, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
        Composer composerStartRestartGroup = composer.startRestartGroup(-1164468386);
        if ((i & 14) == 0) {
            i2 = (composerStartRestartGroup.changed(assuranceConnectionError) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1164468386, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectErrorPanel (QuickConnectErrorPanel.kt:38)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierTestTag = TestTagKt.testTag(companion, AssuranceUiTestTags.QuickConnectScreen.CONNECTION_ERROR_PANEL);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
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
            Updater.set-impl(composer3, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.set-impl(composer3, density, companion3.getSetDensity());
            Updater.set-impl(composer3, layoutDirection, companion3.getSetLayoutDirection());
            Updater.set-impl(composer3, viewConfiguration, companion3.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection2 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            Function0 constructor2 = companion3.getConstructor();
            Function3 function3MaterializerOf2 = LayoutKt.materializerOf(companion);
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
            Modifier modifierAlign = columnScopeInstance.align(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), companion2.getCenterHorizontally());
            AssuranceTheme assuranceTheme = AssuranceTheme.INSTANCE;
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.padding-qDBjuR0$default(modifierAlign, 0.0f, assuranceTheme.getDimensions$assurance_phoneRelease().getPadding$assurance_phoneRelease().getSmall(), 0.0f, assuranceTheme.getDimensions$assurance_phoneRelease().getPadding$assurance_phoneRelease().getXSmall(), 5, (Object) null), AssuranceUiTestTags.QuickConnectScreen.CONNECTION_ERROR_TEXT);
            composer2 = composerStartRestartGroup;
            String error = assuranceConnectionError.getError();
            Color.Companion companion4 = Color.Companion;
            long j = companion4.getWhite-0d7_KjU();
            FontFamily.Companion companion5 = FontFamily.Companion;
            GenericFontFamily sansSerif = companion5.getSansSerif();
            TextAlign.Companion companion6 = TextAlign.Companion;
            TextKt.Text--4IGK_g(error, modifierTestTag2, j, 0L, (FontStyle) null, (FontWeight) null, sansSerif, 0L, (TextDecoration) null, TextAlign.box-impl(companion6.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, new TextStyle(companion4.getWhite-0d7_KjU(), TextUnitKt.getSp(assuranceTheme.getTypography$assurance_phoneRelease().getFont$assurance_phoneRelease().getSize().getLarge()), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (TextAlign) null, (TextDirection) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (LineBreak) null, (Hyphens) null, 4194296, (DefaultConstructorMarker) null), composer2, 384, 1572864, 64952);
            Modifier modifierTestTag3 = TestTagKt.testTag(PaddingKt.padding-qDBjuR0$default(columnScopeInstance.align(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), companion2.getCenterHorizontally()), 0.0f, assuranceTheme.getDimensions$assurance_phoneRelease().getPadding$assurance_phoneRelease().getSmall(), 0.0f, assuranceTheme.getDimensions$assurance_phoneRelease().getPadding$assurance_phoneRelease().getXSmall(), 5, (Object) null), AssuranceUiTestTags.QuickConnectScreen.CONNECTION_ERROR_DESCRIPTION);
            TextKt.Text--4IGK_g(assuranceConnectionError.getDescription(), modifierTestTag3, companion4.getWhite-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, companion5.getSansSerif(), 0L, (TextDecoration) null, TextAlign.box-impl(companion6.getStart-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, new TextStyle(companion4.getWhite-0d7_KjU(), TextUnitKt.getSp(assuranceTheme.getTypography$assurance_phoneRelease().getFont$assurance_phoneRelease().getSize().getLarge()), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (TextAlign) null, (TextDirection) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (LineBreak) null, (Hyphens) null, 4194300, (DefaultConstructorMarker) null), composer2, 384, 1572864, 64952);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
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
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectErrorPanelKt.QuickConnectErrorPanel.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer5, int i3) {
                QuickConnectErrorPanelKt.QuickConnectErrorPanel(assuranceConnectionError, composer5, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
