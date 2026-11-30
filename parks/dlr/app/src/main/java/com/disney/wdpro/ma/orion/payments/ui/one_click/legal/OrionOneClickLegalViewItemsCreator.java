package com.disney.wdpro.ma.orion.payments.ui.one_click.legal;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditions;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\fH\u0086\u0002J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewItemsCreator;", MAAnalyticsSList.EMPTY, "containerConfigFactory", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;)V", "invoke", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "legalTermsType", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType;", "legalItems", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions$LegalItem;", "mapLegalItems", MAAnalyticsSList.EMPTY, "legalItem", "itemList", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOneClickLegalViewItemsCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickLegalViewItemsCreator.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewItemsCreator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1869#2,2:77\n1869#2,2:79\n*S KotlinDebug\n*F\n+ 1 OrionOneClickLegalViewItemsCreator.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewItemsCreator\n*L\n30#1:77,2\n47#1:79,2\n*E\n"})
public final class OrionOneClickLegalViewItemsCreator {

    @NotNull
    private final MAContainerConfigFactory containerConfigFactory;

    @Inject
    public OrionOneClickLegalViewItemsCreator(@NotNull MAContainerConfigFactory mAContainerConfigFactory) {
        Intrinsics.checkNotNullParameter(mAContainerConfigFactory, "containerConfigFactory");
        this.containerConfigFactory = mAContainerConfigFactory;
    }

    private final void mapLegalItems(OrionOneClickTermsAndConditions.LegalItem legalItem, List<MADiffUtilAdapterItem> itemList) {
        if (legalItem.getHeading() != null && legalItem.getHeading().getText().length() > 0) {
            itemList.add(new MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType(MAContainerConfigFactory.create$default(this.containerConfigFactory, legalItem.getHeading(), (MAPadding) null, 0, false, (Drawable) null, 30, (Object) null), new MATextStyleConfig(legalItem.getHeading(), Integer.valueOf(R.style.OrionPaymentsHeader), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), false, false, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 124, (DefaultConstructorMarker) null));
        }
        if (legalItem.getParagraph() == null || legalItem.getParagraph().getText().length() <= 0) {
            return;
        }
        itemList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(legalItem.getParagraph().getText(), (Float) null, R.style.OrionPaymentsLegalItems, 0, (ViewMargins) null, (MADisplayMessageDelegateAdapter.MessageType) null, legalItem.getParagraph().getAccessibilityText(), (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionInDp(7.0f), (MAAccessibleViewType) null, 1466, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<MADiffUtilAdapterItem> invoke(@NotNull OrionOneClickLegalViewModel.LegalTermsType legalTermsType, @NotNull Map<String, ? extends List<OrionOneClickTermsAndConditions.LegalItem>> legalItems) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(legalTermsType, "legalTermsType");
        Intrinsics.checkNotNullParameter(legalItems, "legalItems");
        ArrayList arrayList = new ArrayList();
        if (!(legalTermsType instanceof OrionOneClickLegalViewModel.LegalTermsType.OntarioType)) {
            if (!(legalTermsType instanceof OrionOneClickLegalViewModel.LegalTermsType.OtherLocationsType)) {
                throw new NoWhenBranchMatchedException();
            }
            List<OrionOneClickTermsAndConditions.LegalItem> list = legalItems.get(((OrionOneClickLegalViewModel.LegalTermsType.OtherLocationsType) legalTermsType).getId());
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    mapLegalItems((OrionOneClickTermsAndConditions.LegalItem) it.next(), arrayList);
                }
            }
            return arrayList;
        }
        OrionOneClickLegalViewModel.LegalTermsType.OntarioType ontarioType = (OrionOneClickLegalViewModel.LegalTermsType.OntarioType) legalTermsType;
        List<OrionOneClickTermsAndConditions.LegalItem> list2 = legalItems.get(ontarioType.getId());
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                mapLegalItems((OrionOneClickTermsAndConditions.LegalItem) it2.next(), arrayList);
            }
        }
        TextWithAccessibility text = ontarioType.getAgreementCta().getText();
        int i = R.dimen.orion_one_click_agreement_cta_height;
        Function0<Unit> onTappedAction = ontarioType.getAgreementCta().getOnTappedAction();
        int i2 = R.dimen.margin_normal;
        int i3 = R.dimen.ma_0dp;
        arrayList.add(new MAHyperionButtonDelegateAdapter.Model(text, i, onTappedAction, (HyperionButton.b) null, new ViewMargins(i2, i3, i2, i3), false, 40, (DefaultConstructorMarker) null));
        return arrayList;
    }
}
