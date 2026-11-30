package com.disney.wdpro.mmdp.manage.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.MmdpModificationSupportedOperation;
import com.disney.wdpro.mmdp.common.analytics.affiliations.MmdpDigitalPassInformationAnalyticsAffiliationsMapper;
import com.disney.wdpro.mmdp.common.analytics.error.MmdpUiErrorsAnalyticsTrackerImpl;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.manage.di.MmdpManagePassesModule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B1\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0013\u001a\u00020\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0016J\u0015\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010\u0016J\r\u0010 \u001a\u00020\u0012¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/analytics/MmdpManagePassesAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/analytics/error/MmdpUiErrorsAnalyticsTrackerImpl;", "", "callingClass", "Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpDigitalPassInformationAnalyticsAffiliationsMapper;", "mapAnalyticsAffiliations", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "bannerMessagesDataSource", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpDigitalPassInformationAnalyticsAffiliationsMapper;Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;Lcom/disney/wdpro/analytics/k;)V", "", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "themeList", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "provisionedPasses", "", "trackState", "(Ljava/util/List;Ljava/util/List;)V", "trackAddGuestAction", "()V", "assetId", "trackChangeDesignAction", "(Ljava/lang/String;)V", "trackLearnAboutDigitalPassAction", "", "partySize", "trackPullToRefresh", "(I)V", "trackDigitalKeyCtaAction", "trackViewGooglePassesCtaAction", "getPageName", "()Ljava/lang/String;", "Ljava/lang/String;", "Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpDigitalPassInformationAnalyticsAffiliationsMapper;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpManagePassesAnalyticsHelper extends MmdpUiErrorsAnalyticsTrackerImpl {

    @NotNull
    private static final String ACTION_ADD_GUEST = "AddGuest";

    @NotNull
    private static final String ACTION_CHANGE_DESIGN = "ChangeDesign";

    @NotNull
    private static final String ACTION_DIGITAL_KEY = "DigitalKey";

    @NotNull
    private static final String ACTION_LEARN_ABOUT_DIGITAL_PASS = "LearnAboutDigitalPass";

    @NotNull
    private static final String ACTION_PAGE_NAME = "GuestPasses";

    @NotNull
    private static final String ACTION_PULL_TO_REFRESH = "PulltoRefresh";

    @NotNull
    private static final String ACTION_VIEW_GOOGLE_PASSES = "SeePassesInWallet";

    @NotNull
    private static final String KEY_MODIFICATION_TYPE = "modification.type";

    @NotNull
    private static final String KEY_PARTY_SIZE = "partysize";

    @NotNull
    private final String callingClass;

    @NotNull
    private final MmdpDigitalPassInformationAnalyticsAffiliationsMapper mapAnalyticsAffiliations;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MmdpManagePassesAnalyticsHelper(@Named(MmdpManagePassesModule.MANAGE_PASSES_CALLING_CLASS) @NotNull String str, @NotNull MmdpDigitalPassInformationAnalyticsAffiliationsMapper mmdpDigitalPassInformationAnalyticsAffiliationsMapper, @NotNull BannerMessagesDataSource<MmdpUiErrors> bannerMessagesDataSource, @NotNull k kVar) {
        super(bannerMessagesDataSource, kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mmdpDigitalPassInformationAnalyticsAffiliationsMapper, "mapAnalyticsAffiliations");
        Intrinsics.checkNotNullParameter(bannerMessagesDataSource, "bannerMessagesDataSource");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.mapAnalyticsAffiliations = mmdpDigitalPassInformationAnalyticsAffiliationsMapper;
    }

    @Override // com.disney.wdpro.mmdp.common.analytics.error.MmdpUiErrorsAnalyticsTrackerImpl
    @NotNull
    protected String getPageName() {
        return ACTION_PAGE_NAME;
    }

    public final void trackAddGuestAction() {
        trackActionWithDefaultMap(ACTION_ADD_GUEST);
    }

    public final void trackChangeDesignAction(@NotNull String assetId) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Map defaultAnalyticsMap$default = MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null);
        defaultAnalyticsMap$default.put(MmdpAnalyticsConstants.KEY_ASSET_ID, assetId);
        getAnalyticsHelper().b(ACTION_CHANGE_DESIGN, defaultAnalyticsMap$default);
    }

    public final void trackDigitalKeyCtaAction() {
        getAnalyticsHelper().b(ACTION_DIGITAL_KEY, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }

    public final void trackLearnAboutDigitalPassAction() {
        trackActionWithDefaultMap(ACTION_LEARN_ABOUT_DIGITAL_PASS);
    }

    public final void trackPullToRefresh(int partySize) {
        Map defaultAnalyticsMap$default = MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null);
        defaultAnalyticsMap$default.put(KEY_PARTY_SIZE, String.valueOf(partySize));
        getAnalyticsHelper().b(ACTION_PULL_TO_REFRESH, defaultAnalyticsMap$default);
    }

    public final void trackState(@NotNull List<MmdpPassTheme> themeList, @NotNull List<MmdpDigitalPassInformation> provisionedPasses) {
        Intrinsics.checkNotNullParameter(themeList, "themeList");
        Intrinsics.checkNotNullParameter(provisionedPasses, "provisionedPasses");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(KEY_PARTY_SIZE, String.valueOf(provisionedPasses.size()));
        linkedHashMap.put(MmdpAnalyticsConstants.KEY_AFFILIATION, this.mapAnalyticsAffiliations.invoke(provisionedPasses));
        linkedHashMap.put(MmdpAnalyticsConstants.KEY_PRODUCTS, MmdpAnalyticsProductStringFunctionsKt.getProductString(themeList, provisionedPasses));
        linkedHashMap.put(KEY_MODIFICATION_TYPE, MmdpModificationSupportedOperation.ADD_PASSES.plus(MmdpModificationSupportedOperation.CHANGE_THEME));
        getAnalyticsHelper().d(MmdpManagePassesAnalyticsConstants.PAGE_NAME, this.callingClass, linkedHashMap);
    }

    public final void trackViewGooglePassesCtaAction() {
        getAnalyticsHelper().b(ACTION_VIEW_GOOGLE_PASSES, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }
}
