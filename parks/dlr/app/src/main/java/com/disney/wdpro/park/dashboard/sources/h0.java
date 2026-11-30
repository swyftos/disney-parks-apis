package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassDashboardCard;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassVPWBadge;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManager;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.PhotoPassBadgeItem;
import com.disney.wdpro.support.dashboard.PhotoPassCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%JA\u0010'\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010%J\u001f\u0010*\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u00104R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b5\u00104R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00106R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00107R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/h0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "photoPassDashboardManager", "", "showPhotoPassCodeDeepLink", "myPhotosDeepLink", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/badging/u;Lcom/disney/wdpro/park/util/o;Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "", "guestEntitledToMedia", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassVPWBadge;", "vpwBadge", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "photoPassImageDefinition", "", "a", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;ZLcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassVPWBadge;Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", com.disney.wdpro.park.analytics.a.WATERMARKED, "d", "(Z)Ljava/lang/String;", "ctaText", "title", "deepLink", "buttonType", "Lcom/disney/wdpro/support/dashboard/CTA;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "stringText", "c", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "getPhotoPassDashboardManager", "()Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "Ljava/lang/String;", "getShowPhotoPassCodeDeepLink", "()Ljava/lang/String;", "getMyPhotosDeepLink", "Lcom/disney/wdpro/support/badging/u;", "Lcom/disney/wdpro/park/util/o;", "Lcom/disney/wdpro/park/analytics/f;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h0 implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final com.disney.wdpro.support.badging.u badgeCounterViewModel;

    @NotNull
    private final Context context;

    @NotNull
    private final String myPhotosDeepLink;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @NotNull
    private final PhotoPassDashboardManager photoPassDashboardManager;

    @NotNull
    private final String showPhotoPassCodeDeepLink;

    @Inject
    public h0(@NotNull Context context, @NotNull PhotoPassDashboardManager photoPassDashboardManager, @NotNull String str, @NotNull String str2, @NotNull com.disney.wdpro.support.badging.u uVar, @NotNull com.disney.wdpro.dash.couchbase.o oVar, @NotNull com.disney.wdpro.park.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoPassDashboardManager, "photoPassDashboardManager");
        Intrinsics.checkNotNullParameter(str, "showPhotoPassCodeDeepLink");
        Intrinsics.checkNotNullParameter(str2, "myPhotosDeepLink");
        Intrinsics.checkNotNullParameter(uVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(oVar, "parkLibLocalizationUtils");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        this.context = context;
        this.photoPassDashboardManager = photoPassDashboardManager;
        this.showPhotoPassCodeDeepLink = str;
        this.myPhotosDeepLink = str2;
        this.badgeCounterViewModel = uVar;
        this.parkLibLocalizationUtils = oVar;
        this.analyticsUtil = fVar;
    }

    private final void a(CardsWriter writer, boolean guestEntitledToMedia, PhotoPassVPWBadge vpwBadge, ImageDefinition photoPassImageDefinition) {
        writer.upsert(new PhotoPassCardItem(CardItem.Module.PHOTOPASS, (String) null, (String) null, new Text(this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_accessibilityPhotopassModuleName), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), 0L, c("", this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_photopassTitle), this.myPhotosDeepLink, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, d(!guestEntitledToMedia)), b(this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_photopassLinkPhotos), this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_photopassTitle), this.showPhotoPassCodeDeepLink, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, d(!guestEntitledToMedia)), b(this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_photopassShowGallery), this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_photopassTitle), this.myPhotosDeepLink, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID, d(!guestEntitledToMedia)), photoPassImageDefinition, new Text(this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_photopassTitle), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Text(this.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_photopassBody), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new PhotoPassBadgeItem(vpwBadge.getBadgePhotoCount(), vpwBadge.getBannerDashboard()), 22, (DefaultConstructorMarker) null));
    }

    private final CTA b(String ctaText, String title, String deepLink, String buttonType, String watermarked) {
        if (ctaText == null || StringsKt.isBlank(ctaText)) {
            return null;
        }
        return c(ctaText, title, deepLink, buttonType, watermarked);
    }

    private final CTA c(String ctaText, String stringText, String deepLink, String buttonType, String watermarked) {
        if (deepLink == null || StringsKt.isBlank(deepLink)) {
            return null;
        }
        Map mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, ctaText, stringText, "", CardItem.Module.PHOTOPASS, buttonType, null, null, null, 224, null);
        mapI.put(com.disney.wdpro.park.analytics.a.WATERMARKED, watermarked);
        return new CTA(new Text(ctaText == null ? "" : ctaText, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(deepLink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapI, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final String d(boolean watermarked) {
        return watermarked ? "1" : "0";
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        ImageDefinition imageDefinition;
        String stockImageUri;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        if (!newConstraints.getAuthenticated()) {
            writer.delete(CardItem.Module.PHOTOPASS);
            return;
        }
        try {
            PhotoPassDashboardCard photoPassDashboardCardFetchPhotoPassDashboardCard = this.photoPassDashboardManager.fetchPhotoPassDashboardCard();
            String url = photoPassDashboardCardFetchPhotoPassDashboardCard.getUrl();
            PhotoPassVPWBadge photoPassVPWBadgeFetchPhotoPassVPWBadge = this.photoPassDashboardManager.fetchPhotoPassVPWBadge();
            this.badgeCounterViewModel.U(new com.disney.wdpro.support.badging.a("BADGE_IN_VPW", photoPassVPWBadgeFetchPhotoPassVPWBadge.getPhotoCount(), photoPassVPWBadgeFetchPhotoPassVPWBadge.getMoreScreen()));
            if (url.length() != 0 || photoPassVPWBadgeFetchPhotoPassVPWBadge.getStockImageUri().length() <= 0) {
                String strFetchCroppedPhotoPassDashboardImage = this.photoPassDashboardManager.fetchCroppedPhotoPassDashboardImage(url);
                imageDefinition = new ImageDefinition((String) null, ImageType.STATIC, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, strFetchCroppedPhotoPassDashboardImage, 2045, (DefaultConstructorMarker) null);
                stockImageUri = strFetchCroppedPhotoPassDashboardImage;
            } else {
                stockImageUri = photoPassVPWBadgeFetchPhotoPassVPWBadge.getStockImageUri();
                imageDefinition = new ImageDefinition(stockImageUri, ImageType.STATIC, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
            }
            if (stockImageUri.length() > 0) {
                a(writer, photoPassDashboardCardFetchPhotoPassDashboardCard.getGuestEntitledToMedia(), photoPassVPWBadgeFetchPhotoPassVPWBadge, imageDefinition);
            } else {
                writer.delete(CardItem.Module.PHOTOPASS);
            }
        } catch (Exception e) {
            e.getMessage();
            writer.delete(CardItem.Module.PHOTOPASS);
        }
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
