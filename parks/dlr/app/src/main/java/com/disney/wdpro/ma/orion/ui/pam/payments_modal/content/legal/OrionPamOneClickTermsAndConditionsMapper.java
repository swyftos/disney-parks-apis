package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.BannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.Cta;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.DetailContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.HalfStackRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.Item;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierBannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierCta;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierDetailContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierHalfStackRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierItem;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickTermsAndConditions;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\rH\u0002J\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\rH\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsRepositoryImpl$PamOneClickHalfStackRawData;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "pamFlowTypeRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "<init>", "(Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;)V", "map", "input", "mapPreArrivalRawLegalItemList", "", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions$LegalItem;", "rawPreArrivalLegalItemList", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Item;", "mapPremierLegalRawLegalItemList", "rawPremierLegalItemList", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierItem;", "mapLegalItem", "rawItem", "getPremierTermsAndConditions", "getPreArrivalTermsAndConditions", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamOneClickTermsAndConditionsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickTermsAndConditionsMapper.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1617#2,9:124\n1869#2:133\n1870#2:135\n1626#2:136\n1617#2,9:138\n1869#2:147\n1870#2:149\n1626#2:150\n1#3:134\n1#3:137\n1#3:148\n1#3:151\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickTermsAndConditionsMapper.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsMapper\n*L\n34#1:124,9\n34#1:133\n34#1:135\n34#1:136\n40#1:138,9\n40#1:147\n40#1:149\n40#1:150\n34#1:134\n40#1:148\n*E\n"})
public final class OrionPamOneClickTermsAndConditionsMapper implements ModelMapper<OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData, OrionPamOneClickTermsAndConditions> {
    public static final int $stable = 8;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @Inject
    public OrionPamOneClickTermsAndConditionsMapper(@NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull PamFlowTypeRepository pamFlowTypeRepository) {
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
    }

    private final OrionPamOneClickTermsAndConditions getPreArrivalTermsAndConditions(OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData input) {
        DetailContent termsConditionsForOntarioResidence;
        Cta cta;
        DetailContent termsConditionsForOntarioResidence2;
        Cta cta2;
        DetailContent termsConditions;
        DetailContent termsConditionsForOntarioResidence3;
        DetailContent termsConditions2;
        BannerTextWithAccessibility name;
        DetailContent termsConditions3;
        BannerTextWithAccessibility name2;
        DetailContent termsConditionsForOntarioResidence4;
        BannerTextWithAccessibility name3;
        DetailContent termsConditionsForOntarioResidence5;
        BannerTextWithAccessibility name4;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        HalfStackRawData preArrivalHalfStackRawData = input.getPreArrivalHalfStackRawData();
        String accessibility = null;
        String text = (preArrivalHalfStackRawData == null || (termsConditionsForOntarioResidence5 = preArrivalHalfStackRawData.getTermsConditionsForOntarioResidence()) == null || (name4 = termsConditionsForOntarioResidence5.getName()) == null) ? null : name4.getText();
        HalfStackRawData preArrivalHalfStackRawData2 = input.getPreArrivalHalfStackRawData();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text, (preArrivalHalfStackRawData2 == null || (termsConditionsForOntarioResidence4 = preArrivalHalfStackRawData2.getTermsConditionsForOntarioResidence()) == null || (name3 = termsConditionsForOntarioResidence4.getName()) == null) ? null : name3.getAccessibility());
        HalfStackRawData preArrivalHalfStackRawData3 = input.getPreArrivalHalfStackRawData();
        String text2 = (preArrivalHalfStackRawData3 == null || (termsConditions3 = preArrivalHalfStackRawData3.getTermsConditions()) == null || (name2 = termsConditions3.getName()) == null) ? null : name2.getText();
        HalfStackRawData preArrivalHalfStackRawData4 = input.getPreArrivalHalfStackRawData();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text2, (preArrivalHalfStackRawData4 == null || (termsConditions2 = preArrivalHalfStackRawData4.getTermsConditions()) == null || (name = termsConditions2.getName()) == null) ? null : name.getAccessibility());
        HalfStackRawData preArrivalHalfStackRawData5 = input.getPreArrivalHalfStackRawData();
        List<OrionPamOneClickTermsAndConditions.LegalItem> listMapPreArrivalRawLegalItemList = mapPreArrivalRawLegalItemList((preArrivalHalfStackRawData5 == null || (termsConditionsForOntarioResidence3 = preArrivalHalfStackRawData5.getTermsConditionsForOntarioResidence()) == null) ? null : termsConditionsForOntarioResidence3.getItems());
        HalfStackRawData preArrivalHalfStackRawData6 = input.getPreArrivalHalfStackRawData();
        List<OrionPamOneClickTermsAndConditions.LegalItem> listMapPreArrivalRawLegalItemList2 = mapPreArrivalRawLegalItemList((preArrivalHalfStackRawData6 == null || (termsConditions = preArrivalHalfStackRawData6.getTermsConditions()) == null) ? null : termsConditions.getItems());
        HalfStackRawData preArrivalHalfStackRawData7 = input.getPreArrivalHalfStackRawData();
        String title = (preArrivalHalfStackRawData7 == null || (termsConditionsForOntarioResidence2 = preArrivalHalfStackRawData7.getTermsConditionsForOntarioResidence()) == null || (cta2 = termsConditionsForOntarioResidence2.getCta()) == null) ? null : cta2.getTitle();
        HalfStackRawData preArrivalHalfStackRawData8 = input.getPreArrivalHalfStackRawData();
        if (preArrivalHalfStackRawData8 != null && (termsConditionsForOntarioResidence = preArrivalHalfStackRawData8.getTermsConditionsForOntarioResidence()) != null && (cta = termsConditionsForOntarioResidence.getCta()) != null) {
            accessibility = cta.getAccessibility();
        }
        return new OrionPamOneClickTermsAndConditions(accessibilityText, accessibilityText2, listMapPreArrivalRawLegalItemList, listMapPreArrivalRawLegalItemList2, companion.toAccessibilityText(title, accessibility));
    }

    private final OrionPamOneClickTermsAndConditions getPremierTermsAndConditions(OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData input) {
        PremierDetailContent termsConditionsForOntarioResidence;
        PremierCta premierCta;
        PremierDetailContent termsConditionsForOntarioResidence2;
        PremierCta premierCta2;
        PremierDetailContent termsConditions;
        PremierDetailContent termsConditionsForOntarioResidence3;
        PremierDetailContent termsConditions2;
        PremierBannerTextWithAccessibility name;
        PremierDetailContent termsConditions3;
        PremierBannerTextWithAccessibility name2;
        PremierDetailContent termsConditionsForOntarioResidence4;
        PremierBannerTextWithAccessibility name3;
        PremierDetailContent termsConditionsForOntarioResidence5;
        PremierBannerTextWithAccessibility name4;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        PremierHalfStackRawData premierHalfStackRawData = input.getPremierHalfStackRawData();
        String accessibility = null;
        String text = (premierHalfStackRawData == null || (termsConditionsForOntarioResidence5 = premierHalfStackRawData.getTermsConditionsForOntarioResidence()) == null || (name4 = termsConditionsForOntarioResidence5.getName()) == null) ? null : name4.getText();
        PremierHalfStackRawData premierHalfStackRawData2 = input.getPremierHalfStackRawData();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text, (premierHalfStackRawData2 == null || (termsConditionsForOntarioResidence4 = premierHalfStackRawData2.getTermsConditionsForOntarioResidence()) == null || (name3 = termsConditionsForOntarioResidence4.getName()) == null) ? null : name3.getAccessibility());
        PremierHalfStackRawData premierHalfStackRawData3 = input.getPremierHalfStackRawData();
        String text2 = (premierHalfStackRawData3 == null || (termsConditions3 = premierHalfStackRawData3.getTermsConditions()) == null || (name2 = termsConditions3.getName()) == null) ? null : name2.getText();
        PremierHalfStackRawData premierHalfStackRawData4 = input.getPremierHalfStackRawData();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text2, (premierHalfStackRawData4 == null || (termsConditions2 = premierHalfStackRawData4.getTermsConditions()) == null || (name = termsConditions2.getName()) == null) ? null : name.getAccessibility());
        PremierHalfStackRawData premierHalfStackRawData5 = input.getPremierHalfStackRawData();
        List<OrionPamOneClickTermsAndConditions.LegalItem> listMapPremierLegalRawLegalItemList = mapPremierLegalRawLegalItemList((premierHalfStackRawData5 == null || (termsConditionsForOntarioResidence3 = premierHalfStackRawData5.getTermsConditionsForOntarioResidence()) == null) ? null : termsConditionsForOntarioResidence3.getItems());
        PremierHalfStackRawData premierHalfStackRawData6 = input.getPremierHalfStackRawData();
        List<OrionPamOneClickTermsAndConditions.LegalItem> listMapPremierLegalRawLegalItemList2 = mapPremierLegalRawLegalItemList((premierHalfStackRawData6 == null || (termsConditions = premierHalfStackRawData6.getTermsConditions()) == null) ? null : termsConditions.getItems());
        PremierHalfStackRawData premierHalfStackRawData7 = input.getPremierHalfStackRawData();
        String title = (premierHalfStackRawData7 == null || (termsConditionsForOntarioResidence2 = premierHalfStackRawData7.getTermsConditionsForOntarioResidence()) == null || (premierCta2 = termsConditionsForOntarioResidence2.getPremierCta()) == null) ? null : premierCta2.getTitle();
        PremierHalfStackRawData premierHalfStackRawData8 = input.getPremierHalfStackRawData();
        if (premierHalfStackRawData8 != null && (termsConditionsForOntarioResidence = premierHalfStackRawData8.getTermsConditionsForOntarioResidence()) != null && (premierCta = termsConditionsForOntarioResidence.getPremierCta()) != null) {
            accessibility = premierCta.getAccessibility();
        }
        return new OrionPamOneClickTermsAndConditions(accessibilityText, accessibilityText2, listMapPremierLegalRawLegalItemList, listMapPremierLegalRawLegalItemList2, companion.toAccessibilityText(title, accessibility));
    }

    private final OrionPamOneClickTermsAndConditions.LegalItem mapLegalItem(Item rawItem) {
        TextWithAccessibility textWithAccessibility;
        BannerTextWithAccessibility subtitle;
        BannerTextWithAccessibility title;
        TextWithAccessibility accessibilityText = (rawItem == null || (title = rawItem.getTitle()) == null) ? null : TextWithAccessibility.Companion.toAccessibilityText(title.getText(), title.getAccessibility());
        if (rawItem == null || (subtitle = rawItem.getSubtitle()) == null || (textWithAccessibility = TextWithAccessibility.Companion.toAccessibilityText(subtitle.getText(), subtitle.getAccessibility())) == null) {
            textWithAccessibility = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
        }
        return new OrionPamOneClickTermsAndConditions.LegalItem(accessibilityText, textWithAccessibility);
    }

    private final List<OrionPamOneClickTermsAndConditions.LegalItem> mapPreArrivalRawLegalItemList(List<Item> rawPreArrivalLegalItemList) {
        ArrayList arrayList;
        if (rawPreArrivalLegalItemList != null) {
            arrayList = new ArrayList();
            Iterator<T> it = rawPreArrivalLegalItemList.iterator();
            while (it.hasNext()) {
                OrionPamOneClickTermsAndConditions.LegalItem legalItemMapLegalItem = mapLegalItem((Item) it.next());
                if (legalItemMapLegalItem != null) {
                    arrayList.add(legalItemMapLegalItem);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || !(!arrayList.isEmpty())) {
            return null;
        }
        return arrayList;
    }

    private final List<OrionPamOneClickTermsAndConditions.LegalItem> mapPremierLegalRawLegalItemList(List<PremierItem> rawPremierLegalItemList) {
        ArrayList arrayList;
        if (rawPremierLegalItemList != null) {
            arrayList = new ArrayList();
            Iterator<T> it = rawPremierLegalItemList.iterator();
            while (it.hasNext()) {
                OrionPamOneClickTermsAndConditions.LegalItem legalItemMapLegalItem = mapLegalItem((PremierItem) it.next());
                if (legalItemMapLegalItem != null) {
                    arrayList.add(legalItemMapLegalItem);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || !(!arrayList.isEmpty())) {
            return null;
        }
        return arrayList;
    }

    @Nullable
    public OrionPamOneClickTermsAndConditions map(@NotNull OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.parkAppConfiguration.isWDW()) {
            return this.pamFlowTypeRepository.getFlowType().isPremierFlow() ? getPremierTermsAndConditions(input) : getPreArrivalTermsAndConditions(input);
        }
        return getPremierTermsAndConditions(input);
    }

    private final OrionPamOneClickTermsAndConditions.LegalItem mapLegalItem(PremierItem rawItem) {
        TextWithAccessibility textWithAccessibility;
        PremierBannerTextWithAccessibility subtitle;
        PremierBannerTextWithAccessibility title;
        TextWithAccessibility accessibilityText = (rawItem == null || (title = rawItem.getTitle()) == null) ? null : TextWithAccessibility.Companion.toAccessibilityText(title.getText(), title.getAccessibility());
        if (rawItem == null || (subtitle = rawItem.getSubtitle()) == null || (textWithAccessibility = TextWithAccessibility.Companion.toAccessibilityText(subtitle.getText(), subtitle.getAccessibility())) == null) {
            textWithAccessibility = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
        }
        return new OrionPamOneClickTermsAndConditions.LegalItem(accessibilityText, textWithAccessibility);
    }
}
