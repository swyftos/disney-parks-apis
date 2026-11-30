package com.disney.wdpro.commerce.admissionsoverview.ui.adapters;

import android.webkit.URLUtil;
import androidx.collection.m1;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.analytics.AnalyticsContextData;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.MediaItem;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionOverviewItemDelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionsHeaderDelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionsOverviewBottomBannerDelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AuthenticationCTADelegateAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.accessibility.AdmissionHeaderDelegateAccessibilityAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.delegates.accessibility.AdmissionOverviewItemDelegateAccessibilityAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionOverviewItem;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionsHeaderOverviewItem;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionsOverviewFooterItem;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.GeneralLoaderItem;
import com.disney.wdpro.commerce.admissionsoverview.utils.TextUtils;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.f;
import com.google.common.base.p;
import com.google.common.base.y;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00010B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u0019\u001a\u00020\u0010JV\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010 \u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u0017J\u001a\u0010#\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\b\u0010$\u001a\u0004\u0018\u00010%J\u0018\u0010&\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017J:\u0010'\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010 \u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0017H\u0016J\u001e\u0010(\u001a\u0004\u0018\u00010\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010)\u001a\u00020\u0010H\u0016J\u001c\u0010*\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010+\u001a\u0004\u0018\u00010\u0017H\u0016J$\u0010,\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010-\u001a\u00020.H\u0016J$\u0010/\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010-\u001a\u00020.H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/AdmissionsOverviewAdapter;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/BaseCommerceRecyclerViewAdapter;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemListener;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AuthenticationListener;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionOverviewBottomBannerListener;", "admissionsOverviewListener", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/AdmissionsOverviewAdapter$AdmissionsOverviewListener;", "globalResource", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/AdmissionsOverviewAdapter$AdmissionsOverviewListener;Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;)V", "admissionsOverviewBottomBannerDelegateAdapter", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter;", "vistaLoaderAdapter", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter;", "initDelegateAdapters", "", "addDividingLine", "displayAuthenticationCTA", "authenticationCTAItem", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AuthenticationCTAItem;", "addErrorLoader", "text", "", "removeErrorLoader", "removeProductTypeList", "addTitleAndSubtitleWithCaption", "title", "subtitle", "caption", "startingFromPrice", "link", AnalyticsContextData.AFFILIATIONS, "productTypeId", "analyticsName", "addOverviewHeader", "mediaItem", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;", "addBottomBanner", "onSelectedAdmissionClicked", "ticketTitleForSelectTicketAnalytics", "navigateToAuthentication", "onAdmissionBottomBannerSelected", "bannerAdPromoTitle", "onViewExternalLink", "isCTA", "", "onViewDeepLink", "AdmissionsOverviewListener", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewAdapter extends BaseCommerceRecyclerViewAdapter implements AdmissionOverviewItemDelegateAdapter.AdmissionOverviewItemListener, AuthenticationCTADelegateAdapter.AuthenticationListener, AdmissionsOverviewBottomBannerDelegateAdapter.AdmissionOverviewBottomBannerListener {

    @Nullable
    private AdmissionsOverviewBottomBannerDelegateAdapter admissionsOverviewBottomBannerDelegateAdapter;

    @Nullable
    private final AdmissionsOverviewListener admissionsOverviewListener;

    @NotNull
    private final AdmissionsOverviewResourceManager globalResource;

    @Nullable
    private VistaLoaderAdapter<?> vistaLoaderAdapter;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u001c\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0011\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0013H&J$\u0010\u0014\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/AdmissionsOverviewAdapter$AdmissionsOverviewListener;", "", "onThemeParkTicketsSelected", "", "ticketTitle", "", AnalyticsContextData.AFFILIATIONS, "productTypeId", "onAnnualPassesSelected", "onSpecialEventSelected", "productType", "onAuthenticationCTASelected", "onAdmissionBottomBannerSelected", "link", "bannerAdPromoTitle", "onNBAExperienceSelected", "title", "onViewExternalLink", "isCTA", "", "onViewDeepLink", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AdmissionsOverviewListener {
        void onAdmissionBottomBannerSelected(@Nullable String link, @Nullable String bannerAdPromoTitle);

        void onAnnualPassesSelected(@Nullable String ticketTitle);

        void onAuthenticationCTASelected();

        void onNBAExperienceSelected(@Nullable String link, @Nullable String title);

        void onSpecialEventSelected(@Nullable String ticketTitle, @Nullable String productType);

        void onThemeParkTicketsSelected(@Nullable String ticketTitle, @Nullable String affiliation, @Nullable String productTypeId);

        void onViewDeepLink(@Nullable String link, @Nullable String title, boolean isCTA);

        void onViewExternalLink(@Nullable String link, @Nullable String title, boolean isCTA);
    }

    public AdmissionsOverviewAdapter(@Nullable AdmissionsOverviewListener admissionsOverviewListener, @NotNull AdmissionsOverviewResourceManager admissionsOverviewResourceManager) {
        Intrinsics.checkNotNullParameter(admissionsOverviewResourceManager, "globalResource");
        this.globalResource = admissionsOverviewResourceManager;
        ((e) this).delegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        setAccessibilityDelegateAdapters$admissions_overview_commerce_ui_release(new m1<>(0, 1, (DefaultConstructorMarker) null));
        this.admissionsOverviewListener = admissionsOverviewListener;
        initDelegateAdapters();
    }

    private final void initDelegateAdapters() {
        String simpleName = AdmissionsOverviewAdapter.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.vistaLoaderAdapter = new VistaLoaderAdapter<>(simpleName, this.globalResource.getLoadingTitle());
        this.admissionsOverviewBottomBannerDelegateAdapter = new AdmissionsOverviewBottomBannerDelegateAdapter(this);
        ((e) this).delegateAdapters.k(3, this.vistaLoaderAdapter);
        ((e) this).delegateAdapters.k(11, new AdmissionsHeaderDelegateAdapter());
        ((e) this).delegateAdapters.k(5, new AdmissionOverviewItemDelegateAdapter(this));
        ((e) this).delegateAdapters.k(16, new AuthenticationCTADelegateAdapter(this));
        ((e) this).delegateAdapters.k(6, new f(R.layout.divider));
        ((e) this).delegateAdapters.k(24, new AdmissionsOverviewBottomBannerDelegateAdapter(this));
        ((e) this).delegateAdapters.k(24, this.admissionsOverviewBottomBannerDelegateAdapter);
        m1<a<?, ?>> accessibilityDelegateAdapters$admissions_overview_commerce_ui_release = getAccessibilityDelegateAdapters$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(accessibilityDelegateAdapters$admissions_overview_commerce_ui_release);
        accessibilityDelegateAdapters$admissions_overview_commerce_ui_release.k(11, new AdmissionHeaderDelegateAccessibilityAdapter());
        m1<a<?, ?>> accessibilityDelegateAdapters$admissions_overview_commerce_ui_release2 = getAccessibilityDelegateAdapters$admissions_overview_commerce_ui_release();
        Intrinsics.checkNotNull(accessibilityDelegateAdapters$admissions_overview_commerce_ui_release2);
        accessibilityDelegateAdapters$admissions_overview_commerce_ui_release2.k(5, new AdmissionOverviewItemDelegateAccessibilityAdapter());
    }

    private final String ticketTitleForSelectTicketAnalytics(String analyticsName, String title) {
        return !y.b(analyticsName) ? analyticsName : title;
    }

    public final void addBottomBanner(@NotNull MediaItem mediaItem, @Nullable String link) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        addViewTypeOnceAndNotify(new AdmissionsOverviewFooterItem(mediaItem, link));
    }

    public final void addDividingLine() {
        addViewTypeOnceAndNotify(new d(6));
    }

    public final void addErrorLoader(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        addViewTypeOnceAndNotify(new GeneralLoaderItem(text));
    }

    public final void addOverviewHeader(@Nullable String title, @Nullable MediaItem mediaItem) {
        AdmissionsHeaderOverviewItem.Builder builder = new AdmissionsHeaderOverviewItem.Builder();
        builder.setTitle(title);
        if (mediaItem != null) {
            TextUtils textUtils = TextUtils.INSTANCE;
            p<String> imageUrl = mediaItem.getImageUrl();
            builder.setImageUrl(textUtils.getString(imageUrl != null ? (String) imageUrl.h() : null));
            p<String> alternativeText = mediaItem.getAlternativeText();
            builder.setImageAltText(textUtils.getString(alternativeText != null ? (String) alternativeText.h() : null));
        }
        addViewTypeOnceAndNotify(builder.build());
    }

    public final void addTitleAndSubtitleWithCaption(@Nullable String title, @Nullable String subtitle, @Nullable String caption, @Nullable String startingFromPrice, @Nullable String link, @Nullable String affiliation, @Nullable String productTypeId, @Nullable String analyticsName) {
        AdmissionOverviewItem.Builder builder = new AdmissionOverviewItem.Builder();
        builder.setTitle(title);
        builder.setSubtitle(subtitle);
        builder.setCaption(caption);
        builder.setStartingFromPrice(startingFromPrice);
        builder.setLink(link);
        builder.setAffiliation(affiliation);
        builder.setProductTypeId(productTypeId);
        builder.setAnalyticsName(analyticsName);
        addViewTypeOnceAndNotify(builder.build());
    }

    public final void displayAuthenticationCTA(@Nullable AuthenticationCTAItem authenticationCTAItem) {
        addViewTypeOnceAndNotify(authenticationCTAItem);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AuthenticationCTADelegateAdapter.AuthenticationListener
    public void navigateToAuthentication() {
        AdmissionsOverviewListener admissionsOverviewListener = this.admissionsOverviewListener;
        Intrinsics.checkNotNull(admissionsOverviewListener);
        admissionsOverviewListener.onAuthenticationCTASelected();
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionsOverviewBottomBannerDelegateAdapter.AdmissionOverviewBottomBannerListener
    public void onAdmissionBottomBannerSelected(@Nullable String link, @Nullable String bannerAdPromoTitle) {
        AdmissionsOverviewListener admissionsOverviewListener = this.admissionsOverviewListener;
        Intrinsics.checkNotNull(admissionsOverviewListener);
        admissionsOverviewListener.onAdmissionBottomBannerSelected(link, bannerAdPromoTitle);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionOverviewItemDelegateAdapter.AdmissionOverviewItemListener
    public void onSelectedAdmissionClicked(@Nullable String title, @Nullable String analyticsName, @Nullable String link, @Nullable String affiliation, @Nullable String productTypeId) {
        if (this.admissionsOverviewListener == null || y.b(link)) {
            return;
        }
        String strTicketTitleForSelectTicketAnalytics = ticketTitleForSelectTicketAnalytics(analyticsName, title);
        Intrinsics.checkNotNull(link);
        if (StringsKt.startsWith$default(link, AdmissionOverviewConstants.HTTP, false, 2, (Object) null) && URLUtil.isValidUrl(link)) {
            this.admissionsOverviewListener.onViewExternalLink(link, strTicketTitleForSelectTicketAnalytics, true);
            return;
        }
        if (StringsKt.startsWith$default(link, "mdx", false, 2, (Object) null) || StringsKt.startsWith$default(link, "dlr", false, 2, (Object) null)) {
            this.admissionsOverviewListener.onViewDeepLink(link, strTicketTitleForSelectTicketAnalytics, true);
            return;
        }
        if (StringsKt.contains$default(link, AdmissionOverviewConstants.THEME_PARK_TICKETS_LINK, false, 2, (Object) null)) {
            this.admissionsOverviewListener.onThemeParkTicketsSelected(strTicketTitleForSelectTicketAnalytics, affiliation, productTypeId);
            return;
        }
        if (StringsKt.contains$default(link, AdmissionOverviewConstants.ANNUAL_PASSPORTS_LINK, false, 2, (Object) null)) {
            this.admissionsOverviewListener.onAnnualPassesSelected(strTicketTitleForSelectTicketAnalytics);
        } else if (StringsKt.contains$default(link, AdmissionOverviewConstants.SPECIAL_EVENTS_TICKETS_LINK, false, 2, (Object) null)) {
            this.admissionsOverviewListener.onSpecialEventSelected(strTicketTitleForSelectTicketAnalytics, null);
        } else if (StringsKt.contains$default(link, AdmissionOverviewConstants.NBA_EXPERIENCE_LINK, false, 2, (Object) null)) {
            this.admissionsOverviewListener.onNBAExperienceSelected(link, strTicketTitleForSelectTicketAnalytics);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionsOverviewBottomBannerDelegateAdapter.AdmissionOverviewBottomBannerListener
    public void onViewDeepLink(@Nullable String link, @Nullable String title, boolean isCTA) {
        AdmissionsOverviewListener admissionsOverviewListener = this.admissionsOverviewListener;
        Intrinsics.checkNotNull(admissionsOverviewListener);
        admissionsOverviewListener.onViewDeepLink(link, title, isCTA);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.delegates.AdmissionsOverviewBottomBannerDelegateAdapter.AdmissionOverviewBottomBannerListener
    public void onViewExternalLink(@Nullable String link, @Nullable String title, boolean isCTA) {
        AdmissionsOverviewListener admissionsOverviewListener = this.admissionsOverviewListener;
        Intrinsics.checkNotNull(admissionsOverviewListener);
        admissionsOverviewListener.onViewExternalLink(link, title, isCTA);
    }

    public final void removeErrorLoader() {
        VistaLoaderAdapter<?> vistaLoaderAdapter = this.vistaLoaderAdapter;
        if (vistaLoaderAdapter != null) {
            vistaLoaderAdapter.stopVistaLoader();
        }
        removeItemViewPosition(indexOf(3));
    }

    public final void removeProductTypeList() {
        Iterator it = ((e) this).items.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
        notifyDataSetChanged();
    }
}
