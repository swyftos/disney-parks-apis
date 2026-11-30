package com.disney.wdpro.android.mdx.photopass;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.android.mdx.application.n;
import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass_plus.PhotoPassPlusLauncher;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopass_plus.models.PhotoPassProduct;
import com.disney.wdpro.photopass_plus.models.PurchasedProduct;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.PhotoPassPlusNavigation;
import com.disney.wdpro.photopasslib.PurchaseActivationStatus;
import com.disney.wdpro.photopasslib.PurchaseEntitlementResult;
import com.disney.wdpro.photopasslib.PurchaseFlowEntitlement;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.util.AnalyticsReportingUtil;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import java.text.ParseException;
import javax.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
public class b {

    private class a implements PurchaseFlowEntitlement {
        private Context context;
        private final c5 mdxConfig;

        public a(Context context, c5 c5Var) {
            this.mdxConfig = c5Var;
            this.context = context;
        }

        @NotNull
        public PurchaseEntitlementResult getEntitlementPurchaseResult(@NotNull Intent intent) {
            PurchaseEntitlementResult purchaseEntitlementResult = new PurchaseEntitlementResult(PurchaseActivationStatus.NONE, (String) null);
            PurchasedProduct purchasedProduct = PhotoPassPlusLauncher.getPurchasedProduct(intent);
            if (purchasedProduct == null || purchasedProduct.getBookingStatus() != BookingStatus.BOOKED) {
                return purchaseEntitlementResult;
            }
            PhotoPassProduct photoPassProduct = purchasedProduct.getPhotoPassProduct();
            return new PurchaseEntitlementResult((photoPassProduct == PhotoPassProduct.LEGACY_MEMORY_MAKER || photoPassProduct == PhotoPassProduct.ONE_DAY_MEMORY_MAKER || photoPassProduct == PhotoPassProduct.MULTI_DAY_MEMORY_MAKER) ? PurchaseActivationStatus.REQUIRED : PurchaseActivationStatus.COMPLETED, purchasedProduct.getGuestMediaId());
        }

        @NotNull
        public NavigationEntry<?> navigateToPurchaseEntitlement(@NotNull MediaItemUI mediaItemUI, int i, boolean z) {
            try {
                return new IntentNavigationEntry.b(f.f(this.context, this.mdxConfig, new CapturedMediaInfo.Builder().setCaptureDate(mediaItemUI.getCaptureDate()).setExperienceId(mediaItemUI.getEncounterId()).setGuestMediaId(mediaItemUI.getGuestMediaId()).setLocation(mediaItemUI.getPark()).setMediaCategory(mediaItemUI.getMediaCategory()).setMediaType(mediaItemUI.getMediaType().name()).setAssetId(mediaItemUI.getAttractionId()).setSearchWindow(AnalyticsReportingUtil.getDifferenceDaysFromCurrentDate(mediaItemUI.getCaptureDate())).build(), z)).withAnimations(new g()).w(com.disney.wdpro.aligator.d.STACK).v(i).m();
            } catch (ParseException unused) {
                return null;
            }
        }
    }

    @Singleton
    PhotoPassConfig b(Context context, c5 c5Var, final n nVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        return new PhotoPassConfig.Builder(new PhotoPassServicesConfig.PhotoPassBuilder(PhotoPassPark.WDW).build()).withPhotoPassPlusNavigation(new PhotoPassPlusNavigation() { // from class: com.disney.wdpro.android.mdx.photopass.a
            public final NavigationEntry getPurchaseFlowEmptyGalleryNavigationEntry(Intent intent, Intent intent2, Intent intent3, int i) {
                return nVar.b((CapturedMediaInfo) null, intent, intent2, i);
            }
        }).withLinkPassesNavigationEntry(ticketsAndPassesConfiguration.getLinkingNavigationEntry()).withEntitlementInfo(new a(context, c5Var)).build();
    }

    @Singleton
    PhotoPassEnvironment c(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    PhotoPassSecretConfig d(c5 c5Var) {
        return c5Var;
    }
}
