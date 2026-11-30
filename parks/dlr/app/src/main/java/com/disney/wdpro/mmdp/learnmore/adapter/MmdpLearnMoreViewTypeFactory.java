package com.disney.wdpro.mmdp.learnmore.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.common.adapter.BulletPointItemDA;
import com.disney.wdpro.mmdp.common.adapter.DisclaimerTextDA;
import com.disney.wdpro.mmdp.common.adapter.SpacerDA;
import com.disney.wdpro.mmdp.common.adapter.TitleDelegateAdapter;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.Size;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreScreenContent;
import com.disney.wdpro.mmdp.landing.adapter.FeatureListDA;
import com.disney.wdpro.mmdp.learnmore.di.MmdpLearnMoreModule;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/adapter/MmdpLearnMoreViewTypeFactory;", "", "", "featureListTextColor", "Lcom/disney/wdpro/mmdp/common/model/Size;", "spacerSize", "<init>", "(ILcom/disney/wdpro/mmdp/common/model/Size;)V", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "subtitle", "", "featureItems", "Lcom/disney/wdpro/commons/adapter/g;", "transformFeatureList", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;)Ljava/util/List;", "tipsTitle", "tipItems", "transformQuickTips", "Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreScreenContent;", "data", "getViewTypes", "(Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreScreenContent;)Ljava/util/List;", "I", "Lcom/disney/wdpro/mmdp/common/model/Size;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpLearnMoreViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpLearnMoreViewTypeFactory.kt\ncom/disney/wdpro/mmdp/learnmore/adapter/MmdpLearnMoreViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1563#2:60\n1634#2,3:61\n1563#2:64\n1634#2,3:65\n*S KotlinDebug\n*F\n+ 1 MmdpLearnMoreViewTypeFactory.kt\ncom/disney/wdpro/mmdp/learnmore/adapter/MmdpLearnMoreViewTypeFactory\n*L\n42#1:60\n42#1:61,3\n53#1:64\n53#1:65,3\n*E\n"})
public final class MmdpLearnMoreViewTypeFactory {
    private final int featureListTextColor;

    @NotNull
    private final Size spacerSize;

    @Inject
    public MmdpLearnMoreViewTypeFactory(@Named("TEMPORAL_FEATURE_LIST_TEXT_COLOR") int i, @Named(MmdpLearnMoreModule.LEARN_MORE_SPACER_SIZE) @NotNull Size size) {
        Intrinsics.checkNotNullParameter(size, "spacerSize");
        this.featureListTextColor = i;
        this.spacerSize = size;
    }

    private final List<g> transformFeatureList(MmdpAccessibilityText subtitle, List<MmdpAccessibilityText> featureItems) {
        ArrayList arrayList = new ArrayList();
        if (subtitle.getText().length() > 0) {
            arrayList.add(new TitleDelegateAdapter.Model(subtitle, false, 2, null));
        }
        List<MmdpAccessibilityText> list = featureItems;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MmdpAccessibilityText mmdpAccessibilityText : list) {
            arrayList2.add(new FeatureListDA.Model(mmdpAccessibilityText.getText(), mmdpAccessibilityText.getAccessibilityText(), this.featureListTextColor));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private final List<g> transformQuickTips(MmdpAccessibilityText tipsTitle, List<MmdpAccessibilityText> tipItems) {
        ArrayList arrayList = new ArrayList();
        if (tipsTitle.getText().length() > 0) {
            arrayList.add(new TitleDelegateAdapter.Model(tipsTitle, false, 2, null));
        }
        List<MmdpAccessibilityText> list = tipItems;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MmdpAccessibilityText mmdpAccessibilityText : list) {
            arrayList2.add(new BulletPointItemDA.Model(mmdpAccessibilityText.getText(), mmdpAccessibilityText.getAccessibilityText()));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @NotNull
    public final List<g> getViewTypes(@NotNull MmdpLearnMoreScreenContent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(transformFeatureList(data.getSubtitle(), data.getListItems()));
        arrayList.add(new SpacerDA.Model(this.spacerSize.getWidth(), this.spacerSize.getHeight()));
        arrayList.addAll(transformQuickTips(data.getTipsTitle(), data.getTipsListItems()));
        arrayList.add(new DisclaimerTextDA.Model(data.getDisclaimer(), 0, null, 6, null));
        return arrayList;
    }
}
