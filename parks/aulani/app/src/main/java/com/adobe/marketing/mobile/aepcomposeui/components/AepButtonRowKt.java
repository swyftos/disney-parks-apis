package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepRowStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepButtonRow.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000bH\u0001¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"AepButtonRow", "", "buttons", "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", "buttonsStyle", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "rowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "onClick", "Lkotlin/Function1;", "(Ljava/util/List;[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepButtonRowKt {
    public static final void AepButtonRow(final List<AepButton> list, final AepButtonStyle[] aepButtonStyleArr, AepRowStyle aepRowStyle, Function1<? super AepButton, Unit> function1, Composer composer, final int i, final int i2) {
        final AepRowStyle aepRowStyle2;
        final int i3;
        Intrinsics.checkNotNullParameter(aepButtonStyleArr, "buttonsStyle");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1005889801);
        if ((i2 & 4) != 0) {
            i3 = i & (-897);
            aepRowStyle2 = new AepRowStyle(null, null, null, 7, null);
        } else {
            aepRowStyle2 = aepRowStyle;
            i3 = i;
        }
        if ((i2 & 8) != 0) {
            function1 = new Function1<AepButton, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRowKt.AepButtonRow.1
                public final void invoke(AepButton aepButton) {
                    Intrinsics.checkNotNullParameter(aepButton, "it");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AepButton) obj);
                    return Unit.INSTANCE;
                }
            };
        }
        final Function1<? super AepButton, Unit> function2 = function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1005889801, i3, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRow (AepButtonRow.kt:28)");
        }
        if (list != null) {
            AepRowKt.AepRow(aepRowStyle2, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1565427796, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRowKt$AepButtonRow$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope rowScope, Composer composer2, int i4) {
                    RowScope rowScope2 = rowScope;
                    Composer composer3 = composer2;
                    Intrinsics.checkNotNullParameter(rowScope2, "$this$AepRow");
                    if ((((i4 & 14) == 0 ? (composer3.changed(rowScope2) ? 4 : 2) | i4 : i4) & 91) != 18 || !composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1565427796, i4, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRow.<anonymous>.<anonymous> (AepButtonRow.kt:37)");
                        }
                        List<AepButton> list2 = list;
                        final Function1<AepButton, Unit> function3 = function2;
                        AepButtonStyle[] aepButtonStyleArr2 = aepButtonStyleArr;
                        int i5 = 0;
                        for (Object obj : list2) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final AepButton aepButton = (AepButton) obj;
                            composer3.startReplaceableGroup(511388516);
                            ComposerKt.sourceInformation(composer3, "CC(remember)P(1,2):Composables.kt#9igjgp");
                            boolean zChanged = composer3.changed(function3) | composer3.changed(aepButton);
                            Object objRememberedValue = composer3.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                                objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRowKt$AepButtonRow$2$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m10invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m10invoke() {
                                        function3.invoke(aepButton);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            composer3.endReplaceableGroup();
                            Function0 function0 = (Function0) objRememberedValue;
                            AepButtonStyle aepButtonStyle = aepButtonStyleArr2[i5];
                            Modifier modifier = aepButtonStyle.getModifier();
                            if (modifier == null) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            aepButtonStyle.setModifier(modifier.then(RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null)));
                            Unit unit = Unit.INSTANCE;
                            AepButtonKt.AepButton(aepButton, function0, aepButtonStyle, composer3, 512, 0);
                            rowScope2 = rowScope;
                            composer3 = composer2;
                            i5 = i6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }), composerStartRestartGroup, 56, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRowKt.AepButtonRow.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i4) {
                AepButtonRowKt.AepButtonRow(list, aepButtonStyleArr, aepRowStyle2, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
