package com.disney.wdpro.popup.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.CardKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.text.HtmlCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.popup.R$dimen;
import com.disney.wdpro.popup.model.FourTemplateBean;
import com.disney.wdpro.popup.track.Track$ClickProperties;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.disney.wdpro.support.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class TextBannerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void HtmlText(final String str, final TextStyle textStyle, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1114593337);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && composerStartRestartGroup.changed(textStyle)) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                textStyle = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                i3 &= -113;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1114593337, i3, -1, "com.disney.wdpro.popup.ui.HtmlText (TextBanner.kt:260)");
            }
            final float density = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).getDensity();
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(textStyle) | composerStartRestartGroup.changed(density);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextBannerKt.HtmlText$lambda$7$lambda$6(textStyle, density, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(str);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextBannerKt.HtmlText$lambda$9$lambda$8(str, (TextView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            AndroidView_androidKt.AndroidView(function1, null, (Function1) objRememberedValue2, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextBannerKt.HtmlText$lambda$10(str, textStyle, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlText$lambda$10(String str, TextStyle textStyle, int i, int i2, Composer composer, int i3) {
        HtmlText(str, textStyle, composer, i | 1, i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView HtmlText$lambda$7$lambda$6(TextStyle textStyle, float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        textView.setTextColor(ColorKt.m529toArgb8_81llA(textStyle.m1149getColor0d7_KjU()));
        textView.setMinLines(2);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setLinksClickable(true);
        textView.setLinkTextColor(context.getColor(R.color.shdr_mulan_activate_blue));
        textView.setTextSize(TextUnit.m1453getValueimpl(textStyle.m1150getFontSizeXSAIIZE()));
        textView.setTypeface(ResourcesCompat.getFont(context, R.font.shdr_mulan_normal));
        textView.setLetterSpacing(0.05f);
        textView.setLineHeight((int) (TextUnit.m1453getValueimpl(textStyle.m1154getLineHeightXSAIIZE()) * f));
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlText$lambda$9$lambda$8(String str, TextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(HtmlCompat.fromHtml(str, 63));
        return Unit.INSTANCE;
    }

    public static final void showTextBanner(final Activity activity, final FourTemplateBean data, final AnalyticsHelper analyticsHelper, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1462658721);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(activity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(data) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(analyticsHelper) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1462658721, i2, -1, "com.disney.wdpro.popup.ui.showTextBanner (TextBanner.kt:62)");
            }
            showTextBanner$trackEvent(analyticsHelper, data.getViewEvent(), data.getViewProperties());
            composerStartRestartGroup.startReplaceableGroup(-1746271574);
            boolean zChanged = composerStartRestartGroup.changed(analyticsHelper) | composerStartRestartGroup.changed(data) | composerStartRestartGroup.changed(activity);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function4() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return TextBannerKt.showTextBanner$lambda$2$lambda$1(data, analyticsHelper, activity, (String) obj, (Map) obj2, (Boolean) obj3, ((Integer) obj4).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function4 function4 = (Function4) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            int maskLayerAlpha = ((int) (data.getMaskLayerAlpha() * 255)) & 255;
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM40backgroundbw27NRU$default = BackgroundKt.m40backgroundbw27NRU$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), ColorKt.Color(0, 0, 0, maskLayerAlpha), null, 2, null);
            Alignment center = Alignment.Companion.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            Function3 function3MaterializerOf = LayoutKt.materializerOf(modifierM40backgroundbw27NRU$default);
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
            Composer composerM295constructorimpl = Updater.m295constructorimpl(composerStartRestartGroup);
            Updater.m296setimpl(composerM295constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m296setimpl(composerM295constructorimpl, density, companion2.getSetDensity());
            Updater.m296setimpl(composerM295constructorimpl, layoutDirection, companion2.getSetLayoutDirection());
            Updater.m296setimpl(composerM295constructorimpl, viewConfiguration, companion2.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.m288boximpl(SkippableUpdater.m289constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-2137368960);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            CardKt.m228CardFjzlyU(SizeKt.m152heightInVpY3zN4(SizeKt.m155width3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_width, composerStartRestartGroup, 0)), Dp.m1392constructorimpl(0), Dp.m1392constructorimpl(Dp.m1392constructorimpl(((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).screenHeightDp) * 0.8f)), RoundedCornerShapeKt.m201RoundedCornerShape0680j_4(PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_textcard_radius, composerStartRestartGroup, 0)), Color.Companion.m522getWhite0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 246643286, true, new TextBannerKt$showTextBanner$1$1(data, function4)), composerStartRestartGroup, 1573248, 56);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.disney.wdpro.popup.ui.TextBannerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextBannerKt.showTextBanner$lambda$4(activity, data, analyticsHelper, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTextBanner$lambda$2$lambda$1(FourTemplateBean fourTemplateBean, AnalyticsHelper analyticsHelper, Activity activity, String str, Map map, Boolean bool, int i) {
        showTextBanner$trackEvent(analyticsHelper, "plan_popup_click", Track$ClickProperties.INSTANCE.build(fourTemplateBean, i));
        if (str != null) {
            Intent intent = new Intent(activity, (Class<?>) DeepLinkDispatcherActivity.class);
            intent.setData(Uri.parse(str));
            activity.startActivity(intent);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                activity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTextBanner$lambda$4(Activity activity, FourTemplateBean fourTemplateBean, AnalyticsHelper analyticsHelper, int i, Composer composer, int i2) {
        showTextBanner(activity, fourTemplateBean, analyticsHelper, composer, i | 1);
        return Unit.INSTANCE;
    }

    private static final void showTextBanner$trackEvent(AnalyticsHelper analyticsHelper, String str, Map map) {
        if (TextUtils.isEmpty(str) || map == null || map.isEmpty() || analyticsHelper == null) {
            return;
        }
        analyticsHelper.trackEvent(str, map);
    }
}
