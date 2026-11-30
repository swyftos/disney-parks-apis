package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.style.AepTextStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AepText.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"AepText", "", "model", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "textStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Landroidx/compose/runtime/Composer;II)V", "AepTextComposablePreview", "(Landroidx/compose/runtime/Composer;I)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepTextKt {
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x0104  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x011f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Code duplicated, block: B:63:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0137  */
    /* JADX WARN: Code duplicated, block: B:69:0x0162  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void AepText(final AepText aepText, AepTextStyle aepTextStyle, Composer composer, final int i, final int i2) {
        int i3;
        final AepTextStyle aepTextStyle2;
        Composer composer2;
        TextStyle textStyle;
        TextStyle textStyle2;
        Modifier modifier;
        TextOverflow overflow;
        int i4;
        Boolean softWrap;
        boolean zBooleanValue;
        Integer maxLines;
        int iIntValue;
        final AepTextStyle aepTextStyle3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(aepText, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1665358787);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(aepText) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 16;
        }
        if (i5 != 2 || (i3 & 91) != 18 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i5 != 0) {
                    aepTextStyle2 = new AepTextStyle(null, null, null, null, null, null, 63, null);
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1665358787, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepText (AepText.kt:34)");
                }
                if (StringsKt.isBlank(aepText.getContent())) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepTextKt.AepText.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i6) {
                            AepTextKt.AepText(aepText, aepTextStyle2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                    return;
                }
                composer2 = composerStartRestartGroup;
                String content = aepText.getContent();
                textStyle = aepTextStyle2.getTextStyle();
                if (textStyle == null) {
                    textStyle2 = new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777215, (DefaultConstructorMarker) null);
                } else {
                    textStyle2 = textStyle;
                }
                modifier = aepTextStyle2.getModifier();
                if (modifier == null) {
                    modifier = (Modifier) Modifier.Companion;
                }
                overflow = aepTextStyle2.getOverflow();
                if (overflow != null) {
                    i4 = overflow.unbox-impl();
                } else {
                    i4 = TextOverflow.Companion.getClip-gIe3tQ8();
                }
                int i6 = i4;
                softWrap = aepTextStyle2.getSoftWrap();
                if (softWrap != null) {
                    zBooleanValue = softWrap.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                maxLines = aepTextStyle2.getMaxLines();
                if (maxLines != null) {
                    iIntValue = maxLines.intValue();
                } else {
                    iIntValue = Integer.MAX_VALUE;
                }
                int i7 = iIntValue;
                Integer minLines = aepTextStyle2.getMinLines();
                AepTextStyle aepTextStyle4 = aepTextStyle2;
                Modifier modifier2 = modifier;
                aepTextStyle3 = aepTextStyle4;
                TextKt.Text--4IGK_g(content, modifier2, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, i6, zBooleanValue, i7, minLines != null ? minLines.intValue() : 1, (Function1) null, textStyle2, composer2, 0, 0, 34812);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            aepTextStyle2 = aepTextStyle;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1665358787, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepText (AepText.kt:34)");
            }
            if (StringsKt.isBlank(aepText.getContent())) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepTextKt.AepText.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        AepTextKt.AepText(aepText, aepTextStyle2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
                return;
            }
            composer2 = composerStartRestartGroup;
            String content2 = aepText.getContent();
            textStyle = aepTextStyle2.getTextStyle();
            if (textStyle == null) {
                textStyle2 = new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777215, (DefaultConstructorMarker) null);
            } else {
                textStyle2 = textStyle;
            }
            modifier = aepTextStyle2.getModifier();
            if (modifier == null) {
                modifier = (Modifier) Modifier.Companion;
            }
            overflow = aepTextStyle2.getOverflow();
            if (overflow != null) {
                i4 = overflow.unbox-impl();
            } else {
                i4 = TextOverflow.Companion.getClip-gIe3tQ8();
            }
            int i8 = i4;
            softWrap = aepTextStyle2.getSoftWrap();
            if (softWrap != null) {
                zBooleanValue = softWrap.booleanValue();
            } else {
                zBooleanValue = true;
            }
            maxLines = aepTextStyle2.getMaxLines();
            if (maxLines != null) {
                iIntValue = maxLines.intValue();
            } else {
                iIntValue = Integer.MAX_VALUE;
            }
            int i9 = iIntValue;
            Integer minLines2 = aepTextStyle2.getMinLines();
            AepTextStyle aepTextStyle5 = aepTextStyle2;
            Modifier modifier3 = modifier;
            aepTextStyle3 = aepTextStyle5;
            TextKt.Text--4IGK_g(content2, modifier3, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, i8, zBooleanValue, i9, minLines2 != null ? minLines2.intValue() : 1, (Function1) null, textStyle2, composer2, 0, 0, 34812);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            aepTextStyle3 = aepTextStyle;
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepTextKt.AepText.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i10) {
                AepTextKt.AepText(aepText, aepTextStyle3, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }

    public static final void AepTextComposablePreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1609124717);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1609124717, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepTextComposablePreview (AepText.kt:63)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            AepText(new AepText("Basic Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Red Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Green Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Blue Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Invalid Color"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Left Aligned"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Center Aligned"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Right Aligned"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Invalid Alignment"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Large Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Small Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Bold Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Italic Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Bold Italic Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Complex Styling"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Empty String"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText(StringsKt.repeat("Very Long Text ", 20)), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Special Characters: !@#$%^&*()_+{}[]|\\:;\"'<>,.?/"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Multi\nLine\nText"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Null Color"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Null Alignment"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Null Font"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Tiny Text"), null, composerStartRestartGroup, 0, 2);
            AepText(new AepText("Huge Text"), null, composerStartRestartGroup, 0, 2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepTextKt.AepTextComposablePreview.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i2) {
                AepTextKt.AepTextComposablePreview(composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
