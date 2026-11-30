package com.disney.wdpro.popup.ui;

import android.text.TextUtils;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import coil.ImageLoader;
import coil.compose.AsyncImageKt;
import coil.compose.AsyncImagePainter;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.popup.R$dimen;
import com.disney.wdpro.popup.model.FirstTemplateBean;
import com.disney.wdpro.popup.model.ItemBean;
import com.disney.wdpro.popup.track.Track$ViewProperties;
import com.google.accompanist.pager.Pager;
import com.google.accompanist.pager.PagerScope;
import com.google.accompanist.pager.PagerState;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class MarqueeBannerKt$showMarqueeBanner$1$2 implements Function4 {
    final /* synthetic */ AnalyticsHelper $analyticsHelper;
    final /* synthetic */ FirstTemplateBean $data;
    final /* synthetic */ MutableState $imageLoaded$delegate;
    final /* synthetic */ ImageLoader $imageLoader;
    final /* synthetic */ List<ItemBean> $list;
    final /* synthetic */ Function2 $onItemClick;
    final /* synthetic */ PagerState $pagerState;

    MarqueeBannerKt$showMarqueeBanner$1$2(List list, PagerState pagerState, FirstTemplateBean firstTemplateBean, AnalyticsHelper analyticsHelper, Function2 function2, ImageLoader imageLoader, MutableState mutableState) {
        this.$list = list;
        this.$pagerState = pagerState;
        this.$data = firstTemplateBean;
        this.$analyticsHelper = analyticsHelper;
        this.$onItemClick = function2;
        this.$imageLoader = imageLoader;
        this.$imageLoaded$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function2 function2, FirstTemplateBean firstTemplateBean, int i) {
        function2.invoke(firstTemplateBean, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState mutableState, AsyncImagePainter.State.Success it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MarqueeBannerKt.showMarqueeBanner$lambda$3(mutableState, true);
        return Unit.INSTANCE;
    }

    private static final void invoke$trackEvent(AnalyticsHelper analyticsHelper, String str, Map map) {
        if (TextUtils.isEmpty(str) || map == null || map.isEmpty() || analyticsHelper == null) {
            return;
        }
        analyticsHelper.trackEvent(str, map);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(PagerScope HorizontalPager, final int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(HorizontalPager) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(i) ? 32 : 16;
        }
        if ((i3 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-624038651, i3, -1, "com.disney.wdpro.popup.ui.showMarqueeBanner.<anonymous>.<anonymous> (MarqueeBanner.kt:99)");
        }
        List<ItemBean> list = this.$list;
        ItemBean itemBean = list != null ? list.get(i) : null;
        float fAbs = Math.abs(Pager.calculateCurrentOffsetForPage(HorizontalPager, i));
        if (i == HorizontalPager.getCurrentPage() && !this.$pagerState.isScrollInProgress() && this.$pagerState.getPageCount() != 0) {
            invoke$trackEvent(this.$analyticsHelper, this.$data.getViewEvent(), Track$ViewProperties.INSTANCE.build(this.$data, i));
        }
        if (itemBean != null) {
            final FirstTemplateBean firstTemplateBean = this.$data;
            final Function2 function2 = this.$onItemClick;
            ImageLoader imageLoader = this.$imageLoader;
            final MutableState mutableState = this.$imageLoaded$delegate;
            String image = itemBean.getImage();
            String imageAcc = itemBean.getImageAcc();
            ContentScale fillHeight = firstTemplateBean.getImageRatio() > 1.626506f ? ContentScale.Companion.getFillHeight() : ContentScale.Companion.getFillWidth();
            float f = 1 - (fAbs / 10);
            Modifier modifierM152heightInVpY3zN4 = SizeKt.m152heightInVpY3zN4(GraphicsLayerModifierKt.m540graphicsLayerpANQ8Wg$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 65532, null), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_marquee_min_height, composer, 0), PrimitiveResources_androidKt.dimensionResource(R$dimen.popup_marquee_max_height, composer, 0));
            composer.startReplaceableGroup(-1746271574);
            boolean zChanged = composer.changed(function2) | composer.changed(firstTemplateBean) | composer.changed(i);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.disney.wdpro.popup.ui.MarqueeBannerKt$showMarqueeBanner$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return MarqueeBannerKt$showMarqueeBanner$1$2.invoke$lambda$4$lambda$1$lambda$0(function2, firstTemplateBean, i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            Modifier modifierM54clickableXHw0xAI$default = ClickableKt.m54clickableXHw0xAI$default(modifierM152heightInVpY3zN4, false, null, null, (Function0) objRememberedValue, 7, null);
            composer.startReplaceableGroup(5004770);
            boolean zChanged2 = composer.changed(mutableState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.disney.wdpro.popup.ui.MarqueeBannerKt$showMarqueeBanner$1$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarqueeBannerKt$showMarqueeBanner$1$2.invoke$lambda$4$lambda$3$lambda$2(mutableState, (AsyncImagePainter.State.Success) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceableGroup();
            AsyncImageKt.m1677AsyncImageQ4Kwu38(image, imageAcc, imageLoader, modifierM54clickableXHw0xAI$default, null, null, null, null, (Function1) objRememberedValue2, null, null, fillHeight, 0.0f, null, 0, composer, 100663296, 0, 30448);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
