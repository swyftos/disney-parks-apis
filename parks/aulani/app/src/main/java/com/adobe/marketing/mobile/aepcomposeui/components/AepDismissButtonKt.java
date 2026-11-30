package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.Role;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.style.AepIconStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepIcon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepDismissButton.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"AepDismissButton", "", "modifier", "Landroidx/compose/ui/Modifier;", "dismissIcon", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "style", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepDismissButtonKt {
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x0122  */
    /* JADX WARN: Code duplicated, block: B:78:0x012d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x012e  */
    public static final void AepDismissButton(final Modifier modifier, final AepIcon aepIcon, AepIconStyle aepIconStyle, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        AepIconStyle aepIconStyle2;
        Modifier modifier2;
        boolean zChanged;
        Object objRememberedValue;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1628545338);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerStartRestartGroup.changed(aepIcon) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 7168) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
            }
            if (i4 == 4 || (i3 & 5851) != 1170 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i4 != 0) {
                        aepIconStyle2 = new AepIconStyle(null, null, null, 7, null);
                        i3 &= -897;
                    } else {
                        aepIconStyle2 = aepIconStyle;
                    }
                    if (i5 != 0) {
                        function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt.AepDismissButton.1
                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m12invoke() {
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m12invoke();
                                return Unit.INSTANCE;
                            }
                        };
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if (i4 != 0) {
                        i3 &= -897;
                    }
                    aepIconStyle2 = aepIconStyle;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1628545338, i3, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButton (AepDismissButton.kt:28)");
                }
                if (aepIcon != null) {
                    composerStartRestartGroup.startReplaceableGroup(-597840424);
                    modifier2 = aepIconStyle2.getModifier();
                    if (modifier2 == null) {
                        modifier2 = (Modifier) Modifier.Companion;
                    }
                    Modifier modifierThen = modifier2.then(modifier);
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(function1);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt$AepDismissButton$2$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m13invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m13invoke() {
                                function1.invoke();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    aepIconStyle2.setModifier(ClickableKt.clickable-XHw0xAI$default(modifierThen, false, (String) null, (Role) null, (Function0) objRememberedValue, 7, (Object) null));
                    composerStartRestartGroup.endReplaceableGroup();
                    AepIconKt.AepIcon(aepIcon, aepIconStyle2, composerStartRestartGroup, ((i3 >> 3) & 14) | 64, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                aepIconStyle2 = aepIconStyle;
            }
            function2 = function1;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            final AepIconStyle aepIconStyle3 = aepIconStyle2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt.AepDismissButton.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i6) {
                    AepDismissButtonKt.AepDismissButton(modifier, aepIcon, aepIconStyle3, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
        i3 |= 3072;
        function1 = function0;
        if (i4 == 4) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    aepIconStyle2 = new AepIconStyle(null, null, null, 7, null);
                    i3 &= -897;
                } else {
                    aepIconStyle2 = aepIconStyle;
                }
                if (i5 != 0) {
                    function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt.AepDismissButton.1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m12invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m12invoke();
                            return Unit.INSTANCE;
                        }
                    };
                }
            } else {
                if (i4 != 0) {
                    aepIconStyle2 = new AepIconStyle(null, null, null, 7, null);
                    i3 &= -897;
                } else {
                    aepIconStyle2 = aepIconStyle;
                }
                if (i5 != 0) {
                    function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt.AepDismissButton.1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m12invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m12invoke();
                            return Unit.INSTANCE;
                        }
                    };
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1628545338, i3, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButton (AepDismissButton.kt:28)");
            }
            if (aepIcon != null) {
                composerStartRestartGroup.startReplaceableGroup(-597840424);
                modifier2 = aepIconStyle2.getModifier();
                if (modifier2 == null) {
                    modifier2 = (Modifier) Modifier.Companion;
                }
                Modifier modifierThen2 = modifier2.then(modifier);
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt$AepDismissButton$2$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m13invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m13invoke() {
                            function1.invoke();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt$AepDismissButton$2$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m13invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m13invoke() {
                            function1.invoke();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                aepIconStyle2.setModifier(ClickableKt.clickable-XHw0xAI$default(modifierThen2, false, (String) null, (Role) null, (Function0) objRememberedValue, 7, (Object) null));
                composerStartRestartGroup.endReplaceableGroup();
                AepIconKt.AepIcon(aepIcon, aepIconStyle2, composerStartRestartGroup, ((i3 >> 3) & 14) | 64, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    aepIconStyle2 = new AepIconStyle(null, null, null, 7, null);
                    i3 &= -897;
                } else {
                    aepIconStyle2 = aepIconStyle;
                }
                if (i5 != 0) {
                    function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt.AepDismissButton.1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m12invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m12invoke();
                            return Unit.INSTANCE;
                        }
                    };
                }
            } else {
                if (i4 != 0) {
                    aepIconStyle2 = new AepIconStyle(null, null, null, 7, null);
                    i3 &= -897;
                } else {
                    aepIconStyle2 = aepIconStyle;
                }
                if (i5 != 0) {
                    function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt.AepDismissButton.1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m12invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m12invoke();
                            return Unit.INSTANCE;
                        }
                    };
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1628545338, i3, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButton (AepDismissButton.kt:28)");
            }
            if (aepIcon != null) {
                composerStartRestartGroup.startReplaceableGroup(-597840424);
                modifier2 = aepIconStyle2.getModifier();
                if (modifier2 == null) {
                    modifier2 = (Modifier) Modifier.Companion;
                }
                Modifier modifierThen3 = modifier2.then(modifier);
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt$AepDismissButton$2$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m13invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m13invoke() {
                            function1.invoke();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt$AepDismissButton$2$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m13invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m13invoke() {
                            function1.invoke();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                aepIconStyle2.setModifier(ClickableKt.clickable-XHw0xAI$default(modifierThen3, false, (String) null, (Role) null, (Function0) objRememberedValue, 7, (Object) null));
                composerStartRestartGroup.endReplaceableGroup();
                AepIconKt.AepIcon(aepIcon, aepIconStyle2, composerStartRestartGroup, ((i3 >> 3) & 14) | 64, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        function2 = function1;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final AepIconStyle aepIconStyle4 = aepIconStyle2;
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepDismissButtonKt.AepDismissButton.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i6) {
                AepDismissButtonKt.AepDismissButton(modifier, aepIcon, aepIconStyle4, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
