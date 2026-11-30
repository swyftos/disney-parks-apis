package com.disney.wdpro.itinerary_cache.couchbase;

import android.content.Intent;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface MyPlansRepository {
    void addDocumentChangeListener(CBMyPlansDAO.DScribeConfigListener dScribeConfigListener);

    CardConfig getAttractionCardConfig();

    MyPlansDTO.ServicesDTO.CacheExpirationTimes getCacheExpirationTimes();

    List<CardConfig> getCardConfigurations();

    String getCompleteChannelName();

    /* JADX INFO: renamed from: getDASCardConfig */
    CardConfig getDasCardConfig();

    CardConfig getDineCardConfig();

    /* JADX INFO: renamed from: getEADetailsConfig */
    ExpeditedAccessDetails getExpeditedAccessDetails();

    /* JADX INFO: renamed from: getEECCardConfig */
    CardConfig getEecCardConfig();

    /* JADX INFO: renamed from: getFDSCardConfig */
    CardConfig getFdsCardConfig();

    CardConfig getFastPassNonStdCardConfig();

    CardConfig getFastPassStdCardConfig();

    CardConfig getGenieFlexCardConfig();

    CardConfig getGenieStdCardConfig();

    List<MyPlansDTO.HeaderDTO> getHeadersByItineraryOverrideHeaderType(CBMyPlansDAO.OverrideHeaderType overrideHeaderType);

    CardConfig getLineEntitlementCardConfig();

    CardConfig getLrtCardConfig();

    /* JADX INFO: renamed from: getMyPlansScreenName */
    String getMyPlansLandingScreenName();

    String getNoPlansDescriptionText();

    CardConfig getNoteCardConfig();

    List<MyPlansDTO.HeaderDTO> getOverrideHeaders();

    CardConfig getParkPassCardConfig();

    /* JADX INFO: renamed from: getParkPassDeeplink */
    String getParkPassDetailDeeplink();

    Intent getParkPassDetailIntent();

    CardConfig getParkPassFromOpenCardConfig();

    CardConfig getParkPassOtherCardConfig();

    CardConfig getParkPassToCloseCardConfig();

    OnBoardingCTA getPartyNotOnBoardedCTA();

    OnBoardingCTA getPartyOnBoardedCTA();

    /* JADX INFO: renamed from: getQSRCardConfig */
    CardConfig getQsrCardConfig();

    /* JADX INFO: renamed from: getRDSCardConfig */
    CardConfig getRdsCardConfig();

    CardConfig getReminderCardConfig();

    List<CardCTA> getResortCardCTAs();

    CardConfig getResortCardConfig();

    CardConfig getResortTruncatedCardConfig();

    String getString(String str);

    String getStringFormatted(String str, Object... objArr);

    CardConfig getWaterParkBenefitCardConfig();
}
