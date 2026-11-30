package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepTextStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepButton.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"AepButton", "", "model", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", "onClick", "Lkotlin/Function0;", "buttonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;Lkotlin/jvm/functions/Function0;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;Landroidx/compose/runtime/Composer;II)V", "AepButtonComposablePreview", "(Landroidx/compose/runtime/Composer;I)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepButtonKt {
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:62:0x0105  */
    /* JADX WARN: Code duplicated, block: B:65:0x0125  */
    /* JADX WARN: Code duplicated, block: B:68:0x0138  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0187  */
    public static final void AepButton(final AepButton aepButton, final Function0<Unit> function0, AepButtonStyle aepButtonStyle, Composer composer, final int i, final int i2) {
        int i3;
        final AepButtonStyle aepButtonStyle2;
        int i4;
        Modifier modifier;
        Boolean enabled;
        boolean zBooleanValue;
        Shape shape;
        ButtonColors colors;
        ButtonElevation elevation;
        PaddingValues contentPadding;
        MutableInteractionSource interactionSource;
        final AepButtonStyle aepButtonStyle3;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(aepButton, "model");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1500280925);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = i | (composerStartRestartGroup.changed(aepButton) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 128;
        }
        if (i5 != 4 || (i3 & 731) != 146 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if (i5 != 0) {
                    i3 &= -897;
                }
            } else {
                if (i5 != 0) {
                    i3 &= -897;
                    aepButtonStyle2 = new AepButtonStyle(null, null, null, null, null, null, null, null, null, 511, null);
                }
                i4 = i3;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1500280925, i4, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepButton (AepButton.kt:33)");
                }
                modifier = aepButtonStyle2.getModifier();
                if (modifier == null) {
                    modifier = (Modifier) Modifier.Companion;
                }
                enabled = aepButtonStyle2.getEnabled();
                if (enabled != null) {
                    zBooleanValue = enabled.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                shape = aepButtonStyle2.getShape();
                composerStartRestartGroup.startReplaceableGroup(-1709876809);
                if (shape == null) {
                    shape = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, ButtonDefaults.$stable);
                }
                Shape shape2 = shape;
                composerStartRestartGroup.endReplaceableGroup();
                colors = aepButtonStyle2.getColors();
                composerStartRestartGroup.startReplaceableGroup(-1709876749);
                if (colors == null) {
                    colors = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, ButtonDefaults.$stable);
                }
                ButtonColors buttonColors = colors;
                composerStartRestartGroup.endReplaceableGroup();
                elevation = aepButtonStyle2.getElevation();
                composerStartRestartGroup.startReplaceableGroup(-1709876676);
                if (elevation == null) {
                    elevation = ButtonDefaults.INSTANCE.buttonElevation-R_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, ButtonDefaults.$stable << 15, 31);
                }
                ButtonElevation buttonElevation = elevation;
                composerStartRestartGroup.endReplaceableGroup();
                BorderStroke border = aepButtonStyle2.getBorder();
                contentPadding = aepButtonStyle2.getContentPadding();
                if (contentPadding == null) {
                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                }
                PaddingValues paddingValues = contentPadding;
                interactionSource = aepButtonStyle2.getInteractionSource();
                composerStartRestartGroup.startReplaceableGroup(-1709876466);
                if (interactionSource == null) {
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    interactionSource = (MutableInteractionSource) objRememberedValue;
                }
                composerStartRestartGroup.endReplaceableGroup();
                ButtonKt.Button(function0, modifier, zBooleanValue, shape2, buttonColors, buttonElevation, border, paddingValues, interactionSource, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 900408941, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonKt.AepButton.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope rowScope, Composer composer2, int i6) {
                        Intrinsics.checkNotNullParameter(rowScope, "$this$Button");
                        if ((i6 & 81) != 16 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(900408941, i6, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepButton.<anonymous> (AepButton.kt:48)");
                            }
                            AepText text = aepButton.getText();
                            AepTextStyle textStyle = aepButtonStyle2.getTextStyle();
                            if (textStyle == null) {
                                textStyle = new AepTextStyle(null, null, null, null, null, null, 63, null);
                            }
                            AepTextKt.AepText(text, textStyle, composer2, 64, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, ((i4 >> 3) & 14) | 805306368, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                aepButtonStyle3 = aepButtonStyle2;
            }
            aepButtonStyle2 = aepButtonStyle;
            i4 = i3;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1500280925, i4, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepButton (AepButton.kt:33)");
            }
            modifier = aepButtonStyle2.getModifier();
            if (modifier == null) {
                modifier = (Modifier) Modifier.Companion;
            }
            enabled = aepButtonStyle2.getEnabled();
            if (enabled != null) {
                zBooleanValue = enabled.booleanValue();
            } else {
                zBooleanValue = true;
            }
            shape = aepButtonStyle2.getShape();
            composerStartRestartGroup.startReplaceableGroup(-1709876809);
            if (shape == null) {
                shape = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, ButtonDefaults.$stable);
            }
            Shape shape3 = shape;
            composerStartRestartGroup.endReplaceableGroup();
            colors = aepButtonStyle2.getColors();
            composerStartRestartGroup.startReplaceableGroup(-1709876749);
            if (colors == null) {
                colors = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, ButtonDefaults.$stable);
            }
            ButtonColors buttonColors2 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            elevation = aepButtonStyle2.getElevation();
            composerStartRestartGroup.startReplaceableGroup(-1709876676);
            if (elevation == null) {
                elevation = ButtonDefaults.INSTANCE.buttonElevation-R_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, ButtonDefaults.$stable << 15, 31);
            }
            ButtonElevation buttonElevation2 = elevation;
            composerStartRestartGroup.endReplaceableGroup();
            BorderStroke border2 = aepButtonStyle2.getBorder();
            contentPadding = aepButtonStyle2.getContentPadding();
            if (contentPadding == null) {
                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
            }
            PaddingValues paddingValues2 = contentPadding;
            interactionSource = aepButtonStyle2.getInteractionSource();
            composerStartRestartGroup.startReplaceableGroup(-1709876466);
            if (interactionSource == null) {
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                interactionSource = (MutableInteractionSource) objRememberedValue;
            }
            composerStartRestartGroup.endReplaceableGroup();
            ButtonKt.Button(function0, modifier, zBooleanValue, shape3, buttonColors2, buttonElevation2, border2, paddingValues2, interactionSource, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 900408941, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonKt.AepButton.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope rowScope, Composer composer2, int i6) {
                    Intrinsics.checkNotNullParameter(rowScope, "$this$Button");
                    if ((i6 & 81) != 16 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(900408941, i6, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepButton.<anonymous> (AepButton.kt:48)");
                        }
                        AepText text = aepButton.getText();
                        AepTextStyle textStyle = aepButtonStyle2.getTextStyle();
                        if (textStyle == null) {
                            textStyle = new AepTextStyle(null, null, null, null, null, null, 63, null);
                        }
                        AepTextKt.AepText(text, textStyle, composer2, 64, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, ((i4 >> 3) & 14) | 805306368, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            aepButtonStyle3 = aepButtonStyle2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            aepButtonStyle3 = aepButtonStyle;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonKt.AepButton.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i6) {
                AepButtonKt.AepButton(aepButton, function0, aepButtonStyle3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }

    public static final void AepButtonComposablePreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(955666701);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(955666701, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepButtonComposablePreview (AepButton.kt:63)");
            }
            AepButton(new AepButton("button1", "https://www.adobe.com", new AepText("Click Me")), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonKt.AepButtonComposablePreview.1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m9invoke() {
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m9invoke();
                    return Unit.INSTANCE;
                }
            }, null, composerStartRestartGroup, 48, 4);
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
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonKt.AepButtonComposablePreview.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                AepButtonKt.AepButtonComposablePreview(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
