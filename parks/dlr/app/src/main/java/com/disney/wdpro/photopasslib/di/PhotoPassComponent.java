package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationActivity;
import com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationFragment;
import com.disney.wdpro.photopasslib.activation.ui.EntitlementSingleActivationFragment;
import com.disney.wdpro.photopasslib.activation.ui.MultipleEntitlementActivationFragment;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.ARPlusConsentSheetDialogFragment;
import com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.ui.ARPlusEntitlementGatingActivity;
import com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.ui.ARPlusEntitlementGatingFragment;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensFragment;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusRestrictionsFragment;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewFragment;
import com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity;
import com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment;
import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpActivity;
import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpFragment;
import com.disney.wdpro.photopasslib.lal.common.presentation.ui.EducationalModal;
import com.disney.wdpro.photopasslib.ui.linker.LinkingHubTabsState;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubFragment;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassQRCodeFragment;
import com.disney.wdpro.photopasslib.ui.linker.auto.PhotoPassIdScanFragment;
import com.disney.wdpro.photopasslib.ui.linker.manual.PhotoPassIdManualEntryFragment;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.view.ScalableImageView;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallFragment;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoDetailFragment;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorActivity;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorFragment;
import com.disney.wdpro.photopasslib.vpw.PhotoPassVPWConfirmationDialog;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public interface PhotoPassComponent {
    LinkingHubTabsState getLinkingHubTabsState();

    l getLocationMonitor();

    PhotoPassBannerHelper getPhotoPassBannerHelper();

    PhotoPassConfig getPhotoPassConfig();

    v getReachabilityMonitor();

    void inject(EntitlementActivationActivity entitlementActivationActivity);

    void inject(EntitlementActivationFragment entitlementActivationFragment);

    void inject(EntitlementSingleActivationFragment entitlementSingleActivationFragment);

    void inject(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment);

    void inject(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment);

    void inject(ARPlusEntitlementGatingActivity aRPlusEntitlementGatingActivity);

    void inject(ARPlusEntitlementGatingFragment aRPlusEntitlementGatingFragment);

    void inject(ARPlusExploreLensActivity aRPlusExploreLensActivity);

    void inject(ARPlusExploreLensFragment aRPlusExploreLensFragment);

    void inject(ARPlusRestrictionsFragment aRPlusRestrictionsFragment);

    void inject(ARPlusLensActivity aRPlusLensActivity);

    void inject(ARPlusLensFragment aRPlusLensFragment);

    void inject(ARPlusLensPreviewActivity aRPlusLensPreviewActivity);

    void inject(ARPlusLensPreviewFragment aRPlusLensPreviewFragment);

    void inject(ExtensionActivity extensionActivity);

    void inject(EzPrintActivity ezPrintActivity);

    void inject(PhotoPassDetailFragment photoPassDetailFragment);

    void inject(PhotoPassDetailViewActivity photoPassDetailViewActivity);

    void inject(GalleryActivity galleryActivity);

    void inject(GalleryFragment galleryFragment);

    void inject(PhotoPassMissingPhotosHelpActivity photoPassMissingPhotosHelpActivity);

    void inject(PhotoPassMissingPhotosHelpFragment photoPassMissingPhotosHelpFragment);

    void inject(EducationalModal educationalModal);

    void inject(PhotoPassLinkingHubFragment photoPassLinkingHubFragment);

    void inject(PhotoPassQRCodeFragment photoPassQRCodeFragment);

    void inject(PhotoPassIdScanFragment photoPassIdScanFragment);

    void inject(PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment);

    void inject(ScalableImageView scalableImageView);

    void inject(AttractionPreviewWallFragment attractionPreviewWallFragment);

    void inject(AttractionPreviewWallPhotoDetailFragment attractionPreviewWallPhotoDetailFragment);

    void inject(AttractionPreviewWallPhotoSelectorActivity attractionPreviewWallPhotoSelectorActivity);

    void inject(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment);

    void inject(PhotoPassVPWConfirmationDialog photoPassVPWConfirmationDialog);
}
