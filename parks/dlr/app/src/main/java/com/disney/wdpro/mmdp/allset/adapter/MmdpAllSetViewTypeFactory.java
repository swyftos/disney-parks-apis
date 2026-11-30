package com.disney.wdpro.mmdp.allset.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.adapter.BulletPointItemDA;
import com.disney.wdpro.mmdp.common.adapter.MmdpCtaDA;
import com.disney.wdpro.mmdp.common.adapter.TitleDelegateAdapter;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ui.ViewMargins;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.content.MmdpAllSetScreenContent;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/allset/adapter/MmdpAllSetViewTypeFactory;", "", "<init>", "()V", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAllSetScreenContent;", "screenContent", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA$Model;", "", "addPassesSelection", "doneSelection", "", "Lcom/disney/wdpro/commons/adapter/g;", "getViewTypes$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAllSetScreenContent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "getViewTypes", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpAllSetViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpAllSetViewTypeFactory.kt\ncom/disney/wdpro/mmdp/allset/adapter/MmdpAllSetViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1563#2:58\n1634#2,3:59\n*S KotlinDebug\n*F\n+ 1 MmdpAllSetViewTypeFactory.kt\ncom/disney/wdpro/mmdp/allset/adapter/MmdpAllSetViewTypeFactory\n*L\n25#1:58\n25#1:59,3\n*E\n"})
public final class MmdpAllSetViewTypeFactory {
    @Inject
    public MmdpAllSetViewTypeFactory() {
    }

    @NotNull
    public final List<g> getViewTypes$mmdp_lib_release(@NotNull MmdpAllSetScreenContent screenContent, @NotNull Function1<? super MmdpCtaDA.Model, Unit> addPassesSelection, @NotNull Function1<? super MmdpCtaDA.Model, Unit> doneSelection) {
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(addPassesSelection, "addPassesSelection");
        Intrinsics.checkNotNullParameter(doneSelection, "doneSelection");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TitleDelegateAdapter.Model(screenContent.getTipsHeader(), false, 2, null));
        List<MmdpAccessibilityText> tipsItemModelList = screenContent.getTipsItemModelList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(tipsItemModelList, 10));
        for (MmdpAccessibilityText mmdpAccessibilityText : tipsItemModelList) {
            arrayList2.add(new BulletPointItemDA.Model(mmdpAccessibilityText.getText(), mmdpAccessibilityText.getAccessibilityText()));
        }
        CollectionsKt.addAll(arrayList, arrayList2);
        String text = screenContent.getAddPassesAgainCta().getText();
        String accessibilityText = screenContent.getAddPassesAgainCta().getAccessibilityText();
        int i = R.dimen.margin_normal;
        arrayList.add(new MmdpCtaDA.Model(text, accessibilityText, false, new ViewMargins(i, R.dimen.margin_xxlarge, i, R.dimen.mmdp_margin_zero), addPassesSelection));
        String text2 = screenContent.getDoneCta().getText();
        String accessibilityText2 = screenContent.getDoneCta().getAccessibilityText();
        int i2 = R.dimen.margin_normal;
        arrayList.add(new MmdpCtaDA.Model(text2, accessibilityText2, true, new ViewMargins(i2, i2, i2, R.dimen.margin_large), doneSelection));
        return arrayList;
    }
}
