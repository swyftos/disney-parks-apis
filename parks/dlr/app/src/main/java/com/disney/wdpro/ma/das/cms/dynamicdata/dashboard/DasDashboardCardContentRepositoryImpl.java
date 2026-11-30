package com.disney.wdpro.ma.das.cms.dynamicdata.dashboard;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainCommon;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainExperienceType;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsFinder;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB%\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepositoryImpl;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepository;", "dasMainDynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "detailMainDynamicData", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getCardContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContent;", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasDashboardCardContentRepositoryImpl implements DasDashboardCardContentRepository {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String DAS_EXPERIENCE_TYPE = "das";

    @NotNull
    private final MagicAccessDynamicData<DasCMSDocument> dasMainDynamicData;

    @NotNull
    private final MagicAccessDynamicData<DasDetailMainDocument> detailMainDynamicData;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepositoryImpl$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "DAS_EXPERIENCE_TYPE", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public DasDashboardCardContentRepositoryImpl(@NotNull MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<DasDetailMainDocument> magicAccessDynamicData2) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dasMainDynamicData");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "detailMainDynamicData");
        this.dasMainDynamicData = magicAccessDynamicData;
        this.detailMainDynamicData = magicAccessDynamicData2;
    }

    @Override // com.disney.wdpro.ma.das.cms.dynamicdata.dashboard.DasDashboardCardContentRepository
    @NotNull
    public DasDashboardCardContent getCardContent() {
        String str;
        String str2;
        CommonContent common;
        DasDetailMainCommon common2;
        DasDetailMainCommon common3;
        Map<String, DasDetailMainExperienceType> experienceTypes;
        DasDetailMainExperienceType dasDetailMainExperienceType;
        FdsFinder finder;
        FdsFinder.Details details;
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.dasMainDynamicData.getDocument();
        DasDetailMainDocument dasDetailMainDocument = (DasDetailMainDocument) this.detailMainDynamicData.getDocument();
        String requiredGuestTitle = null;
        String icon = (dasCMSDocument == null || (finder = dasCMSDocument.getFinder()) == null || (details = finder.getDetails()) == null) ? null : details.getIcon();
        if (icon == null) {
            icon = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        String experienceTypeTitle = (dasDetailMainDocument == null || (experienceTypes = dasDetailMainDocument.getExperienceTypes()) == null || (dasDetailMainExperienceType = experienceTypes.get("das")) == null) ? null : dasDetailMainExperienceType.getExperienceTypeTitle();
        if (experienceTypeTitle == null) {
            experienceTypeTitle = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        String offerTimeLabel = (dasDetailMainDocument == null || (common3 = dasDetailMainDocument.getCommon()) == null) ? null : common3.getOfferTimeLabel();
        if (offerTimeLabel == null) {
            offerTimeLabel = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        String offerTimeShowTimeLabel = (dasDetailMainDocument == null || (common2 = dasDetailMainDocument.getCommon()) == null) ? null : common2.getOfferTimeShowTimeLabel();
        if (offerTimeShowTimeLabel == null) {
            offerTimeShowTimeLabel = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        if (dasCMSDocument != null && (common = dasCMSDocument.getCommon()) != null) {
            requiredGuestTitle = common.getRequiredGuestTitle();
        }
        if (requiredGuestTitle == null) {
            String str3 = offerTimeLabel;
            str2 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            str = str3;
        } else {
            str = offerTimeLabel;
            str2 = requiredGuestTitle;
        }
        return new DasDashboardCardContent(icon, experienceTypeTitle, str, offerTimeShowTimeLabel, str2);
    }
}
