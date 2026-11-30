package com.disney.wdpro.commerce.admissionsoverview.mvp.views;

import com.disney.wdpro.commerce.admissionsoverview.analytics.AnalyticsContextData;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.MediaItem;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AuthenticationCTAItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\u0003H&JX\u0010\r\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H&J\u001c\u0010\u0017\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0018\u001a\u00020\u0003H&J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0012\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010 H&J\u001a\u0010!\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H&¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/views/AdmissionsOverviewView;", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/views/BaseView;", "displayDividingLine", "", "displayHeader", "title", "", "mediaItem", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;", "displayAuthenticationCTA", "authenticationCTAItem", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AuthenticationCTAItem;", "removeProductTypes", "displayTitleAndSubtitleWithCaption", "subtitle", "caption", "startingFromPrice", "link", AnalyticsContextData.AFFILIATIONS, "productTypeId", "analyticsName", "navigateToSpecialEvents", "productType", "navigateToThemeParkTickets", "navigateToAnnualPasses", "navigateToNBAExperience", "navigateToBrowser", "navigateToDeeplink", "removeErrorLoader", "displayErrorLoader", "showErrorBanner", "throwable", "", "displayBottomBanner", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AdmissionsOverviewView extends BaseView {
    void displayAuthenticationCTA(@Nullable AuthenticationCTAItem authenticationCTAItem);

    void displayBottomBanner(@NotNull MediaItem mediaItem, @Nullable String link);

    void displayDividingLine();

    void displayErrorLoader();

    void displayHeader(@Nullable String title, @Nullable MediaItem mediaItem);

    void displayTitleAndSubtitleWithCaption(@Nullable String title, @Nullable String subtitle, @Nullable String caption, @Nullable String startingFromPrice, @Nullable String link, @Nullable String affiliation, @Nullable String productTypeId, @Nullable String analyticsName);

    void navigateToAnnualPasses();

    void navigateToBrowser(@Nullable String link);

    void navigateToDeeplink(@Nullable String link);

    void navigateToNBAExperience(@Nullable String link);

    void navigateToSpecialEvents(@Nullable String productType);

    void navigateToThemeParkTickets(@Nullable String affiliation, @Nullable String productTypeId);

    void removeErrorLoader();

    void removeProductTypes();

    void showErrorBanner(@Nullable Throwable throwable);
}
