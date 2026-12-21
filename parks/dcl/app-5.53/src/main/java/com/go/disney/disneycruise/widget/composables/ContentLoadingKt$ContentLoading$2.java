package com.go.disney.disneycruise.widget.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContentLoading.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nContentLoading.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentLoading.kt\ncom/go/disney/disneycruise/widget/composables/ContentLoadingKt$ContentLoading$2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,166:1\n87#2:167\n83#2,10:168\n94#2:260\n79#3,6:178\n86#3,3:193\n89#3,2:202\n79#3,6:214\n86#3,3:229\n89#3,2:238\n93#3:255\n93#3:259\n347#4,9:184\n356#4:204\n347#4,9:220\n356#4:240\n357#4,2:253\n357#4,2:257\n4206#5,6:196\n4206#5,6:232\n70#6:205\n68#6,8:206\n77#6:256\n1247#7,6:241\n1247#7,6:247\n*S KotlinDebug\n*F\n+ 1 ContentLoading.kt\ncom/go/disney/disneycruise/widget/composables/ContentLoadingKt$ContentLoading$2\n*L\n63#1:167\n63#1:168,10\n63#1:260\n63#1:178,6\n63#1:193,3\n63#1:202,2\n64#1:214,6\n64#1:229,3\n64#1:238,2\n64#1:255\n63#1:259\n63#1:184,9\n63#1:204\n64#1:220,9\n64#1:240\n64#1:253,2\n63#1:257,2\n63#1:196,6\n64#1:232,6\n64#1:205\n64#1:206,8\n64#1:256\n82#1:241,6\n83#1:247,6\n*E\n"})
final class ContentLoadingKt$ContentLoading$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ long $headerBackgroundColor;
    final /* synthetic */ String $headerTitle;
    final /* synthetic */ long $headerTitleColor;
    final /* synthetic */ Function0<Unit> $onNavigatorClick;
    final /* synthetic */ boolean $showHeader;
    final /* synthetic */ TextStyle $titleAppearance;
    final /* synthetic */ long $upNavigatorButtonColor;

    ContentLoadingKt$ContentLoading$2(boolean z, long j, String str, long j2, TextStyle textStyle, Function0<Unit> function0, long j3) {
        this.$showHeader = z;
        this.$headerBackgroundColor = j;
        this.$headerTitle = str;
        this.$headerTitleColor = j2;
        this.$titleAppearance = textStyle;
        this.$onNavigatorClick = function0;
        this.$upNavigatorButtonColor = j3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1408185468, i, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:61)");
        }
        if (this.$showHeader) {
            long j = this.$headerBackgroundColor;
            String str = this.$headerTitle;
            long j2 = this.$headerTitleColor;
            TextStyle textStyle = this.$titleAppearance;
            final Function0<Unit> function0 = this.$onNavigatorClick;
            long j3 = this.$upNavigatorButtonColor;
            Modifier.Companion companion = Modifier.Companion;
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composer);
            Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, companion3.getSetModifier());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null);
            Dimens dimens = Dimens.INSTANCE;
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(modifierFillMaxWidth$default, dimens.m1822getHEADER_HEIGHTD9Ej5fM()), j, (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getCenter(), false);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifier);
            Function0 constructor2 = companion3.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composer);
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier2, companion3.getSetModifier());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            TextKt.Text--4IGK_g(str, SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, textStyle, composer, 48, 0, 65016);
            Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(boxScopeInstance.align(companion, companion2.getCenterStart()), dimens.m1823getHEADER_ICON_PADDING_HORIZONTALD9Ej5fM(), 0.0f, 2, (Object) null);
            composer.startReplaceGroup(-1456970780);
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ContentLoadingKt$ContentLoading$2.invoke$lambda$5$lambda$4$lambda$1$lambda$0(function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifier3 = ClickableKt.clickable-XHw0xAI$default(modifier2, false, (String) null, (Role) null, (Function0) objRememberedValue, 7, (Object) null);
            composer.startReplaceGroup(-1456969136);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$2$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return ContentLoadingKt$ContentLoading$2.invoke$lambda$5$lambda$4$lambda$3$lambda$2((SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            HeaderKt.m1832HtmlText0UQ_gYA(SemanticsModifierKt.semantics$default(modifier3, false, (Function1) objRememberedValue2, 1, (Object) null), "&#58174;", j3, 0, null, composer, 48, 24);
            composer.endNode();
            DividerKt.HorizontalDivider-9IZ8Weo(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), dimens.m1821getDIVIDER_THICKNESSD9Ej5fM(), ColorResources_androidKt.colorResource(R$color.snowball_grey_chrome, composer, 0), composer, 54, 0);
            composer.endNode();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Intrinsics.checkNotNullParameter(semanticsPropertyReceiver, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, AnalyticsConstants.DOWNLOAD_UPDATE_CLOSE_MAGIC_BANDS_ACTION);
        return Unit.INSTANCE;
    }
}
