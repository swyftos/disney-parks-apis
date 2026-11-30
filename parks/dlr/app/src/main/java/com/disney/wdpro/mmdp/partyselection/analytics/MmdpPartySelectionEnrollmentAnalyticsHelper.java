package com.disney.wdpro.mmdp.partyselection.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.affiliations.MmdpAnalyticsAffiliationsMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.mapper.MmdpUiPassToAnalyticsPassMapper;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionEnrollmentAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpBasePartySelectionAnalyticsHelper;", "", "callingClass", "Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpAnalyticsAffiliationsMapper;", "mapAnalyticsAffiliations", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "bannerMessagesDataSource", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/mmdp/common/mapper/MmdpUiPassToAnalyticsPassMapper;", "analyticsPassMapper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpAnalyticsAffiliationsMapper;Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/mmdp/common/mapper/MmdpUiPassToAnalyticsPassMapper;)V", "", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "passes", "", "trackState", "(Ljava/util/List;)V", "passInformation", "trackGooglePayClickAction", "Lcom/disney/wdpro/mmdp/common/mapper/MmdpUiPassToAnalyticsPassMapper;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics$DigitalPassLinkCategory;", "getLinkCategory", "()Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics$DigitalPassLinkCategory;", "linkCategory", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpPartySelectionAnalyticsHelperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpPartySelectionAnalyticsHelperImpl.kt\ncom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionEnrollmentAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n1563#2:124\n1634#2,3:125\n*S KotlinDebug\n*F\n+ 1 MmdpPartySelectionAnalyticsHelperImpl.kt\ncom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionEnrollmentAnalyticsHelper\n*L\n109#1:124\n109#1:125,3\n*E\n"})
public final class MmdpPartySelectionEnrollmentAnalyticsHelper extends MmdpBasePartySelectionAnalyticsHelper {

    @NotNull
    private static final String PAGE_NAME = "tools/digitalpass/enrollment/selectguests";

    @NotNull
    private final MmdpUiPassToAnalyticsPassMapper analyticsPassMapper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpPartySelectionEnrollmentAnalyticsHelper(@NotNull String str, @NotNull MmdpAnalyticsAffiliationsMapper mmdpAnalyticsAffiliationsMapper, @NotNull BannerMessagesDataSource<MmdpUiErrors> bannerMessagesDataSource, @NotNull k kVar, @NotNull MmdpUiPassToAnalyticsPassMapper mmdpUiPassToAnalyticsPassMapper) {
        super(str, mmdpAnalyticsAffiliationsMapper, bannerMessagesDataSource, kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mmdpAnalyticsAffiliationsMapper, "mapAnalyticsAffiliations");
        Intrinsics.checkNotNullParameter(bannerMessagesDataSource, "bannerMessagesDataSource");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mmdpUiPassToAnalyticsPassMapper, "analyticsPassMapper");
        this.analyticsPassMapper = mmdpUiPassToAnalyticsPassMapper;
    }

    @Override // com.disney.wdpro.mmdp.partyselection.analytics.MmdpBasePartySelectionAnalyticsHelper
    @NotNull
    public MmdpBaseAnalytics.DigitalPassLinkCategory getLinkCategory() {
        return MmdpBaseAnalytics.DigitalPassLinkCategory.DIGITAL_PASS;
    }

    @Override // com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionAnalyticsHelper
    public void trackGooglePayClickAction(@NotNull List<MmdpUiPass> passInformation) {
        Intrinsics.checkNotNullParameter(passInformation, "passInformation");
        Map<String, String> defaultAnalyticsMap = getDefaultAnalyticsMap(getLinkCategory());
        defaultAnalyticsMap.put(MmdpAnalyticsConstants.KEY_PARTY_SIZE, String.valueOf(passInformation.size()));
        getAnalyticsHelper().b("ProvisionGPay", defaultAnalyticsMap);
    }

    @Override // com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionAnalyticsHelper
    public void trackState(@NotNull List<MmdpUiPass> passes) {
        Intrinsics.checkNotNullParameter(passes, "passes");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("friendsfamily.size", String.valueOf(passes.size()));
        linkedHashMap.put(MmdpAnalyticsConstants.KEY_AFFILIATION, getMapAnalyticsAffiliations().invoke(passes));
        List<MmdpUiPass> list = passes;
        MmdpUiPassToAnalyticsPassMapper mmdpUiPassToAnalyticsPassMapper = this.analyticsPassMapper;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mmdpUiPassToAnalyticsPassMapper.map((MmdpUiPass) it.next()));
        }
        linkedHashMap.put(MmdpAnalyticsConstants.KEY_PRODUCTS, MmdpAnalyticsProductStringFunctionsKt.getProductString(arrayList));
        getAnalyticsHelper().d("tools/digitalpass/enrollment/selectguests", getCallingClass(), linkedHashMap);
    }
}
