package com.disney.wdpro.mmdp.landing.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.adapter.DisclaimerTextDA;
import com.disney.wdpro.mmdp.common.adapter.MmdpCtaDA;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ui.ViewMargins;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingScreenContent;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/adapter/MmdpLandingViewTypeFactory;", "", "", "featureListTextColor", "<init>", "(I)V", "", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "featureItems", "Lcom/disney/wdpro/commons/adapter/g;", "getFeatureListViewTypes", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent;", "data", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$Model;", "", "ctaListener", "getViewTypes$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "getViewTypes", "I", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpLandingViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpLandingViewTypeFactory.kt\ncom/disney/wdpro/mmdp/landing/adapter/MmdpLandingViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1563#2:62\n1634#2,3:63\n*S KotlinDebug\n*F\n+ 1 MmdpLandingViewTypeFactory.kt\ncom/disney/wdpro/mmdp/landing/adapter/MmdpLandingViewTypeFactory\n*L\n55#1:62\n55#1:63,3\n*E\n"})
public final class MmdpLandingViewTypeFactory {
    private final int featureListTextColor;

    @Inject
    public MmdpLandingViewTypeFactory(@Named("TEMPORAL_FEATURE_LIST_TEXT_COLOR") int i) {
        this.featureListTextColor = i;
    }

    private final List<g> getFeatureListViewTypes(List<MmdpAccessibilityText> featureItems) {
        ArrayList arrayList = new ArrayList();
        List<MmdpAccessibilityText> list = featureItems;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MmdpAccessibilityText mmdpAccessibilityText : list) {
            arrayList2.add(new FeatureListDA.Model(mmdpAccessibilityText.getText(), mmdpAccessibilityText.getAccessibilityText(), this.featureListTextColor));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @NotNull
    public final List<g> getViewTypes$mmdp_lib_release(@NotNull MmdpLandingScreenContent data, @NotNull Function1<? super MmdpCtaDA.Model, Unit> ctaListener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(ctaListener, "ctaListener");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getFeatureListViewTypes(data.getListItems()));
        MmdpAccessibilityText disclaimer = data.getDisclaimer();
        int i = R.color.white;
        int i2 = R.dimen.margin_normal;
        arrayList.add(new DisclaimerTextDA.Model(disclaimer, i, new ViewMargins(i2, R.dimen.margin_large, i2, R.dimen.mmdp_margin_zero)));
        String text = data.getCtaButton().getText();
        String accessibilityText = data.getCtaButton().getAccessibilityText();
        int i3 = R.dimen.margin_normal;
        arrayList.add(new MmdpCtaDA.Model(text, accessibilityText, false, new ViewMargins(i3, R.dimen.margin_small, i3, R.dimen.margin_large), ctaListener));
        return arrayList;
    }
}
