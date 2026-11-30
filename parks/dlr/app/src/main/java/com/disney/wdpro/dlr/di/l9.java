package com.disney.wdpro.dlr.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass_plus.PhotoPassPlusLauncher;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopass_plus.models.PurchasedProduct;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.PhotoPassPlusNavigation;
import com.disney.wdpro.photopasslib.PurchaseActivationStatus;
import com.disney.wdpro.photopasslib.PurchaseEntitlementResult;
import com.disney.wdpro.photopasslib.PurchaseFlowEntitlement;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.photopasslib.ui.activities.PhotoPassLinkingHubActivity;
import com.disney.wdpro.photopasslib.util.AnalyticsReportingUtil;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import java.text.ParseException;
import javax.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class l9 {

    private static class a implements PurchaseFlowEntitlement {
        private Context context;
        private com.disney.wdpro.dlr.l dlrNavigationEntriesProvider;

        a(Context context, com.disney.wdpro.dlr.l lVar) {
            this.context = context;
            this.dlrNavigationEntriesProvider = lVar;
        }

        @NotNull
        public PurchaseEntitlementResult getEntitlementPurchaseResult(Intent intent) {
            PurchaseEntitlementResult purchaseEntitlementResult = new PurchaseEntitlementResult(PurchaseActivationStatus.NONE, "");
            PurchasedProduct purchasedProduct = PhotoPassPlusLauncher.getPurchasedProduct(intent);
            return (purchasedProduct == null || purchasedProduct.getBookingStatus() != BookingStatus.BOOKED) ? purchaseEntitlementResult : new PurchaseEntitlementResult(PurchaseActivationStatus.COMPLETED, purchasedProduct.getGuestMediaId());
        }

        @NotNull
        public NavigationEntry<?> navigateToPurchaseEntitlement(@NotNull MediaItemUI mediaItemUI, int i, boolean z) {
            long differenceDaysFromCurrentDate;
            try {
                differenceDaysFromCurrentDate = AnalyticsReportingUtil.getDifferenceDaysFromCurrentDate(mediaItemUI.getCaptureDate());
            } catch (ParseException unused) {
                differenceDaysFromCurrentDate = 0;
            }
            return this.dlrNavigationEntriesProvider.a(new CapturedMediaInfo.Builder().setCaptureDate(mediaItemUI.getCaptureDate()).setExperienceId(mediaItemUI.getEncounterId()).setGuestMediaId(mediaItemUI.getGuestMediaId()).setLocation(mediaItemUI.getPark()).setMediaCategory(mediaItemUI.getMediaCategory()).setMediaType(mediaItemUI.getMediaType().name()).setAssetId(mediaItemUI.getAttractionId()).setSearchWindow(differenceDaysFromCurrentDate).build(), GalleryActivity.createIntent(this.context, PhotoPassEntries.PURCHASE_FLOW), PhotoPassLinkingHubActivity.createIntent(this.context), GalleryActivity.createIntent(this.context), i);
        }
    }

    @Singleton
    PhotoPassEnvironment b(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    PhotoPassConfig c(Context context, final com.disney.wdpro.dlr.l lVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        return new PhotoPassConfig.Builder(new PhotoPassServicesConfig.PhotoPassBuilder(PhotoPassPark.DLR).build()).withPhotoPassPlusNavigation(new PhotoPassPlusNavigation() { // from class: com.disney.wdpro.dlr.di.k9
            public final NavigationEntry getPurchaseFlowEmptyGalleryNavigationEntry(Intent intent, Intent intent2, Intent intent3, int i) {
                return lVar.a(null, intent, intent2, intent3, i);
            }
        }).withLinkPassesNavigationEntry(ticketsAndPassesConfiguration.getLinkingNavigationEntry()).withEntitlementInfo(new a(context, lVar)).build();
    }

    PhotoPassSecretConfig d(DLRSecretConfig dLRSecretConfig) {
        return dLRSecretConfig;
    }
}
