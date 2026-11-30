package com.disney.wdpro.commerce.admissionsoverview.mvp.presenters;

import android.net.Uri;
import android.webkit.URLUtil;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.analytics.AdmissionOverviewAnalyticsManager;
import com.disney.wdpro.commerce.admissionsoverview.analytics.AnalyticsContextData;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.AdmissionsOverviewResponse;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractor;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.AdmissionsOverviewMedia;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.AdmissionsOverviewSection;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.CardCallToAction;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.MediaItem;
import com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionsOverviewBottomBannerDelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.commerce.admissionsoverview.utils.TextUtils;
import com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.d;
import com.google.common.base.p;
import com.google.common.base.y;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0015¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0015¢\u0006\u0004\b(\u0010\u0019J\u0017\u0010)\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b)\u0010'J\u0019\u0010,\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010$2\b\u0010/\u001a\u0004\u0018\u00010$¢\u0006\u0004\b0\u00101J!\u00104\u001a\u00020\u00152\b\u00102\u001a\u0004\u0018\u00010$2\b\u00103\u001a\u0004\u0018\u00010$¢\u0006\u0004\b4\u00101J+\u00107\u001a\u00020\u00152\b\u00102\u001a\u0004\u0018\u00010$2\b\u00105\u001a\u0004\u0018\u00010$2\b\u00106\u001a\u0004\u0018\u00010$¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00152\b\u00102\u001a\u0004\u0018\u00010$¢\u0006\u0004\b9\u0010'J!\u0010:\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010$2\b\u00102\u001a\u0004\u0018\u00010$¢\u0006\u0004\b:\u00101J\r\u0010;\u001a\u00020\u0015¢\u0006\u0004\b;\u0010\u0019J)\u0010?\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010$2\b\u0010<\u001a\u0004\u0018\u00010$2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J)\u0010A\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010$2\b\u0010<\u001a\u0004\u0018\u00010$2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bA\u0010@R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010BR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010CR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010DR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010ER\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/AdmissionsOverviewPresenter;", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/BasePresenter;", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/views/AdmissionsOverviewView;", "Lcom/squareup/otto/Bus;", "bus", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor;", "admissionsOverviewInteractor", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "admissionOverviewConfiguration", "Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;", "affiliationAuthenticationResourceProvider", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/squareup/otto/Bus;Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor;Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/analytics/o;)V", "", "throwable", "", "showError", "(Ljava/lang/Throwable;)V", "displayAuthenticationCTA", "()V", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "response", "displaySelections", "(Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;)V", "admissionsOverviewResponse", "", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/CardCallToAction;", "getAllCardCallToAction", "(Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;)Ljava/util/List;", "init", "", "screenResolution", "fetchData", "(Ljava/lang/String;)V", "clearData", "updateProductTypes", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor$AdmissionsOverviewCallToActionResponseEvent;", "event", "onAdmissionsOverviewCallToActionEvent", "(Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor$AdmissionsOverviewCallToActionResponseEvent;)V", "link", "bannerAdPromoTitle", "onClickBottomBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "ticketTitle", "productType", "onClickSpecialEventCTA", AnalyticsContextData.AFFILIATIONS, "productTypeId", "onClickThemeParkTicketCTA", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onClickAnnualPassesCTA", "onClickNBAExperience", "onClickSeeAdditionalPricing", "title", "", "isCTA", "onViewExternalLink", "(Ljava/lang/String;Ljava/lang/String;Z)V", "onViewDeepLink", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor;", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commerce/admissionsoverview/analytics/AdmissionOverviewAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/commerce/admissionsoverview/analytics/AdmissionOverviewAnalyticsManager;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdmissionsOverviewPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdmissionsOverviewPresenter.kt\ncom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/AdmissionsOverviewPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1869#2:255\n1870#2:257\n1869#2,2:258\n1#3:256\n*S KotlinDebug\n*F\n+ 1 AdmissionsOverviewPresenter.kt\ncom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/AdmissionsOverviewPresenter\n*L\n118#1:255\n118#1:257\n245#1:258,2\n*E\n"})
public final class AdmissionsOverviewPresenter extends BasePresenter<AdmissionsOverviewView> {

    @NotNull
    private final AdmissionOverviewConfiguration admissionOverviewConfiguration;

    @NotNull
    private final AdmissionsOverviewInteractor admissionsOverviewInteractor;

    @NotNull
    private final AffiliationAuthenticationResourceProvider affiliationAuthenticationResourceProvider;

    @NotNull
    private final AdmissionOverviewAnalyticsManager analyticsManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AdmissionsOverviewPresenter(@NotNull Bus bus, @NotNull AdmissionsOverviewInteractor admissionsOverviewInteractor, @NotNull AdmissionOverviewConfiguration admissionOverviewConfiguration, @NotNull AffiliationAuthenticationResourceProvider affiliationAuthenticationResourceProvider, @NotNull k kVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull o oVar) {
        super(bus);
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(admissionsOverviewInteractor, "admissionsOverviewInteractor");
        Intrinsics.checkNotNullParameter(admissionOverviewConfiguration, "admissionOverviewConfiguration");
        Intrinsics.checkNotNullParameter(affiliationAuthenticationResourceProvider, "affiliationAuthenticationResourceProvider");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.admissionsOverviewInteractor = admissionsOverviewInteractor;
        this.admissionOverviewConfiguration = admissionOverviewConfiguration;
        this.affiliationAuthenticationResourceProvider = affiliationAuthenticationResourceProvider;
        this.remoteConfiguration = remoteConfiguration;
        this.crashHelper = oVar;
        this.analyticsManager = new AdmissionOverviewAnalyticsManager(kVar);
    }

    private final void displayAuthenticationCTA() {
        AuthenticationCTAItem authenticationCTAItem = new AuthenticationCTAItem();
        authenticationCTAItem.setValues(this.admissionOverviewConfiguration, this.affiliationAuthenticationResourceProvider);
        AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
        view$admissions_overview_commerce_ui_release.displayAuthenticationCTA(authenticationCTAItem);
        AdmissionsOverviewView view$admissions_overview_commerce_ui_release2 = getView$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release2);
        view$admissions_overview_commerce_ui_release2.displayDividingLine();
    }

    private final void displaySelections(AdmissionsOverviewResponse response) {
        List<String> selectionKeys;
        List<String> listFilterNotNull;
        MediaItem bannerAdImage;
        ArrayList arrayList = new ArrayList();
        if (response != null && (selectionKeys = response.getSelectionKeys()) != null && (listFilterNotNull = CollectionsKt.filterNotNull(selectionKeys)) != null) {
            for (String str : listFilterNotNull) {
                if (StringsKt.startsWith$default(str, AdmissionsOverviewResponse.CTA_CARD_MULTI_KEY, false, 2, (Object) null)) {
                    AdmissionsOverviewSection cTASection = response.getCTASection(str);
                    String cTALink = response.getCTALink(str);
                    if (cTASection != null) {
                        TextUtils textUtils = TextUtils.INSTANCE;
                        p<String> title = cTASection.getTitle();
                        String string = textUtils.getString(title != null ? (String) title.h() : null);
                        p<String> subtitle = cTASection.getSubtitle();
                        String string2 = textUtils.getString(subtitle != null ? (String) subtitle.h() : null);
                        p<String> caption = cTASection.getCaption();
                        String string3 = textUtils.getString(caption != null ? (String) caption.h() : null);
                        p<String> startingFromPrice = cTASection.getStartingFromPrice();
                        String string4 = textUtils.getString(startingFromPrice != null ? (String) startingFromPrice.h() : null);
                        p<String> affiliation = cTASection.getAffiliation();
                        String string5 = textUtils.getString(affiliation != null ? (String) affiliation.h() : null);
                        p<String> productTypeId = cTASection.getProductTypeId();
                        String string6 = textUtils.getString(productTypeId != null ? (String) productTypeId.h() : null);
                        String string7 = textUtils.getString(response.getCTAAnalyticsName(str));
                        String str2 = (string7 == null || StringsKt.isBlank(string7)) ? null : string7;
                        AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
                        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
                        view$admissions_overview_commerce_ui_release.displayTitleAndSubtitleWithCaption(string, string2, string3, string4, cTALink, string5, string6, str2);
                        AdmissionsOverviewView view$admissions_overview_commerce_ui_release2 = getView$admissions_overview_commerce_ui_release();
                        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release2);
                        view$admissions_overview_commerce_ui_release2.displayDividingLine();
                    }
                } else if (StringsKt.startsWith$default(str, AdmissionsOverviewResponse.DESCRIPTION_BANNER_AD, false, 2, (Object) null)) {
                    AdmissionsOverviewMedia bannerAdMedia = response.getBannerAdMedia(str);
                    String cTALink2 = response.getCTALink(str);
                    String cTATitle = response.getCTATitle(str);
                    if (y.b(cTATitle)) {
                        cTATitle = " ";
                    }
                    arrayList.add(cTATitle);
                    if (bannerAdMedia != null && (bannerAdImage = response.getBannerAdImage(str)) != null && !y.b(cTALink2)) {
                        AdmissionsOverviewView view$admissions_overview_commerce_ui_release3 = getView$admissions_overview_commerce_ui_release();
                        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release3);
                        view$admissions_overview_commerce_ui_release3.displayBottomBanner(bannerAdImage, cTALink2);
                        AdmissionsOverviewView view$admissions_overview_commerce_ui_release4 = getView$admissions_overview_commerce_ui_release();
                        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release4);
                        view$admissions_overview_commerce_ui_release4.displayDividingLine();
                    }
                }
            }
        }
        this.analyticsManager.trackStateLanding(this.admissionsOverviewInteractor.getUserAffiliationList(), arrayList);
    }

    private final List<CardCallToAction> getAllCardCallToAction(AdmissionsOverviewResponse admissionsOverviewResponse) {
        List<String> sourceOrder;
        ArrayList arrayList = new ArrayList();
        if (admissionsOverviewResponse != null && (sourceOrder = admissionsOverviewResponse.getSourceOrder()) != null) {
            for (String str : sourceOrder) {
                Map<String, CardCallToAction> descriptions = admissionsOverviewResponse.getDescriptions();
                CardCallToAction cardCallToAction = descriptions != null ? descriptions.get(str) : null;
                if (cardCallToAction != null && admissionsOverviewResponse.createCTAItem(str)) {
                    arrayList.add(cardCallToAction);
                }
            }
        }
        return arrayList;
    }

    private final void showError(Throwable throwable) {
        AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
        view$admissions_overview_commerce_ui_release.removeProductTypes();
        AdmissionsOverviewView view$admissions_overview_commerce_ui_release2 = getView$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release2);
        view$admissions_overview_commerce_ui_release2.removeErrorLoader();
        AdmissionsOverviewView view$admissions_overview_commerce_ui_release3 = getView$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release3);
        view$admissions_overview_commerce_ui_release3.showErrorBanner(throwable);
        AdmissionsOverviewView view$admissions_overview_commerce_ui_release4 = getView$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release4);
        view$admissions_overview_commerce_ui_release4.displayErrorLoader();
    }

    public final void clearData() {
        this.admissionsOverviewInteractor.clearProducts();
    }

    public final void fetchData(@Nullable String screenResolution) {
        this.admissionsOverviewInteractor.fetchData(screenResolution);
    }

    public final void init() {
    }

    @Subscribe
    public final void onAdmissionsOverviewCallToActionEvent(@Nullable AdmissionsOverviewInteractor.AdmissionsOverviewCallToActionResponseEvent event) {
        this.crashHelper.trackTimedActionEnd("LoadTimeCommerce", AdmissionOverviewConstants.ANALYTICS_ADMISSIONS_OVERVIEW);
        Intrinsics.checkNotNull(event);
        if (event.getPayload() == null || !event.isSuccess()) {
            if (event.getThrowable() == null) {
                showError(new Throwable(AdmissionOverviewConstants.EMPTY_LIST));
                return;
            }
            Throwable throwable = event.getThrowable();
            Intrinsics.checkNotNullExpressionValue(throwable, "getThrowable(...)");
            showError(throwable);
            return;
        }
        AdmissionsOverviewResponse admissionsOverviewResponse = (AdmissionsOverviewResponse) event.getPayload();
        if (d.a(getAllCardCallToAction(admissionsOverviewResponse))) {
            showError(new Throwable(AdmissionOverviewConstants.EMPTY_LIST));
            return;
        }
        String headerTitle = admissionsOverviewResponse != null ? admissionsOverviewResponse.getHeaderTitle() : null;
        String resolution = event.getResolution();
        Intrinsics.checkNotNull(admissionsOverviewResponse);
        MediaItem heroImage = admissionsOverviewResponse.getHeroImage(resolution);
        AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
        view$admissions_overview_commerce_ui_release.removeProductTypes();
        if (!y.b(headerTitle) || heroImage != null) {
            AdmissionsOverviewView view$admissions_overview_commerce_ui_release2 = getView$admissions_overview_commerce_ui_release();
            Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release2);
            view$admissions_overview_commerce_ui_release2.displayHeader(headerTitle, heroImage);
        }
        if (!this.admissionsOverviewInteractor.isUserAuthenticated()) {
            displayAuthenticationCTA();
        }
        displaySelections(admissionsOverviewResponse);
    }

    public final void onClickAnnualPassesCTA(@Nullable String ticketTitle) {
        if (getView$admissions_overview_commerce_ui_release() != null) {
            AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
            Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
            view$admissions_overview_commerce_ui_release.navigateToAnnualPasses();
            this.analyticsManager.trackSelectedTicketAction(ticketTitle);
        }
    }

    public final void onClickBottomBanner(@Nullable String link, @Nullable String bannerAdPromoTitle) {
        if (getView$admissions_overview_commerce_ui_release() != null) {
            Uri uri = Uri.parse(link);
            AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
            Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
            view$admissions_overview_commerce_ui_release.navigateToSpecialEvents(y.e(uri.getQueryParameter(AdmissionsOverviewBottomBannerDelegateAdapter.KEY_PRODUCT_TYPE)));
            this.analyticsManager.trackPromoBannerAction(bannerAdPromoTitle);
        }
    }

    public final void onClickNBAExperience(@Nullable String link, @Nullable String ticketTitle) {
        if (URLUtil.isValidUrl(link)) {
            AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
            Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
            view$admissions_overview_commerce_ui_release.navigateToNBAExperience(link);
        } else {
            showError(new MalformedURLException());
        }
        this.analyticsManager.trackSelectedTicketAction(ticketTitle);
    }

    public final void onClickSeeAdditionalPricing() {
        this.analyticsManager.trackSeeAdditionalPricingAction();
    }

    public final void onClickSpecialEventCTA(@Nullable String ticketTitle, @Nullable String productType) {
        if (getView$admissions_overview_commerce_ui_release() != null) {
            AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
            Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
            view$admissions_overview_commerce_ui_release.navigateToSpecialEvents(productType);
            this.analyticsManager.trackSelectedTicketAction(ticketTitle);
        }
    }

    public final void onClickThemeParkTicketCTA(@Nullable String ticketTitle, @Nullable String affiliation, @Nullable String productTypeId) {
        if (getView$admissions_overview_commerce_ui_release() != null) {
            AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
            Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
            view$admissions_overview_commerce_ui_release.navigateToThemeParkTickets(affiliation, productTypeId);
            this.analyticsManager.trackSelectedTicketAction(ticketTitle);
        }
    }

    public final void onViewDeepLink(@Nullable String link, @Nullable String title, boolean isCTA) {
        if (getView$admissions_overview_commerce_ui_release() != null) {
            AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
            Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
            view$admissions_overview_commerce_ui_release.navigateToDeeplink(link);
            if (isCTA) {
                this.analyticsManager.trackSelectedTicketAction(title);
            } else {
                this.analyticsManager.trackPromoBannerAction(title);
            }
        }
    }

    public final void onViewExternalLink(@Nullable String link, @Nullable String title, boolean isCTA) {
        if (getView$admissions_overview_commerce_ui_release() != null) {
            AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
            Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
            view$admissions_overview_commerce_ui_release.navigateToBrowser(link);
            if (isCTA) {
                this.analyticsManager.trackSelectedTicketAction(title);
            } else {
                this.analyticsManager.trackPromoBannerAction(title);
            }
        }
    }

    public final void updateProductTypes(@Nullable String screenResolution) {
        AdmissionsOverviewView view$admissions_overview_commerce_ui_release = getView$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(view$admissions_overview_commerce_ui_release);
        view$admissions_overview_commerce_ui_release.removeProductTypes();
        this.admissionsOverviewInteractor.fetchData(screenResolution);
    }
}
