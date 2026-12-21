package com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceUiTestTags;
import com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenAction;
import com.adobe.marketing.mobile.assurance.internal.ui.theme.AssuranceTheme;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SymbolRow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"SymbolRow", "", "onClick", "Lkotlin/Function1;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSymbolRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymbolRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/SymbolRowKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,96:1\n76#2,5:97\n81#2:128\n85#2:169\n75#3:102\n76#3,11:104\n89#3:168\n76#4:103\n76#4:136\n460#5,13:115\n36#5:129\n25#5:137\n25#5:144\n25#5:151\n36#5:158\n473#5,3:165\n1114#6,6:130\n1114#6,6:138\n1114#6,6:145\n1114#6,6:152\n1114#6,6:159\n*S KotlinDebug\n*F\n+ 1 SymbolRow.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/SymbolRowKt\n*L\n43#1:97,5\n43#1:128\n43#1:169\n43#1:102\n43#1:104,11\n43#1:168\n43#1:103\n78#1:136\n43#1:115,13\n71#1:129\n79#1:137\n80#1:144\n81#1:151\n93#1:158\n43#1:165,3\n71#1:130,6\n79#1:138,6\n80#1:145,6\n81#1:152,6\n93#1:159,6\n*E\n"})
public final class SymbolRowKt {
    public static final void SymbolRow(final Function1<? super PinScreenAction, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function1, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2129695161);
        if ((i & 14) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2129695161, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRow (SymbolRow.kt:41)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), AssuranceUiTestTags.PinScreen.SYMBOL_ROW);
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(AssuranceTheme.INSTANCE.getDimensions$assurance_phoneRelease().getSpacing$assurance_phoneRelease().getSmall());
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVertical, Alignment.Companion.getTop(), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.set-impl(composer2, density, companion2.getSetDensity());
            Updater.set-impl(composer2, layoutDirection, companion2.getSetLayoutDirection());
            Updater.set-impl(composer2, viewConfiguration, companion2.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Color.Companion companion3 = Color.Companion;
            long j = companion3.getTransparent-0d7_KjU();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, AspectRatioKt.aspectRatio$default(companion, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            ComposableSingletons$SymbolRowKt composableSingletons$SymbolRowKt = ComposableSingletons$SymbolRowKt.INSTANCE;
            DialPadButtonKt.m298DialPadButtoncf5BqRc(modifierWeight$default, composableSingletons$SymbolRowKt.m296getLambda1$assurance_phoneRelease(), j, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRowKt$SymbolRow$1$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m301invoke() {
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m301invoke();
                    return Unit.INSTANCE;
                }
            }, composerStartRestartGroup, 3504, 0);
            long j2 = companion3.getWhite-0d7_KjU();
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, AspectRatioKt.aspectRatio$default(companion, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            Function2<Composer, Integer, Unit> function2M297getLambda2$assurance_phoneRelease = composableSingletons$SymbolRowKt.m297getLambda2$assurance_phoneRelease();
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged = composerStartRestartGroup.changed(function1);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRowKt$SymbolRow$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m302invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m302invoke() {
                        function1.invoke(new PinScreenAction.Number("0"));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            DialPadButtonKt.m298DialPadButtoncf5BqRc(modifierWeight$default2, function2M297getLambda2$assurance_phoneRelease, j2, (Function0) objRememberedValue, composerStartRestartGroup, 432, 0);
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.Companion;
            if (objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = StreamUtils.readAsString(context.getAssets().open("PinPadDeleteIcon.txt"));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            String str = (String) objRememberedValue2;
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion4.getEmpty()) {
                objRememberedValue3 = Base64.decode(str, 0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            byte[] bArr = (byte[]) objRememberedValue3;
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion4.getEmpty()) {
                objRememberedValue4 = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Bitmap bitmap = (Bitmap) objRememberedValue4;
            long j3 = companion3.getTransparent-0d7_KjU();
            Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance, AspectRatioKt.aspectRatio$default(companion, 1.0f, false, 2, (Object) null), 1.0f, false, 2, (Object) null);
            ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composerStartRestartGroup, 992178540, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRowKt$SymbolRow$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 11) != 2 || !composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(992178540, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRow.<anonymous>.<anonymous> (SymbolRow.kt:82)");
                        }
                        Bitmap bitmap2 = bitmap;
                        Intrinsics.checkNotNullExpressionValue(bitmap2, "bitmap");
                        ImageKt.Image-5h-nEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmap2), "Delete", (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, composer3, 56, 252);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            });
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            boolean zChanged2 = composerStartRestartGroup.changed(function1);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue5 == companion4.getEmpty()) {
                objRememberedValue5 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRowKt$SymbolRow$1$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m303invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m303invoke() {
                        function1.invoke(PinScreenAction.Delete.INSTANCE);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceableGroup();
            DialPadButtonKt.m298DialPadButtoncf5BqRc(modifierWeight$default3, composableLambda, j3, (Function0) objRememberedValue5, composerStartRestartGroup, 432, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.SymbolRowKt.SymbolRow.2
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
                SymbolRowKt.SymbolRow(function1, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
